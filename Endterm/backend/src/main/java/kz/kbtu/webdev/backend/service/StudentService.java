package kz.kbtu.webdev.backend.service;

import jakarta.persistence.criteria.Join;
import kz.kbtu.webdev.backend.dto.JoinGroupDto;
import kz.kbtu.webdev.backend.dto.SaveStudentDto;
import kz.kbtu.webdev.backend.dto.ViewStudentDto;
import kz.kbtu.webdev.backend.entity.Group;
import kz.kbtu.webdev.backend.entity.Student;
import kz.kbtu.webdev.backend.mapper.StudentMapper;
import kz.kbtu.webdev.backend.repository.GroupRepository;
import kz.kbtu.webdev.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import jakarta.persistence.criteria.Predicate;

import java.util.*;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private StudentMapper studentMapper;

    public Map<String, Object> getAllStudents(
            int page,
            int size,
            String nameKey,
            Long groupId,
            Double minGpa,
            Double maxGpa,
            String firstParam,
            String secondParam,
            String thirdParam,
            String firstSortOrder,
            String secondSortOrder,
            String thirdSortOrder
    ){
        Map<String, Object> response = new HashMap<>();

        PageRequest pageRequest;

        if(Objects.nonNull(firstParam) && !firstParam.equals("null") && !firstParam.isEmpty()) {
            Sort sort = Sort.by(firstSortOrder.equals("ASC") ? Sort.Direction.ASC : Sort.Direction.DESC, firstParam);


            if(Objects.nonNull(secondParam) && !secondParam.equals("null") && !secondParam.isEmpty()) {
                Sort sort2 = Sort.by(secondSortOrder.equals("ASC") ? Sort.Direction.ASC : Sort.Direction.DESC, secondParam);
                sort = sort.and(sort2);


                if(Objects.nonNull(thirdParam) && !thirdParam.equals("null") && !thirdParam.isEmpty()) {
                    Sort sort3 = Sort.by(thirdSortOrder.equals("ASC") ? Sort.Direction.ASC : Sort.Direction.DESC, thirdParam);
                    sort = sort.and(sort3);
                }
            }

            sort = sort.and(Sort.by(Sort.Direction.ASC, "id"));

            pageRequest = PageRequest.of(page, size, sort);
        }else{
            pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        }

        Page<Student> studentsPage;

        if(Objects.nonNull(nameKey) || Objects.nonNull(groupId) || Objects.nonNull(minGpa) || Objects.nonNull(maxGpa)) {
            Specification<Student> specification = (root, criteriaQuery, criteriaBuilder) -> {

                List<Predicate> predicates = new ArrayList<>();

                if(Objects.nonNull(nameKey)) {
                    Predicate predicate1 = criteriaBuilder.like(criteriaBuilder.lower(root.get("fullName")), "%" + nameKey.toLowerCase() + "%");
                    Predicate predicate2 = criteriaBuilder.like(criteriaBuilder.lower(root.get("username")), "%" + nameKey.toLowerCase() + "%");
                    predicates.add(criteriaBuilder.or(predicate1, predicate2));
                }

                if(Objects.nonNull(groupId)) {
                    Join<Student, Group> groupJoin = root.join("group");
                    predicates.add(criteriaBuilder.equal(groupJoin.get("id"), groupId));
                }

                if(Objects.nonNull(minGpa) && Objects.nonNull(maxGpa)){
                    predicates.add(criteriaBuilder.between(root.get("gpa"), minGpa, maxGpa));
                }else if(Objects.nonNull(minGpa) && Objects.isNull(maxGpa)) {
                    predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("gpa"), minGpa));
                }else if(Objects.isNull(minGpa) && Objects.nonNull(maxGpa)) {
                    predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("gpa"), maxGpa));
                }

                return criteriaBuilder.and(predicates);
            };

            studentsPage = studentRepository.findAll(specification, pageRequest);
        }else{
            studentsPage = studentRepository.findAll(pageRequest);
        }

        List<ViewStudentDto> dto = studentMapper.toDtoList(studentsPage.getContent());
        response.put("content", dto);
        response.put("count", studentsPage.getTotalElements());
        response.put("pages", studentsPage.getTotalPages());

        return response;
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
