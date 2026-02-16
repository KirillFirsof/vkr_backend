package ru.ulstu.vkr.infrastructure.web;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ru.ulstu.vkr.application.dto.TestDto;
import ru.ulstu.vkr.application.service.TestService;

@RestController
@RequestMapping("/api/test")
public class TestController {
    
    private final TestService testService;
    
    public TestController(TestService testService) {
        this.testService = testService;
    }
    
    @PostMapping("/add")
    public TestDto addMessage(@RequestParam String message) {
        return testService.createMessage(message);
    }
    
    @GetMapping("/all")
    public List<TestDto> getAllMessages() {
        return testService.getAllMessages();
    }
    
    @GetMapping("/count")
    public long count() {
        return testService.getCount();
    }
    
    @DeleteMapping("/clear")
    public String clearAll() {
        testService.deleteAll();
        return "Все записи удалены";
    }
}