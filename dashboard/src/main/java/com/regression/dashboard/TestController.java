package com.regression.dashboard;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/tests")
public class TestController {

    private List<TestCase> tests = new ArrayList<>();

    @GetMapping
    public List<TestCase> getTests() {
        return tests;
    }

    @PostMapping
    public String addTest(@RequestBody TestCase test) {
        tests.add(test);
        return "Test Added Successfully";
    }
}