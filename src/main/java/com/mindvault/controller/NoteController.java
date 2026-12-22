package com.mindvault.controller;


import com.mindvault.common.Result;
import com.mindvault.model.CreateNoteRequest;
import com.mindvault.model.Note;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/*@RestController
@RequestMapping("api/notes")
public class NoteController {
    private final List<Note> noteStore = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // 启动时先预置一条数据，方便马上测查询
    public NoteController() {
        noteStore.add(new Note(
                idGenerator.getAndIncrement(),
                "欢迎来到 MindVault",
                "这是我第一个符合企业规范的 Spring Boot 3 接口",
                LocalDateTime.now()
        ));
    }

    // 接口 1：查询全部笔记（GET /api/notes）
    @GetMapping
    public Result<List<Note>> listNotes() {
        return Result.success(noteStore);
    }

    // 接口 2：按 ID 查单条笔记（GET /api/notes/1）
    @GetMapping("/{id}")
    public Result<Note> getNoteById(@PathVariable Long id) {
        for (Note note : noteStore) {
            if (note.id().equals(id)) {
                return Result.success(note);
            }
        }
        return Result.error(404, "找不到 ID 为 " + id + " 的笔记");
    }

    // 接口 3：新增一条笔记（POST /api/notes）
    @PostMapping
    public Result<Note> createNote(@RequestBody CreateNoteRequest request) {
        if (request.title() == null || request.title().isBlank()) {
            return Result.error(400, "笔记标题不能为空");
        }
        Note newNote = new Note(
                idGenerator.getAndIncrement(),
                request.title(),
                request.content(),
                LocalDateTime.now()
        );
        noteStore.add(newNote);
        return Result.success(newNote);
    }

}*/
