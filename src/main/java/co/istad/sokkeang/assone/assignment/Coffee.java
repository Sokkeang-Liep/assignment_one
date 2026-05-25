package co.istad.sokkeang.assone.assignment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@NoArgsConstructor
@Setter
@Getter

public class Coffee {
    String code;
    String name;
    double price;
    boolean isAvailable;
}
