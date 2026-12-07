
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.*;
import javafx.util.Duration;

import java.io.File;

public class BasicMediaPlayer extends Application {

    private MediaPlayer mp;
    private MediaView mv = new MediaView();

    private TextField path =
            new TextField("C:\\Windows\\Media\\Alarm01.wav");

    private Slider slider = new Slider();
    private Label status = new Label("Status: Stopped");

    private String loaded = "";

    @Override
    public void start(Stage stage) {

        String titleText =
                "Basic Media Player - Varshini Sankar (2117250020498)";

        mv.setFitWidth(400);
        mv.setFitHeight(220);
        mv.setPreserveRatio(true);

        Button browse = new Button("Browse");
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        browse.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Media File");

            File f = chooser.showOpenDialog(stage);

            if (f != null) {
                path.setText(f.getAbsolutePath());
                load(f.getAbsolutePath());
            }
        });

        play.setOnAction(e -> {
            if (mp == null ||
                    !path.getText().trim().equals(loaded)) {
                load(path.getText());
            }

            if (mp != null) {
                mp.play();
            }
        });

        pause.setOnAction(e -> {
            if (mp != null &&
                    mp.getStatus() == MediaPlayer.Status.PLAYING) {
                mp.pause();
            }
        });

        stop.setOnAction(e -> {
            if (mp != null) {
                mp.stop();
                mp.seek(Duration.ZERO);
                slider.setValue(0);
            }
        });

        slider.setOnMouseClicked(e -> seek());
        slider.setOnMouseDragged(e -> seek());

        HBox fileBox = new HBox(8, path, browse);
        HBox controlBox =
                new HBox(10, play, pause, stop);

        VBox root = new VBox(
                10,
                new Label(titleText),
                fileBox,
                mv,
                slider,
                controlBox,
                status
        );

        stage.setScene(new Scene(root, 460, 380));
        stage.setTitle(titleText);
        stage.show();
    }

    private void load(String p) {

        if (mp != null) {
            mp.dispose();
            mp = null;
        }

        loaded = p.trim();
        slider.setValue(0);

        try {
            File f = new File(loaded);

            if (!f.exists()) {
                throw new Exception();
            }

            Media m = new Media(f.toURI().toString());
            mp = new MediaPlayer(m);

            mv.setMediaPlayer(mp);

            mp.setOnReady(() -> {
                slider.setMax(
                        mp.getTotalDuration().toSeconds()
                );
                status.setText("Status: Ready");
            });

            mp.statusProperty().addListener((o, a, s) ->
                    status.setText(
                            s == MediaPlayer.Status.HALTED
                                    ? "Error: Unable to load media file."
                                    : "Status: " + s
                    )
            );

            mp.currentTimeProperty().addListener((o, a, t) -> {
                if (!slider.isPressed()) {
                    slider.setValue(t.toSeconds());
                }
            });

            mp.setOnError(() ->
                    status.setText(
                            "Error: Unable to load media file."
                    )
            );

            m.setOnError(() ->
                    status.setText(
                            "Error: Unable to load media file."
                    )
            );

        } catch (Exception ex) {
            status.setText("Error: Unable to load media file.");
        }
    }

    private void seek() {
        if (mp != null) {
            mp.seek(Duration.seconds(slider.getValue()));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
