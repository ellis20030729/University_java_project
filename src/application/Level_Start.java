package application;

import javax.swing.GroupLayout.Alignment;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.ButtonType;

public class Level_Start{
	
	public void start_level1()  {
		Alert alert=new Alert(AlertType.INFORMATION);
		alert.setTitle("第一關");
		alert.setHeaderText("敲完所有鞋跟即可過關\n按下Click敲擊\n請勿連續按Click");
		alert.showAndWait();
	}
	
	public void start_level2()  {
		Alert alert=new Alert(AlertType.INFORMATION);
		alert.setTitle("第二關");
		alert.setHeaderText("敲完所有鞋跟即可過關\n按下Click敲擊\n請勿連續按Click");
		alert.showAndWait();
	}
	public void start_level3()  {
		Alert alert=new Alert(AlertType.INFORMATION);
		alert.setTitle("第三關");
		alert.setHeaderText("敲完所有鞋跟即可過關\n按下Click敲擊\n請勿連續按Click");
		alert.showAndWait();
	}
}