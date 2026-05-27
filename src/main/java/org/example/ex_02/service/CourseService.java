package org.example.ex_02.service;

import org.example.ex_02.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private static final Logger logger=
            LoggerFactory.getLogger(CourseService.class);

    private List<Course> courses=new ArrayList<>();

    private Long currentId=1L;

    public List<Course> getAll(){

        return courses;
    }

    public Course getById(Long id){

        Course course=courses.stream()
                .filter(c->c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if(course==null){

            logger.warn(
                    "Không tìm thấy course với id {}",
                    id
            );
        }

        return course;
    }

    public Course create(Course course){

        course.setId(currentId++);

        courses.add(course);

        logger.info(
                "Tạo mới course thành công: {}",
                course
        );

        return course;
    }

    public Course update(
            Long id,
            Course newCourse
    ){

        Course course=getById(id);

        if(course==null){

            return null;
        }

        course.setCourseName(
                newCourse.getCourseName()
        );

        course.setInstructor(
                newCourse.getInstructor()
        );

        course.setDurationHours(
                newCourse.getDurationHours()
        );

        course.setFee(
                newCourse.getFee()
        );

        logger.info(
                "Cập nhật course thành công: {}",
                course
        );

        return course;
    }

    public boolean delete(Long id){

        Course course=getById(id);

        if(course==null){

            return false;
        }

        courses.remove(course);

        return true;
    }

}
