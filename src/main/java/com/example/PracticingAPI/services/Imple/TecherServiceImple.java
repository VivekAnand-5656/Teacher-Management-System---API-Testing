package com.example.PracticingAPI.services.Imple;

import com.example.PracticingAPI.DTO.AddTeacherDTO;
import com.example.PracticingAPI.DTO.TeacherDTO;
import com.example.PracticingAPI.entity.Teacher;
import com.example.PracticingAPI.repository.TeacherRepository;
import com.example.PracticingAPI.services.TeacherService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TecherServiceImple implements TeacherService {
    private final TeacherRepository teacherRepository;
    private final ModelMapper modelMapper;


    @Override
    public TeacherDTO createTeacher(AddTeacherDTO addTeacherDTO) {
        Teacher newTeacher = modelMapper.map(addTeacherDTO,Teacher.class);
        Teacher teacher = teacherRepository.save(newTeacher);
        return modelMapper.map(teacher,TeacherDTO.class);
    }

    @Override
    public TeacherDTO getTeacherById(Long id) {
        Teacher teacher =teacherRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student Not Found"));
        TeacherDTO teacherDTO = modelMapper.map(teacher,TeacherDTO.class);
        return teacherDTO;
    }

    @Override
    public List<TeacherDTO> getAllTeacher() {
            List<Teacher> teachers = teacherRepository.findAll();

        return teachers
                .stream()
                .map(teacher -> new TeacherDTO(teacher.getId(),teacher.getName(),teacher.getEmail(),teacher.getPhone()))
                .toList();
    }

    @Override
    public TeacherDTO updateTeacher(Long id, AddTeacherDTO addTeacherDTO) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Teacher not found"));
        modelMapper.map(addTeacherDTO,teacher);
        teacher =teacherRepository.save(teacher);
        return modelMapper.map(teacher,TeacherDTO.class);
    }

//    @Override
//    public TeacherDTO updatePartiTeacher(Long id, Map<String, Object> updates) {
//
//        return null;
//    }

    @Override
    public void deleteTeacher(Long id) {
    if(!teacherRepository.existsById(id)){
        throw new IllegalArgumentException("Teacher does not exist by id :"+id);
    } else {
        teacherRepository.deleteById(id);
    }
    }
}
