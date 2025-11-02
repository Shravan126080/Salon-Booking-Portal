package com.salonTop.service;




import com.salonTop.entity.DTO.FeedbackRequest;
import com.salonTop.entity.Feedback;

import java.util.List;

public interface FeedbackService {
    Feedback giveFeedback(FeedbackRequest req);
    List<Feedback> listFeedbacksByCustomer(Long customerId);

    List<Feedback> listAllFeedbacks();

}
