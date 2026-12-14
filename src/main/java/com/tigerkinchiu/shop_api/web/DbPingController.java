package com.tigerkinchiu.shop_api.web;

import com.tigerkinchiu.shop_api.common.ApiResponse;
import com.tigerkinchiu.shop_api.user.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/db")
public class DbPingController {

    private final DataSource dataSource;
    private final UserRepository userRepository;

    public DbPingController(DataSource dataSource, UserRepository userRepository) {
        this.dataSource = dataSource;
        this.userRepository = userRepository;
    }

    @GetMapping("/ping")
    public ApiResponse<Map<String, Object>> ping() throws SQLException {
        Map<String, Object> result = new LinkedHashMap<>();
        try (Connection conn = dataSource.getConnection()) {
            result.put("database", conn.getCatalog());
            result.put("dbUser", conn.getMetaData().getUserName());
            result.put("url", conn.getMetaData().getURL());
        }
        result.put("userCount", userRepository.count());
        return ApiResponse.ok(result);
    }
}