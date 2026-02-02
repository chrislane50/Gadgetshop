import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class GadgetShop extends Application {

    // Required: ArrayList (not array) of type Gadget
    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    // 10 required text fields
    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField creditField = new TextField();
    private final TextField memoryField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final TextField downloadSizeField = new TextField();
    private final TextField displayNumberField = new TextField();

    // Output area (handy for seeing results in-window)
    private final TextArea outputArea = new TextArea();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Gadget Shop – JavaFX");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        int r = 0;
        addRow(grid, r++, "Model", modelField);
        addRow(grid, r++, "Price (£)", priceField);
        addRow(grid, r++, "Weight (g)", weightField);
        addRow(grid, r++, "Size", sizeField);
        addRow(grid, r++, "Initial Credit (minutes)", creditField);
        addRow(grid, r++, "Initial Memory (MB)", memoryField);
        addRow(grid, r++, "Phone Number", phoneNumberField);
        addRow(grid, r++, "Duration (minutes)", durationField);
        addRow(grid, r++, "Download Size (MB)", downloadSizeField);
        addRow(grid, r++, "Display Number (index)", displayNumberField);

        Button addMobileBtn = new Button("Add Mobile");
        Button addMp3Btn = new Button("Add MP3");
        Button clearBtn = new Button("Clear");
        Button displayAllBtn = new Button("Display All");
        Button makeCallBtn = new Button("Make A Call");
        Button downloadMusicBtn = new Button("Download Music");

        addMobileBtn.setOnAction(e -> handleAddMobile());
        addMp3Btn.setOnAction(e -> handleAddMP3());
        clearBtn.setOnAction(e -> clearAllFields());
        displayAllBtn.setOnAction(e -> handleDisplayAll());
        makeCallBtn.setOnAction(e -> handleMakeCall());
        downloadMusicBtn.setOnAction(e -> handleDownloadMusic());

        HBox buttonRow1 = new HBox(10, addMobileBtn, addMp3Btn, clearBtn);
        HBox buttonRow2 = new HBox(10, displayAllBtn, makeCallBtn, downloadMusicBtn);

        outputArea.setEditable(false);
        outputArea.setPrefRowCount(12);

        VBox root = new VBox(12, grid, buttonRow1, buttonRow2, new Label("Output:"), outputArea);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 760, 680));
        stage.show();
    }

    private void addRow(GridPane grid, int row, String label, TextField field) {
        field.setPrefColumnCount(28);
        grid.add(new Label(label + ":"), 0, row);
        grid.add(field, 1, row);
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void log(String msg) {
        outputArea.appendText(msg + System.lineSeparator());
    }

    // ===== Text field input methods =====
    private String getModel() { return modelField.getText().trim(); }
    private double getPrice() { return Double.parseDouble(priceField.getText().trim()); }
    private int getWeight() { return Integer.parseInt(weightField.getText().trim()); }
    private String getSize() { return sizeField.getText().trim(); }
    private int getCredit() { return Integer.parseInt(creditField.getText().trim()); }
    private int getMemory() { return Integer.parseInt(memoryField.getText().trim()); }
    private String getPhoneNumber() { return phoneNumberField.getText().trim(); }
    private int getDuration() { return Integer.parseInt(durationField.getText().trim()); }
    private int getDownloadSize() { return Integer.parseInt(downloadSizeField.getText().trim()); }

    // Display number input method (special try/catch + range check)
    private int getDisplayNumber() {
        int displayNumber = -1;
        try {
            int candidate = Integer.parseInt(displayNumberField.getText().trim());
            if (candidate >= 0 && candidate < gadgets.size()) {
                displayNumber = candidate;
            } else {
                showError("Invalid Display Number",
                        "Enter a value between 0 and " + (gadgets.size() - 1) + ".");
            }
        } catch (NumberFormatException ex) {
            showError("Invalid Display Number", "Display number must be an integer.");
        }
        return displayNumber;
    }

    // ===== Button handlers =====
    private void handleAddMobile() {
        try {
            Mobile m = new Mobile(getModel(), getPrice(), getWeight(), getSize(), getCredit());
            gadgets.add(m);
            log("Added Mobile at index " + (gadgets.size() - 1));
        } catch (NumberFormatException ex) {
            showError("Input Error", "Check that price, weight and credit are valid numbers.");
        } catch (Exception ex) {
            showError("Error", "Could not add Mobile: " + ex.getMessage());
        }
    }

    private void handleAddMP3() {
        try {
            MP3 p = new MP3(getModel(), getPrice(), getWeight(), getSize(), getMemory());
            gadgets.add(p);
            log("Added MP3 at index " + (gadgets.size() - 1));
        } catch (NumberFormatException ex) {
            showError("Input Error", "Check that price, weight and memory are valid numbers.");
        } catch (Exception ex) {
            showError("Error", "Could not add MP3: " + ex.getMessage());
        }
    }

    private void clearAllFields() {
        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        memoryField.clear();
        phoneNumberField.clear();
        durationField.clear();
        downloadSizeField.clear();
        displayNumberField.clear();
        log("Cleared all fields.");
    }

    private void handleDisplayAll() {
        if (gadgets.isEmpty()) {
            log("No gadgets to display.");
            return;
        }
        log("=== Display All Gadgets ===");
        for (int i = 0; i < gadgets.size(); i++) {
            log("Display Number: " + i);
            Gadget g = gadgets.get(i);
            log("Type: " + g.getClass().getSimpleName() + " | Model: " + g.getModel());
            // required: call display() for each gadget
            g.display();
            log("-------------------------");
        }
    }

    private void handleMakeCall() {
        int displayNum = getDisplayNumber();
        if (displayNum == -1) return;

        try {
            Mobile m = (Mobile) gadgets.get(displayNum); // required cast
            m.makeCall(getPhoneNumber(), getDuration());
            log("Make A Call executed on index " + displayNum);
        } catch (ClassCastException ex) {
            showError("Type Error", "Selected gadget is not a Mobile.");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Duration must be an integer.");
        } catch (Exception ex) {
            showError("Error", "Could not make call: " + ex.getMessage());
        }
    }

    private void handleDownloadMusic() {
        int displayNum = getDisplayNumber();
        if (displayNum == -1) return;

        try {
            MP3 p = (MP3) gadgets.get(displayNum); // required cast
            p.downloadMusic(getDownloadSize());
            log("Download Music executed on index " + displayNum);
        } catch (ClassCastException ex) {
            showError("Type Error", "Selected gadget is not an MP3.");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Download size must be an integer.");
        } catch (Exception ex) {
            showError("Error", "Could not download music: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
