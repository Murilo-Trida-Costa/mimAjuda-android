package com.etec.minajuda

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConfigActivity2 : AppCompatActivity() {

    //Declarando os atributos da classe, que devem estar disponiveis em todo o arquivo
    private lateinit var editTextContactName: EditText
    private lateinit var editTextContactPhone: EditText
    private lateinit var editTextMsg: EditText

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_config2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Ligação entre o XML e o Kt
        editTextContactName = findViewById(R.id.editTextContactName)
        editTextContactPhone = findViewById(R.id.editTextContactPhone)
        editTextMsg = findViewById(R.id.editTextMsg)

        //Definindo o sharedPreferences
        sharedPreferences = getSharedPreferences("MinAjuda", MODE_PRIVATE)

        //Botão salver
        findViewById<Button>(R.id.buttonSave).setOnClickListener{
            hendlePreferences()
        }//fim do buttonSave

    }//fim do onCreate

    //Segundo elemento do ciclo de vida da activity
    //Ocorre toda vez que a tela carrega
    override fun onStart() {
        super.onStart()

        //Carregando os campos
        loadPreferences()
    }

    private fun hendlePreferences(){
        //TODO: Função que valida o código, chamar aqui!
        SavePreferences()
        //Toast.makeText(this, "Sucesso!", Toast.LENGTH_SHORT).show()
    }

    private fun SavePreferences(){
        //TODO: Quando for entragar,a adicionar um tratamento de dados para validar os dados
        sharedPreferences.edit()
            .putString("contactName", editTextContactName.text.toString())
            .putString("contactPhone", editTextContactPhone.text.toString())
            .putString("contactMsg", editTextMsg.text.toString())
            .apply()
        Toast.makeText(this, "Sucesso!", Toast.LENGTH_SHORT).show()

        openHomeAcivity()
    }//fin do savePreferences

    private fun loadPreferences(){
        editTextContactName.setText(sharedPreferences.getString("'contactName", null))
        editTextContactPhone.setText(sharedPreferences.getString("contactPhone", null))
        editTextMsg.setText(sharedPreferences.getString("contactMsg", null))
    }

    private fun openHomeAcivity(){
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

}//fim da classe