package app;

import app.model.Student;
import app.store.HazelcastStore;
import app.store.MongoStore;
import app.store.RedisStore;
import static spark.Spark.*;

public class Main {
    
    // Store nesnelerini statik olarak oluştur
    static RedisStore redis = new RedisStore();
    static MongoStore mongo = new MongoStore();
    static HazelcastStore hazelcast = new HazelcastStore();

    public static void main(String[] args) {
        port(8080); // Sunucu portu

        // --- 1. VERI YUKLEME ASAMASI (10.000 KAYIT) ---
        // Hocanin istegi: "Uygulamanın başlangıç aşamasında 10.000 adet kaydı ekletin"
        System.out.println("--- VERITABANLARINA 10.000 KAYIT YUKLENIYOR ---");
        
        for (int i = 0; i < 10000; i++) {
            // student_no: 2025000000'dan baslayip artar
            String no = String.valueOf(2025000000 + i);
            
            // Rastgele veya sirali veri olusturma
            Student s = new Student(no, "Ogrenci " + i, "Bilgisayar Muh.");

            // 3 Veritabanina da ayni anda yaz
            redis.add(s);
            mongo.add(s);
            hazelcast.add(s);
        }
        
        System.out.println("--- VERI YUKLEME TAMAMLANDI. SUNUCU HAZIR. ---");

        // --- 2. ENDPOINT TANIMLARI ---
        // Hocanin istegi URL: localhost:8080/nosql-lab-rd/student_no=xxxxxxxxxx
        
        // REDIS ENDPOINT
        get("/nosql-lab-rd/:rawparams", (req, res) -> {
            // URL'deki "student_no=2025000001" kismini alir
            String raw = req.params(":rawparams");
            // "=" isaretinden bolup sadece numarayi alir (2025000001)
            String id = raw.split("=")[1]; 
            
            res.type("application/json");
            return redis.get(id);
        });

        // HAZELCAST ENDPOINT
        get("/nosql-lab-hz/:rawparams", (req, res) -> {
            String raw = req.params(":rawparams");
            String id = raw.split("=")[1];
            
            res.type("application/json");
            return hazelcast.get(id);
        });

        // MONGODB ENDPOINT
        get("/nosql-lab-mon/:rawparams", (req, res) -> {
            String raw = req.params(":rawparams");
            String id = raw.split("=")[1];
            
            res.type("application/json");
            return mongo.get(id);
        });
    }
}