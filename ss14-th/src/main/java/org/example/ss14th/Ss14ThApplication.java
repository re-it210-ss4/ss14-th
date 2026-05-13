package org.example.ss14th;

import org.example.ss14th.service.BankingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Ss14ThApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Ss14ThApplication.class, args);
        BankingService bankingService = context.getBean(BankingService.class);

        System.out.println("--- Đang kiểm tra kết nối và dữ liệu ---");
        try {
            // Thử gọi test với ID 1
            bankingService.testCache(1L);
        } catch (Exception e) {
            System.err.println("LỖI: Không tìm thấy tài khoản ID = 1. Hãy kiểm tra lại bảng 'accounts' trong MySQL!");
        }
    }
}