// Hands-on 3: Loops, Ranges & Null Safety
// Tugas: Lengkapi ScoreBoard agar bisa menyaring skor yang valid (bukan null)
// dan berada dalam batas kelulusan, lalu tampilkan bilangan ganjil dengan loop.
//
// CATATAN: File ini belum bisa dijalankan (belum bisa di-compile) sampai kamu
// melengkapi semua TODO di bawah — itu normal untuk latihan ini!


class ScoreBoard(private val skorMentah: List<Int?>) {

    // Menghilangkan semua elemen null
    val skorValid: List<Int> = skorMentah.filterNotNull()

    fun skorKelulusan(batasLulus: Int): List<Int> {
        // Memilih skor yang memenuhi batas kelulusan
        // lalu mengurutkannya dari terbesar ke terkecil
        return skorValid
            .filter { it >= batasLulus }
            .sortedDescending()
    }
}

fun cetakRentangGanjil(sampai: Int) {
    var pemisah = ""

    // Mencetak bilangan ganjil dari 1 sampai batas
    for (i in 1..sampai step 2) {
        print("$pemisah$i")
        pemisah = " "
    }
    println()
}

fun main() {
    val papan = ScoreBoard(listOf(85, null, 72, 90, null, 55, 100))

    println("Skor lulus (>= 70): ${papan.skorKelulusan(70)}")

    cetakRentangGanjil(10)
}
