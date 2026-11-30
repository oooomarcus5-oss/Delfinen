package domainmodel;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MemberCollection {
    private ArrayList<Member> members;

    public MemberCollection() {
        members = new ArrayList<>();
    }

    public void addMember(String firstName, String lastName, LocalDate birthday,
                          MembershipType membershipType, ActivityForm activityForm) {
        Member member = new Member(firstName, lastName, birthday, membershipType, activityForm);
        members.add(member);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public ArrayList<Member> getUnpaidMembers() {
        ArrayList<Member> unpaid = new ArrayList<>();
        for (Member m : members) {
            if (!m.isPaid()) {
                unpaid.add(m);
            }
        }
        return unpaid;
    }

    public void addCompetitiveMember(String firstName, String lastName, LocalDate birthday,
                                     List<Svømmedisciplin> disciplines) {
        CompetitiveMember member = new CompetitiveMember(firstName, lastName, birthday, disciplines);
        members.add(member);
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public double calculateExpectedIncome() {
        double sum = 0;
        for (Member m : members) {
            sum += m.getAnnualFee();
        }
        return sum;
    }

    public boolean registerPayment(int memberId) {
        for (Member m : members) {
            if (m.getMemberId() == memberId) {
                m.setPaid(true);
                return true;
            }
        }
        return false;
    }
    public boolean loadPaymentStatus(String fileName) {
        try {
            Scanner fileScanner = new Scanner(new File(fileName));

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(";");

                try {
                    int memberId = Integer.parseInt(parts[0].trim());
                    boolean paid = Boolean.parseBoolean(parts[1].trim());

                    for (Member m : members) {
                        if (m.getMemberId() == memberId) {
                            m.setPaid(paid);
                        }
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                }
            }

            fileScanner.close();
            return true;

        } catch (FileNotFoundException e) {
            return false;
        }
    }
}