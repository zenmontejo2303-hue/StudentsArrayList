class Student {
    private String name;
    private int age;
    private String gender;
    private int StudentID;

    public Student(String name, int age, String gender, int StudentID) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.StudentID = StudentID;
    }

    public String toString() {
        return "\nStudent name: " + name + "\nAge: " + age + "\nGender: " + gender + "\nStudent ID: " + StudentID;
    }

    public int getStudentID() {
        return this.StudentID;
    }

    public String newName(String newName) {
        return this.name = newName;
    }

    public int newAge(int newAge) {
        return this.age = newAge;
    }

    public String newGender(String newGender) {
        return this.gender = newGender;
    }

    public int newStudentID(int newID) {
        return this.StudentID = newID;
    }
}




