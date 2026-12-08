package ui;

import domainmodel.*;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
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
            System.out.println("6. Se junior- eller seniorholdet");
            System.out.println("7. Se forventet kontingentindtægt");
            System.out.println("8. Registrer kontingentbetaling");
            System.out.println("9. Se medlemmer i restance");
            System.out.println("10. Registrer træningsresultat");
            System.out.println("11. Vis personlige rekorder (træning)");
            System.out.println("12. Registrer stævneresultat");
            System.out.println("13. Vis svømmers stævneresultater");
            System.out.println("14. Se top 5-svømmere i en disciplin");
            System.out.println("15. Se svømmers resultater");
            System.out.println("0. Afslut");

            int choice = readInt("Vælg: ");
            switch (choice) {
                case 1 -> addMember();
                case 5 -> showMember();
                case 6 -> showTeams();
                case 7 -> showExpectedIncome();
                case 8 -> registerPayment();
                case 9 -> showUnpaidMembers();
                case 10 -> registerTrainingResult();
                case 11 -> showTrainingResult();
                case 12 -> registerCompetitionResult();
                case 13 -> showCompetitionResults();
                case 15 -> showSwimmerResults();
                case 14 -> showTop5();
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

    private void showUnpaidMembers() {
        ArrayList<Member> unpaidMembers = controller.getUnpaidMembers();
        if (unpaidMembers.isEmpty()) {
            System.out.println("Der er ingen medlemmer der mangler at betale kontingent");
            return;
        }
        for (Member member : unpaidMembers) {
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

            if (activityForm == ActivityForm.COMPETITIVE) {
                List<SwimDiscipline> disciplines = readDisciplines();
                controller.addCompetitiveMember(firstName, lastName, birthday, disciplines);
            } else {
                controller.addMember(firstName, lastName, birthday, membershipType, activityForm);
            }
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

    private List<SwimDiscipline> readDisciplines() {
        SwimDiscipline[] all = SwimDiscipline.values();
        while (true) {
            System.out.println("Vælg discipliner (mindst én):");
            for (int i = 0; i < all.length; i++) {
                System.out.println((i + 1) + ". " + all[i]);
            }
            System.out.print("Indtast numre adskilt af komma (fx 1,3): ");
            String input = scanner.nextLine().trim();

            List<SwimDiscipline> chosen = new ArrayList<>();
            boolean valid = !input.isEmpty();
            for (String part : input.split(",")) {
                if (!valid) {
                    break;
                }
                try {
                    int number = Integer.parseInt(part.trim());
                    if (number < 1 || number > all.length) {
                        valid = false;
                    } else if (!chosen.contains(all[number - 1])) {
                        chosen.add(all[number - 1]);
                    }
                } catch (NumberFormatException e) {
                    valid = false;
                }
            }

            if (valid && !chosen.isEmpty()) {
                return chosen;
            }
            System.out.println("Ugyldigt valg. Der skal vælges mindst én disciplin mellem 1 og " + all.length + ".");
        }
    }

    private void showTeams() {
        ArrayList<CompetitiveMember> juniorMembers = controller.getJuniorMembers();
        ArrayList<CompetitiveMember> seniorMembers = controller.getSeniorMembers();
        int choice = readInt("Se Junior- eller Seniorholdet (1 for junior, 2 for senior)");
        if (choice == 1) {
            showTeam(juniorMembers);
        } else if (choice == 2) {
            showTeam(seniorMembers);
        } else System.out.println("Ugyldigt svar: Skriv enten 1 eller 2");
    }

    private void showTeam(ArrayList<CompetitiveMember> team) {
        if (team.isEmpty()) {
            System.out.println("Der er i øjeblikket ikke nogle medlemmer på listen endnu");
            return;
        }
        for (CompetitiveMember member : team) {
            System.out.println(member.getName() + ": " + member.getDisciplines());
        }
    }

    private void loadMembers() {
        try {
            int count = controller.loadMembers();
            System.out.println(count + " medlemmer er indlæst");
            int skipped = controller.getSkippedLineCount();
            if (skipped > 0) {
                System.out.println("Advarsel: " + skipped + " linje(r) i filen kunne ikke læses og er sprunget over.");
            }
        } catch (FileNotFoundException e) {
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

    private SwimDiscipline readDiscipline() {
        SwimDiscipline[] all = SwimDiscipline.values();
        while (true) {
            System.out.println("Vælg en discipline:");
            for (int i = 0; i < all.length; i++) {
                System.out.println((i + 1) + ". " + all[i]);
            }
            int input = readInt("Indtast nummer: ");
            if (input >= 1 && input <= all.length) {
                return all[input - 1];
            }
            System.out.println("Indtast et korrekt nummer");
        }
    }
    private void registerTrainingResult(){
        try{
            int memberId = readInt("Indtast medlemId: ");
            System.out.println("Indtast dato (yyyy-mm-dd): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());
            int time = readInt("Indtast en tid i hundrededele af et sekund: ");
            SwimDiscipline disciplin = readDiscipline();
            TrainingResult result = new TrainingResult(date, time, disciplin);
            boolean newBest = controller.registerTrainingResult(memberId, result);
            if (newBest) {
                System.out.println("Træningstid registreret - ny bedste tid i " + disciplin + "!");
            } else {
                System.out.println("Træningstid registreret, men den er ikke bedre end den bedste tid ("
                        + controller.getPersonalBest(memberId, disciplin) + ").");
            }
        }
        catch(DateTimeParseException e){
            System.out.println("Fejl: Datoen har et ugyldigt format.");
        }
        catch(IllegalArgumentException e){
            System.out.println("Registrering afvist: " + e.getMessage());
        }
    }
    public void showTrainingResult(){
        for (CompetitiveMember member : controller.getCompetitiveMembersWithResults()) {

            System.out.println("\nPersonlige rekorder for: " +
                    member.getFirstName() + " " + member.getLastName());

            for (SwimDiscipline discipline : member.getDisciplines()) {

                Integer bestTime = member.getPersonalBest(discipline);

                if (bestTime != null) {
                    System.out.println(discipline + ": " + bestTime);
                }
            }
        }
    }

    private void registerCompetitionResult() {
        try {
            int memberId = readInt("Indtast medlemsnummer: ");
            System.out.println("Indtast stævnets navn: ");
            String competitionName = scanner.nextLine().trim();
            System.out.println("Indtast dato (yyyy-mm-dd): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());
            SwimDiscipline discipline = readDiscipline();
            int placement = readInt("Indtast placering: ");
            int time = readInt("Indtast tid i hundrededele af et sekund (fx 6532 = 1:05,32): ");
            CompetitionResult result = new CompetitionResult(competitionName, date, discipline, placement, time);
            controller.registerCompetitionResult(memberId, result);
            System.out.println("Stævneresultat registreret.");
        } catch (DateTimeParseException e) {
            System.out.println("Fejl: Datoen har et ugyldigt format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Registrering afvist: " + e.getMessage());
        }
    }

    private void showCompetitionResults() {
        int memberId = readInt("Indtast medlemsnummer: ");
        try {
            List<CompetitionResult> results = controller.getCompetitionResults(memberId);
            if (results.isEmpty()) {
                System.out.println("Svømmeren har ingen stævneresultater endnu.");
                return;
            }
            System.out.println("Stævneresultater for medlem " + memberId + ":");
            for (CompetitionResult result : results) {
                System.out.println(result);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }
    private void showSwimmerResults() {
        int memberId = readInt("Indtast svømmerens medlemsnummer: ");
        try {
            CompetitiveMember svømmer = controller.findCompetitiveMember(memberId);

            System.out.println("\nResultater for " + svømmer.getName());

            System.out.println("\nBedste træningstider:");
            for (SwimDiscipline discipline : svømmer.getDisciplines()) {
                TrainingResult best = svømmer.getBestTrainingResult(discipline);
                if (best == null) {
                    System.out.println("  " + discipline + ": ingen træningstid registreret");
                } else {
                    System.out.println("  " + discipline + ": " + best.getTime() + " (" + best.getDate() + ")");
                }
            }

            System.out.println("\nStævneresultater:");
            List<CompetitionResult> results = svømmer.getCompetitionResults();
            if (results.isEmpty()) {
                System.out.println("  Ingen stævneresultater registreret.");
            } else {
                for (CompetitionResult result : results) {
                    System.out.println("  " + result);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    private void showTop5() {
        SwimDiscipline discipline = readDiscipline();
        System.out.println("\nTop 5 juniorer - " + discipline + ":");
        printTopList(controller.getTop5Juniors(discipline), discipline);
        System.out.println("\nTop 5 seniorer - " + discipline + ":");
        printTopList(controller.getTop5Seniors(discipline), discipline);
    }

    private void printTopList(List<CompetitiveMember> topList, SwimDiscipline discipline) {
        if (topList.isEmpty()) {
            System.out.println("Ingen svømmere med en registreret træningstid.");
            return;
        }
        int place = 1;
        for (CompetitiveMember member : topList) {
            TrainingResult best = member.getBestTrainingResult(discipline);
            System.out.println(place + ". " + member.getName()
                    + " - Tid: " + best.getTime()
                    + " - Dato: " + best.getDate());
            place++;
        }
    }
}
