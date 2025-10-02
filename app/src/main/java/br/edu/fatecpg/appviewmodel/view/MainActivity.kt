package br.edu.fatecpg.appviewmodel.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.fatecpg.appviewmodel.R
import br.edu.fatecpg.appviewmodel.databinding.ActivityMainBinding
import br.edu.fatecpg.appviewmodel.viewmodel.UserViewModel

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    private lateinit var binding : ActivityMainBinding
    private val userViewModel:UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        val edtEmail = findViewById<EditText>(R.id.edt_email)
//        val edtPassword = findViewById<EditText>(R.id.edt_password)
//        val btnLogar = findViewById<Button>(R.id.btn_logar)
//        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar

        // Não precisa agora do código de cima

        binding.btnLogar.setOnClickListener(){
            val email = binding.edtEmail.text.toString()
            val password = binding.edtPassword.text.toString()
            val retorno = userViewModel.logar(email, password)
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Logar")
            builder.setMessage(retorno)
            builder.create().show()

            binding.edtEmail.text.clear()
            binding.edtPassword.text.clear()
        }

        binding.btnCadastrar.setOnClickListener(){
            val email = binding.edtEmail.text.toString()
            val password = binding.edtPassword.text.toString()
            val retorno = userViewModel.cadastrar(email, password)
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Cadastrar")
            builder.setMessage(retorno)
            builder.create().show()

            binding.edtEmail.text.clear()
            binding.edtPassword.text.clear()
        }
    }
}