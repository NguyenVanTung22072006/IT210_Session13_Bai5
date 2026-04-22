package com.example.it210_session13_bai5.Controller;

import com.example.it210_session13_bai5.Service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Prescription p) {
        p.getDetails().forEach(d -> {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng không được âm");
            }
        });

        service.save(p);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam String patientId, Model model) {
        model.addAttribute("list", service.search(patientId));
        return "prescription/list";
    }
}