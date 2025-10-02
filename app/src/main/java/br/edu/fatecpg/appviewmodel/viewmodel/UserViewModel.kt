package br.edu.fatecpg.appviewmodel.viewmodel

import androidx.lifecycle.ViewModel
import br.edu.fatecpg.appviewmodel.model.User

class UserViewModel: ViewModel() {
    private val users = mutableListOf<User>()

    fun logar(email:String, password:String):String{
        val userEncontrado = users.find {
            // it = this
            // o email do user é igual ao valor email passado?
            it.email == email && it.senha == password
        }

        if(userEncontrado != null){
            return "Usuário logado!"
        }else{
            return "Usuário não encontrado!"
        }
    }

    fun cadastrar(email:String, password:String):String{
        val userCadastrado = User(email, password)
        users.add(userCadastrado)

        return "Cadastrado com Sucesso"
    }
}