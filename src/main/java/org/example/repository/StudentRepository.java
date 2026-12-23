package org.example.repository;

import org.example.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {

    private Map<Long, Student> map;

    public StudentRepository()
    {
        map = new HashMap<>();
    }

    public Student save(Student studentReq)
    {
        map.put(studentReq.getId(), studentReq);
        return studentReq;
    }

    public Student findById(Long id)
    {
        return map.get(id);
    }

    public List<Student> findAll()
    {
        return new ArrayList<>(map.values());
    }
}
