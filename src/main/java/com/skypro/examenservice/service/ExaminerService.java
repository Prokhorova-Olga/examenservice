package com.skypro.examenservice.service;

import com.skypro.examenservice.domain.Question;

import java.util.Collection;

public interface ExaminerService {

    Collection<Question> getQuestions(int amount);
}
