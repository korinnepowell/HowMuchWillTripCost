package application;
	
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

//Korinne Bubb 
//CMSC215 Intermediate Programming project3
//write a program that computes the cost of a road trip with a 
//GUI interface

public class project3 extends Application {
	  private ComboBox<String> distanceComboBox;
	  private TextField distanceTextField; 
	  private ComboBox<String> gasolineCostComboBox;
	  private TextField gasolineCostTextField;
	  private ComboBox <String> gasMileageComboBox;
	  private TextField gasMileageTextField;
	  private TextField daysTextField;
	  private TextField hotelTextField; 
	  private TextField foodTextField; 
	  private TextField attractionsTextField;
	  private TextField totalTripCostTextField;
	  private Button btCalculate= new Button("CALCULATE");
	
	  @Override // Override the start method in the Application class
	  public void start(Stage primaryStage)throws Exception {
	    // Create GUI
	    GridPane gridPane = new GridPane();
	    gridPane.setHgap(20);
	    gridPane.setVgap(15);
	    
	    //create three combo boxes that allow for the user to chose which data to input
	    //first is distance entered in either miles or kilometers
	    distanceComboBox= new ComboBox<>();
	    distanceComboBox.getItems().addAll("Miles", "Kilometers");
	    distanceComboBox.setValue("Miles");
	    distanceComboBox.setStyle("-fx-color: LIGHTBLUE");
	    distanceTextField= new TextField();
	    //second is gasoline cost entered in either dollars per gallon or dollars per liter
	    gasolineCostComboBox= new ComboBox<>(); 
	    gasolineCostComboBox.getItems().addAll("Dollars/Gallon", "Dollars/Liter");
	    gasolineCostComboBox.setValue("Dollars/Gallon");
	    gasolineCostComboBox.setStyle("-fx-color: LIGHTBLUE");
	    gasolineCostTextField= new TextField();
	    //third is gas mileage either entered as miles per gallon or kilometers per liter
	    gasMileageComboBox= new ComboBox<>();
	    gasMileageComboBox.getItems().addAll("Miles/Gallon", "Kilometers/Liter");
	    gasMileageComboBox.setValue("Miles/Gallon");
	    gasMileageComboBox.setStyle("-fx-color: LIGHTBLUE");
	    gasMileageTextField = new TextField();
	    //btCalculate
	    btCalculate.setStyle("-fx-color: LIGHTBLUE");
	    daysTextField = new TextField();
	    hotelTextField = new TextField(); 
	    foodTextField = new TextField(); 
	    attractionsTextField= new TextField(); 
	    totalTripCostTextField= new TextField(); 
	   
	    //add GUI labels and input fields
	    //set column & root index for each 
	    gridPane.add(new Label("DISTANCE"), 0, 0);
	    gridPane.add(distanceComboBox, 2, 0);
	    gridPane.add(distanceTextField, 1, 0);
	    
	    gridPane.add(new Label("GASOLINE COST"), 0, 1);
	    gridPane.add(gasolineCostComboBox, 2, 1);
	    gridPane.add(gasolineCostTextField, 1, 1);
	    
	    gridPane.add(new Label("GAS MILEAGE"),0, 2);
	    gridPane.add(gasMileageComboBox, 2, 2);
	    gridPane.add(gasMileageTextField,1, 2);
	   
	    gridPane.add(new Label("NUMBER OF DAYS"), 0, 3);
	    gridPane.add(daysTextField, 1, 3);
	    
	    gridPane.add(new Label("HOTEL COST"), 0, 4);
	    gridPane.add(hotelTextField, 1, 4);
	    
	    gridPane.add(new Label ("FOOD COST"), 0, 5);
	    gridPane.add(foodTextField, 1, 5);
	    
	    gridPane.add(new Label("ATTRACTIONS"), 0, 6);
	    gridPane.add(attractionsTextField, 1, 6);
	    //button must be below the input boxes but above the 
	    //output box
	    gridPane.add(btCalculate, 1, 7);
	    
	    gridPane.add(new Label ("TOTAL "), 0, 8);
	    gridPane.add(totalTripCostTextField, 1, 8);
	   
		//set the alignment for 
		gridPane.setAlignment(Pos.CENTER);
		distanceTextField.setAlignment(Pos.BOTTOM_RIGHT);
		gasolineCostTextField.setAlignment(Pos.BOTTOM_RIGHT);
		gasMileageTextField.setAlignment(Pos.BOTTOM_RIGHT);
		daysTextField.setAlignment(Pos.BOTTOM_RIGHT);
		hotelTextField.setAlignment(Pos.BOTTOM_RIGHT);
		foodTextField.setAlignment(Pos.BOTTOM_RIGHT);
		attractionsTextField.setAlignment(Pos.BOTTOM_RIGHT);
		gridPane.setHalignment(btCalculate,HPos.CENTER);
		
		
		totalTripCostTextField.setAlignment(Pos.BOTTOM_RIGHT);
		//totalTripCost must be set to not editable
		totalTripCostTextField.setEditable(false);
		//set action so the button calculates the trip cost when clicked
		btCalculate.setOnAction(e-> calculateTripCost());
	    // Create a scene and place it in the stage
	    Scene scene = new Scene(gridPane, 500, 420);
	    gridPane.setStyle("-fx-background-color: darkseagreen");
	    primaryStage.setTitle("ROAD TRIP COST CALCULATOR"); // Set title
	    primaryStage.setScene(scene); // Place the scene in the stage
	    primaryStage.show(); // Display the stage
	  }
	  //create method that calculates the trip cost
	  private void calculateTripCost(){
			double distance = Double.parseDouble(distanceTextField.getText());
			double gasolineCost = Double.parseDouble(gasolineCostTextField.getText());
			double gasMileage = Double.parseDouble(gasMileageTextField.getText());
			double hotel = Double.parseDouble(hotelTextField.getText());
			double foodCost = Double.parseDouble(foodTextField.getText());
			double attractions = Double.parseDouble(attractionsTextField.getText());
			double numberOfDays= Double.parseDouble(daysTextField.getText());
			// Determine units based on ComboBox selections
			String distanceUnit = distanceComboBox.getValue();
			String gasolineUnit = gasolineCostComboBox.getValue();
			String gasMileageUnit = gasMileageComboBox.getValue();{

			// use if statements to Convert to kilometers 
			//if user chooses the kilometers
			if (distanceUnit.equals("Kilometers")) {
			// Convert to kilometers the distance would be multiplied by
			//0.62 because 1kilometer = 0.621371 miles
			distance*= 0.62;
			}
			if (gasolineUnit.equals("Dollars/Liter")) {
			// Convert dollars per liter to dollars per gallon
			//$1 per liter equals approximately $3.79 per gallon
			gasolineCost *= 3.79;
			}
			if (gasMileageUnit.equals("Kilometers/Liter")) {
			// Convert kilometers per liter to miles per gallon
			//1mile per gallon is equal to 0.42514370622529085 that rounded is 0.43
			gasMileage *= 0.43;
			}
			// Calculate the total gas cost
			double gasCostTotal = (distance / gasMileage) * gasolineCost;
			// Calculate total trip cost
			double totalTripCost = (gasCostTotal + (hotel + foodCost) * Double.parseDouble(daysTextField.getText()) + attractions)*100/100.00;
			double totalTripCostRound=Math.round(totalTripCost*100.0)/100.0;
			totalTripCostTextField.setText("$"+(totalTripCostRound));

			}

			}
	  
			public static void main(String[] args) {
				launch(args);
			}
	 
	}
