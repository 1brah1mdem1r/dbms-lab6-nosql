package app.store;

import app.model.Student;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap; 

public class HazelcastStore {
    private final HazelcastInstance hzInstance;
    private final IMap<String, Student> studentMap;

    public HazelcastStore() {
        
        this.hzInstance = Hazelcast.newHazelcastInstance();
       
        this.studentMap = hzInstance.getMap("students");
    }

    public void save(Student s) {
    studentMap.put(s.student_no, s);
}

    public String get(String id) {
    Student s = studentMap.get(id);
    
    return (s != null) ? String.format("{\"student_no\":\"%s\", \"name\":\"%s\", \"department\":\"%s\"}", 
            s.student_no, s.name, s.department) : null;
    }
}