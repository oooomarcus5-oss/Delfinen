package ui;

import domainmodel.CompetitiveMember;
import domainmodel.Member;
import domainmodel.MemberCollection;
import domainmodel.Svømmedisciplin;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Userinterface {
    Scanner scanner = new Scanner(System.in);
    MemberCollection memberCollection = new MemberCollection();

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n1. Opret nyt medlem");
            System.out.println("2. Se alle medlemmer (med kontingent)");
            System.out.println("3. Se konkurrencesvømmere (træner)");
            System.out.println("7. Se forventet kontingentindtægt");
            System.out.println("8. Registrer kontingentbetaling");
            System.out.println("0. Afslut");

            int choice = readInt("Vælg: ");
            switch (choice) {
                case 1 -> addMember();
                case 2 -> showMembers();
                case 3 -> showCompetitiveMembers();
                case 7 -> showExpectedIncome();
                case 8 -> registerPayment();
                case 0 -> running = false;
                default -> System.out.println("Ukendt valg, vælg igen.");
            }
        }
    }

    private void showMembers() {
        for (Member m : memberCollection.getMembers()) {
            System.out.println(m.getInfo());
        }
    }

    private void showCompetitiveMembers() {
        for (Member m : memberCollection.getMembers()) {
            if (m instanceof CompetitiveMember) {
                System.out.println(m.getInfo());
            }
        }
    }

    private void showExpectedIncome() {
        double total = memberCollection.calculateExpectedIncome();
        System.out.println("Forventet kontingentindtægt: " + total + " kr.");
    }

    private void registerPayment() {
        int memberId = readInt("Indtast medlemsnummer: ");
        if (memberCollection.registerPayment(memberId)) {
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

    private List<Svømmedisciplin> readDisciplines() {
        List<Svømmedisciplin> chosen = new ArrayList<>();
        Svømmedisciplin[] all = Svømmedisciplin.values();

        while (chosen.isEmpty()) {
            System.out.println("Vælg discipliner (numre adskilt af komma, fx 1,3):");
            for (int i = 0; i < all.length; i++) {
                System.out.println((i + 1) + ". " + all[i]);
            }
            String input = scanner.nextLine();
            for (String part : input.split(",")) {
                try {
                    int nr = Integer.parseInt(part.trim());
                    if (nr >= 1 && nr <= all.length) {
                        if (!chosen.contains(all[nr - 1])) {
                            chosen.add(all[nr - 1]);
                        }
                    } else {
                        System.out.println(nr + " er ikke et gyldigt valg.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("\"" + part.trim() + "\" er ikke et tal.");
                }
            }
            if (chosen.isEmpty()) {
                System.out.println("Fejl: En konkurrencesvømmer skal have mindst én disciplin.");
            }
        }
        return chosen;
    }

    private void addMember() {
        System.out.println("Indtast fornavn: ");
        String firstName = scanner.nextLine();

        System.out.println("Indtast efternavn: ");
        String lastName = scanner.nextLine();

        try {
            System.out.println("Indtast fødselsdato (yyyy-mm-dd): ");
            LocalDate birthday = LocalDate.parse(scanner.nextLine());

            System.out.println("Er medlemmet konkurrencesvømmer? (ja/nej): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("ja")) {
                List<Svømmedisciplin> disciplines = readDisciplines();
                memberCollection.addCompetitiveMember(firstName, lastName, birthday, disciplines);
            } else {
                memberCollection.addMember(firstName, lastName, birthday);
            }
            System.out.println("Medlem oprettet.");
        } catch (DateTimeParseException e) {
            System.out.println("Fejl: Fødselsdatoen har et ugyldigt format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }
}