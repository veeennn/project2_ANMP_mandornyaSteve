import android.content.Context
import com.example.project1_anmp.model.HabitDatabase

val DB_NAME = "habitDatabase"


fun buildDb(context: Context): HabitDatabase {
    val db = HabitDatabase.buildDatabase(context)
    return db
}
