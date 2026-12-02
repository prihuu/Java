package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import model.Pet;

public class PetView {

    private Canvas canvas;
    private GraphicsContext gc;
    private Image petImage;

    public PetView() {

        canvas = new Canvas(600, 400);
        gc = canvas.getGraphicsContext2D();

        var imageStream = getClass().getResourceAsStream("/pet.png");

        if (imageStream == null) {
            throw new IllegalStateException("pet.png was not found!");
        }

        petImage = new Image(imageStream);

    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void drawPet(Pet pet) {


        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        gc.drawImage(
                petImage,
                pet.getX(),
                pet.getY(),
                60,
                60
        );
    }
}
