package com.cbs.model;

import java.util.Objects;

public class Cycle {
    private String id; // UUID
    private String ownerId; // Student UUID
    private String model;
    private String description;
    private String location;
    private boolean available;

    public Cycle() {}

    public Cycle(String id, String ownerId, String model, String description, String location, boolean available) {
        this.id = id;
        this.ownerId = ownerId;
        this.model = model;
        this.description = description;
        this.location = location;
        this.available = available;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cycle cycle = (Cycle) o;
        return Objects.equals(id, cycle.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
