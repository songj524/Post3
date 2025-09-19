package com.du.post1.controller;

import com.du.post1.domain.Post;
import com.du.post1.mapper.PostMapper;
import com.du.post1.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.PostConstruct;
import java.sql.SQLOutput;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostMapper postMapper;
    private final PostService postService;

    // 게시물 목록
    @GetMapping("/posts")
    public String List(@RequestParam(defaultValue = "1") int page, Model model){
        int pageSize = 5; // 최대가져오는 행의 개수
        int blockSize = 10;
        int totalCount = postService.count(); //총게시물 수
        int totalPages = (int) Math.ceil((double)totalCount / pageSize);
        int offset = (page - 1) * pageSize; // 데이터를 몇 개를 건너뛸지

        model.addAttribute("posts",postService.findPage(offset, pageSize));
        model.addAttribute("currentPage",page);
        model.addAttribute("totalPages",totalPages);

        //페이지 네비게이션 계산
        int currentBlock = (page - 1) / blockSize;
        int startPage = currentBlock * blockSize + 1;
        int endPage = Math.min(startPage + blockSize - 1, totalPages);

        model.addAttribute("startPage",startPage);
        model.addAttribute("endPage",endPage);
        model.addAttribute("blockSize",blockSize);

        return "list";
    }

    // 글 작성 폼
    @GetMapping("/posts/new")
    public String createForm(){
        return "form"; // /WEB-INF/jsp/form.jsp(작성용)
    }

    // 글 작성 처리
    @PostMapping("/posts")
    public String create(@RequestParam String title,
                         @RequestParam String content,
                         @RequestParam String writer){
        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setWriter(writer);
        postService.create(post);
        return "redirect:/posts";
    }

    //게시물 상세보기
    @GetMapping("/posts/{id}")
    public String detail(@PathVariable Long id, Model model){
        Post post = postService.findById(id);
        model.addAttribute("post",post);
        return "detail";
    }

    // 게시물 삭제
    @PostMapping("/posts/{id}/delete")
    public String delete(@PathVariable Long id){
        postService.delete(id);
        return "redirect:/posts";
    }


    @GetMapping("/posts/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        Post post = postService.findById(id);
        model.addAttribute("post",post);
        return "form";
    }

    @PostMapping("/posts/{id}/edit")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String content,
                         @RequestParam String writer){
        Post post = new Post();
        post.setId(id);
        post.setTitle(title);
        post.setContent(content);
        post.setWriter(writer);
        postService.update(post);
        return "redirect:/posts/" + id;
    }

//    @PostConstruct
    public void init(){
        for(int i = 1; i <= 30; i++){
            Post post = new Post();
            post.setTitle("테스트 제목 "+ i);
            post.setContent("이것은 테스트 내용입니다. 번호: " +i);
            post.setWriter("작성자" +(i % 5 +1));
            postService.create(post);
        }
        System.out.println("테스트 게시글 30개 생성 완료!");
    }
}