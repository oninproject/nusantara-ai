# Tutorial NusantaraAI untuk Pemula

![Latar NusantaraAI](../app/src/main/res/drawable-nodpi/nusantara_borobudur_neon.jpg)

Dokumen ini menjelaskan NusantaraAI dengan bahasa sederhana, langkah demi langkah.

## 1. Apa itu NusantaraAI?

NusantaraAI adalah aplikasi Android berisi **Kantor 3D** bertema Nusantara. Di dalamnya ada ruangan seperti Direktur, Gym, Kolam, Pantry, dan Rapat, panel live agen, papan tugas, dan rapat tim.

![Logo NusantaraAI](../app/src/main/assets/logo_nusantaraai.png)

## 2. Kenapa ada dua repo?

| Repo | Siapa yang bisa lihat? | Isinya |
|---|---|---|
| `nusantara-ai-asli` | Hanya pemilik | Arsip APK asli dan hasil pemulihannya. Jangan dipublikasikan karena APK asli berisi alamat backend pemilik. |
| `nusantara-ai` | Publik | Versi open source yang sudah dibersihkan. Bagian berbahaya dihapus/diganti contoh kosong, supaya orang bisa bebas fork dan berkarya dengan backend mereka sendiri. |

Perumpamaannya: repo asli adalah **lemari terkunci** milik pemilik. Repo publik adalah **resep yang dibagikan**, tanpa kunci rumah pemilik.

## 3. Cara mengambil kode publik

1. Buka repo publik `nusantara-ai` di GitHub.
2. Klik tombol **Fork** di kanan atas untuk membuat salinan di akunmu.
3. Di salinanmu, klik **Code**, lalu salin alamat repo.
4. Di komputer, jalankan:

```bash
git clone ALAMAT_REPO_FORK_KAMU
cd nusantara-ai
```

## 4. Cara membuka di Android Studio

1. Buka **Android Studio**.
2. Pilih **Open**.
3. Pilih folder `nusantara-ai` hasil clone.
4. Tunggu proses **Gradle sync** selesai.
5. Sambungkan HP Android atau jalankan emulator.
6. Klik tombol **Run** berwarna hijau.

![Suasana Nusantara](../app/src/main/res/drawable-nodpi/nusantara_raja_ampat.jpg)

## 5. Cara memakai backend sendiri

Versi publik tidak membawa backend pemilik asli. Itu disengaja demi keamanan.

1. Buka `app/src/main/assets/config.example.js`.
2. Ganti contoh seperti `YOUR_FIREBASE_PROJECT_ID` dengan proyek backend milikmu.
3. Jangan pernah mengunggah password, token, private key, keystore, atau service account ke GitHub.
4. Kalau memakai Firestore, kunci aturannya: pengguna hanya boleh mengakses datanya sendiri.
5. Kalau memakai upload gambar, batasi siapa yang boleh upload supaya kuotamu tidak disalahgunakan.

## 6. Cara berkontribusi

1. Di repo fork milikmu, buat branch baru:

```bash
git checkout -b fitur/nama-fitur
```

2. Ubah kode yang ingin kamu kembangkan.
3. Uji perubahanmu di Android Studio.
4. Simpan perubahan:

```bash
git add .
git commit -m "Jelaskan perubahanmu"
git push origin fitur/nama-fitur
```

5. Buka GitHub, lalu buat **Pull Request** ke repo `nusantara-ai`.
6. Jelaskan apa yang kamu ubah dan cara mengujinya.

## 7. Kalau bingung, mulai dari mana?

- Ingin mengubah tampilan Kantor 3D: lihat `app/src/main/assets/nusantara3d.html`.
- Ingin mengubah perilaku Android: lihat `app/src/main/java/id/nusantaraai/app/MainActivity.kt`.
- Ingin paham sejarah pemulihan dari APK: baca `docs/RECOVERY_NOTES.md`.
- Ingin ikut berkontribusi: baca `CONTRIBUTING.md`.

Selamat berkarya, dan jaga backend serta kunci rahasiamu tetap aman.
