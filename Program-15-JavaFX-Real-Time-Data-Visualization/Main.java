
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.animation.*;
import javafx.util.Duration;

public class Main extends Application {

    int count = 0;
    boolean simulateError = false;

    NumberAxis x = new NumberAxis();
    NumberAxis y = new NumberAxis();

    LineChart<Number, Number> chart =
            new LineChart<>(x, y);

    XYChart.Series<Number, Number> s1 =
            new XYChart.Series<>();

    XYChart.Series<Number, Number> s2 =
            new XYChart.Series<>();

    Label status = new Label("Status: Stopped");
    Label latest = new Label("Latest Value: -");

    Timeline timeline;

    public void start(Stage stage) {

        s1.setName("Temperature");
        s2.setName("Humidity");

        chart.getData().addAll(s1, s2);

        chart.setTitle(
                "Name : Varshini Sankar | Reg no : 2117250020498"
        );

        Button start = new Button("Start");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        CheckBox error = new CheckBox("Simulate Data Error");

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> update())
        );

        timeline.setCycleCount(Animation.INDEFINITE);

        start.setOnAction(e -> {
            if (simulateError) {
                timeline.play();
                status.setText("Status: Running");
            } else {
                timeline.play();
                status.setText("Status: Running");
            }
        });

        pause.setOnAction(e -> {
            timeline.pause();
            status.setText("Status: Paused");
        });

        stop.setOnAction(e -> {
            timeline.stop();
            count = 0;
            s1.getData().clear();
            s2.getData().clear();
            latest.setText("Latest Value: -");
            status.setText("Status: Stopped");
        });

        error.setOnAction(e ->
                simulateError = error.isSelected()
        );

        HBox controls = new HBox(
                10, start, pause, stop, error
        );

        VBox root = new VBox(
                10, chart, controls, status, latest
        );

        stage.setTitle("Real-Time Data Visualization");
        stage.setScene(new Scene(root, 750, 500));
        stage.show();
    }

    void update() {

        try {
            if (simulateError) {
                throw new Exception();
            }

            count++;

            double temp = 20 + Math.random() * 15;
            double humidity = 40 + Math.random() * 30;

            s1.getData().add(
                    new XYChart.Data<>(count, temp)
            );

            s2.getData().add(
                    new XYChart.Data<>(count, humidity)
            );

            if (s1.getData().size() > 20) {
                s1.getData().remove(0);
                s2.getData().remove(0);
            }

            latest.setText(
                    "Latest Value: " +
                            String.format("%.2f", temp)
            );

        } catch (Exception ex) {
            timeline.stop();
            status.setText(
                    "Error: Unable to retrieve data."
            );
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
