package com.du.post1.service;

import com.du.post1.domain.Post;
import com.du.post1.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor //생성자를 만들어주는 효과가 있다. 생성자 코딩을 안해도 된다.
public class PostService {
    private final PostMapper postMapper;

    public List<Post> findAll() {
        return postMapper.findAll();
    }

    public Post findById(Long id) {
        return postMapper.findById(id);
    }

    public void create(Post post) {
        postMapper.insert(post);
    }

    public void update(Post post) {
        postMapper.update(post);
    }

    public void delete(Long id) {
        postMapper.delete(id);
    }

    public List<Post> findPage(int offset, int limit) {
        return postMapper.findPage(offset, limit);
    }

    public int count() {
        return postMapper.count();
    }
}