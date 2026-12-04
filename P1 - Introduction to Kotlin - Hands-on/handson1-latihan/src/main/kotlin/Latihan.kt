// Hands-on 1: Variabel, Fungsi & String Template
// Tugas: Lengkapi fungsi describeProfile() agar mencetak deskripsi profil
// menggunakan string template, default parameter, dan penanganan nilai
// nullable dengan safe call (?.) dan elvis operator (?:).


fun describeProfile(
    nama: String,
    umur: Int?,
    kota: String = "Tidak diketahui"
): String {

    // TODO 1: Menangani nilai umur yang nullable
    val umurText = umur?.let { "$it tahun" } ?: "umur tidak diketahui"

    // TODO 2: Mengembalikan deskripsi menggunakan string template
    return "Nama: $nama, Umur: $umurText, Kota: $kota"
}

fun main() {
    println(describeProfile("Andi", 20, "Bandar Lampung"))
    println(describeProfile("Budi", null))
    println(describeProfile(nama = "Citra", umur = 19))
}
