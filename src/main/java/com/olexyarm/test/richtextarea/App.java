/*
 * Copyright (c) 2026 Oleksandr Yarmolenko. All rights reserved.
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2, as
 * published by the Free Software Foundation.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details.
 *
 */
package com.olexyarm.test.richtextarea;

import javafx.application.Application;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import jfx.incubator.scene.control.richtext.LineNumberDecorator;
import jfx.incubator.scene.control.richtext.RichTextArea;
import jfx.incubator.scene.control.richtext.TextPos;
import jfx.incubator.scene.control.richtext.model.StyleAttributeMap;
import jfx.incubator.scene.control.richtext.model.StyledTextModel;

public class App extends Application {

    StyleAttributeMap mapStyleAttrSelected = StyleAttributeMap.builder()
            .setTextColor(Color.RED)
            //.setBackground(Color.YELLOW)
            .build();

    private int intRowIndex = 0;
    private ReadOnlyProperty<TextPos> textPosCaretPositionProperty;
    private ChangeListener<TextPos> textPosCaretPositionChangeListener;
    private TextPos textPosCaretPosition = TextPos.ZERO;
    private int intCaretPosParagraphCurrent;
    private int intCaretPosOffsetCurrent;
    private int intCaretPosCharIndexCurrent;
    private boolean booCaretPosIsLeadingCurrent;

    private final Label lblCaretPosition = new Label("Caret Pos: ");
    private final TextField tfCaretPosition = new TextField();

    private final IntegerProperty intpStyle_Start_Paragraph = new SimpleIntegerProperty(0);
    private final IntegerProperty intpStyle_Start_Offset = new SimpleIntegerProperty(0);
    private final IntegerProperty intpStyle_Start_CharIndex = new SimpleIntegerProperty(0);
    private final BooleanProperty boopStyle_Start_Leading = new SimpleBooleanProperty(false);

    private final IntegerProperty intpStyle_End_Paragraph = new SimpleIntegerProperty(0);
    private final IntegerProperty intpStyle_End_Offset = new SimpleIntegerProperty(0);
    private final IntegerProperty intpStyle_End_CharIndex = new SimpleIntegerProperty(0);
    private final BooleanProperty boopStyle_End_Leading = new SimpleBooleanProperty(false);

    private final IntegerProperty intpSelect_Start_Paragraph = new SimpleIntegerProperty(0);
    private final IntegerProperty intpSelect_Start_Offset = new SimpleIntegerProperty(0);
    private final IntegerProperty intpSelect_Start_CharIndex = new SimpleIntegerProperty(0);
    private final BooleanProperty boopSelect_Start_Leading = new SimpleBooleanProperty(false);

    private final IntegerProperty intpSelect_End_Paragraph = new SimpleIntegerProperty(0);
    private final IntegerProperty intpSelect_End_Offset = new SimpleIntegerProperty(0);
    private final IntegerProperty intpSelect_End_CharIndex = new SimpleIntegerProperty(0);
    private final BooleanProperty boopSelect_End_Leading = new SimpleBooleanProperty(false);

    private final IntegerProperty intpCaret_Paragraph = new SimpleIntegerProperty(0);
    private final IntegerProperty intpCaret_Offset = new SimpleIntegerProperty(0);
    private final IntegerProperty intpCaret_CharIndex = new SimpleIntegerProperty(0);
    private final BooleanProperty boopCaret_Leading = new SimpleBooleanProperty(false);

