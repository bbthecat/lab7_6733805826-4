package com.example.demo.service;

import com.example.demo.model.Game;
import com.example.demo.repository.GameRepository;
import com.example.demo.strategy.DiscountContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    @Autowired
    public GameService(GameRepository gameRepository, DiscountContext discountContext) {
        this.gameRepository = gameRepository;
        this.discountContext = discountContext;
    }

    public List<Game> findAll() {
        List<Game> games = gameRepository.findAll();
        for (Game game : games) {
            calculateAndSetNetPrice(game);
        }
        return games;
    }

    public Game findById(Long id) {
        Optional<Game> optional = gameRepository.findById(id);
        if (optional.isPresent()) {
            Game game = optional.get();
            calculateAndSetNetPrice(game);
            return game;
        }
        return null;
    }

    public void save(Game game) {
        gameRepository.save(game);
    }

    public void deleteById(Long id) {
        gameRepository.deleteById(id);
    }

    private void calculateAndSetNetPrice(Game game) {
        if (game.getPrice() != null) {
            double netPrice = discountContext.calculateNetPrice(game.getPrice(), game.getDiscountType());
            game.setNetPrice(netPrice);
        } else {
            game.setNetPrice(0.0);
        }
    }
}
