package ma.ofppt.caree

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var txtNombre: EditText
    private lateinit var txtResultat: EditText
    private lateinit var btnCalculer: Button
    private lateinit var btnAnnuler: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtNombre = findViewById(R.id.txtNombre)
        txtResultat = findViewById(R.id.txtResultat)
        btnCalculer = findViewById(R.id.btnCalculer)
        btnAnnuler = findViewById(R.id.btnAnnuler)

        // --- Calculer ---
        btnCalculer.setOnClickListener {
            val n = txtNombre.text.toString()

            if (n.isNotEmpty()) {
                val nb = n.toDouble()
                val carre = nb * nb
                txtResultat.setText(carre.toString())
            }
        }

        // --- Annuler ---
        btnAnnuler.setOnClickListener {
            txtNombre.text.clear()
            txtResultat.text.clear()
            txtNombre.requestFocus()
        }
    }
}
