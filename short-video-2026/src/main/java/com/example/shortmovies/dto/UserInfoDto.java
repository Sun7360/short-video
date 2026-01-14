package com.example.shortmovies.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class UserInfoDto {
    private Integer uid;
    private String username;
    private String password;
    private String phone;
    private Integer status;
    private String avator;
    //格式化日期输出格式
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;
}
