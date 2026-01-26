package com.mycompany.test;

import com.mycompany.quanlyhosobenhnhan.util.PasswordUtil;

public class TestPassword {
    public static void main(String[] args) {
        System.out.println(
                PasswordUtil.verify("admin123",
                        "240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9"));
        // true
    }
}