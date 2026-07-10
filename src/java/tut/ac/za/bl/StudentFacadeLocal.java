package tut.ac.za.bl;

import java.util.List;
import javax.ejb.Local;
import tut.ac.za.entities.Student;

@Local
public interface StudentFacadeLocal {

    void create(Student student);

    List<Student> findAll();

    List<Student> passedStudents();

    List<Student> failStudents();

    List<Student> seachStudent(String name);

    List<Student> oldestStudent();
}
