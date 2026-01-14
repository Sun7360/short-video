package com.example.shortmovies.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.shortmovies.dto.UserInfoDto;
import com.example.shortmovies.entity.UserInfo;
/**
 * 普通用户服务层接口， 继承IService接口，拥有常规的增删改查功能
 */
public interface UserInfoService extends IService<UserInfo> {
    /**
     * 根据用户名查找用户对象
     * @param username
     * @return
     */
    UserInfo getUserByName(String username);

    /**
     * 分页查询
     * @param pageNum 页码
     * @param pageSize 每页行数
     * @return
     */
    IPage<UserInfoDto>selectUserPage(Integer pageNum, Integer pageSize);

    /**
     * 用户注册服务
     * @param userInfo
     */
    void registerUser(UserInfo userInfo);
}
