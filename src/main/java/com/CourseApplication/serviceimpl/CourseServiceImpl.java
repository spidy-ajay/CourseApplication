package com.CourseApplication.serviceimpl;

import com.CourseApplication.entity.Course;
import com.CourseApplication.repository.CourseRepository;
import com.CourseApplication.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
 CourseRepository courseRepository;

    @Override
    public Course SaveCourseDetails(Course course) {
        System.err.println("object in course"+course);
         Course saved=courseRepository.save(course);
        return saved;
    }
}
