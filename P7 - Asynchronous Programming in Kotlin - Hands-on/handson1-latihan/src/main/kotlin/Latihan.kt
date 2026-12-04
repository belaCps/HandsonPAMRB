import kotlinx.coroutines.*

// Hands-on 1: Suspend Function Dasar
// Tugas: Buat suspend function checkOrderStatus() yang mensimulasikan
// panggilan ke server untuk mengecek status pesanan (delay 2 detik),
// lalu panggil dari dalam coroutine sehingga main thread TIDAK ter-blok
// selama menunggu.
//
// Ingat: "One cannot just walk into a suspending function" — suspend fun
// hanya boleh dipanggil dari coroutine (launch/runBlocking/async) atau
// dari suspend fun lain.

suspend fun checkOrderStatus(orderId: String): String {
    // TODO 1: Simulasi network delay selama 2 detik
    delay(2000)

    // TODO 2: Mengembalikan status pesanan
    return "Order $orderId: SHIPPED"
}

fun main() = runBlocking {
    // TODO 4: Menampilkan pesan sebelum menunggu hasil
    println("Menunggu status pesanan...")

    // TODO 3: Memanggil suspend function
    val status = checkOrderStatus("A100")

    println(status)
}