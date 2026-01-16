package app.store;

import app.model.Student;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;

public class MongoStore {
    
    private MongoCollection<Document> collection;

    public MongoStore() {
        // MongoDB'ye bağlan (localhost:27017)
        MongoClient client = MongoClients.create("mongodb://localhost:27017");
        // 'schoolDB' veritabanını ve 'students' tablosunu seç
        MongoDatabase db = client.getDatabase("schoolDB");
        this.collection = db.getCollection("students");
    }

    public void add(Student student) {
        // Java nesnesini MongoDB dökümanına çevir
        Document doc = new Document("student_no", student.getStudentNo())
                .append("name", student.getName())
                .append("department", student.getDepartment());
        
        collection.insertOne(doc);
    }

    public String get(String studentNo) {
        // Numaraya göre arama yap ve ilk bulduğunu getir
        Document doc = collection.find(eq("student_no", studentNo)).first();
        
        // Kayıt varsa JSON olarak dön, yoksa null
        if (doc != null) {
            return doc.toJson();
        } else {
            return null;
        }
    }
}