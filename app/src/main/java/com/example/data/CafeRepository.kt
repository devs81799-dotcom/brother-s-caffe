package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CafeRepository(private val database: CafeDatabase) {

    private val menuItemDao = database.menuItemDao()
    private val bookingDao = database.bookingDao()
    private val reviewDao = database.reviewDao()
    private val orderDao = database.orderDao()
    private val loyaltyDao = database.loyaltyDao()

    // Flow getters
    val menuItems: Flow<List<MenuItem>> = menuItemDao.getAllMenuItems()
    val tableBookings: Flow<List<TableBooking>> = bookingDao.getAllBookings()
    val customerReviews: Flow<List<CustomerReview>> = reviewDao.getAllReviews()
    val orderHistory: Flow<List<OrderHistory>> = orderDao.getAllOrders()
    val loyaltyProfile: Flow<LoyaltyProfile?> = loyaltyDao.getLoyaltyProfile()

    // Initialize/Seed database if empty
    suspend fun seedDatabase() = withContext(Dispatchers.IO) {
        // 1. Seed Menu Items
        if (menuItemDao.getMenuItemCount() == 0) {
            val seedItems = listOf(
                MenuItem(
                    name = "Cheese Margherita Pizza",
                    category = "Dinner",
                    price = 160.0,
                    description = "Freshly baked thin crust pizza loaded with extra mozzarella cheese, tomato base, and fresh herbs.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "pizza"
                ),
                MenuItem(
                    name = "Italian White Sauce Pasta",
                    category = "Lunch",
                    price = 130.0,
                    description = "Creamy penne pasta cooked in delicious rich milk garlic white sauce, sweet corn, baby corn, and black pepper.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "pasta"
                ),
                MenuItem(
                    name = "Veg Steam Momos (6 Pcs)",
                    category = "Snacks",
                    price = 80.0,
                    description = "Dumpling stuffed with freshly minced vegetables and served with spicy red chili chutney and mayonnaise dip.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "momos"
                ),
                MenuItem(
                    name = "Cheese Grilled Sandwich",
                    category = "Breakfast",
                    price = 100.0,
                    description = "Crispy golden golden-brown grilled bread sandwich containing rich cheddar cheese, fresh cucumber, and tomatoes.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "sandwich"
                ),
                MenuItem(
                    name = "French Fries (Crispy)",
                    category = "Snacks",
                    price = 90.0,
                    description = "Golden golden-brown cut french potato fries tossed with selected salt and high spice peri peri seasoning.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "fries"
                ),
                MenuItem(
                    name = "Cheesy Veg Burger",
                    category = "Snacks",
                    price = 80.0,
                    description = "Soft toasted bun loaded with crisp vegetable patty, creamy cheese sliced slice, tomatoes, lettuce, and special cafe sauce.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "burger"
                ),
                MenuItem(
                    name = "Schezwan Chinese Noodles",
                    category = "Dinner",
                    price = 110.0,
                    description = "Wok-tossed long wheat noodles mixed with colorful julienned cabbage, capsicums, carrots, and spicy Schezwan stir sauce.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "noodles"
                ),
                MenuItem(
                    name = "Spring Roll (Golden)",
                    category = "Snacks",
                    price = 80.0,
                    description = "Crisp deep-fried pastry rolls filled with seasoned sautéed Chinese vegetables, served with warm sweet garlic ketchup.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "roll"
                ),
                MenuItem(
                    name = "Veg Manchurian Dry",
                    category = "Dinner",
                    price = 120.0,
                    description = "Deep-fried veggie dumplings balls tossed offline in premium rich sour soy sauce, ginger, green chilies, and spring onion.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "manchurian"
                ),
                MenuItem(
                    name = "Semolina Masala Upma",
                    category = "Breakfast",
                    price = 60.0,
                    description = "Healthy morning breakfast porridge prepared from dry roasted semolina, aromatic curry leaves, mustard seeds, and crunchy cashews.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "upma"
                ),
                MenuItem(
                    name = "South Indian Masala Dosa",
                    category = "Breakfast",
                    price = 110.0,
                    description = "Crisp thin rice crepe fermented wrapper loaded with mildly spiced dry potato bhaji, paired with hot sambar and fresh coconut dip.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "dosa"
                ),
                MenuItem(
                    name = "Mumbai Pav Bhaji",
                    category = "Lunch",
                    price = 100.0,
                    description = "Rich spicy mashed red vegetable gravy loaded with lots of butter, served alongside hot pan-roasted soft pav buns.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "pavbhaji"
                ),
                MenuItem(
                    name = "Tomato Basil Soup",
                    category = "Coffee & Soups",
                    price = 70.0,
                    description = "Creamy pureed roasted tomato broth cooked with fresh garlic and basil leaves, served with crunchy golden butter croutons.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "soup_tomato"
                ),
                MenuItem(
                    name = "Hot & Sour Manchow Soup",
                    category = "Coffee & Soups",
                    price = 80.0,
                    description = "Popular spicy dark vegetable soup prepared with ginger, garlic, finely diced mushrooms, carrots, topped with deep fried crispy noodles.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "soup_manchow"
                ),
                MenuItem(
                    name = "Oreo Overloaded Shake",
                    category = "Shakes & Coffee",
                    price = 100.0,
                    description = "Thick ice-cold blended milk shake made with premium vanilla ice cream, loaded crushed Oreo cookies, and glazed in chocolate syrup.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "shake_oreo"
                ),
                MenuItem(
                    name = "Premium Mango Shake",
                    category = "Shakes & Coffee",
                    price = 90.0,
                    description = "Fresh seasonal sweet Alphonso mango pulp blended in thick cold milk cream, topped with rich dry fruits sliced.",
                    isVeg = true,
                    isPopular = false,
                    imageUrl = "shake_mango"
                ),
                MenuItem(
                    name = "Cold Coffee with Ice Cream",
                    category = "Shakes & Coffee",
                    price = 80.0,
                    description = "Slowly brewed bold espresso shot blended with chilled milk cream, sugar, and crowned with a giant scoop of premium chocolate chip ice cream.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "coffee"
                ),
                MenuItem(
                    name = "Choco Lava Cake pops",
                    category = "Desserts",
                    price = 120.0,
                    description = "Oozing warm rich dark chocolate centered sponge cake served along premium vanilla bean ice cream scoop.",
                    isVeg = true,
                    isPopular = true,
                    imageUrl = "dessert"
                )
            )
            menuItemDao.insertMenuItems(seedItems)
        }

        // 2. Seed Customer Reviews
        val reviewList = reviewDao.getAllReviews().first()
        if (reviewList.isEmpty()) {
            val seedReviews = listOf(
                CustomerReview(
                    customerName = "Rahul Sharma",
                    rating = 5,
                    reviewText = "Absolutely stellar! The Italian White Sauce Pasta is incredibly rich and authentic. This is easily the most aesthetic cafe in Bari Dholpur."
                ),
                CustomerReview(
                    customerName = "Priyanshu Singh",
                    rating = 5,
                    reviewText = "Ordered catering services for a Kitty Party here. They decorated the entrance with magnificent balloons and the food was served hot and delicious."
                ),
                CustomerReview(
                    customerName = "Neha Gupta",
                    rating = 4,
                    reviewText = "Their Veg Momos are incredibly thin and filled beautifully. Fast and reliable home delivery. Highly recommended for weekend dining!"
                ),
                CustomerReview(
                    customerName = "Amit Verma",
                    rating = 5,
                    reviewText = "Cold Coffee with vanilla ice cream is spectacular! The cafe interior (with the colorful lights and custom graffiti) has the best ambiance in Dholpur."
                )
            )
            for (rev in seedReviews) {
                reviewDao.insertReview(rev)
            }
        }

        // 3. Seed Loyalty Profile
        val existingLoyalty = loyaltyDao.getLoyaltyProfile().first()
        if (existingLoyalty == null) {
            val seedLoyalty = LoyaltyProfile(
                availablePoints = 175,
                membershipLevel = "Silver",
                totalSpent = 1250.0
            )
            loyaltyDao.insertLoyaltyProfile(seedLoyalty)
        }
    }

    // Reservation inserts
    suspend fun createBooking(booking: TableBooking) = withContext(Dispatchers.IO) {
        bookingDao.insertBooking(booking)
    }

    // Admin-specific operations
    suspend fun addMenuItem(item: MenuItem) = withContext(Dispatchers.IO) {
        menuItemDao.insertMenuItem(item)
    }

    suspend fun deleteMenuItem(id: Int) = withContext(Dispatchers.IO) {
        menuItemDao.deleteMenuItem(id)
    }

    suspend fun updateBookingStatus(id: Int, status: String) = withContext(Dispatchers.IO) {
        bookingDao.updateBookingStatus(id, status)
    }

    suspend fun deleteBooking(id: Int) = withContext(Dispatchers.IO) {
        bookingDao.deleteBooking(id)
    }

    // Reviews inserts
    suspend fun submitReview(review: CustomerReview) = withContext(Dispatchers.IO) {
        reviewDao.insertReview(review)
    }

    // Order operations
    suspend fun placeOrder(
        itemsSummary: String,
        totalAmount: Double,
        deliveryAddress: String,
        contactPhone: String,
        paymentMethod: String
    ): Long = withContext(Dispatchers.IO) {
        val newOrder = OrderHistory(
            itemsSummary = itemsSummary,
            totalAmount = totalAmount,
            status = "Placed",
            trackingProgress = 0.20f,
            deliveryAddress = deliveryAddress,
            contactPhone = contactPhone,
            paymentMethod = paymentMethod
        )
        val orderId = orderDao.insertOrder(newOrder)

        // Award loyalty points (1 point per 10 INR spent)
        val pointsEarned = (totalAmount / 10).toInt()
        val currentLoyalty = loyaltyDao.getLoyaltyProfile().first() ?: LoyaltyProfile()
        val updatedPoints = currentLoyalty.availablePoints + pointsEarned
        val updatedSpent = currentLoyalty.totalSpent + totalAmount
        val updatedLevel = when {
            updatedSpent >= 5000.0 -> "Platinum"
            updatedSpent >= 2500.0 -> "Gold"
            else -> "Silver"
        }
        loyaltyDao.insertLoyaltyProfile(
            LoyaltyProfile(
                availablePoints = updatedPoints,
                membershipLevel = updatedLevel,
                totalSpent = updatedSpent
            )
        )

        orderId
    }

    suspend fun updateOrderStatus(orderId: Int, status: String, progress: Float) = withContext(Dispatchers.IO) {
        orderDao.updateOrderStatus(orderId, status, progress)
    }

    // Adjust loyalty points directly (e.g. redeeming)
    suspend fun spendLoyaltyPoints(points: Int) = withContext(Dispatchers.IO) {
        val currentLoyalty = loyaltyDao.getLoyaltyProfile().first() ?: LoyaltyProfile()
        if (currentLoyalty.availablePoints >= points) {
            loyaltyDao.insertLoyaltyProfile(
                currentLoyalty.copy(
                    availablePoints = currentLoyalty.availablePoints - points
                )
            )
        }
    }

    // Direct update functions for Admin management of loyalty points
    suspend fun updateLoyaltyProfile(points: Int, level: String, totalSpent: Double) = withContext(Dispatchers.IO) {
        loyaltyDao.insertLoyaltyProfile(
            LoyaltyProfile(
                id = 1,
                availablePoints = points,
                membershipLevel = level,
                totalSpent = totalSpent
            )
        )
    }
}
