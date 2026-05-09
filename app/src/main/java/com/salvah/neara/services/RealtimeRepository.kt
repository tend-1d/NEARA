package com.salvah.neara.services

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.salvah.neara.models.*

class RealtimeRepository {
    private val db = FirebaseDatabase.getInstance().reference
    private val auth = FirebaseAuth.getInstance()

    fun currentUserId(): String = auth.currentUser?.uid ?: "demo_user"

    fun saveUser(user: NearaUser, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val uid = user.uid.ifBlank { currentUserId() }
        db.child("users").child(uid).setValue(user.copy(uid = uid))
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun updateCurrentUser(updates: Map<String, Any?>, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        db.child("users").child(currentUserId()).updateChildren(updates)
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun getCurrentUser(onResult: (NearaUser) -> Unit) {
        val uid = currentUserId()
        db.child("users").child(uid).get().addOnSuccessListener { snap ->
            onResult(snap.getValue(NearaUser::class.java) ?: NearaUser(uid = uid, fullName = auth.currentUser?.email ?: "Guest User"))
        }.addOnFailureListener { onResult(NearaUser(uid = uid, fullName = auth.currentUser?.email ?: "Guest User")) }
    }


    fun loadUsers(onResult: (List<NearaUser>) -> Unit) {
        db.child("users").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onResult(snapshot.children.mapNotNull { it.getValue(NearaUser::class.java)?.copy(uid = it.key ?: "") })
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    fun loadAllOrders(onResult: (List<Order>) -> Unit) {
        db.child("orders").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onResult(snapshot.children.mapNotNull { it.getValue(Order::class.java)?.copy(id = it.key ?: "") })
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    fun loadProducts(onResult: (List<Product>) -> Unit) {
        db.child("products").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(Product::class.java)?.copy(id = it.key ?: "") }
                onResult(if (list.isEmpty()) sampleProducts() else list)
            }
            override fun onCancelled(error: DatabaseError) { onResult(sampleProducts()) }
        })
    }

    fun saveProduct(product: Product, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val id = product.id.ifBlank { db.child("products").push().key ?: System.currentTimeMillis().toString() }
        val finalProduct = product.copy(id = id, supplierId = product.supplierId.ifBlank { currentUserId() })
        db.child("products").child(id).setValue(finalProduct)
            .addOnSuccessListener {
                db.child("suppliers").child(finalProduct.supplierId).child("products").child(id).setValue(finalProduct)
                onDone(true, null)
            }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun loadServices(onResult: (List<ServiceItem>) -> Unit) {
        db.child("services").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(ServiceItem::class.java)?.copy(id = it.key ?: "") }
                onResult(if (list.isEmpty()) sampleServices() else list)
            }
            override fun onCancelled(error: DatabaseError) { onResult(sampleServices()) }
        })
    }

    fun saveService(service: ServiceItem, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val id = service.id.ifBlank { db.child("services").push().key ?: System.currentTimeMillis().toString() }
        val finalService = service.copy(id = id, providerId = service.providerId.ifBlank { currentUserId() })
        db.child("services").child(id).setValue(finalService)
            .addOnSuccessListener {
                db.child("providers").child(finalService.providerId).child("services").child(id).setValue(finalService)
                onDone(true, null)
            }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun loadBusinesses(onResult: (List<Business>) -> Unit) {
        db.child("businesses").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(Business::class.java)?.copy(id = it.key ?: "") }
                onResult(if (list.isEmpty()) sampleBusinesses() else list)
            }
            override fun onCancelled(error: DatabaseError) { onResult(sampleBusinesses()) }
        })
    }

    fun saveBusiness(business: Business, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val id = business.id.ifBlank { db.child("businesses").push().key ?: System.currentTimeMillis().toString() }
        db.child("businesses").child(id).setValue(business.copy(id = id, ownerId = business.ownerId.ifBlank { currentUserId() }))
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun setCurrentProviderOnline(online: Boolean, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val uid = currentUserId()
        val updates = mapOf<String, Any?>("online" to online, "available" to online)
        db.child("businesses").orderByChild("ownerId").equalTo(uid).get().addOnSuccessListener { snap ->
            snap.children.forEach { it.ref.updateChildren(updates) }
            db.child("providers").child(uid).updateChildren(updates)
            onDone(true, null)
        }.addOnFailureListener { onDone(false, it.message) }
    }

    fun loadOrdersForCurrentUser(onResult: (List<Order>) -> Unit) {
        val uid = currentUserId()
        db.child("orders").orderByChild("userId").equalTo(uid).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onResult(snapshot.children.mapNotNull { it.getValue(Order::class.java)?.copy(id = it.key ?: "") })
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    fun saveReview(review: Review, onDone: (Boolean, String?) -> Unit = { _, _ -> }) {
        val id = review.id.ifBlank { db.child("reviews").push().key ?: System.currentTimeMillis().toString() }
        db.child("reviews").child(id).setValue(review.copy(id = id))
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun seedSampleData() {
        sampleProducts().forEach { db.child("products").child(it.id).setValue(it) }
        sampleServices().forEach { db.child("services").child(it.id).setValue(it) }
        sampleBusinesses().forEach { db.child("businesses").child(it.id).setValue(it) }
    }

    fun sampleProducts() = listOf(
        Product("p1","Bamburi Cement 50kg","Construction",760.0,"Nairobi","Kasarani","Kasarani Hardware","demo_cement",true,"Reliable cement for construction work.","supplier_demo",120),
        Product("p2","Steel Nails 3 inch","Hardware",250.0,"Kiambu","Ruiru","Ruiru Hardware","demo_nails",true,"Strong steel nails for timber and general work.","supplier_demo",40),
        Product("p3","PVC Plumbing Pipes","Plumbing",450.0,"Kajiado","Kitengela","Kitengela Plumbing Store","demo_pipes",true,"Quality pipes and fittings.","supplier_demo",60),
        Product("p4","Shovel / Jembe","Tools",850.0,"Nakuru","Naivasha","Naivasha Tools Depot","demo_shovel",true,"Durable farm and construction tool.","supplier_demo",30),
        Product("p5","Hammer","Tools",650.0,"Mombasa","Nyali","Nyali Hardware","demo_hammer",true,"Heavy duty claw hammer.","supplier_demo",25)
    )

    fun sampleServices() = listOf(
        ServiceItem("s1","Plumber","Plumbing","John Plumbing Services","Kajiado","Kitengela",4.8,true,"demo_plumber", "provider_demo"),
        ServiceItem("s2","Barber","Grooming","GreenCut Barber","Nairobi","Roysambu",4.6,true,"demo_provider", "provider_demo"),
        ServiceItem("s3","Electrician","Electrical","PowerFix Ltd","Nairobi","Kasarani",4.9,true,"demo_provider", "provider_demo"),
        ServiceItem("s4","Mason","Construction","BuildRight Fundis","Kiambu","Thika",4.7,true,"demo_provider", "provider_demo"),
        ServiceItem("s5","Cleaner","Cleaning","Sparkle Cleaners","Nakuru","Nakuru Town",4.5,true,"demo_provider", "provider_demo")
    )

    fun sampleBusinesses() = listOf(
        Business("b1","Kasarani Hardware","supplier","Construction","Nairobi","Kasarani",4.7,true,"demo_shop","supplier_demo","approved",true),
        Business("b2","John Plumbing Services","provider","Plumbing","Kajiado","Kitengela",4.8,true,"demo_plumber","provider_demo","approved",true),
        Business("b3","GreenCut Barber","provider","Grooming","Nairobi","Roysambu",4.6,true,"demo_provider","provider_demo","approved",true)
    )
}
