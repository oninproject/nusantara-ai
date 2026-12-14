# Catatan pemulihan dari APK

Repo ini adalah rekonstruksi awal NusantaraAI dari APK yang disediakan pemiliknya, karena source/repo aslinya tidak tersimpan.

## Yang dipulihkan

- `nusantara3d.html` — antarmuka Kantor 3D, dipulihkan dari aset APK.
- `nusantara3d-engine.js` — engine 3D yang menyertai APK.
- Nama aplikasi dan package: NusantaraAI, `id.nusantaraai.app`.
- Nama metode jembatan `KantorBridge` yang dipanggil antarmuka web.

## Yang ditulis ulang

- `MainActivity` Kotlin sederhana yang membuka antarmuka 3D di WebView.
- Implementasi lokal sederhana untuk nama gedung dan aksi jembatan lain sebagai titik awal pengembangan.

## Yang belum dipulihkan

- Logika native asli untuk akun, sinkronisasi data, notifikasi, layanan latar, dan pembaruan APK.
- Endpoint backend pemilik asli sengaja tidak disertakan. Gunakan konfigurasi backend sendiri.
- Aset gambar biner dari APK (avatar, latar Nusantara, logo, ikon) belum termasuk dalam snapshot teks pertama ke GitHub; aset tersebut perlu diunggah sebagai file biner pada langkah berikutnya.

## Keamanan

Jangan menambahkan token, password, private key, keystore, atau service account ke repo. Kunci aturan database dan upload gambar sebelum aplikasi dipakai publik.
