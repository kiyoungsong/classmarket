package com.kiyoung.classmarket.global.health

import com.kiyoung.classmarket.global.common.ApiResponse
import com.kiyoung.classmarket.global.error.BusinessException
import com.kiyoung.classmarket.global.error.ErrorCode
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HealthController {
    @GetMapping("/health")
    fun health(): ApiResponse<String> = ApiResponse.ok("OK")

    @GetMapping("/health/error")
    fun healthError(): Nothing {
        throw BusinessException(ErrorCode.NOT_FOUND);
    }
}