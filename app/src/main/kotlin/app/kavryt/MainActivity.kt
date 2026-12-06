package app.kavryt

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/**
 * Point d'entrée de l'application.
 *
 * M0 : affiche l'écran provisoire [M0Screen]. La navigation et les vrais écrans
 * arrivent à partir de l'étape M1.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Barres système transparentes, icônes claires : le fond de l'application est sombre.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)
        setContent {
            M0Theme {
                M0Screen(versionName = BuildConfig.VERSION_NAME)
            }
        }
    }
}
