package re.miniProjectSs10.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import re.miniProjectSs10.model.Booking;

import java.time.LocalDate;

@Component
public class BookingValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Booking.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Booking b = (Booking) target;

        if (b.getBorrowDate() != null && b.getBorrowDate().isBefore(LocalDate.now())) {
            errors.rejectValue("borrowDate", "", "Ngày phải ở tương lai");
        }

        if (b.getReturnDate() != null && b.getBorrowDate() != null &&
                b.getReturnDate().isBefore(b.getBorrowDate())) {
            errors.rejectValue("returnDate", "", "Ngày trả phải sau ngày mượn");
        }
    }
}
