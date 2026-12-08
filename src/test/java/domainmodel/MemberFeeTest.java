package domainmodel;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MemberFeeTest {

    private static final LocalDate TODAY = LocalDate.now();

    private Member activeMember(LocalDate birthday) {
        return new Member("Test", "Person", birthday, MembershipType.ACTIVE, ActivityForm.EXERCISER);
    }

    private Member passiveMember(LocalDate birthday) {
        return new Member("Test", "Person", birthday, MembershipType.PASSIVE, ActivityForm.NONE);
    }

    // De fire takster

    @Test
    void juniorPaysJuniorRate() {
        assertEquals(1000, activeMember(TODAY.minusYears(10)).getAnnualFee());
    }

    @Test
    void seniorPaysSeniorRate() {
        assertEquals(1600, activeMember(TODAY.minusYears(30)).getAnnualFee());
    }

    @Test
    void seniorOver60GetsDiscount() {
        assertEquals(1200, activeMember(TODAY.minusYears(70)).getAnnualFee());
    }

    @Test
    void passiveMemberPaysPassiveRate() {
        assertEquals(500, passiveMember(TODAY.minusYears(30)).getAnnualFee());
    }

    // Grænsen ved 18 år

    @Test
    void dayBefore18thBirthdayIsJunior() {
        Member member = activeMember(TODAY.minusYears(18).plusDays(1));
        assertEquals(17, member.getAge(TODAY));
        assertEquals(1000, member.getAnnualFee());
    }

    @Test
    void on18thBirthdayIsSenior() {
        Member member = activeMember(TODAY.minusYears(18));
        assertEquals(18, member.getAge(TODAY));
        assertEquals(1600, member.getAnnualFee());
    }

    // Grænsen ved 60 år

    @Test
    void dayBefore60thBirthdayPaysFullSeniorRate() {
        Member member = activeMember(TODAY.minusYears(60).plusDays(1));
        assertEquals(59, member.getAge(TODAY));
        assertEquals(1600, member.getAnnualFee());
    }

    @Test
    void on60thBirthdayGetsDiscount() {
        Member member = activeMember(TODAY.minusYears(60));
        assertEquals(60, member.getAge(TODAY));
        assertEquals(1200, member.getAnnualFee());
    }

    // Passive betaler det samme uanset alder

    @Test
    void passiveJuniorAndSeniorOver60PayPassiveRate() {
        assertEquals(500, passiveMember(TODAY.minusYears(10)).getAnnualFee());
        assertEquals(500, passiveMember(TODAY.minusYears(70)).getAnnualFee());
    }
}
