package ru.alyona.palette

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.roundToInt

class MainActivity : Activity() {
    private lateinit var shades: List<Shade>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val screen = findViewById<View>(R.id.screen)
        ViewCompat.setOnApplyWindowInsetsListener(screen) { view, insets ->
            val safeArea = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom)
            insets
        }
        ViewCompat.requestApplyInsets(screen)

        val palette = loadPalette()
        val byId = palette.associateBy(Shade::id)
        shades = savedInstanceState?.getIntArray("shade_order")
            ?.toList()
            ?.mapNotNull { byId[it] }
            ?.takeIf { it.size == palette.size }
            ?: palette

        val shadeAdapter = ShadeAdapter(::copyHex)
        findViewById<RecyclerView>(R.id.shades).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = shadeAdapter
            itemAnimator = DefaultItemAnimator()
            addItemDecoration(ShadeSpacing((10 * resources.displayMetrics.density).roundToInt()))
        }
        shadeAdapter.submitList(shades)

        findViewById<Button>(R.id.shuffle).setOnClickListener {
            val shuffled = shades.shuffled()
            shades = if (shuffled == shades) shades.drop(1) + shades.first() else shuffled
            shadeAdapter.submitList(shades)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putIntArray("shade_order", shades.map(Shade::id).toIntArray())
        super.onSaveInstanceState(outState)
    }

    private fun copyHex(shade: Shade) {
        val clipboard = getSystemService(ClipboardManager::class.java)
        clipboard.setPrimaryClip(ClipData.newPlainText(shade.name, shade.hex))
        if (Build.VERSION.SDK_INT < 33) {
            Toast.makeText(this, getString(R.string.copied, shade.hex), Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadPalette(): List<Shade> = listOf(
        R.color.magnolia to R.string.name_magnolia,
        R.color.wisteria to R.string.name_wisteria,
        R.color.iris to R.string.name_iris,
        R.color.plum to R.string.name_plum,
        R.color.ink to R.string.name_ink,
        R.color.lagoon to R.string.name_lagoon,
        R.color.sage to R.string.name_sage,
        R.color.pear to R.string.name_pear,
        R.color.sand to R.string.name_sand,
        R.color.apricot to R.string.name_apricot,
        R.color.clay to R.string.name_clay,
        R.color.garnet to R.string.name_garnet
    ).map { (colorId, nameId) ->
        Shade(colorId, getString(nameId), ContextCompat.getColor(this, colorId))
    }
}
