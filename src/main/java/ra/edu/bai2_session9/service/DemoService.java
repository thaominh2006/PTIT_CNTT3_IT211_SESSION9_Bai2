package ra.edu.bai2_session9.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);
    public void applyDiscount(String userId, String code) {
        if (code.equals("VIP")) {
            logger.info("Áp dụng thành công mã VIP cho user: {}", userId);
        }
        else if (code.equals("EXPIRED")) {
            logger.warn("Mã giảm giá đã hết hạn - user: {}, code: {}", userId, code);
        }
        else {
            logger.error("Lỗi hệ thống: Mất kết nối Database khi kiểm tra mã - user: {}, code: {}", userId, code);
        }
    }
}
