package re.miniProjectSs10.model;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {

    @NotBlank(message = "Không được để trống")
    String fullName;

    @Pattern(regexp = "^[A-Za-z]{2}\\d+$", message = "Mã SV không hợp lệ")
    String studentCode;

    @Email(message = "Email không hợp lệ")
    String email;

    @Min(value = 1, message = "Số lượng phải > 0")
    int quantity;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    LocalDate borrowDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    LocalDate returnDate;

    @NotBlank(message = "Nhập lý do")
    String reason;
}
