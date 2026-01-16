package app.store;
import app.model.Student;
import com.mongodb.client.*;
import org.bson.Document;

public class MongoStore {
    private MongoCollection<Document> collection;

    public MongoStore() {
        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase database = mongoClient.getDatabase("okulDb");
        this.collection = database.getCollection("ogrenciler");
    }

    public void save(Student s) {
        Document doc = new Document("student_no", s.student_no)
                .append("name", s.name)
                .append("department", s.department);
        collection.insertOne(doc);
    }

    public String get(String id) {
        Document doc = collection.find(new Document("student_no", id)).first();
        return doc != null ? doc.toJson() : null;
    }
}