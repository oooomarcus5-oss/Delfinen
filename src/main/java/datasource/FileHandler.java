package datasource;

import domainmodel.ActivityForm;
import domainmodel.Member;
import domainmodel.MembershipType;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {
    private static final String HEADER = "firstName;lastName;birhtday;membershipType;activityForm;paid";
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
        return member.getFirstName() + ";" + member.getLastName() + ";" + member.getBirthday() + ";" + member.getMembershipType() + ";" + member.getActivityForm() + ";" + member.isPaid();
    }

    private Member parseMember(String line){
        String[] fields = line.split(";", -1);
        // 5 felter = gammelt format uden betalingsstatus, 6 felter = med betalingsstatus
        if(fields.length != 5 && fields.length != 6){
            return null;
        }
        try{
            String firstName = fields[0];
            String lastName = fields[1];
            LocalDate birthday = LocalDate.parse(fields[2]);
            MembershipType membershipType = MembershipType.valueOf(fields[3]);
            ActivityForm activityForm = ActivityForm.valueOf(fields[4]);
            Member member = new Member(firstName, lastName, birthday, membershipType, activityForm);

            if(fields.length == 6){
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
