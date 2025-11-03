package com.pedro.ej5_1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class MainController {

    @GetMapping("/form")
    public String index(Model model){
        model.addAttribute("formInfo", new FormInfo());
        return "formView";
    }

    @PostMapping("/formSubmit")
    public String formSubmit(@Valid FormInfo formInfo, BindingResult br, Model model){
        if(br.hasErrors()){
            return "formView";
        }
        else{
            return "formSubmitView";
        }
    }
}
