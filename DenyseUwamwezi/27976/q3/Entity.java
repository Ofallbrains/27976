package q3;

import java.util.Date;

public class Entity {
    protected int id;
    protected Date createdDate;
    protected Date updatedDate;

    public Entity(int id) throws TaxDataException {
        if (id <= 0) throw new TaxDataException("ID must be greater than 0");
        this.id = id;
        this.createdDate = new Date();
        this.updatedDate = new Date();
    }
}
