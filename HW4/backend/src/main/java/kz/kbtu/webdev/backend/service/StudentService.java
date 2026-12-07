package kz.kbtu.webdev.backend.service;

import kz.kbtu.webdev.backend.dto.JoinGroupDto;
import kz.kbtu.webdev.backend.dto.SaveStudentDto;
import kz.kbtu.webdev.backend.dto.ViewStudentDto;
import kz.kbtu.webdev.backend.entity.Group;
import kz.kbtu.webdev.backend.entity.Student;
import kz.kbtu.webdev.backend.mapper.StudentMapper;
import kz.kbtu.webdev.backend.repository.GroupRepository;
import kz.kbtu.webdev.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private StudentMapper studentMapper;

    public List<ViewStudentDto> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        List<ViewStudentDto> dto = studentMapper.toDtoList(students);
        return dto;
    }

    public ViewStudentDto getStudentById(Long id) throws Exception {
        Student student = studentRepository.findById(id).orElse(null);
        if(Objects.isNull(student)) {
            throw new Exception("Student not found");
        }
        ViewStudentDto dto = studentMapper.toDto(student);
        return dto;
    }

    public ViewStudentDto addStudent(SaveStudentDto dto){
        Student newStudent = studentMapper.toEntity(dto);
        Student savedStudent = studentRepository.save(newStudent);
        ViewStudentDto savedDto = studentMapper.toDto(savedStudent);
        return savedDto;
    }

    public ViewStudentDto updateStudent(Long id, SaveStudentDto dto) throws Exception {
        Student student = studentRepository.findById(id).orElse(null);
        if(Objects.isNull(student)) {
            throw new Exception("Student not found");
        }
        student.setUsername(dto.getNickName());
        student.setFullName(dto.getFullName());
        student.setGpa(dto.getGpa());
        Student savedStudent = studentRepository.save(student);
        ViewStudentDto savedDto = studentMapper.toDto(savedStudent);
        return savedDto;
    }

    public void deleteStudent(Long id) throws Exception {
        Student student = studentRepository.findById(id).orElse(null);
        if(Objects.isNull(student)) {
            throw new Exception("Student not found");
        }
        studentRepository.deleteById(id);
    }

    public ViewStudentDto joinGroup(JoinGroupDto dto) throws Exception {
        Student student = studentRepository.findById(dto.getStudentId()).orElse(null);
        if(Objects.isNull(student)) {
            throw new Exception("Student not found");
        }
        if(Objects.nonNull(student.getGroup())){
            throw new Exception("Student already join to the group: " + student.getGroup().getName());
        }
        Group group = groupRepository.findById(dto.getGroupId()).orElse(null);
        if(Objects.isNull(group)) {
            throw new Exception("Group not found");
        }
        student.setGroup(group);
        Student studentWithGroup = studentRepository.save(student);
        ViewStudentDto updatedDto = studentMapper.toDto(studentWithGroup);
        return updatedDto;
    }
}
