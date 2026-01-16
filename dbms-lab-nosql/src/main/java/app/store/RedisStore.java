package app.store;
import redis.clients.jedis.Jedis;
import com.google.gson.Gson; 
import app.model.Student;

public class RedisStore {
    private Jedis jedis = new Jedis("localhost", 6379);
    private Gson gson = new Gson();

    
    public void save(Student s) {
        
        String jsonData = gson.toJson(s);
        
        jedis.set(s.student_no, jsonData);
    }

    public String get(String id) {
        return jedis.get(id);
    }
}