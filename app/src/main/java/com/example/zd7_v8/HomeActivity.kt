package com.example.zd7_v8

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.example.zd7_v8.data.AppDatabase
import com.example.zd7_v8.data.SeedData
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var session: SessionManager
    private lateinit var toolbar: MaterialToolbar
    private lateinit var bottomNav: BottomNavigationView
    private var navController: NavController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        session = SessionManager(this)
        if (!session.isLoggedIn()) {
            openLogin()
            return
        }

        setContentView(R.layout.activity_home)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        bottomNav = findViewById(R.id.bottom_nav)
        configureBottomNavigation(bottomNav)

        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment?
        if (host != null) {
            val controller = host.navController
            navController = controller
            NavigationUI.setupWithNavController(bottomNav, controller)
            controller.addOnDestinationChangedListener { _, destination, _ ->
                destination.label?.let { toolbar.title = it }
            }
        }

        prepareData()
    }

    private fun prepareData() {
        if (dataPrepared) return
        dataPrepared = true
        val db = AppDatabase.get(this)
        AppDatabase.IO.execute { SeedData.ensureSeeded(db) }
    }

    private fun configureBottomNavigation(bottomNav: BottomNavigationView) {
        val menu = bottomNav.menu
        when (session.role()) {
            Role.CLIENT -> {
                menu.removeItem(R.id.nav_suppliers)
                menu.removeItem(R.id.nav_clients)
                menu.removeItem(R.id.nav_parts)
            }
            Role.SUPPLIER -> {
                menu.removeItem(R.id.nav_clients)
                menu.removeItem(R.id.nav_orders)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.home_menu, menu)
        if (session.role() == Role.CLIENT) {
            menu.removeItem(R.id.action_parts)
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_parts) {
            navController?.let { controller ->
                controller.navigate(R.id.nav_parts)
                bottomNav.menu.findItem(R.id.nav_catalog).isChecked = true
            }
            return true
        }
        if (item.itemId == R.id.action_logout) {
            session.logout()
            openLogin()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun openLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        finish()
    }

    private companion object {
        var dataPrepared = false
    }
}
