To-Do List API (Spring Boot) - README

✅ To-Do List API (Spring Boot)

Bu proje, Java Spring Boot ile geliştirilmiş basit ve genişletilebilir bir Görev Yönetim (To-Do List) API’sidir. Kullanıcılar görev ekleyebilir, güncelleyebilir, silebilir, filtreleyebilir ve sıralayabilir. Ayrıca verileri JSON veya CSV olarak dışa aktarabilir.

🚀 Özellikler
- Görev oluşturma, listeleme, güncelleme ve silme (CRUD)
- Görevleri tamamlanma durumuna göre filtreleme
- Görevleri öncelik seviyesine göre sıralama (Yüksek > Orta > Düşük)
- Sayfalama (pagination) ile görevleri sayfa sayfa listeleme
- Anahtar kelimeye göre arama
- JSON veya CSV olarak veri dışa aktarma
- Basit HTML arayüz ile görevleri görüntüleme ve yönetme
- CORS destekli API (frontend ile uyumlu)

🛠️ Kullanılan Teknolojiler
- Java 17
- Spring Boot
- Spring Data JPA
- H2 (veya MySQL) Veritabanı
- Lombok
- Swagger (OpenAPI)
- HTML + Vanilla JS (arayüz)
- Maven

🧪 Örnek JSON Görev

{
  "title": "Alışveriş Yap",
  "description": "Marketten süt al",
  "completed": false,
  "dueDate": "2025-07-27",
  "priority": "Düşük"
}

🔗 API Uç Noktaları (Örnek)
| Method | Endpoint                          | Açıklama                                      |
|--------|-----------------------------------|-----------------------------------------------|
| GET    | /api/tasks                        | Tüm görevleri getirir                         |
| POST   | /api/tasks                        | Yeni görev ekler                              |
| PUT    | /api/tasks/{id}                   | Görevi günceller                              |
| DELETE | /api/tasks/{id}                   | Görevi siler                                  |
| GET    | /api/tasks/filter?completed=true  | Tamamlanmışları getir                         |
| GET    | /api/tasks/sorted/priority        | Önceliğe göre sıralı liste                    |
| GET    | /api/tasks/export/json            | JSON olarak dışa aktarır                      |
| GET    | /api/tasks/export/csv             | CSV olarak dışa aktarır                       |

💻 HTML Arayüz
index.html dosyası ile görevleri web üzerinden ekleyebilir, listeleyebilir ve tamamlayabilirsiniz.  
HTML dosyası API ile doğrudan haberleşir (Fetch API kullanır).

🔧 Projeyi Çalıştırmak
1. Bu projeyi klonlayın:
   git clone https://github.com/kullanici-adi/todo-list-api.git
   cd todo-list-api

2. Bağımlılıkları yükleyin ve Spring Boot projesini başlatın:
   ./mvnw spring-boot:run

3. Tarayıcıda Swagger arayüzü:
   http://localhost:8080/swagger-ui/index.html

4. HTML arayüzü açmak için index.html dosyasını tarayıcıda açın.

📁 Proje Yapısı
model/Task.java  
repository/TaskRepository.java  
service/TaskService.java  
controller/TaskController.java  
static/index.html  

📄 Lisans
Bu proje kişisel kullanım ve eğitim amaçlı serbesttir.  
İstersen üzerine ekleme yapabilir, kendi ihtiyaçlarına göre genişletebilirsin.