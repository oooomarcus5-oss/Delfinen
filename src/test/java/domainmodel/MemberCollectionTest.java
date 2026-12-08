package domainmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemberCollectionTest {

    private static final LocalDate TODAY = LocalDate.now();
    private MemberCollection collection;

    @BeforeEach
    void setUp() {
        collection = new MemberCollection();
        collection.addMember("A", "Junior", TODAY.minusYears(17), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        collection.addMember("B", "Senior", TODAY.minusYears(18), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        collection.addMember("C", "Senior", TODAY.minusYears(59), MembershipType.ACTIVE, ActivityForm.EXERCISER);
        collection.addMember("D", "Pensionist", TODAY.minusYears(60), MembershipType.ACTIVE, ActivityForm.EXERCISER);
    }

    @Test
    void expectedIncomeIsSumOfAllFees() {
        assertEquals(1000 + 1600 + 1600 + 1200, collection.calculateExpectedIncome());
    }

    @Test
    void membersGetUniqueMemberIds() {
        long distinctIds = collection.getMembers().stream().map(Member::getMemberId).distinct().count();
        assertEquals(collection.getMembers().size(), distinctIds);
    }

    @Test
    void registerPaymentRemovesMemberFromUnpaidList() {
        int id = collection.getMembers().get(0).getMemberId();

        assertTrue(collection.registerPayment(id));
        assertTrue(collection.getMembers().get(0).isPaid());
        assertEquals(3, collection.getUnpaidMembers().size());
    }

    @Test
    void registerPaymentForUnknownMemberFails() {
        assertFalse(collection.registerPayment(-1));
    }

    @Test
    void birthdayInFutureIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                collection.addMember("E", "Fremtid", TODAY.plusDays(1), MembershipType.ACTIVE, ActivityForm.EXERCISER));
    }

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                collection.addMember(" ", "Navn", TODAY.minusYears(20), MembershipType.ACTIVE, ActivityForm.EXERCISER));
        assertThrows(IllegalArgumentException.class, () ->
                collection.addMember("Navn", "", TODAY.minusYears(20), MembershipType.ACTIVE, ActivityForm.EXERCISER));
    }

    @Test
    void competitiveMemberMustHaveAtLeastOneDiscipline() {
        assertThrows(IllegalArgumentException.class, () ->
                collection.addCompetitiveMember("F", "Svømmer", TODAY.minusYears(15), List.of()));
    }
}
