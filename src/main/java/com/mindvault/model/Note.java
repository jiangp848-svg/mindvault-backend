package com.mindvault.model;
import java.time.LocalDateTime;
/*
* 笔记实体类
* */

// Java 17 的 record 语法：一行代码自动生成构造器、字段和读取方法
public record Note(Long id, String title, String content, LocalDateTime createdAt) {
}
