package com.example.springbootwind.mapper;

import com.example.springbootwind.demand.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapperzhu {
    @Select("select * from tb_user")
    public List<User> finAll();
}
