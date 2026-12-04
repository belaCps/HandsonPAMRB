// Hands-on 2: Custom Exception & Exception Hierarchy
// Tugas: Buat exception kustom untuk kasus saldo tidak cukup pada rekening
// bank sederhana, lalu tangani exception tersebut secara spesifik.

// TODO 1: Buat class InsufficientBalanceException yang meng-extend Exception
//         dan menerima parameter message: String
// class InsufficientBalanceException(...) : ...

// TODO 1: Custom Exception
class InsufficientBalanceException(message: String) : Exception(message)

class BankAccount(private val owner: String, startBalance: Double) {
    var balance: Double = startBalance
        private set

    fun deposit(amount: Double) {
        require(amount > 0) { "Jumlah deposit harus lebih besar dari 0" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Jumlah penarikan harus lebih besar dari 0" }

        // TODO 2: Cek apakah saldo mencukupi
        if (amount > balance) {
            throw InsufficientBalanceException(
                "$owner memiliki saldo Rp$balance, tetapi meminta penarikan Rp$amount"
            )
        }

        // TODO 3: Kurangi saldo jika mencukupi
        balance -= amount
    }
}

fun main() {
    val account = BankAccount("Andi", 100_000.0)

    account.deposit(50_000.0)
    println("Saldo setelah deposit: ${account.balance}")

    // TODO 4: Tangani custom exception
    try {
        account.withdraw(500_000.0)
    } catch (e: InsufficientBalanceException) {
        println("Error: ${e.message}")
    }

    account.withdraw(30_000.0)
    println("Saldo akhir: ${account.balance}")
}