
// data class nilai mahasiswa
data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Int
)

fun main() {
    // Inisialisasi data mahasiswa yang digunakan
    val listMahasiswa = listOf(
        NilaiMahasiswa("2024001", "Budi Santoso", "Pemrograman", 85),
        NilaiMahasiswa("2024002", "Ani Wijaya", "Pemrograman", 92),
        NilaiMahasiswa("2024003", "Citra Dewi", "Pemrograman", 68),
        NilaiMahasiswa("2024004", "Dani Pratama", "Pemrograman", 45),
        NilaiMahasiswa("2024005", "Eka Putri", "Pemrograman", 78),
        NilaiMahasiswa("2024006", "Fajar Ramadhan", "Pemrograman", 60),
        NilaiMahasiswa("2024007", "Gita Permata", "Pemrograman", 88),
        NilaiMahasiswa("2024008", "Hendra Wijaya", "Pemrograman", 72),
        NilaiMahasiswa("2024009", "Indah Sari", "Pemrograman", 55),
        NilaiMahasiswa("2024010", "Joko Susilo", "Pemrograman", 81)
    )

    // Helper function untuk menentukan Grade
    fun getGrade(nilai: Int): String {
        return when {
            nilai >= 85 -> "A"
            nilai >= 75 -> "B"
            nilai >= 65 -> "C"
            nilai >= 50 -> "D"
            else -> "E"
        }
    }

    // menampilkan semua data
    println("===== DATA NILAI MAHASISWA =====")
    println(String.format("%-4s %-10s %-18s %-15s %-5s", "No", "NIM", "Nama", "Mata Kuliah", "Nilai"))
    listMahasiswa.forEachIndexed { index, mhs ->
        println(String.format("%-4d %-10s %-18s %-15s %-5d", (index + 1), mhs.nim, mhs.nama, mhs.mataKuliah, mhs.nilai))
    }

    // menampilkan Statistik (Rata-rata, Tertinggi, Terendah)
    val rataRata = listMahasiswa.map { it.nilai }.average()
    val tertinggi = listMahasiswa.maxByOrNull { it.nilai }
    val terendah = listMahasiswa.minByOrNull { it.nilai }

    println("\n===== STATISTIK =====")
    println("Total Mahasiswa : ${listMahasiswa.size}")
    println("Rata-rata Nilai : ${String.format("%.1f", rataRata)}")
    tertinggi?.let { println("Nilai Tertinggi : ${it.nilai} (${it.nama})") }
    terendah?.let { println("Nilai Terendah  : ${it.nilai} (${it.nama})") }

    // Lulus >=70
    val lulus = listMahasiswa.filter { it.nilai >= 70 }
    val tidakLulus = listMahasiswa.filter { it.nilai < 70 }

    println("\n===== MAHASISWA LULUS (>= 70) =====")
    lulus.forEachIndexed { i, mhs ->
        println("${i + 1}. ${mhs.nama} - ${mhs.nilai} (${getGrade(mhs.nilai)})")
    }
    // Tidak lulus <70
    println("\n===== MAHASISWA TIDAK LULUS (< 70) =====")
    tidakLulus.forEachIndexed { i, mhs ->
        println("${i + 1}. ${mhs.nama} - ${mhs.nilai} (${getGrade(mhs.nilai)})")
    }

    // Melakukan pengurutan secara descending dan ascending
    val urutNaik = listMahasiswa.sortedBy { it.nilai }
    val urutTurun = listMahasiswa.sortedByDescending { it.nilai }

    println("\nUrutan Nilai Terendah ke Tertinggi: ${urutNaik.map { it.nilai }}")
    println("Urutan Nilai Tertinggi ke Terendah: ${urutTurun.map { it.nilai }}")

    // Grouping berdasarkan grade dan hitung jumlah per grade
    val groupedByGrade = listMahasiswa.groupBy { getGrade(it.nilai) }

    println("\n===== JUMLAH PER GRADE =====")
    // mengurutkan agar output rapi dari A ke E
    listOf("A", "B", "C", "D", "E").forEach { grade ->
        val jumlah = groupedByGrade[grade]?.size ?: 0
        println("Grade $grade: $jumlah mahasiswa")
    }

    // mencari mahasiswa berdasarkan nama
    val searchName = "Wijaya"
    val hasilCari = listMahasiswa.filter { it.nama.contains(searchName, ignoreCase = true) }

    println("\n===== HASIL PENCARIAN NAMA: '$searchName' =====")
    if (hasilCari.isNotEmpty()) {
        hasilCari.forEach { println("- ${it.nama} (NIM: ${it.nim})") }
    } else {
        println("Mahasiswa tidak ditemukan.")
    }
}