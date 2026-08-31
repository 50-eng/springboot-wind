//package com.example.springbootwind.service;
//
//import com.example.springbootwind.demand.User;
//import com.example.springbootwind.mapper.UserXmlMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class Userservice {
//
//    @Autowired
//    UserXmlMapper userxmlmapper;
//    public void test(String id, String username, String password){
//        User condition1 = new User();
//        condition1.setId(id);
//        List<User> result1 = userxmlmapper.selectUserByCondition(condition1);
//        System.out.println("返回值：" + result1);
//    }
//
//}
