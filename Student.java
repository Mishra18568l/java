 class Student {
    int id ;
    String name;

    public static void main(String[] args) {
        Student sc = new Student();
        System.out.println(sc.id + " " + sc.name);

        Student2 sc2 = new Student2();
        int identity = 4;
        String name2 = "Vikash";
        System.out.println(sc2.identity + " " + sc2.name2);
    }
}
