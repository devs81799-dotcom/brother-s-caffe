package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ==========================================
// 1. DATABASE ENTITIES
// ==========================================

@Entity(tableName = "menu_items")
data class MenuItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String, // "Breakfast", "Lunch", "Dinner", "Shakes & Beverages", "Snacks"
    val price: Double,
    val description: String,
    val isVeg: Boolean,
    val isPopular: Boolean,
    val imageUrl: String, // Fallback asset URL or locally drawn SVG vector identifier
    val rating: Float = 4.5f
)

@Entity(tableName = "table_bookings")
data class TableBooking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val customerPhone: String,
    val bookingType: String, // "Birthday Party", "Kitty Party", "Table Dining"
    val date: String,
    val time: String,
    val guestsCount: Int,
    val instructions: String,
    val status: String = "Confirmed",
    val bookingTimestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "customer_reviews")
data class CustomerReview(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val rating: Int, // 1 to 5 stars
    val reviewText: String,
    val reviewDate: Long = System.currentTimeMillis()
)

@Entity(tableName = "order_history")
data class OrderHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemsSummary: String, // e.g., "Pizza x1, Noodles x2"
    val totalAmount: Double,
    val orderTime: Long = System.currentTimeMillis(),
    val status: String, // "Placed", "Cooking", "Out for Delivery", "Delivered"
    val trackingProgress: Float, // 0.25f, 0.50f, 0.75f, 1.0f
    val deliveryAddress: String,
    val contactPhone: String,
    val paymentMethod: String // "UPI", "Credit Card", "Cash on Delivery"
)

@Entity(tableName = "loyalty_profile")
data class LoyaltyProfile(
    @PrimaryKey val id: Int = 1,
    val availablePoints: Int = 100,
    val membershipLevel: String = "Silver", // Silver, Gold, Platinum
    val totalSpent: Double = 500.0
)

// ==========================================
// 2. DATA ACCESS OBJECT INTERFACES (DAOs)
// ==========================================

@Dao
interface MenuItemDao {
    @Query("SELECT * FROM menu_items ORDER BY category ASC, name ASC")
    fun getAllMenuItems(): Flow<List<MenuItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMenuItems(items: List<MenuItem>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMenuItem(item: MenuItem)

    @Query("DELETE FROM menu_items WHERE id = :id")
    suspend fun deleteMenuItem(id: Int)

    @Query("SELECT COUNT(*) FROM menu_items")
    suspend fun getMenuItemCount(): Int
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM table_bookings ORDER BY bookingTimestamp DESC")
    fun getAllBookings(): Flow<List<TableBooking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: TableBooking)

    @Query("UPDATE table_bookings SET status = :status WHERE id = :id")
    suspend fun updateBookingStatus(id: Int, status: String)

    @Query("DELETE FROM table_bookings WHERE id = :id")
    suspend fun deleteBooking(id: Int)
}

@Dao
interface ReviewDao {
    @Query("SELECT * FROM customer_reviews ORDER BY reviewDate DESC")
    fun getAllReviews(): Flow<List<CustomerReview>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReview(review: CustomerReview)
}

@Dao
interface OrderDao {
    @Query("SELECT * FROM order_history ORDER BY orderTime DESC")
    fun getAllOrders(): Flow<List<OrderHistory>>

    @Query("SELECT * FROM order_history WHERE id = :orderId")
    suspend fun getOrderById(orderId: Int): OrderHistory?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderHistory): Long

    @Query("UPDATE order_history SET status = :status, trackingProgress = :progress WHERE id = :orderId")
    suspend fun updateOrderStatus(orderId: Int, status: String, progress: Float)
}

@Dao
interface LoyaltyDao {
    @Query("SELECT * FROM loyalty_profile WHERE id = 1")
    fun getLoyaltyProfile(): Flow<LoyaltyProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoyaltyProfile(profile: LoyaltyProfile)
}

// ==========================================
// 3. ROOM DATABASE CLASS
// ==========================================

@Database(
    entities = [
        MenuItem::class,
        TableBooking::class,
        CustomerReview::class,
        OrderHistory::class,
        LoyaltyProfile::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CafeDatabase : RoomDatabase() {
    abstract fun menuItemDao(): MenuItemDao
    abstract fun bookingDao(): BookingDao
    abstract fun reviewDao(): ReviewDao
    abstract fun orderDao(): OrderDao
    abstract fun loyaltyDao(): LoyaltyDao
}
