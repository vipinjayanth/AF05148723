package model;

public class Habit {

    private int id;
    private String name;
    private String status;
    private String date;

    public Habit(String name, String status, String date) {
        this.name = name;
        this.status = status;
        this.date = date;
    }

    public Habit(int id, String name, String status, String date) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }
}