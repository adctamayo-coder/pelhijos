package com.example.pelhijos

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import android.widget.Button
import android.graphics.Color
import android.webkit.WebView

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: MaterialToolbar

    private val pedirPermiso =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen() // debe ir primero
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mail) // revisa el nombre de tu XML

        val webView = findViewById<WebView>(R.id.webview_mascotas)
        webView.setBackgroundColor(Color.parseColor("#FF03DAC5"))
        webView.loadUrl("file:///android_asset/perrito-y-gatito.html")


        Notificaciones.crearCanal(this)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pedirPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)
        }

        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.abrir_menu, R.string.cerrar_menu
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        navigationView.setNavigationItemSelectedListener(this)

        findViewById<Button>(R.id.btn_basica).setOnClickListener {
            Notificaciones.enviarBasica(this)
        }
        findViewById<Button>(R.id.btn_texto_largo).setOnClickListener {
            Notificaciones.enviarTextoLargo(this)
        }
    }

    override fun onNavigationItemSelected(menuItem: MenuItem): Boolean {
        when (menuItem.itemId) {
            R.id.nav_pelhijos -> startActivity(Intent(this, Pelhijos::class.java))
            R.id.nav_mi_cuenta -> startActivity(Intent(this, MiCuenta::class.java))
            R.id.nav_perfil -> startActivity(Intent(this, Perfil::class.java))
        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}

@Preview
@Composable
fun LaboratorioNotificaciones() {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Laboratorio de Notificaciones",
            style = MaterialTheme.typography.headlineMedium
        )
        Text("Disparar notificaciones simples y de texto amplio")

        Button(
            onClick = { Notificaciones.enviarBasica(context) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Notificación básica") }

        Button(
            onClick = { Notificaciones.enviarTextoLargo(context) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Notificación con texto largo") }
    }
}





