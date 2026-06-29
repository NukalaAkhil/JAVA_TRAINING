package org.example.student.Controller;



import org.example.student.Entity.SEntity;
import org.example.student.Service.SService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SCon {
    @Autowired
    private SService ser;
    @PostMapping("/post")
    public SEntity get(@RequestBody SEntity s)
    {
        return ser.storeData(s);
    }

    @GetMapping("/get")
    public List<SEntity> getAll(){
        return ser.getAll();
    }
}