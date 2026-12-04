import java.util.concurrent.LinkedBlockingQueue
import kotlin.concurrent.thread

// Hands-on 3: Producer-Consumer dengan BlockingQueue
// Tugas: Implementasikan pola producer-consumer menggunakan LinkedBlockingQueue.
// Satu thread producer menaruh 5 pesan ke queue (dengan delay 200ms per pesan),
// satu thread consumer mengambil dan mencetak pesan itu satu per satu.
// Consumer harus berhenti setelah menerima tanda "selesai" dari producer.
//
// CATATAN: File ini belum bisa dijalankan (compile error) sampai kamu
// melengkapi semua TODO di bawah — itu normal untuk latihan ini!


const val PESAN_SELESAI = "SELESAI"

fun main() {
    // TODO 1: Membuat queue
    val queue = LinkedBlockingQueue<String>()

    val producer = thread {
        for (i in 1..5) {
            val pesan = "Pesan #$i"

            // TODO 2: Memasukkan pesan ke queue
            queue.put(pesan)

            println("[Producer] mengirim: $pesan")
            Thread.sleep(200)
        }

        // TODO 3: Mengirim tanda selesai
        queue.put(PESAN_SELESAI)
    }

    val consumer = thread {
        while (true) {
            // TODO 4: Mengambil pesan dari queue
            val pesan = queue.take()

            // TODO 5: Memeriksa tanda selesai
            if (pesan == PESAN_SELESAI) {
                break
            }

            // TODO 6: Mencetak pesan
            println("[Consumer] menerima: $pesan")
        }
    }

    producer.join()
    consumer.join()

    println("Selesai!")
}