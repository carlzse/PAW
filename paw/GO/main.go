package main

import (
	"encoding/json"
	"fmt"
	"log"
	"net/http"
	"time"

	"github.com/google/uuid" // Potrzebne do generowania UUID
	"github.com/gorilla/mux" // Popularny router HTTP
)

// Invoice representuje fakturę
type Invoice struct {
	ID            string    `json:"id"`
	ReservationID string    `json:"reservationId"`
	Amount        float64   `json:"amount"`
	IssueDate     time.Time `json:"issueDate"`
	Status        string    `json:"status"` // np. "paid", "unpaid"
}

// ReservationStub to uproszczony obiekt rezerwacji potrzebny do fakturowania
// W prawdziwej aplikacji Go pobierałoby to z API Javy lub innej bazy danych
type ReservationStub struct {
	ID        string    `json:"id"`
	VehicleID string    `json:"vehicleId"`
	StartDate time.Time `json:"startDate"`
	EndDate   time.Time `json:"endDate"`
	// Można by dodać VehicleClass do obliczania kosztów
}

// VehicleStub to uproszczony obiekt pojazdu
type VehicleStub struct {
	ID    string `json:"id"`
	Model string `json:"model"`
	Brand string `json:"brand"`
	// Np. daily rate based on class
	Class string `json:"class"` // np. "Economy", "Standard", "Luxury"
}

// In-memory "baza danych" dla faktur i stubów
var invoices = make(map[string]Invoice)
var reservationsStub = make(map[string]ReservationStub)
var vehiclesStub = make(map[string]VehicleStub) // Dane pojazdów do obliczeń

func init() {
	// Przykładowe dane do inicjalizacji
	const vehicleID = "21382019-95cf-49e2-8111-e47fe93ade61"
	const reservationID = "cf7a2722-4b52-4c05-ae1b-27a5d4a4717c"

	vehiclesStub[vehicleID] = VehicleStub{ID: vehicleID, Model: "Corolla", Brand: "Toyota", Class: "Economy"}
	reservationsStub[reservationID] = ReservationStub{
		ID:        reservationID,
		VehicleID: vehicleID,
		StartDate: time.Date(2025, 8, 18, 0, 0, 0, 0, time.UTC),
		EndDate:   time.Date(2025, 8, 25, 0, 0, 0, 0, time.UTC),
	}

	log.Println("Go Billing Service: Zainicjowano dodatkowe dane.")
}

// CalculateCost oblicza koszt na podstawie rezerwacji i danych pojazdu
func CalculateCost(reservation ReservationStub, vehicle VehicleStub) float64 {
	duration := reservation.EndDate.Sub(reservation.StartDate).Hours() / 24 // Dni
	if duration == 0 {
		duration = 1 // Minimalnie jeden dzień
	}

	dailyRate := 50.0 // Bazowa stawka dzienna

	switch vehicle.Class {
	case "Standard":
		dailyRate = 75.0
	case "Luxury":
		dailyRate = 120.0
	}
	return dailyRate * duration
}

// GenerateInvoiceHandler generuje fakturę dla danej rezerwacji
func GenerateInvoiceHandler(w http.ResponseWriter, r *http.Request) {
	vars := mux.Vars(r)
	reservationID := vars["id"]

	reservation, foundRes := reservationsStub[reservationID]
	if !foundRes {
		http.Error(w, "Reservation not found", http.StatusNotFound)
		return
	}

	vehicle, foundVehicle := vehiclesStub[reservation.VehicleID]
	if !foundVehicle {
		http.Error(w, "Vehicle for reservation not found", http.StatusNotFound)
		return
	}

	// Oblicz koszt
	amount := CalculateCost(reservation, vehicle)

	invoice := Invoice{
		ID:            uuid.New().String(),
		ReservationID: reservationID,
		Amount:        amount,
		IssueDate:     time.Now(),
		Status:        "unpaid",
	}

	invoices[invoice.ID] = invoice

	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(http.StatusCreated)
	json.NewEncoder(w).Encode(invoice)
	log.Printf("Go Billing Service: Wygenerowano fakturę dla rezerwacji %s, kwota: %.2f\n", reservationID, amount)
}

// GetInvoiceHandler pobiera fakturę po ID
func GetInvoiceHandler(w http.ResponseWriter, r *http.Request) {
	vars := mux.Vars(r)
	invoiceID := vars["id"]

	invoice, found := invoices[invoiceID]
	if !found {
		http.Error(w, "Invoice not found", http.StatusNotFound)
		return
	}

	w.Header().Set("Content-Type", "application/json")
	json.NewEncoder(w).Encode(invoice)
}

func main() {
	router := mux.NewRouter()

	router.HandleFunc("/invoices/generate/{id}", GenerateInvoiceHandler).Methods("POST")
	router.HandleFunc("/invoices/{id}", GetInvoiceHandler).Methods("GET")

	fmt.Println("Go Billing Service is running on :8081")
	log.Fatal(http.ListenAndServe(":8081", router))
}
