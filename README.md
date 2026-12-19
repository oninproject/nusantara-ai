![NusantaraAI — gambar asli dari APK](app/src/main/res/drawable-nodpi/nusantara_borobudur_neon.jpg)

# NusantaraAI Android APK

## Dashboard — Panel & Fitur

Screenshot panel dan fitur NusantaraAI:

| Kantor 3D | Panel Live Agen |
|---|---|
| ![Screenshot Kantor 3D](docs/screenshots/kantor-3d.png) | ![Screenshot Panel Live Agen](docs/screenshots/panel-live-agen.png) |

| Papan Tugas | Rapat Tim |
|---|---|
| ![Screenshot Papan Tugas](docs/screenshots/papan-tugas.png) | ![Screenshot Rapat Tim](docs/screenshots/rapat-tim.png) |

Fitur yang terlihat di aplikasi:

- **Kantor 3D** — ruangan Direktur, Gym, Kolam, Pantry, Rapat, Atas, dan Luar; ketuk ruangan, seret 360°, cubit untuk zoom.
- **Slot Agen** — tambah/kurangi slot agen, maksimal 15.
- **Panel Live Agen** — status live, slot asli, tugas aktif, dan agen yang sedang bekerja.
- **Papan Tugas** — buka papan tugas, klaim, terima/tolak tugas.
- **Beri Tugas** — kirim tugas dan lihat progresnya.
- **Rapat Tim** — panggil rapat dan lihat log.
- **Mode Siang / Neon** — ganti suasana tampilan kantor.


## Menjalankan

1. Buka folder ini di Android Studio.
2. Tunggu Gradle sync selesai.
3. Jalankan konfigurasi `app` di emulator atau perangkat Android.

Aplikasi membuka `app/src/main/assets/nusantara3d.html` di WebView dan menyediakan jembatan JavaScript `KantorBridge`.

## Konfigurasi backend

Salin nilai contoh di `app/src/main/assets/config.example.js` ke konfigurasi lokalmu sendiri. Jangan commit kredensial, private key, service account, atau endpoint backend pribadi ke repo.

Kalau kamu menghubungkan Firebase/Firestore atau layanan upload gambar, kunci aturan aksesnya: hanya pengguna terautentikasi yang boleh mengakses datanya sendiri, dan batasi upload agar kuota tidak disalahgunakan.

## Berkontribusi

Lihat [CONTRIBUTING.md](CONTRIBUTING.md). Minta akses dan izin ke pemilik repo dulu, buat branch, lalu kirim pull request.

## Lisensi

Proyek ini belum diberi lisensi. Untuk memakai ulang, mengubah, atau menyebarkan isinya, minta izin pemilik proyek dulu. Kredit: **by Onin Project Nusantara**.

## Tutorial bergambar

Baca [docs/TUTORIAL.md](docs/TUTORIAL.md) untuk penjelasan dan tutorial langkah demi langkah untuk pemula.
