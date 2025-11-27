package com.ra.controller;

import com.ra.dto.WorkingManagerDTO;
import com.ra.service.WorkingManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequestMapping("/workingManagerController")
public class WorkingManagerController {

    @Autowired
    private WorkingManagerService workingManagerService;

    @GetMapping("/findAll")
    public String listWorks(Model model){
        model.addAttribute("listWorks",workingManagerService.findAll());
        return "listWorks";
    }

    @GetMapping("/addInit")
    public String addWorkForm(Model model){
        model.addAttribute("workingManagerDTO", new WorkingManagerDTO());
        return "addWork";
    }

    @PostMapping("/add")
    public String addWork(@Valid @ModelAttribute("workingManagerDTO") WorkingManagerDTO workingManagerDTO, BindingResult bindingResult
            , Model model){
        if (bindingResult.hasErrors()){
            return "addWork";
        }

        boolean result = workingManagerService.addWork(workingManagerDTO);

        if (!result){
            model.addAttribute("error"," Không thể thêm mới công việc");
            return "addWork";
        }
        return "redirect:/workingManagerController/findAll";

    }

    @GetMapping("/editInit")
    public String editWorkForm(@RequestParam("manageId") int id, Model model){
        WorkingManagerDTO workingManagerDTO = workingManagerService.findById(id);

        if (workingManagerDTO == null)  return "redirect:/workingManagerController/findAll";

        model.addAttribute("workManagerDTO", workingManagerDTO);
        return "editWork";

    }

    @PostMapping("/edit")
    public String UpdateWork(@Valid @ModelAttribute("workManagerDTO") WorkingManagerDTO workingManagerDTO,
                             BindingResult bindingResult, Model model){

        if (bindingResult.hasErrors()){
            return "editWork";

        }

        boolean result = workingManagerService.updateWork(workingManagerDTO);

        if (!result){
            model.addAttribute("error", "Cập nhật thất bại!");
            return "editWork";
        }
        return "redirect:/workingManagerController/findAll";
    }

}
