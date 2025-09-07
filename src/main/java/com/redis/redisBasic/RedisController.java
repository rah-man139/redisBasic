package com.redis.redisBasic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cache")
public class RedisController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @PostMapping("/put")
    public String putData(@RequestParam String key, @RequestParam String value){
        redisTemplate.opsForValue().set(key, value);
        return "Stored key=" + key;
    }

    @GetMapping("/get")
    public String getData(@RequestParam String key){
        return redisTemplate.opsForValue().get(key);
    }
}
