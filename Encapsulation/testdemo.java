package Encapsulation;

class Student1 {
    private int rollNo;
    private String name;

    public void setData(int r, String n) {
        rollNo = r;
        name = n;
    }

    public void display() {
        System.out.println(rollNo);
        System.out.println(name);
    }
}

class testdemo {
    public static void main(String[] args) {
        Student1 s = new Student1();
        s.setData(1, "Ram");
        s.display();
    }
}