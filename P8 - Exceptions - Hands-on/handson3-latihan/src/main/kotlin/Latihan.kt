// Hands-on 3: Kotlin Sugar - try sebagai expression, require(), error(), multi-catch
// Tugas: Buat parser tiket sederhana dari format teks "nama/umur",
// misalnya "Budi/25", menggunakan gaya penanganan error khas Kotlin.
//
// CATATAN: file ini SENGAJA belum bisa di-compile sebelum semua TODO
// dilengkapi - itu bagian dari latihan ini.

data class Tiket(val nama: String, val umur: Int)

fun parseTiket(input: String): Tiket {
    val bagian = input.split("/")

    // TODO 1: Validasi format input
    require(bagian.size == 2) {
        "Format harus 'nama/umur', diterima: $input"
    }

    val nama = bagian[0]

    // TODO 2: Try sebagai expression
    val umur: Int = try {
        bagian[1].toInt()
    } catch (e: NumberFormatException) {
        error("Umur tidak valid: ${bagian[1]}")
    }

    // TODO 3: Validasi nama dan umur
    require(umur >= 0) {
        "Umur tidak boleh negatif"
    }

    require(nama.isNotBlank()) {
        "Nama tidak boleh kosong"
    }

    return Tiket(nama, umur)
}

fun main() {
    val inputs = listOf(
        "Budi/25",
        "Siti/17",
        "format-salah",
        "Andi/bukan-angka",
        "/30"
    )

    for (input in inputs) {
        // TODO 4: Multi-catch
        try {
            println(parseTiket(input))
        } catch (e: IllegalArgumentException) {
            println("Error input: ${e.message}")
        } catch (e: IllegalStateException) {
            println("Error parsing: ${e.message}")
        }
    }
}