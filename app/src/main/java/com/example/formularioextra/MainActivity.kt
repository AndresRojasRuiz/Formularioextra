package com.example.formularioextra

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible

class MainActivity : AppCompatActivity() {

    private lateinit var spOpciones: Spinner
    private lateinit var rgTipo: RadioGroup
    private lateinit var cbExtra1: CheckBox
    private lateinit var cbExtra2: CheckBox
    private lateinit var switch1: Switch
    private lateinit var btnProcesar: Button
    private lateinit var tvResultado: TextView
    private lateinit var rbOpcionA: RadioButton
    private lateinit var rbOpcionB: RadioButton
    private lateinit var rbOpcionC: RadioButton


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Referencias
        spOpciones = findViewById(R.id.spOpciones)
        rgTipo = findViewById(R.id.rgTipo)
        cbExtra1 = findViewById(R.id.cbExtra1)
        cbExtra2 = findViewById(R.id.cbExtra2)
        switch1 = findViewById(R.id.switch1)
        btnProcesar = findViewById(R.id.btnProcesar)
        tvResultado = findViewById(R.id.tvResultado)
        rbOpcionA = findViewById(R.id.rbOpcionA)
        rbOpcionB = findViewById(R.id.rbOpcionB)
        rbOpcionC = findViewById(R.id.rbOpcionC)

        //llenar spinner
        val opciones= arrayOf("Seleccione..","Completo","Choripan","Empanada")
        val adapter= ArrayAdapter(this,android.R.layout.simple_spinner_item
            ,opciones)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spOpciones.adapter= adapter

        cbExtra1.setOnClickListener {
           if( cbExtra1.isChecked) Toast.makeText(this, "extra 1 seleccionado", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, "extra 1 deseleccionado", Toast.LENGTH_SHORT).show()
        }
        //boton procesar
        btnProcesar.setOnClickListener {
            //capturar texto del spinne
            val comida= spOpciones.selectedItem.toString()
            val comidatexto= if(comida =="Seleccione..") "Ninguna"
            else{
                comida
            }
            //capturar texto radiobutton
            val tipoTexto= when(rgTipo.checkedRadioButtonId){
                R.id.rbOpcionA -> rbOpcionA.text.toString()
                R.id.rbOpcionB -> rbOpcionB.text.toString()
                R.id.rbOpcionC -> rbOpcionC.text.toString()
                else -> "Sin Seleccion"
            }
            //capturar texto del checkbox
            var extraTexto=""
            if(cbExtra1.isChecked) extraTexto+= cbExtra1.text.toString() + " "
            if(cbExtra2.isChecked) extraTexto+= cbExtra2.text.toString() + " "
            if(extraTexto.isBlank()) extraTexto="Ningun extra seleccionado"
            //captirar texto switch
            val switchTexto= if(switch1.isChecked) switch1.text.toString() + " Activado"
            else switch1.text.toString() + " Desactivado"

            //crear resumen
            val resumen= " "+
                    "Seleccion: \n"+
                    "Comida: $comidatexto \n"+
                    "Tipo: $tipoTexto  \n"+
                    "Extras: $extraTexto \n"+
                    "Switch: $switchTexto"
            tvResultado.text= resumen
            Toast.makeText(this, "Procesando", Toast.LENGTH_SHORT).show()



        }

    }
}






