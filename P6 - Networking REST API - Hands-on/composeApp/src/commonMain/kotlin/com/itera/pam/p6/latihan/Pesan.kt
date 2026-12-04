package com.itera.pam.p6.latihan

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.serialization.ContentConvertException

// Mengubah exception teknis menjadi pesan yang dimengerti pengguna.
fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException ->
        if (e.response.status.value == 404) "Data tidak ditemukan."
        else "Permintaan ditolak server."
    is ServerResponseException -> "Server sedang bermasalah. Coba lagi nanti."
    is ContentConvertException -> "Format data dari server tidak dikenali."
    else -> "Tidak bisa terhubung. Periksa internet."
}
