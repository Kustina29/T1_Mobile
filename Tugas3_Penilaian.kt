import java.util.Scanner

fun main() {
    val input = Scanner(System.`in`)

    println("===== SISTEM PENILAIAN =====")
    // Input Nama
    print("Masukkan Nama Mahasiswa: ")
    val nama = input.nextLine()

    // Fungsi helper untuk input nilai dengan validasi range 0-100
    fun inputNilai(label: String): Double {
        var nilai: Double
        while (true) {
            print("Masukkan Nilai $label (0-100): ")
            nilai = input.nextDouble()
            if (nilai in 0.0..100.0) break
            else println("Gagal: Nilai harus di antara 0 sampai 100!")
        }
        return nilai
    }

    val uts = inputNilai("UTS")
    val uas = inputNilai("UAS")
    val tugas = inputNilai("Tugas")

    // Menghitung nilai akhir
    val nilaiAkhir = (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)

    // Konversi nilai ke huruf dan keterangan menggunakan when range
    val grade: String
    val keterangan: String

    when (nilaiAkhir.toInt()) {
        in 85..100 -> {
            grade = "A"
            keterangan = "Sangat Baik"
        }
        in 70..84 -> {
            grade = "B"
            keterangan = "Baik"
        }
        in 60..69 -> {
            grade = "C"
            keterangan = "Cukup"
        }
        in 50..59 -> {
            grade = "D"
            keterangan = "Kurang"
        }
        else -> {
            grade = "E"
            keterangan = "Sangat Kurang"
        }
    }

    // menentukan status kelulusan
    val lulus = nilaiAkhir >= 60
    val status = if (lulus) "LULUS" else "TIDAK LULUS"

    // ouput hasil penilaian
    println("\n===== HASIL PENILAIAN =====")
    println("Nama        : $nama")
    println("Nilai UTS   : ${uts.toInt()} (Bobot 30%)")
    println("Nilai UAS   : ${uas.toInt()} (Bobot 40%)")
    println("Nilai Tugas : ${tugas.toInt()} (Bobot 30%)")
    println("-----------------------------")
    println("Nilai Akhir : $nilaiAkhir")
    println("Grade       : $grade")
    println("Keterangan  : $keterangan")
    println("Status      : $status")

    println("\n-----------------------------")
    if (lulus) {
        println("Selamat! Anda dinyatakan LULUS.")
    } else {
        println("Tetap semangat! Anda dinyatakan TIDAK LULUS.")
    }
}