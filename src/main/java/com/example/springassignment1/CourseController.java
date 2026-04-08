package com.example.springassignment1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController

public class CourseController {
    @GetMapping("/courses")
    public Map<String, List<String>> getCourses() {
        List<String> foundation = List.of(
                "CSC113F",
                "CSC123F"
        );

        List<String> undergraduate = List.of(
                "CSC211",
                "CSC212",
                "CSC223",
                "CSC312",
                "CSC324"
        );

        List<String> honours = List.of(
                "CSC512",
                "CSC513",
                "CSC521",
                "CSC524"
        );

        return Map.of(
                "2 Foundation courses offered in the Computer Science Department", foundation,
                "5 Undergraduate courses offered in the Computer Science Department", undergraduate,
                "4 Honours courses offered in the Computer Science Department", honours
        );
    }
}

