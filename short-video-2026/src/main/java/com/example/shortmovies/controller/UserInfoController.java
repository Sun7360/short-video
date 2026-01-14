package com.example.shortmovies.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.shortmovies.dto.UserInfoDto;
import com.example.shortmovies.entity.UserInfo;
import com.example.shortmovies.service.UserInfoService;
import com.example.shortmovies.utils.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@Tag(name = "用户接口")
@Slf4j //日志注解
@RequestMapping("user") //给当前统一添加父级路径user
@RestController //Restful 接口注解
public class UserInfoController {
    //注入用户服务接口
    @Resource
    private UserInfoService userInfoService;

    @Operation(summary = "用户登录接口")
    @GetMapping("login")
    public R login(@RequestParam String username,
                   @RequestParam String password) {
        //根据用户名查找用户对象
        UserInfo userInfo = userInfoService.getUserByName(username);
        if (userInfo == null) {
            return R.failed("您登录的用户名或者密码错误！");
        } else {
            if (userInfo.getPassword().equals(password)) {
                //登录成功返回用户对象
                return R.success(userInfo);
            } else {
                return R.failed("您登录的用户名或者密码错误！");
            }
        }
    }

    @Operation(summary = "获取所有用户列表接口")
    @GetMapping("/all")
    public R userAll() {
        List<UserInfo> userList = userInfoService.list();
        return R.success(userList);
    }

    /**
     * 分页查询用户列表
     * @param pageNum 页码
     * @param pageSize 每页行数
     * @return
     */
    @Operation(summary = "分页查询用户列表接口")
    @GetMapping("page")
    public IPage<UserInfoDto> userPages(Integer pageNum, Integer pageSize) {
        IPage<UserInfoDto> userPage = userInfoService.selectUserPage(pageNum, pageSize);
        return userPage;
    }

    /**
     * 注册用户接口
     * @param userInfo
     * @RequestBody 表示接收的数据是json数据
     */
    @Operation(summary = "注册用户接口")
    @PostMapping("/registor")
    public R registor(@RequestBody UserInfo userInfo) {
        try {
            //保存用户信息
            userInfoService.save(userInfo);
            return R.success("注册成功！");
        } catch (Exception e) {
            log.error("注册失败"+e.getMessage());
            return R.failed("注册失败！");
        }
    }

    @Operation(summary = "修改用户接口")
    @PutMapping("/update")
    public R updateUser(@RequestBody UserInfo userInfo) {
        try {
            //修改用户信息
            userInfoService.save(userInfo);
            return R.success("修改成功！");
        } catch (Exception e) {
            log.error("修改失败"+e.getMessage());
            return R.failed("修改失败！");
        }
    }

    /**
     * 删除用户
     * @param uid 用户ID
     * @return
     */
    @Operation(summary = "删除用户接口")
    @DeleteMapping("/delete/{uid}")
    public R deleteUser(@PathVariable Integer uid) {
        try {
            //删除用户信息
            userInfoService.removeById(uid);
            return R.success("删除成功！");
        } catch (Exception e) {
            log.error("删除失败"+e.getMessage());
            return R.failed("删除失败！");
        }
    }
}
