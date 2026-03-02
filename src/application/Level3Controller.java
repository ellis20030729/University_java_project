package application;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;

import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;



public class Level3Controller implements Initializable {
	private Stage stage;
	private Scene scene;
	private Boolean Swing=false;
	
	@FXML public Image hammer;
	@FXML public ImageView hammerview;
	@FXML public Button startbutton;
	@FXML public Button back;
	@FXML public Button Click;
	@FXML public Text Win;
	@FXML public Text Lose;	
	
	@FXML private ImageView heel_0;
	@FXML private ImageView heel_1;
	@FXML private ImageView heel_2;
	@FXML private ImageView heel_3;
	@FXML private ImageView heel_4;
	@FXML private ImageView heel_5;
	@FXML private ImageView foot;

	
	private final static int HEEL_HEIGHT = 75;
	private final static int HEEL_WIDTH = 376;
	private final static int LAYER = 6;
	private final static double HAMMER_LENGTH = 100;
	private final static double LEGAL_AREA = HEEL_HEIGHT/4;
	private final static double GROUND_COORDINATE = 475;

	
	private static double TOP_COORDINATE = -47;


	private int leftLayer = 6;
	private int hitNumber;
	private int hitCondition; 
	//2 : hit Ground, 3 : hit Top, 4: hit middle of two
	private double[] heelCenterYCoordinate = new double[6] ;
	public double position;
	
	
	private boolean heelOut[] = {false,false,false,false,false,false};
	private boolean heelCrooked[] = { false, false, false, false,false,false};
	private boolean isHitCenter = false;
	private boolean isCrookedExist = false;
	private boolean moreThanOneCrooked = false;

	
	
	TranslateTransition translate=new TranslateTransition();

	
	
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		initializeHeel();
		
