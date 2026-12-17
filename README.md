# Data Siswa dengan Firebase Firestore

Aplikasi Android (Kotlin + Jetpack Compose) untuk mengelola data siswa (nama, alamat, telepon)
dengan **Cloud Firestore** sebagai database. Operasi yang tersedia: **Create, Read, Update, Delete (CRUD)**.

- Package: `com.example.firebase`
- Firebase project: `memo-8fe79`
- Koleksi Firestore: `siswa` (field: `id`, `nama`, `alamat`, `telpon`)
- Arsitektur: MVVM (`modeldata`, `repositori`, `viewmodel`, `view`)
- minSdk 26, targetSdk 37

## Struktur Proyek

```
app/src/main/java/com/example/firebase/
├── MainActivity.kt
├── modeldata/Siswa.kt
├── repositori/
│   ├── ContainerApp.kt
│   └── RepositorySiswa.kt
├── viewmodel/
│   ├── HomeViewModel.kt
│   ├── EntryViewModel.kt
│   ├── DetailViewModel.kt
│   ├── EditViewModel.kt
│   └── PenyediaViewModel.kt
└── view/
    ├── HalamanHome.kt, HalamanEntry.kt, HalamanDetail.kt, HalamanEdit.kt
    ├── SiswaTopAppBar.kt
    ├── controllNavigasi/PetaNavigasi.kt
    └── route/ (DestinasiHome, DestinasiEntry, DestinasiDetail, DestinasiEdit, DestinasiNavigasi)
```

## Hasil Running dan Operasi

Tangkapan layar di bawah diambil dari perangkat fisik dan Firebase Console, diurutkan sesuai alur pengujian.

### 1. Kondisi awal (database kosong)

Aplikasi pertama kali dibuka, belum ada data siswa.

![Home kosong](screenshots/01-home-kosong.png)

Koleksi di Firestore juga masih kosong.

![Firestore kosong](screenshots/02-firestore-kosong.webp)

### 2. Create: menambah data

Data siswa ditambahkan lewat tombol **+** (halaman Entry Siswa). Setelah disimpan, data tampil di Home.

![Home setelah tambah](screenshots/03-home-setelah-tambah.png)

Dokumen baru muncul di koleksi `siswa` pada Firestore.

![Firestore setelah tambah](screenshots/04-firestore-setelah-tambah.webp)

### 3. Read: melihat detail

Klik salah satu item di Home untuk membuka halaman Detail Siswa.

![Detail siswa](screenshots/05-detail-siswa.png)

### 4. Update: mengubah data

Tombol edit (ikon pensil) membuka halaman Edit Siswa dengan data yang sudah terisi.

![Edit siswa](screenshots/06-edit-siswa.png)

Setelah disimpan, Home menampilkan data terbaru.

![Home setelah edit](screenshots/07-home-setelah-edit.png)

Field di Firestore ikut berubah.

![Firestore setelah edit](screenshots/08-firestore-setelah-edit.webp)

### 5. Delete: menghapus data

Tombol **Hapus** menampilkan dialog konfirmasi.

![Dialog hapus](screenshots/09-dialog-hapus.png)

Setelah memilih **Ya**, daftar di Home kembali kosong.

![Home setelah hapus](screenshots/10-home-setelah-hapus.png)

Dokumen sudah tidak ada di Firestore.

![Firestore setelah hapus](screenshots/11-firestore-setelah-hapus.webp)

## Cara Menjalankan

1. Buat proyek di [Firebase Console](https://console.firebase.google.com), daftarkan app Android dengan package `com.example.firebase`.
2. Unduh `google-services.json` dan letakkan di folder `app/`.
3. Aktifkan **Firestore Database** (mode test).
4. Buka proyek di Android Studio, **Sync**, lalu **Run** di emulator atau perangkat yang terhubung internet.
