package com.ra.module3_11_27.controller;

import com.ra.module3_11_27.dto.WorkDto;
import com.ra.module3_11_27.model.Status;
import com.ra.module3_11_27.model.Work;
import com.ra.module3_11_27.service.WorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/")
public class WorkController {
    @Autowired
    private WorkService workService;
    @GetMapping("")
    public String Work_home(@RequestParam(name = "page",defaultValue = "1")int page,
                            @RequestParam(name = "size",defaultValue = "3")int size,
                            @RequestParam(name = "searchWorkName",defaultValue = "")String searchWorkName
                           , Model model) {
        int totalWork=workService.countWork(searchWorkName);
        int totalPage=(int) Math.ceil((double)totalWork/(double)size);
        List<Work>workList=workService.findAllPagination(page,size,searchWorkName);
        model.addAttribute("workList",workList);
        model.addAttribute("totalPage",totalPage);
        model.addAttribute("page",page);
        return "work_home";
    }
    @GetMapping("update/{id}")
    public String Work_update(@PathVariable("id") int id, Model model) {
        WorkDto workDto=workService.findWorkDtoById(id);
        model.addAttribute("workDto",workDto);
        model.addAttribute("statusList",Status.values());
        return "update";
    }
    @PostMapping("update")
    public String updateWork(@Valid @ModelAttribute("workDto") WorkDto workDto, BindingResult bindingResult
    ,Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("workDto",workDto);
            return "update";
        }workService.update(workDto);
        return "redirect:/";
    }
    @GetMapping("add_work")
    public String add_work(Model model) {
        WorkDto workDto=new WorkDto();
        model.addAttribute("workDto",workDto);
        model.addAttribute("statusList",Status.values());
        return "add_work";
    }
    @PostMapping("save_work")
    public String add_work(@Valid @ModelAttribute("workDto") WorkDto workDto, BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("workDto",workDto);
            return "add_work";
        }workService.save(workDto);
        return "redirect:/";
    }
}
