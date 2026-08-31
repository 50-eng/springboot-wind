package com.example.springbootwind;

import com.example.springbootwind.demand.User;
import com.example.springbootwind.mapper.UserMapperzhu;
import com.example.springbootwind.mapper.UserXmlMapper;
//import com.example.springbootwind.service.Userservice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.List;

@SpringBootTest
class SpringbootWindApplicationTests {
    @Autowired
    private UserMapperzhu usermapperzhu;
    @Test
    public void testfindall() {
        List<User> users = usermapperzhu.finAll();
        System.out.println(users);
    }

    @Autowired
    private UserXmlMapper userxmlmapper;
    @Test
    public void testfindall2() {
        List<User> users2 = userxmlmapper.findall();
        System.out.println(users2);
    }

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Test
    void contextLoads() {
        //向redis中添加数据
        redisTemplate.opsForValue().set("keys", "value值");

        //根据键值取出数据
        System.out.println(redisTemplate.opsForValue().get("keys"));
    }

//    @Autowired
//    Userservice usercondition;
//    @Test
//    public void condition(){
//        usercondition.test("1", null, null);
//    }

}
