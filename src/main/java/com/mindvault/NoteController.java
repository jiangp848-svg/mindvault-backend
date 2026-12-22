package com.mindvault;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class NoteController {
    /*
    * 创建好Note类之后，把列表存的东西从String换成Note对象
    *
    * */
    //现在列表里面存的是一个个完整的Note对象
    ArrayList<Note> notes = new ArrayList<>();

    //用一个普通的整数，每存一条笔记就加1，当他的编号
    int nextId = 1;

    //接口1：新增一条笔记（post请求）
    @PostMapping("/notes")
    public Note addNote(@RequestBody Note note){
        note.setId(nextId);
        nextId++;
        notes.add(note);
        return note;
    }

    //接口2：查出全部笔记(get请求)
    @GetMapping("/notes")
    public ArrayList<Note> listNotes(){
        return notes;
    }

    //接口3：按照id查询单条笔记
    @GetMapping("/notes/get")
    public Note getNote(int id){
        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);
            if(note.getId() == id){
                return note;
            }
        }
        return null;
    }

    // 接口4： 按照id删除单条笔记
    @DeleteMapping("/notes/delete")
    public String deleteNote(int id){
        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);
            if (note.getId() == id){
                notes.remove(i); //和查的唯一区别：找到后直接按位置删除
                return "删除成功";
            }
        }
        return "找不到这条笔记，删除失败";
    }


    //修改笔记
    @PutMapping("/notes/update")
    public Note updateNote(@RequestBody Note newNote){
        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);
            if(note.getId() == newNote.getId()){
                note.setTitle(newNote.getTitle());
               note.setContent(newNote.getContent());
               return note;
            }
        }
        return null;
    }

}