    @Override
    public void start(Stage stage) {

        // -------------------------------------------------------------------------------------
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10, 10, 10, 10));
        gridPane.setVgap(1);
        gridPane.setHgap(1);
        //gridPane.setGridLinesVisible(true);

        // -------------------------------------------------------------------------------------
        Label lblOS = new Label("OS:");
        gridPane.add(lblOS, 0, ++intRowIndex);
        String strOSValue = System.getProperty("os.name");
        Label lblOsValue = new Label(strOSValue);
        gridPane.add(lblOsValue, 1, intRowIndex);

        Label lblJavaVersion = new Label("Java Version:");
        gridPane.add(lblJavaVersion, 0, ++intRowIndex);
        String strJavaVersion = System.getProperty("java.version");
        Label lblJavaVersionValue = new Label(strJavaVersion);
        gridPane.add(lblJavaVersionValue, 1, intRowIndex);

        Label lblJavaFXVersion = new Label("Java FX Version:");
        gridPane.add(lblJavaFXVersion, 0, ++intRowIndex);
        String strJavafxVersion = System.getProperty("javafx.version");
        Label lblJavaFXVersionValue = new Label(strJavafxVersion);
        gridPane.add(lblJavaFXVersionValue, 1, intRowIndex);

        System.out.println("OS: " + strOSValue + ", Java Version:" + strJavaVersion + ", Java FX Version:" + strJavafxVersion);

        // -------------------------------------------------------------------------------------
        RichTextArea rta = new RichTextArea();

        StyledTextModel model = rta.getModel();

        LineNumberDecorator ld = new LineNumberDecorator();
        rta.setLeftDecorator(ld);

        StyleAttributeMap mapSA_Head = StyleAttributeMap.builder().setBold(true).setUnderline(true).setFontSize(18)
                .build();
        rta.appendText("This is test for JavaFX RichTextArea\n", mapSA_Head);

        rta.appendText("Simple text line\nSecond simple line\n", StyleAttributeMap.EMPTY);

        StyleAttributeMap mapSA_Bold = StyleAttributeMap.builder().setBold(true).build();
        rta.appendText("Bold text line\nAnothe bold line text\n", mapSA_Bold);

        StyleAttributeMap mapSA_Mono = StyleAttributeMap.builder().setFontFamily("Monospaced").build();
        rta.appendText("Monospaced text line: qwertyuiop[]", mapSA_Mono);

        rta.appendText("\nLong text\n012345678901234567890123456789012345678901234567890123456789012345678901234567890");
        rta.appendText("\n012345678901234567890123456789012345678901234567890123456789012345678901234567890");

        rta.setDisplayCaret(true);

        gridPane.add(rta, 0, ++intRowIndex, 2, 1);

        // -------------------------------------------------------------------------------------
        // -------------------------------------------------------------------------------------
        gridPane.add(lblCaretPosition, 0, ++intRowIndex);
        gridPane.add(tfCaretPosition, 1, intRowIndex);

        this.textPosCaretPositionProperty = rta.caretPositionProperty();
        this.textPosCaretPositionChangeListener = new ChangeListener<TextPos>() {
            @Override
            public void changed(ObservableValue<? extends TextPos> observable, TextPos oldValue, TextPos newValue) {
                textPosCaretPosition = newValue;
                showCaretPos();
            }
        };
        this.textPosCaretPositionProperty.addListener(this.textPosCaretPositionChangeListener);

        // -------------------------------------------------------------------------------------
        createUI(gridPane, "Apply Style:",
                intpStyle_Start_Paragraph, intpStyle_Start_Offset, intpStyle_Start_CharIndex, boopStyle_Start_Leading,
                intpStyle_End_Paragraph, intpStyle_End_Offset, intpStyle_End_CharIndex, boopStyle_End_Leading);

        Button btStyle = new Button("Apply Style");
        btStyle.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                TextPos textPosStartStyle = new TextPos(intpStyle_Start_Paragraph.intValue(),
                        intpStyle_Start_Offset.intValue(), intpStyle_Start_CharIndex.intValue(),
                        boopStyle_Start_Leading.getValue());
                TextPos textPosEndStyle = new TextPos(intpStyle_End_Paragraph.intValue(),
                        intpStyle_End_Offset.getValue(), intpStyle_End_CharIndex.getValue(),
                        boopStyle_End_Leading.getValue());
                model.applyStyle(textPosStartStyle, textPosEndStyle, mapStyleAttrSelected, false);
                rta.requestFocus();
            }
        });
        gridPane.add(btStyle, 0, ++intRowIndex);

        // -------------------------------------------------------------------------------------
        createUI(gridPane, "Select Text:",
                intpSelect_Start_Paragraph, intpSelect_Start_Offset, intpSelect_Start_CharIndex, boopSelect_Start_Leading,
                intpSelect_End_Paragraph, intpSelect_End_Offset, intpSelect_End_CharIndex, boopSelect_End_Leading);

        Button btSelect = new Button("Select Text");
        btSelect.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                TextPos textPosStart = new TextPos(intpSelect_Start_Paragraph.intValue(),
                        intpSelect_Start_Offset.intValue(), intpSelect_Start_CharIndex.intValue(),
                        boopSelect_Start_Leading.getValue());
                TextPos textPosEnd = new TextPos(intpSelect_End_Paragraph.intValue(),
                        intpSelect_End_Offset.getValue(), intpSelect_End_CharIndex.getValue(),
                        boopSelect_End_Leading.getValue());
                rta.select(textPosStart, textPosEnd);
                rta.requestFocus();
            }
        });
        gridPane.add(btSelect, 0, ++intRowIndex, 2, 1);

        // -------------------------------------------------------------------------------------
        Button btStyleAndSelect = new Button("Apply Style and Select Text");
        btStyleAndSelect.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                TextPos textPosStart = new TextPos(intpSelect_Start_Paragraph.intValue(),
                        intpSelect_Start_Offset.intValue(), intpSelect_Start_CharIndex.intValue(),
                        boopSelect_Start_Leading.getValue());
                TextPos textPosEnd = new TextPos(intpSelect_End_Paragraph.intValue(),
                        intpSelect_End_Offset.getValue(), intpSelect_End_CharIndex.getValue(),
                        boopSelect_End_Leading.getValue());
                model.applyStyle(textPosStart, textPosEnd, mapStyleAttrSelected, false);
                rta.select(textPosStart, textPosEnd);
                rta.requestFocus();
            }
        });
        gridPane.add(btStyleAndSelect, 0, ++intRowIndex, 2, 1);

        // -------------------------------------------------------------------------------------
        createUI(gridPane, "Move Caret:",
                intpCaret_Paragraph, intpCaret_Offset, intpCaret_CharIndex, boopCaret_Leading,
                null, null, null, null);

        Button btCaret = new Button("Move");
        btCaret.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                TextPos textPosStart = new TextPos(intpCaret_Paragraph.getValue(),
                        intpCaret_Offset.intValue(), intpCaret_CharIndex.getValue(),
                        boopCaret_Leading.getValue());
                rta.select(textPosStart);
                rta.requestFocus();
            }
        });
        gridPane.add(btCaret, 0, ++intRowIndex, 2, 1);

        rta.select(TextPos.ZERO, TextPos.ZERO);

        // -------------------------------------------------------------------------------------
        // for future test:
        /*
        CodeArea codeArea = new CodeArea();
        codeArea.setWrapText(true);
        codeArea.setLineNumbersEnabled(true);
        codeArea.setLineSpacing(10.0);
        Font fnt = new Font("Areal", 20.0);
        codeArea.setFont(fnt);
        codeArea.setText("This is test for JavaFX CodeArea\nLorem\nIpsum");

        gridPane.add(codeArea, 0, ++intRowIndex, 2, 1);
         */
        // -------------------------------------------------------------------------------------
        Scene scene = new Scene(gridPane, 550, 650);
        stage.setScene(scene);
        stage.show();
    }

    // -------------------------------------------------------------------------------------
    private void showCaretPos() {

        if (textPosCaretPosition != null) {
            intCaretPosParagraphCurrent = textPosCaretPosition.index();
            intCaretPosOffsetCurrent = textPosCaretPosition.offset();
            intCaretPosCharIndexCurrent = textPosCaretPosition.charIndex();
            booCaretPosIsLeadingCurrent = textPosCaretPosition.isLeading();
            tfCaretPosition.setText(" Paragraph=" + intCaretPosParagraphCurrent
                    + " offset=" + intCaretPosOffsetCurrent
                    + " charIndex=" + intCaretPosCharIndexCurrent
                    + " isLeading=" + booCaretPosIsLeadingCurrent);
            System.out.println("Caret Position: Paragraph=" + intCaretPosParagraphCurrent
                    + " offset=" + intCaretPosOffsetCurrent
                    + " charIndex=" + intCaretPosCharIndexCurrent
                    + " isLeading=" + booCaretPosIsLeadingCurrent);
        }
    }

    // -------------------------------------------------------------------------------------
    private void createUI(GridPane gridPane, String strAction,
            IntegerProperty intpStart_Paragraph,
            IntegerProperty intpStart_Offset, IntegerProperty intpStart_CharIndex, BooleanProperty boopStart_Leading,
            IntegerProperty intpEnd_Paragraph,
            IntegerProperty intpEnd_Offset, IntegerProperty intpEnd_CharIndex, BooleanProperty boopEnd_Leading) {

        //int intRowIndex = gridPane.getRowCount();
        Label lblSeparator = new Label("--------------------------------");
        gridPane.add(lblSeparator, 0, ++intRowIndex, 2, 1);
        Label lblAction = new Label(strAction);
        lblAction.setBackground(Background.EMPTY);
        lblAction.setTextFill(Color.BLUE);
        gridPane.add(lblAction, 0, ++intRowIndex, 2, 1);

        if (intpEnd_Paragraph == null) {
            this.createUiTextPos(gridPane, "Pos: ", intpStart_Paragraph, intpStart_Offset, intpStart_CharIndex, boopStart_Leading);
        } else {
            this.createUiTextPos(gridPane, "Start: ", intpStart_Paragraph, intpStart_Offset, intpStart_CharIndex, boopStart_Leading);
            this.createUiTextPos(gridPane, "End: ", intpEnd_Paragraph, intpEnd_Offset, intpEnd_CharIndex, boopEnd_Leading);
        }
    }

    // -------------------------------------------------------------------------------------
    private void createUiTextPos(GridPane gridPane, String strLabelLine,
            IntegerProperty intpParagraph, IntegerProperty intpOffset, IntegerProperty intpCharIndex, BooleanProperty boopLeading) {

        //int intRowIndex = gridPane.getRowCount();
        Label lblLine = new Label(strLabelLine);
        HBox hboxTextPos = new HBox();

        Label lblParagraph = new Label("paragraph: ");
        TextField tfParagraph;
        if (intpParagraph == null) {
            tfParagraph = new TextField("null");
        } else {
            tfParagraph = new TextField("" + intpParagraph.getValue());
            tfParagraph.setPrefWidth(40.0);
            tfParagraph.textProperty().addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observable,
                        String oldValue, String newValue) {
                    try {
                        if (newValue != null && !newValue.isEmpty()) {
                            intpParagraph.set(Integer.parseInt(newValue));
                        }
                    } catch (Exception e) {
                        tfParagraph.setText(oldValue);
                    }
                }
            });
        }

        Label lblOffset = new Label(" offset: ");
        TextField tfOffset;
        if (intpOffset == null) {
            tfOffset = new TextField("null");
        } else {
            tfOffset = new TextField("" + intpOffset.getValue());
            tfOffset.setPrefWidth(40.0);
            tfOffset.textProperty().addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observable,
                        String oldValue, String newValue) {
                    try {
                        if (newValue != null && !newValue.isEmpty()) {
                            intpOffset.set(Integer.parseInt(newValue));
                        }
                    } catch (Exception e) {
                        tfOffset.setText(oldValue);
                    }
                }
            });
        }

        Label lblCharIndex = new Label(" charIndex: ");
        TextField tfCharIndex;
        if (intpCharIndex == null) {
            tfCharIndex = new TextField("null");
        } else {
            tfCharIndex = new TextField("" + intpCharIndex.getValue());
            tfCharIndex.setPrefWidth(40.0);
            tfCharIndex.textProperty().addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observable,
                        String oldValue, String newValue) {
                    try {
                        if (newValue != null && !newValue.isEmpty()) {
                            intpCharIndex.set(Integer.parseInt(newValue));
                        }
                    } catch (Exception e) {
                        tfCharIndex.setText(oldValue);
                    }
                }
            });
        }

        Label lblLeading = new Label(" Leading: ");

        Label lblLeading_True = new Label(" true ");
        Label lblLeading_False = new Label(" false ");

        final RadioButton rdLeadingTrue = new RadioButton();
        rdLeadingTrue.setId("T");
        final RadioButton rdLeadingFalse = new RadioButton();
        rdLeadingFalse.setId("F");
        final ToggleGroup grpShowRadio = new ToggleGroup();
        rdLeadingTrue.setToggleGroup(grpShowRadio);
        rdLeadingFalse.setToggleGroup(grpShowRadio);

        if (boopLeading != null) {
            if (boopLeading.getValue()) {
                rdLeadingTrue.setSelected(true);
                rdLeadingTrue.setFocusTraversable(true);
            } else {
                rdLeadingFalse.setSelected(true);
                rdLeadingFalse.setFocusTraversable(true);
            }

            grpShowRadio.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
                @Override
                public void changed(ObservableValue<? extends Toggle> ov,
                        Toggle old_toggle, Toggle new_toggle) {
                    RadioButton rb = (RadioButton) new_toggle;
                    String strID = rb.getId();
                    if (strID == null) {
                    } else {
                        if (strID.equalsIgnoreCase("T")) {
                            rdLeadingTrue.setSelected(true);
                            rdLeadingTrue.setFocusTraversable(true);
                            boopLeading.set(true);
                        } else if (strID.equalsIgnoreCase("F")) {
                            rdLeadingFalse.setSelected(true);
                            rdLeadingFalse.setFocusTraversable(true);
                            boopLeading.set(false);
                        }
                    }
                }
            });
        }

        hboxTextPos.getChildren().addAll(lblParagraph, tfParagraph, lblOffset, tfOffset, lblCharIndex, tfCharIndex,
                lblLeading, lblLeading_True, rdLeadingTrue, lblLeading_False, rdLeadingFalse);
        gridPane.add(lblLine, 0, ++intRowIndex);
        gridPane.add(hboxTextPos, 1, intRowIndex);

    }

    // -------------------------------------------------------------------------------------
    public static void main(String[] args) {
        launch();
    }
    // -------------------------------------------------------------------------------------
}
