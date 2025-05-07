package ambient_intelligence.objects.boundaries;

import ambient_intelligence.objects.entities.ObjectId;

public class ObjectChildBoundary {
    private ObjectId childId;

    public ObjectChildBoundary() {
    }

    public ObjectId getChildId() {
        return childId;
    }

    public void setChildId(ObjectId childId) {
        this.childId = childId;
    }

    @Override
    public String toString() {
        return "{" +
                "childId=" + childId +
                '}';
    }
}