		back.setDisable(true);
		back.setVisible(false);
		Win.setVisible(false);
		Lose.setVisible(false);
		translate.setNode(hammerview);
		translate.setDuration(Duration.seconds(1));
		translate.setCycleCount(TranslateTransition.INDEFINITE);
		translate.setToY(-200);
		translate.setAutoReverse(true);
		translate.play();
		
		
	}
	
	public void setting(ActionEvent e) throws IOException{
		translate.pause();
		final Alert alert=new Alert(AlertType.CONFIRMATION," ",ButtonType.YES,ButtonType.NO);
		alert.setTitle("暫停");
		alert.setHeaderText("是否要退出遊戲？");
		alert.showAndWait();
		final ButtonType answer=alert.getResult();
		if(answer==ButtonType.YES)
		{
			Parent root=FXMLLoader.load(getClass().getResource("Choose.fxml"));
			stage=(Stage)((Node)e.getSource()).getScene().getWindow();
			scene=new Scene(root);
			stage.setScene(scene);
			stage.show();
		}
		if(answer==ButtonType.NO)
		{
			translate.play();
		}	
	}
	
	public void Click(ActionEvent e) throws IOException{
		translate.pause();
		Timer hammer_click=new Timer();
		TimerTask click_run=new TimerTask() {

			@Override
			public void run() {
				if(hammerview.getRotate()==0&&Swing==true)
				{
					Swing=false;
					try {
						whenHit();
						if(leftLayer==0) {
							achieve();
						}
						
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					translate.play();
					hammer_click.cancel();
				}	
				else if(hammerview.getRotate()<30&&hammerview.getRotate()>=0&&Swing==false)
				{
				   hammerview.setRotate(hammerview.getRotate()+1);
				}
				else if(hammerview.getRotate()==30)
				{
					Swing=true;
					hammerview.setRotate(hammerview.getRotate()-1);
				}
				else if(hammerview.getRotate()<30&&hammerview.getRotate()>=0&&Swing==true)
				{
					hammerview.setRotate(hammerview.getRotate()-1);
				}
			}
			
		};
		hammer_click.schedule(click_run, 0, 10);
	}
	
	
	private void initializeHeel() {
		heelCenterYCoordinate[0] = heel_0.getLayoutY()+(HEEL_HEIGHT/2);
		heelCenterYCoordinate[1] = heel_1.getLayoutY()+(HEEL_HEIGHT/2);
		heelCenterYCoordinate[2] = heel_2.getLayoutY()+(HEEL_HEIGHT/2);
		heelCenterYCoordinate[3] = heel_3.getLayoutY()+(HEEL_HEIGHT/2);
		heelCenterYCoordinate[4] = heel_4.getLayoutY()+(HEEL_HEIGHT/2);
		heelCenterYCoordinate[5] = heel_5.getLayoutY()+(HEEL_HEIGHT/2);
	}
	

	private void whenHit() {
		hitPosition();
		if(isHitCenter) {
			if(isCrookedExist == false) {
				hitCenter();
				return;
			}
			else {
				if(moreThanOneCrooked) {
					heelDefault(hitNumber);
					hitCenter();
					fail();
				}
				else {
					for(int i = 0; i < LAYER; i++) {
						if(heelCrooked[i] == true) {
							if(i == hitNumber) {
								heelDefault(hitNumber);
								hitCenter();
								isCrookedExist = false;
								heelCrooked[i] = false;
								return;
							}else {
								hitCenter();
								fail();
							}
						}
					}
				}
			}
		}
		else {
			hitNotCenter();
			check();
			}
	}
	
	
	private void hitPosition() {
		double hitPosition = hammerview.getTranslateY() + hammerview.getLayoutY() + HAMMER_LENGTH;
		for(int i = 0; i < LAYER; i++) {
			if(heelOut[i] == false) {
				
				if((heelCenterYCoordinate[i]-LEGAL_AREA) <= hitPosition 
						&& (heelCenterYCoordinate[i]+LEGAL_AREA) >= hitPosition) {
					isHitCenter = true;
					hitNumber = i;
					return;
				}else if((GROUND_COORDINATE-hitPosition) < LEGAL_AREA) {
					isHitCenter = false;
					hitNumber = i;
					hitCondition = 2;
					return;
				}
				if( hitPosition < (heelCenterYCoordinate[i]-(LEGAL_AREA))
						&& (heelCenterYCoordinate[i]-(3*LEGAL_AREA)) < hitPosition ){
					if(hitPosition - LEGAL_AREA < TOP_COORDINATE) {
						hitCondition = 3;
						isHitCenter = false;
						hitNumber = i;	
						return;
					}
					isHitCenter = false;
					hitNumber = i;			
					hitCondition = 4;
					return;
				}
			}
		}
	}
	
	private ImageView pickHeel(int num) {
		switch (num) {
			case 0: {
				return heel_0;
			}
			case 1 : {
				return heel_1;
			}
			case 2 : {
				return heel_2;
			}
			case 3 : {
				return heel_3;
			}
			case 4 : {
				return heel_4;
			}
			case 5 : {
				return heel_5;
			}
		}
		return null;
	}
	
	private void moveRight(int num) {
		TranslateTransition transitionRight = new TranslateTransition();
		transitionRight.setDuration(Duration.seconds(0.3));
		transitionRight.setNode(pickHeel(num));
		transitionRight.setByX(700);
		transitionRight.play();
		transitionRight.setDelay(Duration.seconds(0.5));
		heelOut[num] = true;
		heelCrooked[num] = false;
	}
	
	
	private void moveDown(int num) {
		TranslateTransition transitionDown = new TranslateTransition();
		for(int i = num+1; i<LAYER; i++) {
			try {
				Thread.sleep(250);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(heelOut[i] == false) {
				transitionDown.setNode(pickHeel(i));
				transitionDown.setDuration(Duration.seconds(0.2));
				transitionDown.setByY(HEEL_HEIGHT);
				transitionDown.play();
			}
		}
		
		try {
			Thread.sleep(250);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		transitionDown.setNode(foot);
		transitionDown.setDuration(Duration.seconds(0.2));
		transitionDown.setByY(HEEL_HEIGHT);
		transitionDown.play();
	}
	
	
	private void heelDefault(int num) {
		pickHeel(num).setRotate(0);
		pickHeel(num).setX(0);
	}
	
	private void check() {
		int count = 0;
		for(int i = 0;i < LAYER;i++) {
			if(heelCrooked[i] == true) {
				count++;
			}
		}
		switch(count) { 
		case 0 :{
			isCrookedExist = false;
			moreThanOneCrooked = false;
			break;
		}
		case 1:{
			isCrookedExist = true;
			moreThanOneCrooked = false;
			break;
		}
		default:{	
			isCrookedExist = true;
			moreThanOneCrooked = true;
			break;
		}
	}
}
		
	private void hitCenter() {
		moveRight(hitNumber);
		moveDown(hitNumber);
		leftLayer--;
		refreshPosition();
	}
	
	private void hitNotCenter() {
		switch(hitCondition) {
		case 2:{
			if(heelCrooked[hitNumber] == false) {
				pickHeel(hitNumber).setRotate(-10);
				pickHeel(hitNumber).setX(20);
			}else {
				heelDefault(hitNumber);
			}
			break;
		}
		case 3:{
			if(heelCrooked[hitNumber] == false) {
				pickHeel(hitNumber).setRotate(-10);
				pickHeel(hitNumber).setX(20);
			}else {
				heelDefault(hitNumber);
			}
			break;
		}
		case 4:{
			for(int i = hitNumber+1; i < LAYER; i++) {
				if(heelOut[i] == false) {
					if(heelCrooked[i] == true && heelCrooked[hitNumber] == true) {
						return;
					}
					if(heelCrooked[i] == false) {
						pickHeel(i).setRotate(-10);
						pickHeel(i).setX(20);
					}else {
						heelDefault(i);
					}
					heelCrooked[i] = !heelCrooked[i];
					break;
				}
			}
			if(heelCrooked[hitNumber] == false) {
				pickHeel(hitNumber).setRotate(10);
				pickHeel(hitNumber).setX(20);
			}else {
				heelDefault(hitNumber);
			}
		}
		}
		heelCrooked[hitNumber] = !heelCrooked[hitNumber];
	}
	
	private void achieve() {
		translate.pause();
		Click.setDisable(true);
		back.setDisable(false);
		back.setVisible(true);
		Win.setVisible(true);
	}
	private void fail() {

		RunFailAnimation();

		translate.pause();
		Click.setDisable(true);
		back.setDisable(false);
		back.setVisible(true);
		Lose.setVisible(true);
	}
	
	private void refreshPosition() {
		heelCenterYCoordinate[0] = heel_0.getLayoutY() + heel_0.getTranslateY() + (HEEL_HEIGHT/2);
		heelCenterYCoordinate[1] = heel_1.getLayoutY() + heel_1.getTranslateY() + (HEEL_HEIGHT/2);
		heelCenterYCoordinate[2] = heel_2.getLayoutY() + heel_2.getTranslateY() + (HEEL_HEIGHT/2);
		heelCenterYCoordinate[3] = heel_3.getLayoutY() + heel_3.getTranslateY() + (HEEL_HEIGHT/2);		
		heelCenterYCoordinate[4] = heel_4.getLayoutY() + heel_4.getTranslateY() + (HEEL_HEIGHT/2);
		heelCenterYCoordinate[5] = heel_5.getLayoutY() + heel_5.getTranslateY() + (HEEL_HEIGHT/2);	
		TOP_COORDINATE -= HEEL_HEIGHT;
	}

	private void RunFailAnimation(){
		
		TranslateTransition transitionDown0 = new TranslateTransition();
		TranslateTransition transitionDown1 = new TranslateTransition();
		TranslateTransition transitionDown2 = new TranslateTransition();
		TranslateTransition transitionDown3 = new TranslateTransition();
		TranslateTransition transitionDown4 = new TranslateTransition();
		TranslateTransition transitionDown5 = new TranslateTransition();
		
		  RotateTransition rotatefoot = new RotateTransition();
		  rotatefoot.setNode(foot);
		  rotatefoot.setDuration(Duration.millis(1000));
		  rotatefoot.setInterpolator(Interpolator.LINEAR);
		  rotatefoot.setByAngle(-80);
		  rotatefoot.setAxis(Rotate.Z_AXIS);
		  rotatefoot.play();
		  TranslateTransition transitionLeft = new TranslateTransition();
		  	transitionLeft.setDuration(Duration.seconds(0.3));
			transitionLeft.setNode(foot);
			transitionLeft.setByX(-400);
			transitionLeft.setToY(550);
			transitionLeft.play();
			transitionLeft.setDelay(Duration.seconds(0.5));
		 
			
			transitionDown0.setNode(heel_0);
			transitionDown0.setDuration(Duration.seconds(0.2));
			transitionDown0.setByY(200);
			
			transitionDown1.setNode(heel_1);
			transitionDown1.setDuration(Duration.seconds(0.2));
			transitionDown1.setByY(200);
			
			transitionDown2.setNode(heel_2);
			transitionDown2.setDuration(Duration.seconds(0.2));
			transitionDown2.setByY(200);
			
			transitionDown3.setNode(heel_3);
			transitionDown3.setDuration(Duration.seconds(0.2));
			transitionDown3.setByY(700);
			
			transitionDown4.setNode(heel_4);
			transitionDown4.setDuration(Duration.seconds(0.2));
			transitionDown4.setByY(700);
			
			transitionDown5.setNode(heel_5);
			transitionDown5.setDuration(Duration.seconds(0.2));
			transitionDown5.setByY(700);
			
			heel_0.setRotate(50);
			heel_1.setRotate(-50);
			heel_2.setRotate(100);
			heel_0.setX(300);
			heel_1.setX(350);
			heel_2.setX(370);
			
			
			transitionDown0.play();
			transitionDown1.play();
			transitionDown2.play();
			transitionDown3.play();
			transitionDown4.play();
			transitionDown5.play();
			
		}
	
	public void toChoose(ActionEvent e) throws IOException {
		Parent root=FXMLLoader.load(getClass().getResource("Choose.fxml"));
		stage=(Stage)((Node)e.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}
}