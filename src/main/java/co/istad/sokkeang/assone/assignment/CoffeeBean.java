package co.istad.sokkeang.assone.assignment;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Setter
@Getter

public class CoffeeBean {
    private String code;
    private String name;
    private double price;
    private boolean isAvailable;

   public CoffeeBean(){
       this.code = UUID.randomUUID().toString().substring(0, 8);
   }
}

