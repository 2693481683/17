package com.example.homework.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.homework.entity.Homework;
import com.example.homework.entity.HomeworkSubmission;

import java.util.List;

public interface HomeworkService {
    Homework create(Homework homework);
    Homework update(Homework homework);
    void delete(Long id);
    Homework findById(Long id);
    List<Homework> findByCourseId(Long courseId);
    HomeworkSubmission submit(Long homeworkId, Long userId, String content, String attachment);
    HomeworkSubmission grade(Long submissionId, Integer score, String feedback);
    HomeworkSubmission findSubmissionById(Long id);
    IPage<HomeworkSubmission> findSubmissionsByHomework(Long homeworkId, int page, int size);
    IPage<HomeworkSubmission> findSubmissionsByUser(Long userId, int page, int size);
}