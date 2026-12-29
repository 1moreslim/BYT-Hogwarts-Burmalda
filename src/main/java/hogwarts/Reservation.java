package hogwarts;
/**
 * @author Selim Vural (s31368)
 */
import java.time.LocalDate;

public class Reservation {

    private static final int MAX_LOAN_DAYS = 30;
    private LocalDate reservationDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Reservation(LocalDate reservationDate, LocalDate dueDate) {
        setReservationDate(reservationDate);
        setDueDate(dueDate);
    }

    public Reservation(LocalDate reservationDate, LocalDate dueDate, LocalDate returnDate) {
        this(reservationDate, dueDate);
        setReturnDate(returnDate);
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        if (reservationDate == null) {
            throw new IllegalArgumentException("Reservation date cannot be null");
        }
        if (reservationDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Reservation date cannot be in the future");
        }
        if (dueDate != null && !dueDate.isAfter(reservationDate)) {
            throw new IllegalArgumentException("Reservation date must be before the due date");
        }
        if (returnDate != null && returnDate.isBefore(reservationDate)) {
            throw new IllegalArgumentException("Reservation date cannot be after the return date");
        }
        this.reservationDate = reservationDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date cannot be null");
        }
        if (!dueDate.isAfter(reservationDate)) {
            throw new IllegalArgumentException("Due date must be after the reservation date");
        }
        if (dueDate.isAfter(reservationDate.plusDays(MAX_LOAN_DAYS))) {
            throw new IllegalArgumentException(
                    "Due date cannot be more than " + MAX_LOAN_DAYS + " days after the reservation date");
        }
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        if (returnDate == null) {
            this.returnDate = null;
            return;
        }
        if (returnDate.isBefore(reservationDate)) {
            throw new IllegalArgumentException("Return date cannot be before the reservation date");
        }
        if (returnDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Return date cannot be in the future");
        }
        this.returnDate = returnDate;
    }

    public boolean isOverDue() {
        if (returnDate != null) {
            return returnDate.isAfter(dueDate);
        }
        return LocalDate.now().isAfter(dueDate);
    }
}
