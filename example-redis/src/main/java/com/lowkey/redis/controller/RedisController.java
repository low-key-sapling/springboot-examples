package com.lowkey.redis.controller;

import com.lowkey.common.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisController {
    @Autowired
    private StringRedisTemplate redisTemplate;

    @PostMapping("/set")
    public Result<String> set(@RequestParam String key, @RequestParam String value) {
        redisTemplate.opsForValue().set(key, value);
        return Result.ok("Set success");
    }

    @GetMapping("/get")
    public Result<String> get(@RequestParam String key) {
        String val = redisTemplate.opsForValue().get(key);
        return Result.ok(val);
    }
}
