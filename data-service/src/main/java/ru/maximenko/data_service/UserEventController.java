package ru.maximenko.data_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserEventController {

    private final UserEventRepository userEventRepository;

    @GetMapping("/events")
    public List<UserEvent> getEvents() {
        return userEventRepository.findAll();
    }
}
