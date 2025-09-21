package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

/**
 *
 *
 *
 *
 */
@Controller
public class AddInhousePartController {

    private final InhousePartService inhousePartService;

    public AddInhousePartController(InhousePartService inhousePartService) {
        this.inhousePartService = inhousePartService;
    }

    @GetMapping("/showFormAddInPart")
    public String showFormAddInhousePart(Model model){
        model.addAttribute("inhousepart", new InhousePart());
        // If your file is InhousePartForm.html (capital I), change to "InhousePartForm"
        return "inhousePartForm";
    }

    @PostMapping("/saveInPart")
    public String saveInPart(
            @Valid @ModelAttribute("inhousepart") InhousePart p,
            BindingResult result,
            Model model) {

        // G5: enforce min ≤ inv ≤ max
        if (p.getMin() > p.getMax()) {
            result.rejectValue("min", "min.gt.max", "Minimum cannot be greater than Maximum.");
        }
        if (p.getInv() < p.getMin()) {
            result.rejectValue("inv", "inv.lt.min", "Inventory cannot be less than Minimum.");
        }
        if (p.getInv() > p.getMax()) {
            result.rejectValue("inv", "inv.gt.max", "Inventory cannot exceed Maximum.");
        }

        if (result.hasErrors()) {
            // If your file is InhousePartForm.html (capital I), change to "InhousePartForm"
            return "inhousePartForm";
        }

        inhousePartService.save(p);
        return "redirect:/mainscreen";
    }

}
