package com.example.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// Screen navigation enum
enum class CafeTab {
    HOME, MENU, BOOKINGS, LOYALTY, REVIEWS
}

// English and Hindi Language support
enum class AppLanguage {
    ENGLISH, HINDI
}

// In-app localized vocabulary mapping
object LocalizedStrings {
    private val en = mapOf(
        "app_title" to "Brother's Cafe",
        "tagline" to "Customer Satisfaction is Our Ultimate Goal",
        "address" to "Santannagar Mod, N.H. 11B Highway, Bari Dholpur, Rajasthan",
        "contact" to "Contact: 6377915263, 9414693716",
        "tab_home" to "Home",
        "tab_menu" to "Menu",
        "tab_booking" to "Bookings",
        "tab_loyalty" to "Account",
        "tab_reviews" to "Reviews",
        "btn_dark_mode" to "Dark Mode",
        "btn_light_mode" to "Light Mode",
        "popular_dishes" to "Popular Dishes",
        "services" to "Our Services",
        "service_parties" to "Birthday Parties",
        "service_kitty" to "Kitty Parties",
        "service_delivery" to "Home Delivery",
        "add_to_cart" to "Add to Cart",
        "veg_only" to "Veg Only",
        "popular" to "Popular",
        "in_cart" to "in Cart",
        "total" to "Total",
        "checkout" to "Proceed to Checkout",
        "reservation_title" to "Book events / Reserve a Table",
        "customer_name" to "Your Name",
        "phone_number" to "Phone Number",
        "booking_type" to "Booking Purpose",
        "select_date" to "Select Date",
        "select_time" to "Select Time",
        "guests" to "Number of Guests",
        "decor_notes" to "Decorations / Special Instructions",
        "btn_reserve" to "Create Reservation",
        "my_bookings" to "My Reservations",
        "loyalty_card_title" to "Brother's Loyalty Card",
        "membership_level" to "Membership Level",
        "points_balance" to "Available Points",
        "points_earned_desc" to "Earn 1 Loyalty point with every 10 INR spent!",
        "reviews_title" to "Customer Reviews",
        "avg_rating" to "Average Rating",
        "write_review" to "Write a Customer Review",
        "your_message" to "Type your message here...",
        "submit_review" to "Submit Offline Review",
        "item_veg" to "Veg",
        "cart_title" to "Shopping Cart",
        "delivery_address" to "Delivery Street Address",
        "payment_method" to "Secure Payment Method",
        "card_number" to "Credit / Debit Card Digit Number",
        "card_expiry" to "Expiry (MM/YY)",
        "card_cvv" to "CVV",
        "pay_and_place" to "Securely Pay & Place Order",
        "order_success" to "Order Placed Successfully!",
        "track_order" to "Live Order Status Tracking",
        "order_status_placed" to "Order Confirmed",
        "order_status_cooking" to "Cooking Pizza & Pasta in Kitchen",
        "order_status_transit" to "Rider is Out on N.H. 11B Highway",
        "order_status_delivered" to "Arrived & Delivered at Home!",
        "active_delivery" to "Active Delivery",
        "exclusive_deals" to "Exclusive Flash Notifications",
        "toggle_notifs" to "Enable Live Push Vouchers",
        "redeem_points" to "Redeem Loyalty Points",
        "points_discount" to "points redeemed, direct discount applied!",
        "payment_processing" to "Securing high-tech payment gateway link...",
        "hindi" to "Hindi",
        "english" to "English",
        "all" to "All",
        "veg" to "Veg",
        "non_veg" to "Non-Veg",
        "no_reviews" to "No reviews written yet! Be the first.",
        "no_bookings" to "You have no reservations scheduled.",
        "no_orders" to "No ongoing delivery order found.",
        "login" to "Log In",
        "signup" to "Sign Up",
        "signupsubmit" to "Create Account",
        "logout" to "Secure Logout",
        "email" to "Email Address",
        "password" to "Password",
        "confirm_password" to "Confirm Password",
        "fullname" to "Full Name",
        "no_account" to "Don't have an account? Sign Up",
        "have_account" to "Already have an account? Log In",
        "profile_title" to "Your Account Profile",
        "booking_history_title" to "My Event & Table Bookings",
        "order_history_title" to "My Ordering History",
        "order_id" to "Order ID",
        "order_items" to "Ordered Items",
        "order_amount" to "Total Paid",
        "order_status" to "Delivery Status",
        "order_address" to "Delivered To"
    )

