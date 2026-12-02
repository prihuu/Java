package controller;

import javafx.animation.AnimationTimer;
import model.Pet;
import view.PetView;

public class PetController {

    private Pet pet;
    private PetView view;

    private double targetX;
    private double targetY;
    private boolean moving = false;

    private final double speed = 150;

    private AnimationTimer timer;

    public PetController(Pet pet, PetView view) {

        this.pet = pet;
        this.view = view;

        view.getCanvas().setOnMouseMoved(event -> {
            targetX = event.getX() - 30;
            targetY = event.getY() - 30;
            moving = true;
        });

        view.getCanvas().setOnMouseExited(event -> {
            moving = false;
        });

        timer = new AnimationTimer() {

            private long lastTime = 0;

            @Override
            public void handle(long now) {

                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }

                double elapsedTime = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                if (!moving) {
                    return;
                }

                double dx = targetX - pet.getX();
                double dy = targetY - pet.getY();

                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance < 2) {
                    moving = false;
                    return;
                }

                double movement = Math.min(speed * elapsedTime, distance);

                double newX = pet.getX() + (dx / distance) * movement;
                double newY = pet.getY() + (dy / distance) * movement;

                pet.setPosition(newX, newY);

                view.drawPet(pet);
            }
        };

        view.drawPet(pet);
        timer.start();
    }
}
