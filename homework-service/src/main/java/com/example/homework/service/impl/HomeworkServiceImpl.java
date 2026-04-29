package com.example.homework.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.homework.entity.Homework;
import com.example.homework.entity.HomeworkSubmission;
import com.example.homework.mapper.HomeworkMapper;
import com.example.homework.mapper.HomeworkSubmissionMapper;
import com.example.homework.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    @Autowired
    private HomeworkMapper homeworkMapper;
    
    @Autowired
    private HomeworkSubmissionMapper submissionMapper;

    @Override
    public Homework create(Homework homework) {
        homework.setStatus(1);
        homework.setCreatedAt(LocalDateTime.now());
        homework.setUpdatedAt(LocalDateTime.now());
        homeworkMapper.insert(homework);
        return homework;
    }

    @Override
    public Homework update(Homework homework) {
        homework.setUpdatedAt(LocalDateTime.now());
        homeworkMapper.updateById(homework);
        return homework;
    }

    @Override
    public void delete(Long id) {
        homeworkMapper.deleteById(id);
    }

    @Override
    public Homework findById(Long id) {
        return homeworkMapper.selectById(id);
    }

    @Override
    public List<Homework> findByCourseId(Long courseId) {
        return homeworkMapper.findByCourseId(courseId);
    }

    @Override
    public HomeworkSubmission submit(Long homeworkId, Long userId, String content, String attachment) {
        Homework homework = homeworkMapper.selectById(homeworkId);
        if (homework == null) {
            throw new RuntimeException("作业不存在");
        }
        
        HomeworkSubmission existing = submissionMapper.findByHomeworkAndUser(homeworkId, userId);
        if (existing != null) {
            existing.setContent(content);
            existing.setAttachment(attachment);
            existing.setStatus(1);
            existing.setSubmittedAt(LocalDateTime.now());
            existing.setUpdatedAt(LocalDateTime.now());
            submissionMapper.updateById(existing);
            return existing;
        }
        
        HomeworkSubmission submission = new HomeworkSubmission();
        submission.setHomeworkId(homeworkId);
        submission.setUserId(userId);
        submission.setContent(content);
        submission.setAttachment(attachment);
        submission.setStatus(1);
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setCreatedAt(LocalDateTime.now());
        submission.setUpdatedAt(LocalDateTime.now());
        submissionMapper.insert(submission);
        
        return submission;
    }

    @Override
    public HomeworkSubmission grade(Long submissionId, Integer score, String feedback) {
        HomeworkSubmission submission = submissionMapper.selectById(submissionId);
        if (submission == null) {
            throw new RuntimeException("提交记录不存在");
        }
        
        submission.setScore(score);
        submission.setFeedback(feedback);
        submission.setStatus(2);
        submission.setGradedAt(LocalDateTime.now());
        submission.setUpdatedAt(LocalDateTime.now());
        submissionMapper.updateById(submission);
        
        return submission;
    }

    @Override
    public HomeworkSubmission findSubmissionById(Long id) {
        return submissionMapper.selectById(id);
    }

    @Override
    public IPage<HomeworkSubmission> findSubmissionsByHomework(Long homeworkId, int page, int size) {
        return submissionMapper.findByHomeworkId(new Page<>(page, size), homeworkId);
    }

    @Override
    public IPage<HomeworkSubmission> findSubmissionsByUser(Long userId, int page, int size) {
        return submissionMapper.findByUserId(new Page<>(page, size), userId);
    }
}