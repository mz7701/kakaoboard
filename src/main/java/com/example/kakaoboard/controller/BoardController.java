package com.example.kakaoboard.controller;

import com.example.kakaoboard.domain.board.Board;
import com.example.kakaoboard.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/boards")
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("boards", boardService.findAll());
        return "list";
    }

    @GetMapping("/create")
    public String createForm() {
        return "create";
    }

    @PostMapping("/create")
    public String create(Board board) {
        boardService.save(board);
        return "redirect:/boards";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        boardService.findById(id).ifPresent(board -> model.addAttribute("board", board));
        return "view";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        boardService.findById(id).ifPresent(board -> model.addAttribute("board", board));
        return "update";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Board board) {
        board.setId(id);
        boardService.save(board);
        return "redirect:/boards/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        boardService.deleteById(id);
        return "redirect:/boards";
    }
}
