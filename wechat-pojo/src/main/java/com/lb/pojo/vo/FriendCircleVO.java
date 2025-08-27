package com.lb.pojo.vo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.lb.pojo.Comment;
import com.lb.pojo.FriendCircleLiked;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class FriendCircleVO implements Serializable {

    private String friendCircleId;
    private String userId;
    private String userNickname;
    private String userFace;
    private String words;
    private String images;
    private LocalDateTime publishTime;

    private Boolean doILike = false;
    private List<FriendCircleLiked> likedFriends = new ArrayList<>();
    private List<CommentVO> commentList = new ArrayList<>();
}
