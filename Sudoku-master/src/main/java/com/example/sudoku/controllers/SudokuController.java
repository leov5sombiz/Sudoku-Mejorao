package com.example.sudoku.controllers;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class SudokuController {

    @FXML
    private GridPane sudokuGridParent;

    public void initialize(){
        for(int r = 0; r < 3; r++){
            for (int c = 0; c < 2; c ++){
                GridPane block = makeGrid(r,c);
                sudokuGridParent.add(block,c,r);
                for (int fila = 0; fila < 2;fila++){
                    for (int colmna = 0; colmna < 3; colmna++){
                        TextField textfield = makeTextField(fila, colmna);
                        block.add(textfield, colmna, fila);

                    }
                }
            }
        }
    }



    @FXML
    private void onPlayClicked() {
        for (Node node : sudokuGridParent.getChildren()) {
            if (node instanceof TextField) {
                ((TextField) node).setEditable(true);
            }
        }

    }

    private GridPane makeGrid(int row, int column){
        GridPane block = new GridPane();
        block.getStyleClass().add("parentGridBlock");
        return block;
    }

    private TextField makeTextField(int row, int column){
        TextField textfield = new TextField();
        textfield.setEditable(false);
        textfield.getStyleClass().add("textfield");
        return textfield;
    }

}