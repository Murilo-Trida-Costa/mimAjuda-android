package com.etec.minajuda

import android.Manifest
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class MainActivity : AppCompatActivity() {

    //Declarando os atributos da classe, que devem estar disponiveis em todo o arquivo
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var textviewContactInfo: TextView

    //Declarando o objeto que ira ser utilizado para pegar a localização do usuário
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private lateinit var smsManager: SmsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Definindo o sharedPreferences
        sharedPreferences = getSharedPreferences("MinAjuda", MODE_PRIVATE)

        //Fazendo a ponte entre o Kt e XML
        textviewContactInfo = findViewById(R.id.textViewContactInfo)

        //Instanciando locatoin
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        //Botão config
        findViewById<ImageButton>(R.id.imageButtonSettins).setOnClickListener{

            //Chamando a função
            openConfigActivity()
        }

        //Botão SOS
        findViewById<Button>(R.id.buttonSOS).setOnClickListener{

            //Chamando a função
            handleSmsProcess()
        }//fim do botão

    }//fim do onCreate

    //Métdo do ciclo de vide da activity, executa após o onCreate
    override fun onStart() {
        super.onStart()

        //Chamanda a função da SharedPreferences
        checkSharedPreferences()
    }

    //Verifica se o usuário já cadastrou o telefone
    private  fun checkSharedPreferences(){

        //Verifica se o usuário já cadastrou o número do telefone
        if(sharedPreferences.contains("contactPhone")){
            displayContactInfo()
        }else{
            //Caixa de texto para redirecinar o usário para outra tela, para cadastrar o número de telefone
            AlertDialog.Builder(this)
                .setTitle("Bem vindo(a) ao APP MinAjuada")
                .setMessage("Para utlizar o app é necessário cadastrar um contato de confiança")
                .setPositiveButton("Cadastrar agora!"){ dialog, which ->
                    openConfigActivity()
                }
                .setCancelable(false)
                .show()
        }
    }

    //Função que muda para a tela de cofiguração
    private fun openConfigActivity(){
        //Muda de tela
        val intent = Intent(this, ConfigActivity2::class.java)
        startActivity(intent)
    }

    //Função que exibe os contatos de confiança
    private fun displayContactInfo(){
        val cantactName = sharedPreferences.getString("contactName", null)
        val contactPhone = sharedPreferences.getString("contactPhone", null)
        textviewContactInfo.setText("$cantactName | $contactPhone")
    }

    //Função que verifica se o usuário já permitio as permições
    private fun checkAndRequestPermission(permission: String): Boolean{

        //Verifica se o usuário já ativou a permição
        if(ActivityCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED){

            //Pedir a permissão
            ActivityCompat.requestPermissions(this, arrayOf(permission), 0)
            return false
        }
        return true
    }

    //Função que envia a menssagem
    private fun sendSMS(latitude: String, longitude: String, contactPhone: String){
        //Todo: Legibilidade e Clareza do Texto, FEITO!
        val msg = "SOCORRO! Preciso de ajuda. Minha localizacao: https://maps.google.com/?q=${latitude},${longitude}"

        try {
            //Declara o gerenciamento de SMS
            smsManager =  this.getSystemService(SmsManager::class.java)

            //Envia o Sms
            smsManager.sendTextMessage("5554", null, msg, null, null)

            Toast.makeText(this, "SMS enviado com sucesso!", Toast.LENGTH_SHORT).show()
        }catch (e: Exception){
            Toast.makeText(this, "Falha ao enviar o SMS: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }//fim do SendSms

    //Função que irá intermediar a ação do botão com o envia da menssagem
    //Todo: Modularização e Responsabilidade Única (Single Responsibility Principle), FEITO!
    private fun  handleSmsProcess(){

        if(checkAndRequestPermission(Manifest.permission.ACCESS_FINE_LOCATION)){

            //Pegando a ultima localização do usuário
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->

                //Todo: Tratamento de Valores Nulos (Null Safety) no location, FEITO!
                //Verificando o se a localisação está não é nula
                if(location != null){

                    //Verificando se o usuário tem a permição para enivar SMS
                    if(checkAndRequestPermission(Manifest.permission.SEND_SMS)){
                        //Chamando a função que eniva o SMS com a localização | Passando a latitude e a longitude
                        sendSMS(location.latitude.toString(), location.longitude.toString(), getContactPhone())
                    }

                }else{

                    //Menssagem de texto caso a menssagem seja nulo
                    Toast.makeText(this, "Não foi possível obter sua localização. Verifique se o GPS está ativado.", Toast.LENGTH_LONG).show()
                }



            }//fim do locaction

        }//fim do if
    }

    //Todo: Dinamismo de Dados , FEITO!
    //Função que pega o número do telefone cadastrado
    private fun getContactPhone(): String{

        //Verificando se o número de telefona já está cadastrado
        checkSharedPreferences()

        //Pegando o número de telefone salvo
        val cantactName = sharedPreferences.getString("contactName", null)

        //Retornan o número de telefone
        return cantactName.toString()
    }

}//fim da classe