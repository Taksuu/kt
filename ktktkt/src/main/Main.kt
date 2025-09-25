fun main() {
    val conta1 = ContaBancaria("Victor", 100.0)
    val conta2 = ContaBancaria("Maria", 250.0)
    val conta3 = ContaBancaria("João", 500.0)

    conta1.depositar(170.0)
    conta2.sacar(100.0)
    conta3.depositar(200.0)

    conta1.mostrarSaldo()
    conta2.mostrarSaldo()
    conta3.mostrarSaldo()
}

class ContaBancaria(
    private val titular: String,
    saldoInicial: Double
) {
    private var saldo: Double = saldoInicial

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Depósito de R$ $valor realizado na conta de $titular")
        } else {
            println("Valor inválido para depósito.")
        }
    }

    fun sacar(valor: Double) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            println("Saque de R$ $valor realizado na conta de $titular")
        } else {
            println("Saldo insuficiente ou valor inválido.")
        }
    }

    fun mostrarSaldo() {
        println("Saldo da conta de $titular: R$ $saldo")
    }
}