package com.example.qa.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.qa.entity.Answer;
import com.example.qa.entity.Question;
import com.example.qa.mapper.AnswerMapper;
import com.example.qa.mapper.QuestionMapper;
import com.example.qa.service.QAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QAServiceImpl implements QAService {

    @Autowired
    private QuestionMapper questionMapper;
    
    @Autowired
    private AnswerMapper answerMapper;

    @Override
    public Question createQuestion(Question question) {
        question.setStatus(1);
        question.setAnswerCount(0);
        question.setCreatedAt(LocalDateTime.now());
        question.setUpdatedAt(LocalDateTime.now());
        questionMapper.insert(question);
        return question;
    }

    @Override
    public Question updateQuestion(Question question) {
        question.setUpdatedAt(LocalDateTime.now());
        questionMapper.updateById(question);
        return question;
    }

    @Override
    public void deleteQuestion(Long id) {
        questionMapper.deleteById(id);
    }

    @Override
    public Question findQuestionById(Long id) {
        return questionMapper.selectById(id);
    }

    @Override
    public IPage<Question> findQuestionsByCourse(Long courseId, int page, int size) {
        return questionMapper.findByCourseId(new Page<>(page, size), courseId);
    }

    @Override
    public IPage<Question> findQuestionsByUser(Long userId, int page, int size) {
        return questionMapper.findByUserId(new Page<>(page, size), userId);
    }

    @Override
    public Answer createAnswer(Long questionId, Long userId, String content) {
        Question question = questionMapper.selectById(questionId);
        if (question == null) {
            throw new RuntimeException("问题不存在");
        }
        
        Answer answer = new Answer();
        answer.setQuestionId(questionId);
        answer.setUserId(userId);
        answer.setContent(content);
        answer.setIsAccepted(0);
        answer.setCreatedAt(LocalDateTime.now());
        answer.setUpdatedAt(LocalDateTime.now());
        answerMapper.insert(answer);
        
        question.setAnswerCount(question.getAnswerCount() + 1);
        question.setUpdatedAt(LocalDateTime.now());
        questionMapper.updateById(question);
        
        return answer;
    }

    @Override
    public Answer updateAnswer(Long id, String content) {
        Answer answer = answerMapper.selectById(id);
        if (answer == null) {
            throw new RuntimeException("回答不存在");
        }
        
        answer.setContent(content);
        answer.setUpdatedAt(LocalDateTime.now());
        answerMapper.updateById(answer);
        
        return answer;
    }

    @Override
    public void deleteAnswer(Long id) {
        Answer answer = answerMapper.selectById(id);
        if (answer != null) {
            Question question = questionMapper.selectById(answer.getQuestionId());
            if (question != null) {
                question.setAnswerCount(Math.max(0, question.getAnswerCount() - 1));
                questionMapper.updateById(question);
            }
        }
        answerMapper.deleteById(id);
    }

    @Override
    public Answer acceptAnswer(Long questionId, Long answerId) {
        Question question = questionMapper.selectById(questionId);
        if (question == null) {
            throw new RuntimeException("问题不存在");
        }
        
        Answer answer = answerMapper.selectById(answerId);
        if (answer == null) {
            throw new RuntimeException("回答不存在");
        }
        
        List<Answer> existingAnswers = answerMapper.findByQuestionId(questionId);
        for (Answer a : existingAnswers) {
            a.setIsAccepted(0);
            answerMapper.updateById(a);
        }
        
        answer.setIsAccepted(1);
        answer.setUpdatedAt(LocalDateTime.now());
        answerMapper.updateById(answer);
        
        question.setStatus(2);
        question.setUpdatedAt(LocalDateTime.now());
        questionMapper.updateById(question);
        
        return answer;
    }

    @Override
    public List<Answer> findAnswersByQuestion(Long questionId) {
        return answerMapper.findByQuestionId(questionId);
    }

    @Override
    public List<Answer> findAnswersByUser(Long userId) {
        return answerMapper.findByUserId(userId);
    }
}