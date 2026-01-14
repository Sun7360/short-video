package com.example.shortmovies.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.shortmovies.dto.UserInfoDto;
import com.example.shortmovies.entity.UserInfo;
import com.example.shortmovies.mapper.UserInfoMapper;
import com.example.shortmovies.service.UserInfoService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户信息服务的实现类
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>implements UserInfoService {

    //注入UserInfoMapper
    @Resource
    private UserInfoMapper userInfoMapper;

    @Override
    public UserInfo getUserByName(String username) {
        return userInfoMapper.selectByUsername(username);
    }

    @Override
    public IPage<UserInfoDto> selectUserPage(Integer pageNum, Integer pageSize) {
        // 1. 创建分页对象：Page<实体类>(当前页, 每页条数)
        Page<UserInfoDto> page = new Page<>(pageNum, pageSize);
        // 2.分页查询
        IPage<UserInfoDto> userPage = userInfoMapper.selectUserPage(page);
        return userPage;
    }

    @Override
    @Transactional //事务处理注解
    public void registerUser(UserInfo userInfo) {
        userInfoMapper.insert(userInfo);
    }
}
