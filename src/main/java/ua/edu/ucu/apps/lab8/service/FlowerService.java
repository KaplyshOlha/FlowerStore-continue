package ua.edu.ucu.apps.lab8.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ua.edu.ucu.apps.lab8.model.Flower;

@Service
public class FlowerService {
    public List<Flower> getFlowers() {
        return List.of(new Flower("Rose", "Red",
         160, true));
    }
}
