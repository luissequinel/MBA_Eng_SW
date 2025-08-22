import kotlin.random.Random

fun main() {

    welcome("World")
    val iniciar=readln().toString()
    if (iniciar.lowercase()=="sim"){
        gamezinho()
    }
    fechamento()

}

private fun welcome(nome_user: String){
    val message: String = """
    * Olá $nome_user.
    * Bem vindo ao game ADIVINHE O NÚMERO!!
    * Você deve adivinhar um número de 1 a 10.
    * Vamos Começar ?
    * Deseja Iniciar, digite SIM. Caso contrário o game fechará.
    """.trimMargin(marginPrefix="*")
    println(message)

}

private fun gamezinho(){
    println("OK. Vamos começar. Digite um número de 1 a 10")
    val num_secreto: Int
    num_secreto= Random.nextInt(1, 10)

    var palpite: Int
    do {
        palpite=readln().toInt()
        val interacao = if (palpite<num_secreto){
            "MAIS"
        } else if (palpite>num_secreto){
            "MENOS"
        } else {
            "PARABÉNS VOCÊ ACERTOU"
        }
        println(interacao)
    } while (palpite != num_secreto)
}

private fun fechamento(){
    println("OK. Finalizando Game. Obrigado e até a próxima")
}