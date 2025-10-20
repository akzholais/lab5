package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.service.AppService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Set;

@Controller
@RequiredArgsConstructor
public class MainController {
    private final AppService svc;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("requests", svc.allRequests());
        return "index";
    }

    @GetMapping("/requests/new")
    public String newRequestForm(Model model){
        model.addAttribute("courses", svc.allCourses());
        model.addAttribute("request", new ApplicationRequest());
        return "request-form";
    }

    @PostMapping("/requests")
    public String createRequest(@ModelAttribute("request") ApplicationRequest req,
                                @RequestParam("courseId") Long courseId,
                                RedirectAttributes ra){
        svc.createRequest(req, courseId);
        ra.addFlashAttribute("ok","Заявка создана");
        return "redirect:/";
    }

    @GetMapping("/requests/{id}/process")
    public String processForm(@PathVariable Long id, Model model){
        model.addAttribute("req", svc.getRequest(id));
        model.addAttribute("operators", svc.allOperators());
        return "assign-operators";
    }

    @PostMapping("/requests/{id}/assign")
    public String assign(@PathVariable Long id,
                         @RequestParam(value = "operatorIds", required = false) Set<Long> operatorIds,
                         RedirectAttributes ra) {
        if (operatorIds == null || operatorIds.isEmpty()) {
            ra.addFlashAttribute("ok","Никто не выбран");
            return "redirect:/requests/" + id + "/process";
        }
        svc.assignOperators(id, operatorIds);
        ra.addFlashAttribute("ok","Операторы назначены");
        return "redirect:/";
    }

    @PostMapping("/requests/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        svc.deleteRequest(id);
        ra.addFlashAttribute("ok", "Заявка удалена");
        return "redirect:/";
    }


    @PostMapping("/requests/{reqId}/operators/{opId}/delete")
    public String deleteOp(@PathVariable Long reqId, @PathVariable Long opId,
                           RedirectAttributes ra){
        svc.removeOperator(reqId, opId);
        ra.addFlashAttribute("ok","Оператор удалён");
        return "redirect:/requests/"+reqId+"/process";
    }
}
