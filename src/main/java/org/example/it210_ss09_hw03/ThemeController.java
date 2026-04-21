package org.example.it210_ss09_hw03;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        // Validate dữ liệu (chặn hack gửi linh tinh)
        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }

        // Tạo cookie
        Cookie cookie = new Cookie("theme", theme);

        // 30 ngày
        cookie.setMaxAge(60 * 60 * 24 * 30);

        // Áp dụng toàn website
        cookie.setPath("/");

        // Chống XSS
        cookie.setHttpOnly(true);

        // cookie.setSecure(true);

        // Gửi về client
        response.addCookie(cookie);

        return "redirect:/";
    }
    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {

        // đảm bảo an toàn (tránh bị sửa cookie thủ công)
        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }

        model.addAttribute("theme", theme);

        return "home-page";
    }
}
