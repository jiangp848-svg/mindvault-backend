package com.mindvault.model;

/*
* 专门用来接收前端发来的新建参数
* */
public record CreateNoteRequest (String title,String content){
}
