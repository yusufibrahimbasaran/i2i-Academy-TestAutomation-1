# i2i Academy - UI ve API Test Otomasyon Projesi

Bu proje, i2i Academy "Test Automation" ödevi kapsamında hazırlanmıştır.

## Kullanılan Teknolojiler
- **Java 17**
- **Selenium WebDriver** (UI Otomasyonu için)
- **REST Assured** (API Otomasyonu için)
- **TestNG** (Test Çerçevesi)
- **Maven** (Bağımlılık ve Proje Yönetimi)

## Projeyi Çalıştırma

Tüm testleri konsoldan çalıştırmak için şu komutu kullanabilirsiniz:
```bash
mvn clean test
```

## Ödev İçin JMeter Ekran Görüntüleri Nasıl Alınır?

Nginx sunucusunu başlattıktan sonra (`http://localhost/api/dummy` adresinin çalıştığından emin olun), JMeter ile stres testi yapmak ve ödev Word dosyasına (`TestAutomation.docx`) ekleyeceğiniz ekran görüntülerini almak için şu adımları izleyin:

1. Masaüstündeki `apache-jmeter-5.6.3/bin` klasörüne girin ve `jmeter.bat` dosyasına çift tıklayarak JMeter'ı açın.
2. Sol menüden **Test Plan**'a sağ tıklayın > **Add** > **Threads (Users)** > **Thread Group** seçin.
   - **Number of Threads (users):** `100` (100 eşzamanlı kullanıcı)
   - **Ramp-up period (seconds):** `10`
   - **Loop Count:** `1`
3. Yeni oluşturduğunuz **Thread Group**'a sağ tıklayın > **Add** > **Sampler** > **HTTP Request** seçin.
   - **Protocol:** `http`
   - **Server Name or IP:** `localhost`
   - **Port Number:** `80`
   - **HTTP Request (Method):** `GET`
   - **Path:** `/api/dummy`
4. Tekrar **Thread Group**'a sağ tıklayın > **Add** > **Listener** > **View Results Tree** seçin.
5. Bir kez daha **Thread Group**'a sağ tıklayın > **Add** > **Listener** > **Summary Report** seçin.
6. Üstteki yeşil **Başlat (Start)** butonuna tıklayın. (Dosyayı kaydetmeniz istenirse kaydedin).
7. Test bittiğinde **View Results Tree** ve **Summary Report** ekranlarına tıklayıp ekran görüntülerini alın ve ödev belgenize yapıştırın.
