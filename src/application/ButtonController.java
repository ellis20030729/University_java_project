package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class ButtonController {
	@FXML private Stage stage;
	@FXML private Scene scene;
	@FXML private Parent root;

	
	@FXML
	public void toChoose(ActionEvent e) throws IOException {
			Parent root=FXMLLoader.load(getClass().getResource("Choose.fxml"));
			stage=(Stage)((Node)e.getSource()).getScene().getWindow();
			scene=new Scene(root);
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
		}
	
	@FXML
	public void BackToStart(ActionEvent e) throws IOException {
		Parent root=FXMLLoader.load(getClass().getResource("StartScene.fxml"));
		stage=(Stage)((Node)e.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}
	
	@FXML
	public void toLevel1(ActionEvent e) throws IOException {
		
		Parent root=FXMLLoader.load(getClass().getResource("Level1.fxml"));
		stage=(Stage)((Node)e.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		Level_Start level_start=new Level_Start();
		level_start.start_level1();
		

	}
	
	@FXML
	public void toLevel2(ActionEvent e) throws IOException {
		Parent root=FXMLLoader.load(getClass().getResource("Level2.fxml"));
		stage=(Stage)((Node)e.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		Level_Start level_start=new Level_Start();
		level_start.start_level2();
	}
	
	@FXML
	public void toLevel3(ActionEvent e) throws IOException {
		Parent root=FXMLLoader.load(getClass().getResource("Level3.fxml"));
		stage=(Stage)((Node)e.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		Level_Start level_start=new Level_Start();
		level_start.start_level3();
	}
	
}