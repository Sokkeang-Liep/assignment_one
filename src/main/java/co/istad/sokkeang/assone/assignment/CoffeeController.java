package co.istad.sokkeang.assone.assignment;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@Slf4j
@RestController
public class CoffeeController {

    private final ArrayList<CoffeeBean> coffeeBeanList;

    public CoffeeController(ArrayList<CoffeeBean> coffeeBeanList) {
        this.coffeeBeanList = coffeeBeanList;
    }
    
    @GetMapping("/api/coffees")
    public ArrayList<CoffeeBean> getCoffee() {
        return coffeeBeanList;
    }
}