    private val hi = mapOf(
        "app_title" to "ब्रदर्स कैफ़े (Brother's Cafe)",
        "tagline" to "ग्राहकों की संतुष्टि ही हमारा अंतिम लक्ष्य है",
        "address" to "संताननगर मोड़, एन.एच. 11बी हाईवे, बाड़ी धौलपुर, राजस्थान",
        "contact" to "संपर्क सूत्र: 6377915263, 9414693716",
        "tab_home" to "मुख्य पृष्ठ",
        "tab_menu" to "मेन्यू",
        "tab_booking" to "बुकिंग",
        "tab_loyalty" to "प्रोफ़ाइल",
        "tab_reviews" to "समीक्षाएं",
        "btn_dark_mode" to "डार्क मोड",
        "btn_light_mode" to "लाइट मोड",
        "popular_dishes" to "हमारे लोकप्रिय व्यंजन",
        "services" to "हमारी सुविधाएं",
        "service_parties" to "जन्मदिन पार्टियां (Birthday Parties)",
        "service_kitty" to "किट्टी पार्टियां (Kitty Parties)",
        "service_delivery" to "होम डिलीवरी (Home Delivery)",
        "add_to_cart" to "कार्ट में जोड़ें",
        "veg_only" to "केवल शाकाहारी",
        "popular" to "लोकप्रिय",
        "in_cart" to "कार्ट में",
        "total" to "कुल मूल्य",
        "checkout" to "ऑर्डर भुगतान करें",
        "reservation_title" to "पार्टी बुकिंग / टेबल रिजर्व करें",
        "customer_name" to "आपका नाम",
        "phone_number" to "मोबाइल नंबर",
        "booking_type" to "बुकिंग का उद्देश्य",
        "select_date" to "तारीख का चयन करें",
        "select_time" to "समय का चयन करें",
        "guests" to "मेहमानों की संख्या",
        "decor_notes" to "सजावट एवं विशेष निर्देश",
        "btn_reserve" to "रिजर्वेशन कम्फर्म करें",
        "my_bookings" to "मेरी बुकिंग इतिहास",
        "loyalty_card_title" to "ब्रदर्स लॉयल्टी कार्ड",
        "membership_level" to "सदस्यता स्तर",
        "points_balance" to "उपलब्ध पॉइंट्स",
        "points_earned_desc" to "हर 10 रुपये के खर्च पर पाएं 1 लॉयल्टी पॉइंट!",
        "reviews_title" to "ग्राहकों की समीक्षा",
        "avg_rating" to "औसत रेटिंग",
        "write_review" to "समीक्षा लिखें",
        "your_message" to "अपनी बात यहाँ लिखें...",
        "submit_review" to "समीक्षा सबमिट करें",
        "item_veg" to "वेज",
        "cart_title" to "आपकी कार्ट",
        "delivery_address" to "होम डिलीवरी पता",
        "payment_method" to "सुरक्षित भुगतान विधि",
        "card_number" to "क्रेडिट / डेबिट कार्ड नंबर",
        "card_expiry" to "वैधता (माह/वर्ष)",
        "card_cvv" to "CVV नंबर",
        "pay_and_place" to "सुरक्षित भुगतान एवं ऑर्डर पुष्टि",
        "order_success" to "ऑर्डर सफलतापूर्वक सबमिट हुआ!",
        "track_order" to "जीवंत ऑर्डर ट्रैकिंग स्थिति",
        "order_status_placed" to "ऑर्डर स्वीकार किया गया",
        "order_status_cooking" to "रसोईघर में पिज्ज़ा और पास्ता तैयार हो रहा है",
        "order_status_transit" to "डिलीवरी राइडर एन.एच. 11बी हाईवे पर निकल चुका है",
        "order_status_delivered" to "डिलीवरी राइडर आपके घर पहुंच चुका है!",
        "active_delivery" to "सक्रिय डिलीवरी",
        "exclusive_deals" to "विशेष पुश सूचनाएं/सौदा",
        "toggle_notifs" to "लाइव पुश ऑफर्स चालू करें",
        "redeem_points" to "लॉयल्टी पॉइंट्स भुनाएं",
        "points_discount" to "पॉइंट्स भुनाए गए, सीधा डिस्काउंट लागू!",
        "payment_processing" to "सुरक्षित भुगतान लिंक स्थापित हो रहा है...",
        "hindi" to "हिंदी",
        "english" to "अंग्रेजी",
        "all" to "सब",
        "veg" to "शाकाहारी",
        "non_veg" to "मांसाहारी",
        "no_reviews" to "अभी तक कोई समीक्षा नहीं लिखी गई है। पहली समीक्षा लिखें!",
        "no_bookings" to "आपके पास अभी कोई शेड्यूल बुकिंग नहीं है।",
        "no_orders" to "कोई सक्रिय डिलीवरी ट्रैकिंग उपलब्ध नहीं है।",
        "login" to "लॉग इन",
        "signup" to "साइन अप",
        "signupsubmit" to "नया खाता बनाएँ",
        "logout" to "सुरक्षित लॉगआउट करें",
        "email" to "ईमेल पता",
        "password" to "पासवर्ड",
        "confirm_password" to "पासवर्ड की पुष्टि",
        "fullname" to "पूरा नाम",
        "no_account" to "खाता नहीं है? पंजीकरण करें",
        "have_account" to "क्या आपके पास पहले से खाता है? लॉग इन",
        "profile_title" to "आपका खाता और प्रोफाइल",
        "booking_history_title" to "मेरी टेबल और इवेंट बुकिंग",
        "order_history_title" to "मेरे ऑर्डर्स का इतिहास",
        "order_id" to "ऑर्डर कोड",
        "order_items" to "सामग्री विवरण",
        "order_amount" to "भुगतान मूल्य",
        "order_status" to "ऑर्डर डिलीवरी स्थिति",
        "order_address" to "होम डिलीवरी पता"
    )

