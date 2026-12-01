package datasource;

import domainmodel.ActivityForm;
import domainmodel.CompetitiveMember;
import domainmodel.Member;
import domainmodel.MembershipType;
import domainmodel.Svømmedisciplin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    private static final String HEADER = "firstName;lastName;birhtday;membershipType;activityForm;paid;disciplines";
    private String fileName;
    private int skippedLineCount = 0;

    public FileHandler(String fileName){
        this.fileName = fileName;
    }

    public void saveMembers(ArrayList<Member> members) throws FileNotFoundException {
        PrintStream output = new PrintStream(new File(fileName));
        output.println(HEADER);
        for(Member member : members){
            output.println(toCsvLine(member));
        }
        output.close();
    }

    private String toCsvLine(Member member){
        String disciplines = "";
        if(member instanceof CompetitiveMember competitive){
            ArrayList<String> names = new ArrayList<>();
            for(Svømmedisciplin d : competitive.getDisciplines()){
                names.add(d.name());
            }
            disciplines = String.join(",", names);
        }
        return member.getFirstName() + ";" + member.getLastName() + ";" + member.getBirthday() + ";" + member.getMembershipType() + ";" + member.getActivityForm() + ";" + member.isPaid() + ";" + disciplines;
    }

    private Member parseMember(String line){
        String[] fields = line.split(";", -1);
        // 5 felter = gammelt format uden betalingsstatus, 6 felter = med betalingsstatus,
        // 7 felter = med betalingsstatus og discipliner
        if(fields.length < 5 || fields.length > 7){
            return null;
        }
        try{
            String firstName = fields[0];
            String lastName = fields[1];
            LocalDate birthday = LocalDate.parse(fields[2]);
            MembershipType membershipType = MembershipType.valueOf(fields[3]);
            ActivityForm activityForm = ActivityForm.valueOf(fields[4]);

            List<Svømmedisciplin> disciplines = new ArrayList<>();
            if(fields.length == 7 && !fields[6].isBlank()){
                for(String name : fields[6].split(",")){
                    disciplines.add(Svømmedisciplin.valueOf(name.trim()));
                }
            }

            Member member;
            if(activityForm == ActivityForm.COMPETITIVE && !disciplines.isEmpty()){
                member = new CompetitiveMember(firstName, lastName, birthday, disciplines);
            } else {
                // Ældre filer kan have konkurrencesvømmere uden discipliner - de indlæses som almindelige medlemmer
                member = new Member(firstName, lastName, birthday, membershipType, activityForm);
            }

            if(fields.length >= 6){
                String paid = fields[5].trim();
                if(!paid.equals("true") && !paid.equals("false")){
                    return null;
                }
                member.setPaid(Boolean.parseBoolean(paid));
            }
            return member;
        }
        catch(IllegalArgumentException | DateTimeParseException e){
            return null;
        }
    }
    public int getSkippedLineCount(){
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





}
