package co.istad.sokkeang.assone.assignment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.ArrayList;

@Configuration
public class CoffeeConfig {

    @Bean (name= "cappuccino")
    public CoffeeBean coffee1(){
        CoffeeBean coffeeBean = new CoffeeBean();
        coffeeBean.setName("Cappuccino");
        coffeeBean.setPrice(2.5);
        coffeeBean.setAvailable(true);
        return coffeeBean;
    }

    @Bean (name= "greenTea")
    public CoffeeBean coffee2(){
        CoffeeBean coffeeBean = new CoffeeBean();
        coffeeBean.setName("Green Tea");
        coffeeBean.setPrice(1.5);
        coffeeBean.setAvailable(true);
        return coffeeBean;
    }

    @Bean (name= "hotCoffee")
    public CoffeeBean coffee3(){
        CoffeeBean coffeeBean = new CoffeeBean();
        coffeeBean.setName("Hot Coffee");
        coffeeBean.setPrice(2.5);
        coffeeBean.setAvailable(true);
        return coffeeBean;
    }

    @Bean
    public ArrayList<CoffeeBean> coffeeList() {
        ArrayList<CoffeeBean> list = new ArrayList<>();

        list.add(coffee1());
        list.add(coffee2());
        list.add(coffee3());

        return list;
    }

}
