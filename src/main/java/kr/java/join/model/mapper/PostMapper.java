package kr.java.join.model.mapper;

import kr.java.join.model.domain.Post;
import kr.java.join.model.dto.PostByUserDTO;
import kr.java.join.model.dto.PostByUserRecommendDTO;
import kr.java.join.model.dto.PostDTO;
import kr.java.join.model.dto.PostWithNicknameDTO;

import java.util.List;

public interface PostMapper { // 게시글
    int insert(Post post);
    // 1:M Mapping -> collection사용 목적
    PostByUserDTO findByUsername(String username);
    List<PostWithNicknameDTO> findAll(String username); // 본인의 추천여부를 보려고 함.
    PostByUserRecommendDTO findByRecommend(String username); // 유저가 추천한 게시글 모음

    List<PostDTO> findByIds(int... ids); //... -> 배열형태

    int insertPostsBatch(List<Post> posts);

    List<PostDTO> findWithKeyword(String keyword);
}
