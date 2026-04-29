package com.example.qa.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.qa.entity.Answer;
import com.example.qa.entity.Question;

import java.util.List;

public interface QAService {
    Question createQuestion(Question question);
    Question updateQuestion(Question question);
    void deleteQuestion(Long id);
    Question findQuestionById(Long id);
    IPage<Question> findQuestionsByCourse(Long courseId, int page, int size);
    IPage<Question> findQuestionsByUser(Long userId, int page, int size);
    Answer createAnswer(Long questionId, Long userId, String content);
    Answer updateAnswer(Long id, String content);
    void deleteAnswer(Long id);
    Answer acceptAnswer(Long questionId, Long answerId);
    List<Answer> findAnswersByQuestion(Long questionId);
    List<Answer> findAnswersByUser(Long userId);
}