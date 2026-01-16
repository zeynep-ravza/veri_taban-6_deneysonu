package app.store;

import app.model.Student;
import com.google.gson.Gson;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

public class RedisStore {
    
    private JedisPool pool;
    private Gson gson = new Gson();

    public RedisStore() {
        // Docker'daki Redis'e (localhost:6379) bağlanmak için havuz oluşturuyoruz
        this.pool = new JedisPool("localhost", 6379);
    }

    public void add(Student student) {
        // Veritabanı bağlantısını havuzdan al
        try (Jedis jedis = pool.getResource()) {
            String json = gson.toJson(student);
            // Anahtar: Öğrenci No, Değer: JSON veri
            jedis.set(student.getStudentNo(), json);
        }
    }

    public String get(String studentNo) {
        try (Jedis jedis = pool.getResource()) {
            return jedis.get(studentNo);
        }
    }
}