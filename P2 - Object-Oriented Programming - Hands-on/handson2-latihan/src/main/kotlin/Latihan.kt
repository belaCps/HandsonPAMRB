// Hands-on 2: Interface & Data Class
// Tugas: Buat interface Payable dengan fungsi calculateSalary(), lalu implementasikan
// lewat data class Employee. Manfaatkan fitur bawaan data class: toString(), equals(),
// dan copy().

interface Payable {
    // TODO 1: Deklarasikan fungsi abstrak calculateSalary(): Double di interface ini.
    // (Interface tidak bisa punya state, tapi bisa punya fungsi abstrak.)
}

// TODO 2: Jadikan class ini "data class" agar otomatis mendapat equals(), hashCode(),
// toString(), dan copy(). Class ini harus implement interface Payable.
// Property: name (String), baseSalary (Double), bonus (Double).
class Employee(val name: String, val baseSalary: Double, val bonus: Double) {

    // TODO 3: Override calculateSalary() agar mengembalikan baseSalary + bonus.
    fun calculateSalary(): Double {
        return 0.0
    }
}


interface Payable {
    // TODO 1: Fungsi abstrak di dalam interface
    fun calculateSalary(): Double
}

// TODO 2: Data class yang mengimplementasikan interface Payable
data class Employee(
    val name: String,
    val baseSalary: Double,
    val bonus: Double
) : Payable {

    // TODO 3: Menghitung total gaji
    override fun calculateSalary(): Double {
        return baseSalary + bonus
    }
}

fun main() {
    val alice = Employee(
        "Alice",
        baseSalary = 5_000_000.0,
        bonus = 500_000.0
    )

    // TODO 4: Membuat Bob menggunakan copy()
    val bob = alice.copy(name = "Bob")

    println("Gaji ${alice.name}: ${alice.calculateSalary()}")
    println("Gaji ${bob.name}: ${bob.calculateSalary()}")

    // TODO 5: Membuat salinan Alice dengan data identik
    val aliceDuplicate = alice.copy()

    println("alice == aliceDuplicate? ${alice == aliceDuplicate}")

    // Menampilkan seluruh property data class
    println(alice)
}
