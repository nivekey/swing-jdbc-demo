package com.robby.swingjdbc.entity;

public class Department {
    private int id;
    private String name;

    private Department(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
    }

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return String.format("%s - %s", id, name);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static class Builder {
        private int id;
        private String name;

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Department build() {
            return new Department(this);
        }
    }
}
