package com.salonTop.controller;




import com.salonTop.entity.DTO.FeedbackRequest;
import com.salonTop.entity.Feedback;
import com.salonTop.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedbacks")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping("/AddFeedback")
    public ResponseEntity<Feedback> giveFeedback(@RequestBody FeedbackRequest req) {
        return ResponseEntity.ok(feedbackService.giveFeedback(req));
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<Feedback>> byCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(feedbackService.listFeedbacksByCustomer(id));
    }



    @GetMapping("/AllFeedback")
    public ResponseEntity<List<Feedback>> all() {
        return ResponseEntity.ok(feedbackService.listAllFeedbacks());
    }

}

