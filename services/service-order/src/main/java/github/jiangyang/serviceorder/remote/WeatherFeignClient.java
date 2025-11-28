package github.jiangyang.serviceorder.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "weather-service",
        url = "https://freecityid.market.alicloudapi.com"
)
public interface WeatherFeignClient {

    @PostMapping(
            value = "/whapi/json/alicityweather/briefaqi",
            // 只接受表单类型的数据
            consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    String getAQI(
            @RequestHeader("Authorization") String authorization,
            @RequestParam("cityId") String cityId,
            @RequestParam("token") String token
    );
}
