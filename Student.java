public class Student {
        // attribut
        String name;
        int age;
        int grade;
        //constracteur

        public Student(String name, int age, int grade) {

            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        void affichestudent() {
            System.out.println("nom:" + name);
            System.out.println("age:" + age);
            System.out.println("grade:" + grade);

        }

        public static void main(String[] args) {
            Student student = new Student("nouhayla", 24, 18);
            student.affichestudent();

        }
    }
