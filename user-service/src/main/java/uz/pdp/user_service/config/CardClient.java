package uz.pdp.user_service.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import uz.pdp.user_service.dto.ApiResponse;

@FeignClient("CARD-SERVICE")
public interface CardClient {
    @DeleteMapping("/api/cards/userId/{userId}")
    ApiResponse<?> deleteCardByUserId(@PathVariable Integer userId);
}
