package examly;

import examly.entity.Member;
import examly.service.MemberDAO;
import examly.service.MemberDAOImpl;

import examly.entity.Trainer;
import examly.service.TrainerDAO;
import examly.service.TrainerDAOImpl;

import examly.entity.WorkoutPlan;
import examly.service.WorkoutPlanDAO;
import examly.service.WorkoutPlanDAOImpl;

import examly.entity.Equipment;
import examly.service.EquipmentDAO;
import examly.service.EquipmentDAOImpl;

import examly.entity.Membership;
import examly.service.MembershipDAO;
import examly.service.MembershipDAOImpl;

import examly.exceptions.MemberAlreadyExistsException;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private MemberDAO dao = new MemberDAOImpl();
    private TrainerDAO tdao = new TrainerDAOImpl();
    private WorkoutPlanDAO wdao = new WorkoutPlanDAOImpl();
    private EquipmentDAO edao = new EquipmentDAOImpl();
    private MembershipDAO mdao = new MembershipDAOImpl();

    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n------ Gym Management System ------");
            System.out.println("1. Add Member");
            System.out.println("2. View Member by ID");
            System.out.println("3. View All Members");
            System.out.println("4. Update Member");
            System.out.println("5. Delete Member");

            System.out.println("6. Add Trainer");

            System.out.println("11. Add Workout Plan");
            System.out.println("12. View Workout Plans by Member");
            System.out.println("13. View Workout Plans by Trainer");
            System.out.println("14. Delete Workout Plan");

            System.out.println("15. Add Equipment");
            System.out.println("16. View All Equipment");
            System.out.println("17. Update Equipment");
            System.out.println("18. Delete Equipment");

            System.out.println("19. Add Membership");
            System.out.println("20. View All Memberships");
            System.out.println("21. View Active Members");
            System.out.println("22. View Expired Members");

            System.out.println("23. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addMember(); break;
                case 2: viewById(); break;
                case 3: viewAll(); break;
                case 4: updateMember(); break;
                case 5: deleteMember(); break;

                case 6: addTrainer(); break;

                case 11: addWorkoutPlan(); break;
                case 12: viewWorkoutPlansByMember(); break;
                case 13: viewWorkoutPlansByTrainer(); break;
                case 14: deleteWorkoutPlan(); break;

                case 15: addEquipment(); break;
                case 16: viewAllEquipment(); break;
                case 17: updateEquipment(); break;
                case 18: deleteEquipment(); break;

                case 19: addMembership(); break;
                case 20: viewAllMemberships(); break;
                case 21: viewActiveMembers(); break;
                case 22: viewExpiredMembers(); break;

                case 23: System.exit(0);

                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- MEMBER METHODS ----------------

    private void addMember() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Membership Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Trainer ID: ");
        int tid = sc.nextInt();

        Member m = new Member(id, name, age, type, tid);

        try {
            boolean result = dao.addMember(m);
            System.out.println(result ? "Member Added!" : "Failed!");
        } catch (MemberAlreadyExistsException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
    }

    private void viewById() {
        System.out.print("Enter Member ID: ");
        Member m = dao.getMemberById(sc.nextInt());
        System.out.println(m != null ? m : "Not Found!");
    }

    private void viewAll() {
        List<Member> list = dao.getAllMembers();
        list.forEach(System.out::println);
    }

    private void updateMember() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Member m = dao.getMemberById(id);
        if (m == null) {
            System.out.println("Not Found!");
            return;
        }

        System.out.print("New Name: ");
        m.setName(sc.nextLine());

        System.out.print("New Age: ");
        m.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("New Membership Type: ");
        m.setMembershipType(sc.nextLine());

        System.out.println(dao.updateMember(m) ? "Updated!" : "Failed!");
    }

    private void deleteMember() {
        System.out.print("ID to delete: ");
        System.out.println(dao.deleteMember(sc.nextInt()) ? "Deleted!" : "Failed!");
    }

    // ---------------- TRAINER METHODS ----------------

    private void addTrainer() {
        System.out.print("Enter Trainer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Trainer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Experience: ");
        int exp = sc.nextInt();

        Trainer t = new Trainer(id, name, exp);
        System.out.println(tdao.addTrainer(t) ? "Trainer Added!" : "Failed!");
    }

    // ---------------- WORKOUT PLAN METHODS ----------------

    private void addWorkoutPlan() {
        System.out.print("Enter Member ID: ");
        int mid = sc.nextInt();
        System.out.print("Enter Trainer ID: ");
        int tid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Plan Name: ");
        String pname = sc.nextLine();

        System.out.print("Enter Duration: ");
        int dur = sc.nextInt();
        sc.nextLine();

        WorkoutPlan wp = new WorkoutPlan(mid, tid, pname, dur);
        System.out.println(wdao.addWorkoutPlan(wp) ? "Workout Plan Added!" : "Failed!");
    }

    private void viewWorkoutPlansByMember() {
        System.out.print("Enter Member ID: ");
        List<WorkoutPlan> list = wdao.getPlansByMember(sc.nextInt());
        list.forEach(System.out::println);
    }

    private void viewWorkoutPlansByTrainer() {
        System.out.print("Enter Trainer ID: ");
        List<WorkoutPlan> list = wdao.getPlansByTrainer(sc.nextInt());
        list.forEach(System.out::println);
    }

    private void deleteWorkoutPlan() {
        System.out.print("Enter Plan ID: ");
        System.out.println(wdao.deleteWorkoutPlan(sc.nextInt()) ? "Deleted!" : "Failed!");
    }

    // ---------------- EQUIPMENT METHODS ----------------

    private void addEquipment() {
        sc.nextLine();
        System.out.print("Enter Equipment Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        Equipment e = new Equipment(0, name, type, qty, status);
        System.out.println(edao.addEquipment(e) ? "Equipment Added!" : "Failed!");
    }

    private void viewAllEquipment() {
        List<Equipment> list = edao.getAllEquipment();
        list.forEach(System.out::println);
    }

    private void updateEquipment() {
        System.out.print("Enter Equipment ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Equipment e = edao.getEquipmentById(id);
        if (e == null) {
            System.out.println("Not Found!");
            return;
        }

        System.out.print("New Name: ");
        e.setName(sc.nextLine());

        System.out.print("New Type: ");
        e.setType(sc.nextLine());

        System.out.print("New Quantity: ");
        e.setQuantity(sc.nextInt());
        sc.nextLine();

        System.out.print("New Status: ");
        e.setStatus(sc.nextLine());

        System.out.println(edao.updateEquipment(e) ? "Updated!" : "Failed!");
    }

    private void deleteEquipment() {
        System.out.print("Enter Equipment ID: ");
        System.out.println(edao.deleteEquipment(sc.nextInt()) ? "Deleted!" : "Failed!");
    }

    // ---------------- MEMBERSHIP METHODS ----------------

    private void addMembership() {
        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();

        System.out.print("Enter Trainer ID: ");
        int trainerId = sc.nextInt();

        System.out.print("Enter Plan ID: ");
        int planId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Start Date (YYYY-MM-DD): ");
        Date sdate = Date.valueOf(sc.nextLine());

        System.out.print("Enter End Date (YYYY-MM-DD): ");
        Date edate = Date.valueOf(sc.nextLine());

        Membership m = new Membership(0, memberId, trainerId, planId, sdate, edate);

        System.out.println(mdao.addMembership(m) ? "Membership Added!" : "Failed!");
    }

    private void viewAllMemberships() {
        List<Membership> list = mdao.getAllMemberships();
        list.forEach(System.out::println);
    }

    private void viewActiveMembers() {
        List<Member> list = mdao.getActiveMembers();
        System.out.println("\n--- ACTIVE MEMBERS ---");
        list.forEach(System.out::println);
    }

    private void viewExpiredMembers() {
        List<Member> list = mdao.getExpiredMembers();
        System.out.println("\n--- EXPIRED MEMBERS ---");
        list.forEach(System.out::println);
    }
}
