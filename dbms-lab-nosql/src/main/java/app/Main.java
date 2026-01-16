package app;

import static spark.Spark.*;
import app.model.Student;
import app.store.HazelcastStore;
import app.store.MongoStore;
import app.store.RedisStore;

public class Main {
    public static void main(String[] args) {
        try {
            port(8081);

            System.out.println("Bağlantılar kuruluyor...");
            RedisStore redisStore = new RedisStore();
            HazelcastStore hazelcastStore = new HazelcastStore();
            MongoStore mongoStore = new MongoStore();

            
            System.out.println("Veritabanlarına kayıtlar ekleniyor...");
            for (int i = 1; i <= 10000; i++) {
                String sNo = String.valueOf(2025000000L + i);
                Student s = new Student(sNo, "Student_" + i, "Department_" + (i % 5));
                redisStore.save(s);
                hazelcastStore.save(s);
                mongoStore.save(s);
            }
            System.out.println("Veri girişi tamamlandı!");

            
            get("/test", (req, res) -> "Sunucu Cevap Veriyor!");

            
            get("/nosql-lab-rd/*", (req, res) -> {
                res.type("application/json");
                // URL'den "student_no=2025000001" kısmını al
                String param = req.splat()[0];
                String studentNo = param.replace("student_no=", "");
                String data = redisStore.get(studentNo);
                return data != null ? data : "{\"error\": \"Redis: Not Found " + studentNo + "\"}";
            });

            
            get("/nosql-lab-hz/*", (req, res) -> {
                res.type("application/json");
                String param = req.splat()[0];
                String studentNo = param.replace("student_no=", "");
                String data = hazelcastStore.get(studentNo);
                return data != null ? data : "{\"error\": \"Hazelcast: Not Found " + studentNo + "\"}";
            });

            
            get("/nosql-lab-mon/*", (req, res) -> {
                res.type("application/json");
                String param = req.splat()[0];
                String studentNo = param.replace("student_no=", "");
                String data = mongoStore.get(studentNo);
                return data != null ? data : "{\"error\": \"MongoDB: Not Found " + studentNo + "\"}";
            });

            init();
            awaitInitialization();

            System.out.println("---------------------------------------------");
            System.out.println("SUNUCU 8081 PORTUNDA AKTIF!");
            System.out.println("Test: http://localhost:8081/nosql-lab-rd/student_no=2025000001");
            System.out.println("---------------------------------------------");

            Thread.currentThread().join();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}