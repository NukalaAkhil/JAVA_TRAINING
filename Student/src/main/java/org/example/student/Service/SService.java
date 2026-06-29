package org.example.student.Service;


import org.example.student.Entity.SEntity;
import org.example.student.Repo.SRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SService {

    @Autowired
    private SRepo repo;

    public SEntity storeData (SEntity s)
    {
        if(s.getAge()>0)
        {
            return repo.save(s);

        }
        return null;
    }
    public List<SEntity> getAll(){
        return repo.findAll();
    }


}