package domainmodel;

import java.time.LocalDate;

public class TestMemberCollection {
    public static void main(String[] args) {
        MemberCollection mc = new MemberCollection();
        mc.addMember("A", "Test", LocalDate.now().minusYears(17), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        mc.addMember("B", "Test", LocalDate.now().minusYears(18), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        mc.addMember("C", "Test", LocalDate.now().minusYears(59), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        mc.addMember("D", "Test", LocalDate.now().minusYears(60), MembershipType.ACTIVE, ActivityForm.EXERCISER);

        // Antal medlemmer
        check("Antal medlemmer", 4, mc.getMembers().size());

        // Forventet indtægt: 1000 + 1600 + 1600 + 1200
        check("Forventet indtægt", 5400.0, mc.calculateExpectedIncome());

        // Kontingent vises i getInfo
        boolean visKontingent = mc.getMembers().get(0).getInfo().contains("Kontingent");
        check("getInfo indeholder kontingent", true, visKontingent);

        // Betaling for medlem, der findes
        int id = mc.getMembers().get(0).getMemberId();
        check("Betaling for eksisterende medlem", true, mc.registerPayment(id));
        check("Medlemmet er markeret som betalt", true, mc.getMembers().get(0).isPaid());

        // Betaling for medlem, der ikke findes
        check("Betaling for ukendt medlem", false, mc.registerPayment(9999));

        // Fødselsdato i fremtiden skal give fejl
        boolean fejlKastet = false;
        try {
            mc.addMember("E", "Test", LocalDate.now().plusDays(1), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        } catch (IllegalArgumentException e) {
            fejlKastet = true;
        }
        check("Fremtidig fødselsdato afvises", true, fejlKastet);
    }

    private static void check(String navn, Object forventet, Object faktisk) {
        String status = forventet.equals(faktisk) ? "OK   " : "FEJL ";
        System.out.println(status + navn + " (forventet: " + forventet + ", fik: " + faktisk + ")");
    }
}