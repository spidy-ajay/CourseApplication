package com.CourseApplication.cotroller;

import com.CourseApplication.entity.Course;
import com.CourseApplication.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    @Autowired
   CourseService courseService;

    @PostMapping("/PostCourse")
    public ResponseEntity<String> PostCourse(@RequestBody Course course){
        System.err.println(course.toString());
        Course ch=courseService.SaveCourseDetails(course);
        String str="data reached from spring application";
        return new ResponseEntity<>(str, HttpStatus.OK);
    }
}
