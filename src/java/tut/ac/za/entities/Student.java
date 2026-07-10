package tut.ac.za.entities;

import java.util.Date;

public class Student {

    private Long id;
    private String name;
    private String results;
    private Double marks;
    private Double percentage;
    private Character quetion1;
    private Character quetion2;
    private Character quetion3;
    private Character quetion4;
    private Date creationDate;

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getResults() {
        return results;
    }

    public void setResults(String results) {
        this.results = results;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Character getQuetion1() {
        return quetion1;
    }

    public void setQuetion1(Character quetion1) {
        this.quetion1 = quetion1;
    }

    public Character getQuetion2() {
        return quetion2;
    }

    public void setQuetion2(Character quetion2) {
        this.quetion2 = quetion2;
    }

    public Character getQuetion3() {
        return quetion3;
    }

    public void setQuetion3(Character quetion3) {
        this.quetion3 = quetion3;
    }

    public Character getQuetion4() {
        return quetion4;
    }

    public void setQuetion4(Character quetion4) {
        this.quetion4 = quetion4;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
