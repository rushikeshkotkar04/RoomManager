package com.example.RoomManage.controller;

import com.example.RoomManage.dao.MasterDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/master")
public class GenericMasterController {

    @Autowired
    MasterDao dao;

    @GetMapping("/{table}")
    public String list(@PathVariable String table,
                       Model model) {
        model.addAttribute("rows",
                dao.list(table));
        model.addAttribute("table", table);
        return "master-list";
    }

    @PostMapping("/{table}")
    public String save(@PathVariable String table,
                       @RequestParam Map<String,Object> data) {
        dao.insert(table, data);
        return "redirect:/master/" + table;
    }
}
