package ambient_intelligence.commands.boundaries;

import ambient_intelligence.objects.entities.ObjectId;

public class TargetObjectBoundary {
    private ObjectId id;

    public TargetObjectBoundary() {
    }

    public TargetObjectBoundary(ObjectId id) {
        this.id = id;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return id.toString();
    }
}
