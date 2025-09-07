enum Designation{
    Student, Teacher, Principal, Clerk;
}
class Esol{
    public static void main(String[] args) {
        System.out.println(Designation.Student);
        Designation x = Designation.Principal;
        switch (x) {
            case Student:
                System.out.println("Desg Student");
                break;
            case Teacher:
                System.out.println("Desg Teacher");
                break;
            case Principal:
                System.out.println("Desg Principal");
                break;
            default:
                System.out.println("Wrong Desg");
                break;
        }
    }
}