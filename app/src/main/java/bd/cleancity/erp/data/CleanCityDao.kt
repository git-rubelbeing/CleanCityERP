package bd.cleancity.erp.data
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
@Dao
interface CleanCityDao {
 @Query("SELECT * FROM dashboard_transactions WHERE transactionDate BETWEEN :startDate AND :endDate ORDER BY transactionDate DESC, id DESC")
 fun observeTransactions(startDate: String, endDate: String): Flow<List<DashboardTransaction>>
 @Query("SELECT COALESCE(SUM(amountPaisa), 0) FROM dashboard_transactions WHERE transactionDate BETWEEN :startDate AND :endDate AND transactionType = 'COLLECTION'")
 fun observeCollectionTotal(startDate: String, endDate: String): Flow<Long>
 @Query("SELECT * FROM dashboard_settings WHERE id = 1")
 fun observeSettings(): Flow<DashboardSettings?>
 @Insert suspend fun insertTransaction(transaction: DashboardTransaction): Long
 @Upsert suspend fun upsertSettings(settings: DashboardSettings)
 @Query("DELETE FROM dashboard_transactions WHERE id = :id")
 suspend fun deleteTransaction(id: Long)
 @Query("SELECT * FROM dashboard_transactions ORDER BY transactionDate DESC, id DESC")
 suspend fun getAllTransactions(): List<DashboardTransaction>
}
