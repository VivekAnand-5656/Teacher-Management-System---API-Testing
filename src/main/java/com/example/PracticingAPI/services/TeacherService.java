package com.example.PracticingAPI.services;

import com.example.PracticingAPI.DTO.AddTeacherDTO;
import com.example.PracticingAPI.DTO.TeacherDTO;

import java.util.List;
import java.util.Map;

public interface TeacherService {
    TeacherDTO createTeacher(AddTeacherDTO dto);
    TeacherDTO getTeacherById(Long id);
    List<TeacherDTO> getAllTeacher();
//    TeacherDTO updatePartiTeacher(Long id, Map<String, Object> updates);
    TeacherDTO updateTeacher(Long id,AddTeacherDTO addTeacherDTO);
    void deleteTeacher(Long id);
}
