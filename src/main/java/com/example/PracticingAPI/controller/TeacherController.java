package com.example.PracticingAPI.controller;

import com.example.PracticingAPI.DTO.AddTeacherDTO;
import com.example.PracticingAPI.DTO.TeacherDTO;
import com.example.PracticingAPI.services.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<List<TeacherDTO>> getTeacher(){
        return ResponseEntity.ok(teacherService.getAllTeacher());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<TeacherDTO> getTeacherById(@PathVariable Long id){
        return ResponseEntity.ok(teacherService.getTeacherById(id));
    }

    @PostMapping("")
    public ResponseEntity<TeacherDTO> createTeacher(@RequestBody @Valid AddTeacherDTO addTeacherDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(teacherService.createTeacher(addTeacherDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacher(@PathVariable Long id,@RequestBody AddTeacherDTO addTeacherDTO){
        TeacherDTO updateTeacher = teacherService.updateTeacher(id,addTeacherDTO);
         return ResponseEntity.ok(updateTeacher);
    }

}
