val ownerId = 1
val petId = 1
val visitId = 1

val orderId by POST("http://localhost:8080/rest/orders") {
    header("Content-Type", "application/json")
    body(
        """
        {
            "owner": $ownerId,
            "ownerPetId": $petId,
            "ownerVisitId": $visitId,
            "orderItems": [
                {
                    "product": 1,
                    "quantity": 1
                }
            ]
        }
        """.trimIndent()
    )
} then {
    jsonPath().read<Int>("$.id")
}

POST("http://localhost:8080/rest/orders/{orderId}/items") {
    pathParam("orderId", orderId)
    header("Content-Type", "application/json")
    body(
        """
        {
            "product": 6,
            "quantity": 1
        }
        """.trimIndent()
    )
}

GET("http://localhost:8080/rest/orders/{id}") {
    pathParam("id", orderId)
}


GET("http://localhost:8080/rest/orders") {
    queryParam("page", 0)
    queryParam("size", 10)
    queryParam("createdDateGte", "2025-11-26T13:28:57.110458Z")
}

val paymentId by POST("http://localhost:8080/rest/payments") {
    header("Content-Type", "application/json")
    body(
        """
        {
            "method": "card",
            "amount": 395.00,
            "orderId": $orderId
        }
        """.trimIndent()
    )
} then {
    jsonPath().read<Int>("$.id")
}




GET("http://localhost:8080/rest/orders/{id}/extended") {
    pathParam("id", orderId)
}

GET("http://localhost:8080/rest/orders/{id}/extended2") {
    pathParam("id", orderId)

}

POST("http://localhost:8080/rest/payments/{paymentId}/paid") {
    pathParam("paymentId", paymentId)
    header("Content-Type", "application/json")
    body(
        """
        {
            "method": "card",
            "paidAt": "2025-11-25T18:41:54.603125",
            "amount": 395.0,
            "message": ""
        }
        """.trimIndent()
    )

}

GET("http://localhost:8080/rest/reports/amountChanging") {
    queryParam("minTotalAmount", 100)
    queryParam("createdDateStart", "2025-11-27T13:28:57.110458Z")
    queryParam("createdDateEnd", "2025-11-28T13:28:57.110458Z")
}
