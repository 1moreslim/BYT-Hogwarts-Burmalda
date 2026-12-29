package hogwarts;
/**
 * @author Selim Vural (s31368)
 */
import org.junit.Test;
import java.time.LocalDate;
import static org.junit.Assert.*;

public class ReservationTest {
    private final LocalDate today = LocalDate.now();

    @Test
    public void testCreateValidReservation() {
        Reservation r = new Reservation(today.minusDays(5), today.plusDays(5));
        assertEquals(today.minusDays(5), r.getReservationDate());
        assertEquals(today.plusDays(5), r.getDueDate());
    }

    @Test
    public void testReturnDateIsNullWhenNotReturned() {
        Reservation r = new Reservation(today.minusDays(5), today.plusDays(5));
        assertNull(r.getReturnDate());
    }

    @Test
    public void testCreateReservationWithReturnDate() {
        Reservation r = new Reservation(today.minusDays(10), today.minusDays(2), today.minusDays(3));
        assertEquals(today.minusDays(3), r.getReturnDate());
    }

    @Test
    public void testDueDateExactlyMaxDaysIsAllowed() {
        Reservation r = new Reservation(today, today.plusDays(30));
        assertEquals(today.plusDays(30), r.getDueDate());
    }

    @Test
    public void testReturnDateCanBeClearedWithNull() {
        Reservation r = new Reservation(today.minusDays(10), today.minusDays(2), today.minusDays(3));
        r.setReturnDate(null);
        assertNull(r.getReturnDate());
    }

    @Test
    public void testNotOverDueBeforeDueDate() {
        Reservation r = new Reservation(today.minusDays(5), today.plusDays(5));
        assertFalse(r.isOverDue());
    }

    @Test
    public void testOverDueWhenNotReturnedAfterDueDate() {
        Reservation r = new Reservation(today.minusDays(20), today.minusDays(1));
        assertTrue(r.isOverDue());
    }

    @Test
    public void testOverDueWhenReturnedLate() {
        Reservation r = new Reservation(today.minusDays(20), today.minusDays(10), today.minusDays(5));
        assertTrue(r.isOverDue());
    }

    @Test
    public void testNotOverDueWhenReturnedOnTime() {
        Reservation r = new Reservation(today.minusDays(20), today.minusDays(5), today.minusDays(10));
        assertFalse(r.isOverDue());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReservationDateInFutureThrowsException() {
        new Reservation(today.plusDays(1), today.plusDays(10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDueDateBeforeReservationDateThrowsException() {
        new Reservation(today, today.minusDays(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDueDateMoreThanMaxDaysThrowsException() {
        new Reservation(today, today.plusDays(31));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReturnDateBeforeReservationDateThrowsException() {
        new Reservation(today.minusDays(5), today.plusDays(5), today.minusDays(6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReturnDateInFutureThrowsException() {
        Reservation r = new Reservation(today.minusDays(5), today.plusDays(5));
        r.setReturnDate(today.plusDays(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullReservationDateThrowsException() {
        new Reservation(null, today.plusDays(5));
    }
}
