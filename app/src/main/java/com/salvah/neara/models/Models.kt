package com.salvah.neara.models

data class NearaUser(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val role: String = "customer",
    val county: String = "Nairobi",
    val town: String = "Kasarani",
    val locationLabel: String = "Kasarani, Nairobi",
    val profileImageUrl: String = ""
)

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val price: Double = 0.0,
    val county: String = "",
    val town: String = "",
    val sellerName: String = "",
    val imageUrl: String = "",
    val available: Boolean = true,
    val description: String = "",
    val supplierId: String = "",
    val stock: Int = 0
)

data class ServiceItem(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val providerName: String = "",
    val county: String = "",
    val town: String = "",
    val rating: Double = 4.5,
    val available: Boolean = true,
    val imageUrl: String = "",
    val providerId: String = ""
)

data class Business(
    val id: String = "",
    val name: String = "",
    val type: String = "provider",
    val category: String = "",
    val county: String = "",
    val town: String = "",
    val rating: Double = 4.5,
    val verified: Boolean = false,
    val imageUrl: String = "",
    val ownerId: String = "",
    val approvalStatus: String = "pending",
    val online: Boolean = true,
    val advertisementImages: Map<String, String> = emptyMap()
)

data class Order(
    val id: String = "",
    val userId: String = "",
    val businessId: String = "",
    val itemName: String = "",
    val amount: Double = 0.0,
    val status: String = "Pending",
    val createdAt: Long = System.currentTimeMillis(),
    val ratingSubmitted: Boolean = false
)

data class Review(
    val id: String = "",
    val customerId: String = "",
    val businessId: String = "",
    val orderId: String = "",
    val rating: Int = 0,
    val comment: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
