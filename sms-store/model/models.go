package model

import (
	"time"
	"go.mongodb.org/mongo-driver/v2/bson"
)

type SMS struct {
	ID        bson.ObjectID `json:"id" bson:"_id,omitempty"`
	PhoneNumber    string        `json:"phoneNumber" bson:"phone_number"`
	Message   string        `json:"message" bson:"message"`
	Status    string        `json:"status" bson:"status"`
	SentAt time.Time     `json:"sentAt" bson:"sent_at"`
}
