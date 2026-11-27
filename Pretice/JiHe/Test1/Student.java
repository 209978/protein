package Pretice.JiHe.Test1;

import java.util.Comparator;
import java.util.Objects;

public class Student implements Comparable <Student>{
    private  String id;
    private  String name;
    private double score;

    public Student( String id, String name,double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public Student() {
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        return Double.compare(score, student.score) == 0 && Objects.equals(id, student.id) && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(score, id, name);
    }

//    @Override
//    public boolean equals(Object o) {
//        if (!(o instanceof Student student)) return false;
//        return Objects.equals(id, student.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hashCode(id);
//    }

    @Override
    public String toString() {
        return "Student{" +
                "score=" + score +
                ", id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }


    @Override
    public int compareTo(Student o) {
//        int scoreCmp = Double.compare(this.score, o.score);
//        return scoreCmp != 0 ? scoreCmp : this.name.compareTo(o.name);
       return Double.compare(this.score, o.score) != 0
                ? Double.compare(this.score, o.score)
                : this.id.compareTo(o.id);
    }
}
