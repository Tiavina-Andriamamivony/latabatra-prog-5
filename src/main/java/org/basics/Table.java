package org.basics;

public class Table {
    private Double length;
    private Double width;
    private String state;
    private String color;

    public Table(Double length, Double width, String state, String color) {
        this.length = length;
        this.width = width;
        this.state = state;
        this.color = color;
    }

    public Double getSurface(){
        return this.length * this.width;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getWidth() {
        return width;
    }

    public void setWidth(Double width) {
        this.width = width;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
