
package com.student.model;

public class Student {

    // 1. Declare variables
    private int id;
    private String matricNo;
    private String name;
    private String email;
    private String program;

    // 2. Default Constructor
    public Student() {
    }

    // 3. Parameterized Constructor
    public Student(int id, String matricNo, String name,
                   String email, String program) {

        this.id = id;
        this.matricNo = matricNo;
        this.name = name;
        this.email = email;
        this.program = program;
    }

    // 4. Getter and Setter for id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // 5. Getter and Setter for matricNo
    public String getMatricNo() {
        return matricNo;
    }

    public void setMatricNo(String matricNo) {
        this.matricNo = matricNo;
    }

    // 6. Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // 7. Getter and Setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // 8. Getter and Setter for program
    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }
}
