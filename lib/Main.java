
// import java.util.Scanner;

// public class Main {

//     public static void main(String[] args) throws Exception {
//         System.out.println("(Welcome To Our S.M.S)");
//         StudentMangmentsSystem sms = new StudentMangmentsSystem();
//         Scanner input = new Scanner(System.in);
//         int choise;
//         do {
//             System.out.println("\n(Please, Select Your Choice From the Menu)");
//             System.out.println("\n 1- Add New Student ");
//             System.out.println("\n 2- Add Subject ");
//             System.out.println("\n 3- Display Student Info ");
//             System.out.println("\n 4- Calcuate Student GPA ");
//             System.out.println("\n 5- Display All Students ");
//             System.out.println("\n 6- Remove Student ");
//             System.out.println("\n 7- Remove Subject From Student ");
//             System.out.println("\n 8- Top GPA ");
//             System.out.println("\n 9- Exit ");
//             System.out.print("Enter Your Choice: ");
//             choise = input.nextInt();
//             switch (choise) {
//                 case 1:
//                     System.out.print("Enter Student Id: ");
//                     int id = input.nextInt();
//                     input.nextLine();
//                     System.out.print("Enter Student Name: ");
//                     String name = input.nextLine().trim();
//                     if (name.isEmpty()) {
//                         System.out.println("(Erorr...!!,Name Cannot Be Empty.. )");
//                         break;
//                     }
//                     System.out.print("Enter Student Major: ");
//                     String major = input.nextLine().trim();
//                     if (major.isEmpty()) {
//                         System.out.println("(Erorr...!!,Major Cannot Be Empty.. )");
//                         break;
//                     }
//                     sms.addNewStudent(new Student(id, name, major));
//                     System.out.println("Student Added Successfuly ");
//                     break;
//                 case 2:
//                     System.out.print("Enter Student Id: ");
//                     int sid = input.nextInt();
//                     input.nextLine();
//                     System.out.print("Enter Subject Name: ");
//                     String sname = input.nextLine().trim();
//                     if (sname.isEmpty()) {
//                         System.out.println("(Erorr...!!,Name Cannot Be Empty.. )");
//                         break;
//                     }
//                     System.out.print("Enter Subject Credit Hours: ");
//                     int credithours = input.nextInt();
//                     System.out.print("Enter Subject Grade: ");
//                     double sGrade = input.nextDouble();
//                     sms.addSubjectToStudents(sid, new Subject(sname, credithours, sGrade));
//                     System.out.println("(Subject Added Successfuly.. )");
//                     break;
//                 case 3:
//                     System.out.print("Enter Student Id: ");
//                     int did = input.nextInt();
//                     Student s = sms.searchAboStudent(did);
//                     s.DisplayStudentInfo();
//                     System.out.println("(info Displayed Successfuly).");
//                     break;
//                 case 4:
//                     System.out.print("Enter Student Id: ");
//                     int gid = input.nextInt();
//                     Student student2 = sms.searchAboStudent(gid);
//                     double gpa = student2.calcuateGPA();
//                     System.out.println(".GPA = " + gpa);
//                     System.out.println(".(info Displayed Successfuly)");
//                     break;
//                 case 5:
//                     sms.DisplayAllStudentsInfo();
//                     break;
//                 case 6:
//                     System.out.print("Enter Student Id: ");
//                     int Student_id = input.nextInt();
//                     sms.removeStudent(Student_id);
//                     break;
//                 case 7:
//                     System.out.print("Enter Student Id: ");
//                     int S_id = input.nextInt();
//                     input.nextLine();
//                     System.out.print("Enter Subject Name: ");
//                     String Sub_name = input.nextLine();
//                     Student S = sms.searchAboStudent(S_id);
//                     sms.removeSubjectFromStudent(S_id, Sub_name);
//                     break;
//                 case 8:
//                     Student top = sms.getTopStudent();
//                     top.DisplayStudentInfo();
//                     break;
//                 case 9:
//                     System.out.println("(System Exiting........... )");
//                     break;
//                 default:
//                     System.out.println("(choise Not FOUND... )");
//                     throw new AssertionError();
//             }
//         } while (choise != 9);
//         input.close();
//     }

// }
