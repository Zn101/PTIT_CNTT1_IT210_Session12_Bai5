package btvn.it210_ss12_ex5.controller;

import btvn.it210_ss12_ex5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller // Đổi thành @Controller
@RequestMapping("/doctors")
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    @Value("${hospital.clinic.name}")
    private String clinicName;

    public DoctorController() {
        // Mock data ban đầu
        doctors.add(new Doctor("BS01", "Trần Văn A", "Tim mạch", 10, "0912345678", "Hà Nội", "2015-01-10", "/images/default-avatar.jpg"));
    }

    // 1. Hiển thị danh sách và Xử lý tìm kiếm
    @GetMapping
    public String listDoctors(@RequestParam(required = false) String phone, Model model) {
        List<Doctor> displayList = doctors;

        // Nếu có tham số tìm kiếm
        if (phone != null && !phone.trim().isEmpty()) {
            displayList = doctors.stream()
                    .filter(d -> d.getPhone().contains(phone))
                    .collect(Collectors.toList());
        }

        // Đẩy dữ liệu sang file HTML
        model.addAttribute("clinicName", "Chào mừng đến với " + clinicName);
        model.addAttribute("doctors", displayList);
        model.addAttribute("newDoctor", new Doctor()); // Object rỗng để map với Form thêm mới

        return "index"; // Trả về file index.html trong thư mục templates
    }

    // 2. Thêm mới bác sĩ thông qua Form Submit
    @PostMapping("/add")
    public String addDoctor(@ModelAttribute("newDoctor") Doctor doctor) {
        // Gán ảnh mặc định nếu chưa có
        if (doctor.getAvatarUrl() == null || doctor.getAvatarUrl().isEmpty()) {
            doctor.setAvatarUrl("/images/default-avatar.jpg");
        }
        doctors.add(doctor);

        // Sau khi thêm xong, redirect (chuyển hướng) lại trang danh sách để tránh lỗi submit lại form
        return "redirect:/doctors";
    }
}
