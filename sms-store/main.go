package main

import (
	"log"
	"net/http"

	"github.com/paraspbt/sms-store/consumer"
	"github.com/paraspbt/sms-store/database"
	"github.com/paraspbt/sms-store/handler"
)

func main() {
	mongoURI := "mongodb://localhost:27017"
	client := database.ConnectDB(mongoURI)
	handler.Collection = client.Database("sms_db").Collection("messages")
	go consumer.KafkaConsumer(handler.Collection)
	mux := http.NewServeMux()
	mux.HandleFunc("GET /v1/user/{phone_number}/messages", handler.GetMessagesHandler)
	log.Println("SMS Store running on port 8081")
	log.Fatal(http.ListenAndServe(":8081", mux))
}
