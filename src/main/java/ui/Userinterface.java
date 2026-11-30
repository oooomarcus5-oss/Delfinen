package ui;

import domainmodel.*;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Userinterface {
    Scanner scanner = new Scanner(System.in);
    Controller controller = new Controller();


    public void start() {
        loadMembers();
        boolean running = true;
        while (running) {
            System.out.println("\n1. Opret nyt medlem");
            System.out.println("5. Se medlemsoversigt");
            System.out.println("7. Se forventet kontingentindtægt");
            System.out.println("8. Registrer kontingentbetaling");
            System.out.println("9. Se medlemmer i restance");
            System.out.println("0. Afslut");

            int choice = readInt("Vælg: ");
            switch (choice) {
                case 1 -> addMember();
                case 5 -> showMember();
                case 7 -> showExpectedIncome();
                case 8 -> registerPayment();
                case 9 -> showUnpaidMembers();
                case 0 -> running = false;
                default -> System.out.println("Ukendt valg, vælg igen.");
            }
        }
        saveMembers();
    }

    private void showExpectedIncome() {
        double total = controller.calculateExpectedIncome();
        System.out.println("Forventet kontingentindtægt: " + total + " kr.");
    }
    private void showMember() {
        ArrayList<Member> members = controller.getMembers();

        if (members.isEmpty()) {
            System.out.println("Der er ingen medlemmer endnu.");
            return;
        }

        for (Member member : members) {
            System.out.println(member.getInfo());
        }
    }
    private void showUnpaidMembers(){
        ArrayList<Member> unpaidMembers = controller.getUnpaidMembers();
        if (unpaidMembers.isEmpty()){
            System.out.println("Der er ingen medlemmer der mangler at betale kontingent");
            return;
        }
        for (Member member: unpaidMembers){
            System.out.println("Nr: " + member.getMemberId() + " " + member.getName() + " Kr." + member.getAnnualFee());
        }
    }
    private void registerPayment() {
        int memberId = readInt("Indtast medlemsnummer: ");

        if (controller.registerPayment(memberId)) {
            System.out.println("Betaling registreret for medlem " + memberId + ".");
        } else {
            System.out.println("Fejl: medlemsnummer " + memberId + " findes ikke.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\" er ikke et helt tal. Prøv igen.");
            }
        }
    }

    private void addMember() {
        System.out.println("Indtast fornavn: ");
        String firstName = scanner.nextLine();

        System.out.println("Indtast efternavn: ");
        String lastName = scanner.nextLine();

        try {
            System.out.println("Indtast fødselsdato (yyyy-mm-dd): ");
            LocalDate birthday = LocalDate.parse(scanner.nextLine());
            MembershipType membershipType = readMembershipType();
            ActivityForm activityForm = readActivityForm(membershipType);

            controller.addMember(firstName, lastName, birthday, membershipType, activityForm);
            System.out.println("Medlem oprettet.");
        } catch (DateTimeParseException e) {
            System.out.println("Fejl: Fødselsdatoen har et ugyldigt format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    private MembershipType readMembershipType() {
        while (true) {
            int choice = readInt("Vælg medlemskab (1 = Aktivt, 2 = Passivt): ");
            if (choice == 1) {
                return MembershipType.ACTIVE;
            } else if (choice == 2) {
                return MembershipType.PASSIVE;
            }
            System.out.println("Ugyldigt valg. Prøv igen.");
        }
    }

    private ActivityForm readActivityForm(MembershipType type) {
        if (type == MembershipType.PASSIVE) {
            return ActivityForm.NONE;
        }
        while (true) {
            int choice = readInt("Vælg Aktivitets niveau (1= motionist, 2 = Konkurrencesvømmer): ");
            if (choice == 1) {
                return ActivityForm.EXERCISER;
            } else if (choice == 2) {
                return ActivityForm.COMPETITIVE;
            }
            System.out.println("Ugyldigt valg. Prøv igen.");
        }
    }
    private void loadMembers(){
        try{
            int count = controller.loadMembers();
            System.out.println(count + " medlemmer er indlæst");
            int skipped = controller.getSkippedLineCount();
            if(skipped > 0){
                System.out.println("Advarsel: " + skipped + " linje(r) i filen kunne ikke læses og er sprunget over.");
            }
        } catch(FileNotFoundException e){
            System.out.println("Der er ingen gemt medlemmer endnu - du starter med en tom samling");
        }
    }
    private void saveMembers() {
        try {
            if (controller.saveMembersIfChanged()) {
                System.out.println("Medlemmer er gemt.");
            } else {
                System.out.println("Ingen ændringer at gemme.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fejl: filen kunne ikke gemmes.");
        }
    }
}

