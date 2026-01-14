package handler

import (
	"context"
	"encoding/json"
	"net/http"
	"time"

	"github.com/paraspbt/sms-store/model"
	"go.mongodb.org/mongo-driver/v2/bson"
	"go.mongodb.org/mongo-driver/v2/mongo"
)

var Collection *mongo.Collection

func GetMessagesHandler(w http.ResponseWriter, r *http.Request) {
	phoneNumber := r.PathValue("phone_number")
	if phoneNumber == "" {
		http.Error(w, "Phone Number is required", http.StatusBadRequest)
		return
	}

	ctx, cancel := context.WithTimeout(r.Context(), 5*time.Second)
	defer cancel()

	cursor, err := Collection.Find(ctx, bson.M{"phone_number": phoneNumber})
	if err != nil {
		http.Error(w, "Internal Server Error", http.StatusInternalServerError)
		return
	}
	defer cursor.Close(ctx)

	messages := []model.SMS{}
	if err := cursor.All(ctx, &messages); err != nil {
		http.Error(w, "Error decoding data", http.StatusInternalServerError)
		return
	}

	w.Header().Set("Content-Type", "application/json")
	json.NewEncoder(w).Encode(messages)
}
