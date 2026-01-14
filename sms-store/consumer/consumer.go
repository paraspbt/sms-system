package consumer

import (
	"context"
	"encoding/json"
	"log"

	"github.com/paraspbt/sms-store/model"
	"github.com/segmentio/kafka-go"
	"go.mongodb.org/mongo-driver/v2/mongo"
)

func KafkaConsumer(collection *mongo.Collection) {
	reader := kafka.NewReader(kafka.ReaderConfig{
		Brokers: []string{"localhost:29092"},
		Topic:   "sms-events",
		GroupID: "sms-store-group",
	})
	log.Println("Kafka Consumer started...")
	for {
		m, err := reader.ReadMessage(context.Background())
		if err != nil {
			log.Printf("Read error: %v", err)
			continue
		}

		var sms model.SMS
		if err := json.Unmarshal(m.Value, &sms); err != nil {
			log.Printf("JSON unmarshal error: %v", err)
			continue
		}

		_, err = collection.InsertOne(context.Background(), sms)
		if err != nil {
			log.Printf("DB insert error: %v", err)
		} else {
			log.Printf("Saved message for user: %s", sms.PhoneNumber)
		}
	}
}
