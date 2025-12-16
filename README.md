# Reddit Trend Analiz Sistemi

## Proje Konusu
Bu proje, Reddit platformundan elde edilen gönderileri analiz ederek popüler ve trend olan konuları tespit etmeyi amaçlayan nesne tabanlı bir Java uygulamasıdır. Sistem, Reddit verilerindeki değişimleri izlemek için Observer Design Pattern kullanmakta, Reddit veri kaynağının uygulama genelinde tek bir örnek üzerinden yönetilmesi için ise Singleton Design Pattern’dan faydalanmaktadır. Uygulama, grafiksel kullanıcı arayüzü için JavaFX kullanılarak geliştirilmiştir.

## Kurulum Kılavuzu

### Gereksinimler
- JDK 24
- Apache Maven
- IntelliJ IDEA (Community veya Ultimate)
- JavaFX (Maven üzerinden yönetilmektedir)
- İnternet bağlantısı

### IntelliJ IDEA Proje Kurulumu
1. IntelliJ IDEA’yı açın.
2. File > Open seçeneği ile proje klasörünü seçin.
3. IntelliJ, projeyi otomatik olarak Maven projesi olarak algılayacaktır.
4. Gerekli bağımlılıklar (JavaFX ve Gson) Maven tarafından otomatik olarak indirilecektir.
5. JDK sürümünün 24 olduğundan emin olun:
   File > Project Structure > Project SDK

### Projeyi Çalıştırma
IntelliJ IDEA üzerinden:
1. App.java dosyasını açın.
2. Sağ tıklayıp Run App.main() seçeneğini seçin.

Terminal üzerinden:
mvn javafx:run

Uygulama çalıştığında JavaFX arayüzü açılır ve Reddit gönderileri analiz edilmeye başlanır.

### Olası Sorunlar ve Çözümleri
- JavaFX Açılmıyor: Maven bağımlılıklarının doğru indirildiğinden emin olun.
- Compile Hatası: JDK sürümünün 24 olduğundan emin olun.
- Veri Güncellenmiyor: Observer’ların doğru şekilde kaydedildiğini kontrol edin.
- "Veri Çek" Butonuna Bastığımda "null" Gösteriyor: İnternet bağlantınızı kontrol edin. 

## Projenin Yapısı
Projede toplamda 4 adet Java sınıfı bulunmaktadır:

├── RedditClient.java        # Subject (Singleton) – Reddit veri kaynağı
├── RedditObserver.java      # Observer arayüzü
├── TrendAnalyzer.java       # Concrete Observer
└── App.java                 # JavaFX ana uygulama sınıfı

## Teknik Detaylar

### Kullanılan Teknolojiler
- Java SE 24
- JavaFX 22 (Grafiksel Kullanıcı Arayüzü)
- Apache Maven (Proje ve bağımlılık yönetimi)
- Gson (JSON veri işleme)
- Nesne Yönelimli Programlama (OOP)

### Kullanılan Tasarım Desenleri

#### Observer Design Pattern
Observer Design Pattern, Reddit verilerindeki değişikliklerin analiz edilmesi amacıyla kullanılmıştır.

- Subject: RedditClient
- Observer: RedditObserver
- Concrete Observer: TrendAnalyzer

RedditClient sınıfında meydana gelen veri değişiklikleri, kendisine kayıtlı observer’lara otomatik olarak bildirilir. Bu yapı sayesinde sistem gevşek bağlı ve genişletilebilir bir mimariye sahiptir.

#### Singleton Design Pattern
Singleton Design Pattern, RedditClient sınıfında uygulanmıştır.

- RedditClient sınıfından yalnızca tek bir nesne oluşturulmaktadır
- private constructor ile nesne üretimi sınırlandırılmıştır
- getInstance() metodu ile global erişim sağlanmıştır

Bu sayede Reddit veri kaynağı uygulama genelinde merkezi ve tutarlı bir şekilde yönetilmektedir.

## Değişkenler – Koşullar – Döngüler
- Sınıflardaki değişkenler private olarak tanımlanmış, kapsülleme sağlanmıştır
- Veri analiz süreçlerinde if-else koşul yapıları kullanılmıştır
- Reddit gönderileri üzerinde for ve while döngüleri ile işlem yapılmaktadır

## Projenin Özellikleri
- Reddit gönderilerini izleme
- Gerçek zamanlı veri güncelleme
- Trend analizi yapma
- JavaFX tabanlı kullanıcı arayüzü
- Observer Pattern ile otomatik bildirim mekanizması
- Singleton Pattern ile merkezi veri yönetimi

## Geliştirmek İçin Neler Yapılabilir?
1. Gerçek Reddit API entegrasyonu yapılabilir
2. Analiz sonuçları grafiklerle görselleştirilebilir
3. Farklı analiz türleri için yeni observer sınıfları eklenebilir
4. Veritabanı entegrasyonu ile veri kalıcılığı sağlanabilir
5. Performans ve hata yönetimi geliştirilebilir

## Olumlu Yönler
- Tasarım desenleri doğru ve yerinde kullanılmıştır
- Kod yapısı sade ve anlaşılırdır
- Maven sayesinde bağımlılık yönetimi kolaydır
- JavaFX ile kullanıcı etkileşimi sağlanmıştır

## Olumsuz Yönler
- Veritabanı entegrasyonu bulunmamaktadır
- Gelişmiş hata yönetimi sınırlıdır
- Büyük veri setleri için optimizasyon yapılmamıştır

## Bu Projeyle Neler Yapılabilir?
- Sosyal medya trend analiz sistemi geliştirilebilir
- Tasarım desenlerini öğrenmek için örnek proje olarak kullanılabilir
- Daha kapsamlı veri analiz projeleri için altyapı oluşturabilir

## Hazırlayanlar
- Doğukan Çelik 1247008015
- Arda Yalçın 1247008052
- Merdan Meriç Nuray 1247008047
---
Bu proje eğitim amaçlı geliştirilmiştir.
Nesne Tabanlı Programlama dersi kapsamında hazırlanmıştır.
