# Google Play Store — yayın hazırlığı

Durum: **yayına hazır (henüz Play Console'a yüklenmedi)**. Bu dosya, Play Console'da
yapılacak adımları ve verilecek cevapları içerir.

## Hazırlanan çıktılar

| Dosya | Amaç |
|---|---|
| `dist/PaperNotes-1.3.1-release.aab` | Play Console'a yüklenecek **Android App Bundle** (versionCode 5, versionName 1.3.1, targetSdk 36) |
| `dist/PaperNotes-1.3.1-release.apk` | GitHub Releases + kendi F-Droid depomuz için imzalı APK |
| `fastlane/metadata/android/en-US/` ve `tr-TR/` | Başlık, kısa/açık açıklama, ikon, feature graphic, ekran görüntüleri, changelog |
| `docs/privacy-policy.html` | Gizlilik politikası (EN + TR); yayın adresi: `https://aliyoldash.github.io/PaperNotes/privacy-policy.html` |

Teknik durum:
- `targetSdk = 36` (Android 16) — Play zorunluluğu √
- `minSdk = 26` (Android 8.0+)
- `INTERNET` izni yok; reklam/analitik/üçüncü taraf SDK yok
- 62 birim testi geçiyor, lint 0 hata
- Paket adı: `com.papernotes`

## 1) Geliştirici hesabı (tek seferlik)

- Kayıt ücreti: **25$** (tek seferlik).
- Kimlik doğrulama gerekli (1–2 gün sürebilir).
- **13 Kasım 2023 sonrası açılan kişisel hesaplar için zorunlu:** üretime çıkmadan önce
  en az **12 testçiyle kesintisiz 14 gün kapalı test (closed testing)** yapılması ve
  sonra üretim erişimi başvurusu. (Bu adım atlanamaz.)

## 2) Uygulama oluşturma

- Uygulama adı: `Paper Notes` (varsayılan dil: English (US))
- Oyun mu: Hayır · Ücretsiz: Evet (uygulama içi satın alma yok)
- Beyanlar: geliştirici programı politikaları + ABD ihracat yasaları onayı

## 3) Uygulama imzalama (Play App Signing)

- Play App Signing yeni uygulamalarda zorunludur.
- **Yükleme anahtarı (upload key):** mevcut `~/.local/share/PaperNotes/release.keystore`
  upload key olarak kullanılabilir (veya yeni bir upload keystore üretilebilir).
  Kaybolursa Play Console üzerinden upload key sıfırlanabilir; ama app signing key
  kaybı geri alınamaz — keşif dosyalarını yedekleyin.
- **İmza farkı uyarısı:** Play, dağıtım için kendi app signing key'i ile yeniden imzalar
  (isterseniz mevcut release anahtarını "Export and upload a key from Java keystore"
  ile app signing key olarak yükleyip aynı imzayı koruyabilirsiniz). Farklı imza
  olursa Play'den kurulan sürüm, GitHub/F-Droid APK'sının üzerine kurulamaz:
  kullanıcı verilerini dışa aktarıp uygulamayı kaldırıp yeniden kurmalıdır.
- `versionCode` her yüklemede artırılmalıdır (şu an 5).

## 4) Mağaza listelemesi

Kaynak: `fastlane/metadata/android/` (en-US ve tr-TR).

- **Başlık:** `Paper Notes` / `Kağıt Notlar` (≤ 30 karakter)
- **Kısa açıklama:** `Offline paper notebook with lists, tables, themes and fonts` /
  `Listeler, tablolar, temalar ve yazı tipleriyle çevrimdışı defter` (≤ 80 karakter)
- **Tam açıklama:** `full_description.txt` (≤ 4000 karakter)
- **Uygulama ikonu:** `en-US/images/icon.png` (512×512)
- **Feature graphic:** `images/featureGraphic.png` (1024×500) — en-US ve tr-TR
- **Ekran görüntüleri:** en-US 6 telefon + 1 tablet, tr-TR 3 telefon
- **Kategori:** Productivity (Verimlilik) · **Ücretsiz**
- **İletişim bilgileri:** destek e-postası ve web sitesi (GitHub deposu)
- **Gizlilik politikası URL'si:** `https://aliyoldash.github.io/PaperNotes/privacy-policy.html`

## 5) Uygulama içeriği beyanları (App content)

- **Gizlilik politikası:** yukarıdaki URL
- **Reklamlar:** Hayır — uygulamada reklam yok
- **Uygulama erişimi:** Tüm işlevler giriş/hesap olmadan kullanılabilir
- **Veri güvenliği (Data safety):**
  - Veri toplanıyor mu: **Hayır**
  - Veri paylaşılıyor mu: **Hayır**
  - Tüm notlar ve ayarlar cihazda kalır; hesaplar, analitik, reklam, üçüncü taraf SDK yok
  - Kullanıcı verilerini silme: uygulamayı kaldırmak yeterli (cihaz yedeği kullanıcıya bağlı)
- **İçerik derecelendirmesi anketi:** Kategori "Utility, productivity, communication, or other";
  şiddet/cinsellik/küfür/madde/kumar yok; kullanıcılar arası etkileşim yok; konum paylaşımı
  yok; satın alma yok → beklenen sonuç: **Everyone / PEGI 3**
- **Hedef kitle:** 13+ (çocuklara yönelik değil; <13 seçilirse Families politikası uygulanır)
- **Haber uygulaması:** Hayır · **COVID:** Hayır · **Devlet:** Hayır · **Finans:** Hayır · **Sağlık:** Hayır

## 6) Yükleme ve üretim

1. Play Console → **Testing → Closed testing** → yeni track → `dist/PaperNotes-1.3.1-release.aab` yükle.
2. En az **12 testçinin** test track'ine katılıp **14 gün kesintisiz** kayıtlı kalmasını sağla.
3. Süre dolunca **Production → Apply for production access** başvurusu.
4. Onaylanınca üretim track'ine aynı AAB'yi (veya yeni `versionCode` ile sonraki sürümü) bırak.

## 7) Yükleme öncesi son kontroller

- [ ] `gh release view v1.3.1` → imzalı APK yayında
- [ ] `https://aliyoldash.github.io/PaperNotes/privacy-policy.html` → HTTP 200
- [ ] `dist/PaperNotes-1.3.1-release.aab` içinde `versionCode 5`, `targetSdk 36`
- [ ] Play Console'da destek e-postası girildi
- [ ] Upload/app signing anahtar yedeği güvende
