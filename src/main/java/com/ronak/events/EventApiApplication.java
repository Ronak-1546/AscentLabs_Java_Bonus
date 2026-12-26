package com.ronak.events;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@SpringBootApplication
@RestController
@RequestMapping("/events")
public class EventApiApplication {
    public record Event(int id, String name, String date, List<String> attendees) {}
    public record EventRequest(String name, String date) {}
    public record Registration(String student) {}

    private final Map<Integer, Event> events = new LinkedHashMap<>();

    public static void main(String[] args) {
        SpringApplication.run(EventApiApplication.class, args);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public synchronized Event create(@RequestBody EventRequest request) {
        require(request.name());
        require(request.date());
        int id = events.size() + 1;
        Event event = new Event(id, request.name(), request.date(), new ArrayList<>());
        events.put(id, event);
        return event;
    }

    @GetMapping
    public synchronized List<Event> list() {
        return new ArrayList<>(events.values());
    }

    @PostMapping("/{id}/register")
    public synchronized Event register(@PathVariable int id, @RequestBody Registration request) {
        Event event = events.get(id);
        if (event == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        require(request.student());
        if (event.attendees().contains(request.student())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already registered");
        }
        event.attendees().add(request.student());
        return event;
    }

    private void require(String value) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing field");
        }
    }
}
