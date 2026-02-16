package com.example.demo.dto;

public class RoleDTO {
    private Long id;
    private String type;

    public RoleDTO() {}

    public RoleDTO(Long id, String type) {
        this.id = id;
        this.type = type;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "RoleDTO [id=" + id + ", type=" + type + "]";
    }
}