    fun translate(key: String, lang: AppLanguage): String {
        return if (lang == AppLanguage.HINDI) {
            hi[key] ?: en[key] ?: key
        } else {
            en[key] ?: key
        }
    }
}

class CafeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CafeRepository

    // Global settings states
    var appLanguage by mutableStateOf(AppLanguage.ENGLISH)
    var isDarkMode by mutableStateOf(true)
    var activeTab by mutableStateOf(CafeTab.HOME)

    // User Session states
    var isLoggedIn by mutableStateOf(false)
    var loggedInUserEmail by mutableStateOf("")
    var loggedInUserName by mutableStateOf("")

    // InMemory map for live simulation of login & signup (Real persistent experience!)
    val registeredUsers = mutableMapOf<String, Pair<String, String>>(
        "devs81799@gmail.com" to Pair("Amit", "password123"),
        "6377915263" to Pair("Amit", "password123"),
        "9414693716" to Pair("Amit", "password123"),
        "customer@cafe.com" to Pair("Guest Diner", "cafe123")
    )

    fun loginUser(email: String, word: String): String? {
        val trimmedEmail = email.trim().lowercase()
        val user = registeredUsers[trimmedEmail]
        return if (user != null && user.second == word) {
            isLoggedIn = true
            loggedInUserEmail = trimmedEmail
            loggedInUserName = user.first
            null // Success, no error
        } else {
            "Invalid email or password"
        }
    }

    fun registerUser(name: String, email: String, word: String): String? {
        val trimmedName = name.trim()
        val trimmedEmail = email.trim().lowercase()
        if (trimmedName.isEmpty() || trimmedEmail.isEmpty() || word.isEmpty()) {
            return "Please fill all fields"
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            return "Please enter a valid email address"
        }
        if (word.length < 4) {
            return "Password must be at least 4 characters"
        }
        if (registeredUsers.containsKey(trimmedEmail)) {
            return "An account with this email already exists"
        }
        registeredUsers[trimmedEmail] = Pair(trimmedName, word)
        isLoggedIn = true
        loggedInUserEmail = trimmedEmail
        loggedInUserName = trimmedName
        return null // Success, no error
    }

    fun logoutUser() {
        isLoggedIn = false
        loggedInUserEmail = ""
        loggedInUserName = ""
    }

    // Reactive StateFlows from Repository
    val menuItems = MutableStateFlow<List<MenuItem>>(emptyList())
    val bookingHistory = MutableStateFlow<List<TableBooking>>(emptyList())
    val reviews = MutableStateFlow<List<CustomerReview>>(emptyList())
    val orderHistory = MutableStateFlow<List<OrderHistory>>(emptyList())
    val loyaltyProfile = MutableStateFlow<LoyaltyProfile?>(null)

    // UI-specific Cart structures
    var cartMap = mutableStateOf<Map<MenuItem, Int>>(emptyMap())
    var isRedeemingPoints by mutableStateOf(false)
    var redeemedDiscount by mutableStateOf(0.0)

    // Simulated Active Delivery state
    var activeTrackingOrder by mutableStateOf<OrderHistory?>(null)

    // Dialog & payment triggers
    var isCartOpen by mutableStateOf(false)
    var isPaymentProcessing by mutableStateOf(false)
    var paymentGateSuccess by mutableStateOf(false)

    // Push Notification switch & simulated active push banner list
    var isNotificationsEnabled by mutableStateOf(true)
    var visiblePushNotifications = mutableStateOf<List<String>>(emptyList())

    // Mock Deals database list
    val dealVouchers = listOf(
        "Deal: Buy 1 Double Cheese Pizza, Get Oreo Shake Free! Code: CAFEBRO",
        "Exclusive offer: Flat 20% Off on Birthday party bookings. Use code: HBDBRO",
        "Happy hour Deal: Get Italian Pasta at just 99 INR on orders above 250 INR."
    )

    init {
        // Build database instance
        val db = Room.databaseBuilder(
            application,
            CafeDatabase::class.java, "cafe_database"
        ).fallbackToDestructiveMigration().build()

        repository = CafeRepository(db)

        // Refresh and load everything
        viewModelScope.launch {
            // Seed base values if missing
            repository.seedDatabase()

            // Bind repository Flow collectors
            launch {
                repository.menuItems.collect { menuItems.value = it }
            }
            launch {
                repository.tableBookings.collect { bookingHistory.value = it }
            }
            launch {
                repository.customerReviews.collect { reviews.value = it }
            }
            launch {
                repository.orderHistory.collect { orders ->
                    orderHistory.value = orders
                    // auto link active delivery if a non-delivered one exist
                    val active = orders.firstOrNull { it.status != "Delivered" }
                    if (active != null) {
                        activeTrackingOrder = active
                        // resume tracking journey of the active order
                        monitorActiveOrderDelivery(active.id)
                    }
                }
            }
            launch {
                repository.loyaltyProfile.collect { loyaltyProfile.value = it }
            }

            // Fire off background voucher notification timer simulation!
            launch {
                delay(12000)
                if (isNotificationsEnabled && visiblePushNotifications.value.isEmpty()) {
                    triggerMockPushDiscount(dealVouchers[0])
                }
                delay(20000)
                if (isNotificationsEnabled && visiblePushNotifications.value.size <= 1) {
                    triggerMockPushDiscount(dealVouchers[1])
                }
            }
        }
    }

    // Helper localization lookup
    fun getTranslation(key: String): String {
        return LocalizedStrings.translate(key, appLanguage)
    }

    // Add Item to cart
    fun addToCart(item: MenuItem) {
        val current = cartMap.value.toMutableMap()
        current[item] = (current[item] ?: 0) + 1
        cartMap.value = current
    }

    fun subtractFromCart(item: MenuItem) {
        val current = cartMap.value.toMutableMap()
        val qty = current[item] ?: 0
        if (qty <= 1) {
            current.remove(item)
        } else {
            current[item] = qty - 1
        }
        cartMap.value = current
    }

    fun getCartTotalAmount(): Double {
        var baseTotal = 0.0
        for ((item, qty) in cartMap.value) {
            baseTotal += item.price * qty
        }
        return (baseTotal - redeemedDiscount).coerceAtLeast(0.0)
    }

    fun getCartBasePrice(): Double {
        var total = 0.0
        for ((item, qty) in cartMap.value) {
            total += item.price * qty
        }
        return total
    }

    // Redeem balance points
    fun togglePointsRedemption() {
        val points = loyaltyProfile.value?.availablePoints ?: 0
        if (!isRedeemingPoints) {
            if (points >= 50) {
                // Redeem 50 points = 50 INR off
                isRedeemingPoints = true
                redeemedDiscount = 50.0
            }
        } else {
            isRedeemingPoints = false
            redeemedDiscount = 0.0
        }
    }

    // Booking Submission
    fun makeTableBooking(
        name: String,
        phone: String,
        type: String,
        date: String,
        time: String,
        guests: Int,
        notes: String
    ) {
        viewModelScope.launch {
            repository.createBooking(
                TableBooking(
                    customerName = name,
                    customerPhone = phone,
                    bookingType = type,
                    date = date,
                    time = time,
                    guestsCount = guests,
                    instructions = notes
                )
            )
        }
    }

    // Review Submission
    fun submitCustomerReview(name: String, stars: Int, text: String) {
        viewModelScope.launch {
            repository.submitReview(
                CustomerReview(
                    customerName = name.ifEmpty { "Guest Diner" },
                    rating = stars,
                    reviewText = text
                )
            )
        }
    }

    // Admin dashboard specific write methods
    fun addMenuItem(name: String, category: String, price: Double, description: String, isVeg: Boolean, isPopular: Boolean, imageUrl: String) {
        viewModelScope.launch {
            repository.addMenuItem(
                MenuItem(
                    name = name,
                    category = category,
                    price = price,
                    description = description,
                    isVeg = isVeg,
                    isPopular = isPopular,
                    imageUrl = imageUrl
                )
            )
        }
    }

    fun deleteMenuItem(id: Int) {
        viewModelScope.launch {
            repository.deleteMenuItem(id)
        }
    }

    fun updateBookingStatus(id: Int, status: String) {
        viewModelScope.launch {
            repository.updateBookingStatus(id, status)
        }
    }

    fun deleteBooking(id: Int) {
        viewModelScope.launch {
            repository.deleteBooking(id)
        }
    }

    fun forceUpdateOrderStatus(orderId: Int, status: String, progress: Float) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, status, progress)
            if (activeTrackingOrder?.id == orderId) {
                activeTrackingOrder = activeTrackingOrder?.copy(status = status, trackingProgress = progress)
            }
            if (isNotificationsEnabled) {
                triggerMockPushDiscount("Order #$orderId advanced: $status")
            }
        }
    }

    fun updateLoyaltyProfileDirect(points: Int, level: String, totalSpent: Double) {
        viewModelScope.launch {
            repository.updateLoyaltyProfile(points, level, totalSpent)
        }
    }

    // Push notification sim triggers
    fun triggerMockPushDiscount(body: String) {
        val list = visiblePushNotifications.value.toMutableList()
        list.add(0, body)
        visiblePushNotifications.value = list
    }

    fun dismissPushNotification(index: Int) {
        val list = visiblePushNotifications.value.toMutableList()
        if (index in list.indices) {
            list.removeAt(index)
        }
        visiblePushNotifications.value = list
    }

    // Secure Payment checkout gateway simulation
    fun processSecureCheckout(
        address: String,
        phone: String,
        paymentMethod: String
    ) {
        viewModelScope.launch {
            isPaymentProcessing = true
            // Simulate direct high-tech high-security banking handshakes
            delay(2800)
            isPaymentProcessing = false
            paymentGateSuccess = true

            // Formulate items summary
            val summary = cartMap.value.entries.joinToString(", ") { "${it.key.name} x${it.value}" }
            val amountPayable = getCartTotalAmount()

            // If we redeemed loyalty points, deduct them from the repository database
            if (isRedeemingPoints) {
                repository.spendLoyaltyPoints(50)
                isRedeemingPoints = false
                redeemedDiscount = 0.0
            }

            // Place official Order in SQLite Room Database
            val insertedId = repository.placeOrder(
                itemsSummary = summary,
                totalAmount = amountPayable,
                deliveryAddress = address.ifEmpty { "N.H. 11B Highway, Bari Dholpur" },
                contactPhone = phone.ifEmpty { "9414693716" },
                paymentMethod = paymentMethod
            )

            // Clear Cart Map
            cartMap.value = emptyMap()

            // Dismiss Cart Overlay
            isCartOpen = false

            // Track newly generated order status!
            monitorActiveOrderDelivery(insertedId.toInt())
        }
    }

    // Delivery tracking state updating coroutine
    private fun monitorActiveOrderDelivery(orderId: Int) {
        viewModelScope.launch {
            // Stage 1: Cooking
            delay(12000)
            repository.updateOrderStatus(orderId, "Cooking", 0.50f)
            delay(1000)
            if (isNotificationsEnabled) {
                triggerMockPushDiscount("Order status: We are cooking your hot Pizza & Italian Pasta!")
            }

            // Stage 2: Transit
            delay(15000)
            repository.updateOrderStatus(orderId, "Out for Delivery", 0.75f)
            delay(1000)
            if (isNotificationsEnabled) {
                triggerMockPushDiscount("Order status: Delivery rider is on his bike at Santannagar Mod N.H. 11B Highway.")
            }

            // Stage 3: Delivered
            delay(15000)
            repository.updateOrderStatus(orderId, "Delivered", 1.0f)
            delay(1000)
            if (isNotificationsEnabled) {
                triggerMockPushDiscount("Order status: Delivered! Enjoy delicious dishes from Brother's Cafe!")
            }
        }
    }
}

// Custom ViewModel Factory class
class CafeViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CafeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CafeViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
