package com.mydealer.bootstrap;

import com.mydealer.dal.dataobject.exampleDo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = "com.mydealer")
public class CarDealerApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(CarDealerApplication.class, args);
        exampleDo obj = ctx.getBean(exampleDo.class);
        obj.testOutput();  // h
        System.out.println("所有 Service Bean:");
        String[] serviceBeans = ctx.getBeanNamesForAnnotation(org.springframework.stereotype.Service.class);
        for(String b : serviceBeans) System.out.println(b);

        System.out.println("所有 Repository/Mapper Bean:");
        String[] repoBeans = ctx.getBeanNamesForAnnotation(org.springframework.stereotype.Repository.class);
        for(String b : repoBeans) System.out.println(b);
    }
}
