package github.jiangyang.serviceproduct;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
class ServiceProductApplicationTests {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private NacosDiscoveryClient nacosDiscoveryClient;

    @Test
    void Test_NacosDiscoveryClient() {
        List<String> services = nacosDiscoveryClient.getServices();
        for (String service : services) {
            System.out.println("service-" + service);
            List<ServiceInstance> instances = nacosDiscoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                System.out.println("ip: " + instance.getHost() + "port: " + instance.getPort());
            }
        }
    }

    @Test
    void Test_DiscoveryClient() {
        for (String service : discoveryClient.getServices()) {
            System.out.println("service-" + service);
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                System.out.println("ip" + instance.getHost() + "port" + instance.getPort());
            }
        }
    }

}
