package com.example.shortmovies.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.shortmovies.dto.UserInfoDto;
import com.example.shortmovies.entity.UserInfo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 定义读者的数据访问操作接口， 继承BaseMapper父类，可获得基础的增删
 改查操作
 */
public interface UserInfoMapper extends BaseMapper<UserInfo> {
    /**
     * 根据用户名查找当前用户
     * @param username 用户名
     * @return 用户对象
     */
    @Select("select * from user_info where username = #{username}")
    public UserInfo selectByUsername(String username);


    /**
     * 自定义SQL分页（联表查询示例）
     * @param page 分页对象（必须作为第一个参数）
     * @return 分页结果
     */
    @Select("SELECT u.* FROM user_info u")
    IPage<UserInfoDto> selectUserPage(Page<UserInfoDto> page);

}
