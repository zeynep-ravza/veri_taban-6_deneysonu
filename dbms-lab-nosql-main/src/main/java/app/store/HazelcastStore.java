package app.store;

import app.model.Student;
import com.google.gson.Gson;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class HazelcastStore {
    
    private HazelcastInstance hz;
    private IMap<String, Student> map;
    private Gson gson = new Gson();

    public HazelcastStore() {
        // Hazelcast sunucusunu başlat (Embedded)
        this.hz = Hazelcast.newHazelcastInstance();
        // Hafızada tutulacak haritayı (Map) oluştur
        this.map = hz.getMap("students");
    }

    public void add(Student student) {
        map.put(student.getStudentNo(), student);
    }

    public String get(String studentNo) {
        Student student = map.get(studentNo);
        
        if (student != null) {
            return gson.toJson(student);
        } else {
            return null;
        }
    }
}