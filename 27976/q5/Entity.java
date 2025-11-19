package q5;

import java.util.Date;

public class Entity {
    protected int id;
    protected Date createdDate;
    protected Date updatedDate;

    public Entity(int id) throws Exception {
        if (id <= 0) throw new Exception("ID must be > 0 27976");
        this.id = id;
        this.createdDate = new Date();
        this.updatedDate = new Date();
    }
}

