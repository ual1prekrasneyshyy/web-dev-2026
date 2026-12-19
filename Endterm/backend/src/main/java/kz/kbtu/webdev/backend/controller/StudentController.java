package kz.kbtu.webdev.backend.controller;

import kz.kbtu.webdev.backend.dto.JoinGroupDto;
import kz.kbtu.webdev.backend.dto.SaveStudentDto;
import kz.kbtu.webdev.backend.dto.ViewStudentDto;
import kz.kbtu.webdev.backend.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<?> getStudents(
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "10") int size,
            @RequestParam(value = "name", required = false) String nameKey,
            @RequestParam(value = "group_id", required = false) Long groupId,
            @RequestParam(value = "min_gpa", required = false) Double minGpa,
            @RequestParam(value = "min_gpa", required = false) Double maxGpa,
            @RequestParam(value = "sort_param_1", required = false) String firstParam,
            @RequestParam(value = "sort_param_2", required = false) String secondParam,
            @RequestParam(value = "sort_param_3", required = false) String thirdParam,
            @RequestParam(value = "sort_order_1", required = false) String firstSortOrder,
            @RequestParam(value = "sort_order_1", required = false) String secondSortOrder,
            @RequestParam(value = "sort_order_1", required = false) String thirdSortOrder
    ){
        try{
            Map<String, Object> responseContainer = studentService.getAllStudents(
                    page,
                    size,
                    nameKey,
                    groupId,
                    minGpa,
                    maxGpa,
                    firstParam,
                    secondParam,
                    thirdParam,
                    firstSortOrder,
                    secondSortOrder,
                    thirdSortOrder
            );
            return ResponseEntity.ok(responseContainer);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id){
        try{
            ViewStudentDto student = studentService.getStudentById(id);
            return ResponseEntity.ok(student);
        }catch (Exception e){
            if(e.getMessage().equals("Student not found")){
                return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody SaveStudentDto dto){
        try{
            ViewStudentDto newStudent = studentService.addStudent(dto);
            return ResponseEntity.ok(newStudent);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody SaveStudentDto dto){
        try{
            ViewStudentDto updatedStudent = studentService.updateStudent(id, dto);
            return ResponseEntity.ok(updatedStudent);
        }catch (Exception e){
            if(e.getMessage().equals("Student not found")){
                return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){
        try{
            studentService.deleteStudent(id);
            return ResponseEntity.ok("Student has been successfully deleted");
        }catch (Exception e){
            if(e.getMessage().equals("Student not found")){
                return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("/join-group")
    public ResponseEntity<?> joinGroup(@RequestBody JoinGroupDto dto){
        try{
            ViewStudentDto studentWithGroup = studentService.joinGroup(dto);
            return ResponseEntity.ok(studentWithGroup);
        }catch (Exception e){
            if(e.getMessage().equals("Student not found") || e.getMessage().equals("Group not found")) {
                return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
            if(e.getMessage().startsWith("Student already join to the group:")) {
                return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
            }
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
