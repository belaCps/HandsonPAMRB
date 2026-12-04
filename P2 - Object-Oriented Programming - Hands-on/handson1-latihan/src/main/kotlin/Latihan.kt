// Hands-on 1: Class & Inheritance
// Tugas: Buat hierarki class kendaraan menggunakan open class, primary constructor,
// dan override fungsi. Vehicle adalah base class, Car dan Motorcycle adalah turunannya.


// Hands-on 1: Class & Inheritance

// TODO 1: Base class harus menggunakan open
open class Vehicle(val name: String, val maxSpeed: Int) {

    // TODO 2: Fungsi describe() bisa di-override
    open fun describe(): String {
        return "$name dapat melaju hingga $maxSpeed km/h"
    }
}

// TODO 3: Class Car merupakan turunan Vehicle
class Car(name: String, val numberOfDoors: Int) : Vehicle(name, 180) {

    override fun describe(): String {
        return "${super.describe()} dan punya $numberOfDoors pintu"
    }
}

// TODO 4: Class Motorcycle merupakan turunan Vehicle
class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, 220) {

    override fun describe(): String {
        val sidecarText = if (hasSidecar) "dengan sidecar" else "tanpa sidecar"
        return "${super.describe()} ($sidecarText)"
    }
}

fun main() {
    val vehicles = listOf<Vehicle>(
        // TODO 5: Membuat objek Car dan Motorcycle
        Car("Toyota", numberOfDoors = 4),
        Motorcycle("Ninja", hasSidecar = false)
    )

    // Polymorphism
    vehicles.forEach { println(it.describe()) }
}
