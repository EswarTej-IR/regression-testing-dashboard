package com.regression.dashboard;

public class TestCase {

    private int id;
    private String name;
    private String module;
    private String status;

    public TestCase() {}

    public TestCase(int id, String name, String module, String status) {
        this.id = id;
        this.name = name;
        this.module = module;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}