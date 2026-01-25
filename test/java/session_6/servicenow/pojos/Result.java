
package session_6.servicenow.pojos;

import java.util.ArrayList;
import java.util.List;


public class Result {

    
    private List<Student> students = new ArrayList<Student>();
    
    private String subject;

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

}
