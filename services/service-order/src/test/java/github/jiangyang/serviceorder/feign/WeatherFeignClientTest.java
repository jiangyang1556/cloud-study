package github.jiangyang.serviceorder.feign;

import github.jiangyang.serviceorder.remote.WeatherFeignClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WeatherFeignClientTest {
    @Autowired
    private WeatherFeignClient weatherFeignClient;

    @Test
    public void weatherAQITest() {
        String aqi = weatherFeignClient.getAQI("APPCODE ae8486ef66934be0ac40eebcc2b1e71c", "2", "46e13b7aab9bb77ee3358c3b672a2ae4");
        System.out.println(aqi);
    }
}
