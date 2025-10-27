package ua.edu.ucu.apps.lab8.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data 
@NoArgsConstructor
@AllArgsConstructor
public class Flower {

        String flowertype;
        String flowercolor;
        double price;
        boolean availible;
}
