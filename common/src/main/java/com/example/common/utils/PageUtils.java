package com.example.common.utils;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

@Data
public class PageResult<T> {
    
    private List<T> records;
    private long total;
    private int page;
    private int size;
    private long totalPages;
    
    public PageResult(IPage<T> page) {
        this.records = page.getRecords();
        this.total = page.getTotal();
        this.page = (int) page.getCurrent();
        this.size = (int) page.getSize();
        this.totalPages = page.getPages();
    }
    
    public static <T> PageResult<T> of(IPage<T> page) {
        return new PageResult<>(page);
    }
    
    public static <T> Page<T> createPage(int pageNum, int pageSize) {
        Page<T> page = new Page<>();
        page.setCurrent(pageNum);
        page.setSize(pageSize);
        return page;
    }
}