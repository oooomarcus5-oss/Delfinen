package datasource;

import domainmodel.ActivityForm;
import domainmodel.CompetitiveMember;
import domainmodel.Member;
import domainmodel.MembershipType;
import domainmodel.SwimDiscipline;
import domainmodel.TrainingResult;
import domainmodel.CompetitionResult;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    private static final String HEADER = "firstName;lastName;birhtday;membershipType;activityForm;paid;disciplines;memberId";
    private String fileName;
    private int skippedLineCount = 0;
    private static final String TRAINING_RESULTS_FILE = "TrainingResults.csv";

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }

    public void saveMembers(ArrayList<Member> members) throws FileNotFoundException {
        PrintStream output = new PrintStream(new File(fileName));
        output.println(HEADER);
        for (Member member : members) {
            output.println(toCsvLine(member));
        }
        output.close();
    }

    private String toCsvLine(Member member) {
        String disciplines = "";
        if (member instanceof CompetitiveMember competitive) {
            ArrayList<String> names = new ArrayList<>();
            for (SwimDiscipline d : competitive.getDisciplines()) {
                names.add(d.name());
            }
            disciplines = String.join(",", names);
        }
        return member.getFirstName() + ";" + member.getLastName() + ";" + member.getBirthday() + ";" + member.getMembershipType() + ";" + member.getActivityForm() + ";" + member.isPaid() + ";" + disciplines + ";" + member.getMemberId();
    }

    private Member parseMember(String line) {
        String[] fields = line.split(";", -1);
        // 5 felter = gammelt format uden betalingsstatus, 6 felter = med betalingsstatus,
        // 7 felter = med betalingsstatus og discipliner
        if (fields.length < 5 || fields.length > 8) {
            return null;
        }
        try {
            String firstName = fields[0];
            String lastName = fields[1];
            LocalDate birthday = LocalDate.parse(fields[2]);
            MembershipType membershipType = MembershipType.valueOf(fields[3]);
            ActivityForm activityForm = ActivityForm.valueOf(fields[4]);
            int memberId = -1;

            if (fields.length == 8) {
                memberId = Integer.parseInt(fields[7]);
            }

            List<SwimDiscipline> disciplines = new ArrayList<>();
            if (fields.length >= 7 && !fields[6].isBlank()) {
                for (String name : fields[6].split(",")) {
                    disciplines.add(parseDiscipline(name.trim()));
                }
            }

            Member member;

            if (activityForm == ActivityForm.COMPETITIVE && !disciplines.isEmpty()) {
                if (memberId > 0) {
                    member = new CompetitiveMember(
                            firstName, lastName, birthday, disciplines, memberId);
                } else {
                    member = new CompetitiveMember(
                            firstName, lastName, birthday, disciplines);
                }
            } else {
                if (memberId > 0) {
                    member = new Member(
                            firstName, lastName, birthday,
                            membershipType, activityForm, memberId);
                } else {
                    member = new Member(
                            firstName, lastName, birthday,
                            membershipType, activityForm);
                }
            }

            if (fields.length >= 6) {
                String paid = fields[5].trim();
                if (!paid.equals("true") && !paid.equals("false")) {
                    return null;
                }
                member.setPaid(Boolean.parseBoolean(paid));
            }
            return member;
        } catch (IllegalArgumentException | DateTimeParseException e) {
            return null;
        }
    }

    // Gamle filer kan indeholde de tidligere danske navne
    private SwimDiscipline parseDiscipline(String text) {
        return switch (text) {
            case "RYGCRAWL" -> SwimDiscipline.BACKSTROKE;
            case "BRYSTSVØMNING" -> SwimDiscipline.BREASTSTROKE;
            default -> SwimDiscipline.valueOf(text);
        };
    }

    public int getSkippedLineCount() {
        return skippedLineCount;
    }

    public ArrayList<Member> loadMembers()
            throws FileNotFoundException {

        ArrayList<Member> members = new ArrayList<>();

        Scanner fileScanner = new Scanner(new File(fileName));

        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();

            Member member = parseMember(line);

            if (member != null) {
                members.add(member);
            } else {
                skippedLineCount++;
            }
        }

        fileScanner.close();

        return members;
    }

    public void saveTrainingResults(ArrayList<Member> members) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(new File(TRAINING_RESULTS_FILE))) {

            output.println("memberId;date;time;discipline");

            for (Member member : members) {

                if (member instanceof CompetitiveMember competitive) {

                    for (TrainingResult result : competitive.getTrainingResults()) {

                        output.println(
                                member.getMemberId() + ";" +
                                        result.getDate() + ";" +
                                        result.getTime() + ";" +
                                        result.getDiscipline()
                        );
                    }
                }
            }
        }

    }

    public void loadTrainingResults(ArrayList<Member> members) throws FileNotFoundException {
        File file = new File(TRAINING_RESULTS_FILE);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] fields = line.split(";", -1);

                if (fields.length != 4) {
                    skippedLineCount++;
                    continue;
                }

                try {
                    int memberId = Integer.parseInt(fields[0]);
                    LocalDate date = LocalDate.parse(fields[1]);
                    int time = Integer.parseInt(fields[2]);
                    SwimDiscipline discipline =
                            parseDiscipline(fields[3]);

                    for (Member member : members) {
                        if (member.getMemberId() == memberId &&
                                member instanceof CompetitiveMember competitive) {

                            TrainingResult result =
                                    new TrainingResult(date, time, discipline);

                            competitive.addTrainingResult(result);
                            break;
                        }
                    }

                } catch (IllegalArgumentException | DateTimeParseException e) {
                    skippedLineCount++;
                }
            }
        }
    }
    private static final String COMPETITION_RESULTS_FILE = "CompetitionResults.csv";

    public void saveCompetitionResults(ArrayList<Member> members) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(new File(COMPETITION_RESULTS_FILE))) {
            output.println("memberId;competitionName;date;discipline;placement;time");
            for (Member member : members) {
                if (member instanceof CompetitiveMember competitive) {
                    for (CompetitionResult result : competitive.getCompetitionResults()) {
                        output.println(
                                member.getMemberId() + ";" +
                                        result.getCompetitionName() + ";" +
                                        result.getDate() + ";" +
                                        result.getDiscipline() + ";" +
                                        result.getPlacement() + ";" +
                                        result.getTime()
                        );
                    }
                }
            }
        }
    }

    public void loadCompetitionResults(ArrayList<Member> members) throws FileNotFoundException {
        File file = new File(COMPETITION_RESULTS_FILE);
        if (!file.exists()) {
            return;
        }
        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] fields = line.split(";", -1);
                if (fields.length != 6) {
                    skippedLineCount++;
                    continue;
                }
                try {
                    int memberId = Integer.parseInt(fields[0]);
                    String competitionName = fields[1];
                    LocalDate date = LocalDate.parse(fields[2]);
                    SwimDiscipline discipline = parseDiscipline(fields[3]);
                    int placement = Integer.parseInt(fields[4]);
                    int time = Integer.parseInt(fields[5]);

                    for (Member member : members) {
                        if (member.getMemberId() == memberId &&
                                member instanceof CompetitiveMember competitive) {
                            CompetitionResult result =
                                    new CompetitionResult(competitionName, date, discipline, placement, time);
                            competitive.addCompetitionResult(result);
                            break;
                        }
                    }
                } catch (IllegalArgumentException | DateTimeParseException e) {
                    skippedLineCount++;
                }
            }
        }
    }


}
