package org.example.ex_02.controller;
import lombok.RequiredArgsConstructor;
import org.example.ex_02.model.Course;
import org.example.ex_02.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    private static final Logger logger=
            LoggerFactory.getLogger(
                    CourseController.class
            );

    @GetMapping
    public ResponseEntity<?> getAll(){

        logger.info(
                "Request GET /api/courses"
        );

        return ResponseEntity.ok(
                courseService.getAll()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id
    ){

        logger.info(
                "Request GET /api/courses/{}",
                id
        );

        try{

            Course course=
                    courseService.getById(id);

            if(course==null){

                return ResponseEntity
                        .notFound()
                        .build();
            }

            return ResponseEntity.ok(
                    course
            );

        }catch(RuntimeException e){

            logger.error(
                    "Lỗi khi lấy course: {}",
                    e.getMessage()
            );

            throw e;
        }

    }


    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody Course course
    ){

        logger.info(
                "Request POST /api/courses"
        );

        Course created=
                courseService.create(course);

        return ResponseEntity
                .created(
                        URI.create(
                                "/api/courses/"
                                        +created.getId()
                        )
                )
                .body(created);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Course course
    ){

        logger.info(
                "Request PUT /api/courses/{}",
                id
        );

        Course updated=
                courseService.update(
                        id,
                        course
                );

        if(updated==null){

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity.ok(
                updated
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ){

        logger.info(
                "Request DELETE /api/courses/{}",
                id
        );

        boolean deleted=
                courseService.delete(id);

        if(!deleted){

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity
                .noContent()
                .build();
    }

}
