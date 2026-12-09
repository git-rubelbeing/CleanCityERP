package bd.cleancity.erp.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [DashboardTransaction::class, DashboardSettings::class], version = 1, exportSchema = true)
abstract class CleanCityDatabase : RoomDatabase() {
 abstract fun cleanCityDao(): CleanCityDao
 companion object {
  @Volatile private var INSTANCE: CleanCityDatabase? = null
  fun getInstance(context: Context): CleanCityDatabase = INSTANCE ?: synchronized(this) {
   INSTANCE ?: Room.databaseBuilder(context.applicationContext, CleanCityDatabase::class.java, "cleancity_offline.db").build().also { INSTANCE = it }
  }
 }
}
