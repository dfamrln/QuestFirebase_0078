package com.example.firebase.repositori

import com.example.firebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun editSiswa(id: Long, siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    private fun DocumentSnapshot.toSiswa(): Siswa = Siswa(
        id = getLong("id") ?: 0L,
        nama = getString("nama") ?: "",
        alamat = getString("alamat") ?: "",
        telpon = getString("telpon") ?: ""
    )

    override suspend fun getDataSiswa(): List<Siswa> {
        return collection.get().await().documents.map { it.toSiswa() }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) collection.document()
        else collection.document(siswa.id.toString())
        val data = hashMapOf<String, Any>(
            "id" to (siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode().toLong()),
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    private suspend fun findDocument(id: Long): DocumentSnapshot? {
        return collection.whereEqualTo("id", id).limit(1).get().await().documents.firstOrNull()
    }

    override suspend fun getSiswaById(id: Long): Siswa? = findDocument(id)?.toSiswa()

    override suspend fun editSiswa(id: Long, siswa: Siswa) {
        val doc = findDocument(id) ?: return
        val data = hashMapOf<String, Any>(
            "id" to id,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        doc.reference.set(data).await()
    }

    override suspend fun deleteSiswa(id: Long) {
        findDocument(id)?.reference?.delete()?.await()
    }
}
