package com.ptit.exam.exam_system.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/exam-events")
@CrossOrigin("*")
public class ExamEventController {

    @GetMapping
    public Map<String, Object> getExamEvents(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type
    ) {

        List<Map<String, Object>> items = List.of(

                Map.of("id", "1", "title", "Luyện tập HTML & CSS cơ bản", "type", "practice", "status", "done", "durationMinutes", 30, "totalStudents", 100),
                Map.of("id", "2", "title", "Luyện tập HTML & CSS nâng cao", "type", "practice", "status", "available", "durationMinutes", 45, "totalStudents", 60),
                Map.of("id", "3", "title", "Luyện tập JavaScript cơ bản", "type", "practice", "status", "done", "durationMinutes", 30, "totalStudents", 75),
                Map.of("id", "4", "title", "Luyện tập Mạng máy tính", "type", "practice", "status", "available", "durationMinutes", 30, "totalStudents", 40),
                Map.of("id", "5", "title", "Thi giữa kỳ - Lập trình Web", "type", "midterm", "status", "locked", "durationMinutes", 60, "totalStudents", 0),
                Map.of("id", "6", "title", "Thi cuối kỳ - Lập trình Web", "type", "final", "status", "locked", "durationMinutes", 60, "totalStudents", 0)

        );

        List<Map<String, Object>> filtered = items.stream()
                .filter(e -> status == null || status.equals(e.get("status")))
                .filter(e -> type == null || type.equals(e.get("type")))
                .toList();

        return Map.of(
                "success", true,
                "data", Map.of(
                        "items", filtered
                )
        );
    }
}