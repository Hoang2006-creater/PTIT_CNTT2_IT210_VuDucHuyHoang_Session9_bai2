package com.re.session09_bai2.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

//Đoạn if (guestName == null) vô dụng vì:
//@CookieValue("guest_name") mặc định là required = true
//Nếu không có cookie, Spring sẽ ném lỗi 400 (Missing cookie) ngay từ đầu
// Method không được gọi luôn
public class Controller {
    @GetMapping("/home")
    public String homePage(@CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,Model model) {
        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        return "home-page";
    }
}
