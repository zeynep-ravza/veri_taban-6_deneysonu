package app.model;

import java.io.Serializable;

// "implements Serializable" ifadesi Hazelcast için zorunludur.
// Bu sayede Java nesnesi ağ üzerinde taşınabilir hale gelir.
public class Student implements Serializable {
    
    private String studentNo;
    private String name;
    private String department;

    // Boş yapıcı metot (Framework'ler bazen ihtiyaç duyar)
    public Student() {}

    // Veri oluştururken kullanacağımız yapıcı metot
    public Student(String studentNo, String name, String department) {
        this.studentNo = studentNo;
        this.name = name;
        this.department = department;
    }

    // Getter Metotları (Veriyi okumak için gerekli)
    public String getStudentNo() { 
        return studentNo; 
    }

    public String getName() { 
        return name; 
    }

    public String getDepartment() { 
        return department; 
    }
}