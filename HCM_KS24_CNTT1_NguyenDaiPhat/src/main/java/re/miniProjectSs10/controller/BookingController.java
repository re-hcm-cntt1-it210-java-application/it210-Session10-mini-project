package re.miniProjectSs10.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import re.miniProjectSs10.model.Booking;
import re.miniProjectSs10.validator.BookingValidator;

@Controller
public class BookingController {

    @Autowired
    private BookingValidator bookingValidator;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/borrow")
    public String showForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "form";
    }

    @PostMapping("/borrow")
    public String submit(@ModelAttribute("booking") @Valid Booking booking,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {

        bookingValidator.validate(booking, result);

        if (result.hasErrors()) {
            return "form";
        }

        redirectAttributes.addFlashAttribute("success", "Đăng ký thành công!");
        return "redirect:/";
    }
}
