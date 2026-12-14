package mis.javafxhsrfare;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppHsrFare extends Application {

    private static final String CARD_WHITE =
            "-fx-background-color: #ffffff; -fx-background-radius: 16; -fx-border-color: #e4ddd3; -fx-border-radius: 16; -fx-border-width: 1; -fx-effect: dropshadow(gaussian, rgba(45,35,22,0.06), 14, 0, 0, 4);";
    private static final String INNER_NORMAL =
            "-fx-background-color: #faf7f2; -fx-background-radius: 12; -fx-border-color: #e8e0d5; -fx-border-radius: 12; -fx-border-width: 1;";
    private static final String INNER_ERROR =
            "-fx-background-color: #fdf3f2; -fx-background-radius: 12; -fx-border-color: #f3c6c2; -fx-border-radius: 12; -fx-border-width: 1;";

    private static final String BTN_GREEN =
            "-fx-background-color: #2f5d50; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 13.5px; -fx-background-radius: 9; -fx-padding: 8 16 8 16; -fx-cursor: hand;";
    private static final String BTN_ORANGE =
            "-fx-background-color: #b84a14; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 13.5px; -fx-background-radius: 9; -fx-padding: 8 14 8 14; -fx-cursor: hand;";
    private static final String BTN_BROWN =
            "-fx-background-color: #7c5842; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 13.5px; -fx-background-radius: 9; -fx-padding: 8 14 8 14; -fx-cursor: hand;";
    private static final String BTN_SWAP =
            "-fx-background-color: #f3eee6; -fx-text-fill: #4a433b; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 9; -fx-border-color: #dfd7cb; -fx-border-radius: 9; -fx-padding: 5 11 5 11; -fx-cursor: hand;";
    private static final String BTN_QUICK =
            "-fx-background-color: #f8f5f0; -fx-text-fill: #5c5349; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 999; -fx-border-color: #e4ddd3; -fx-border-radius: 999; -fx-padding: 4 11 4 11; -fx-cursor: hand;";

    private static final String CELL_DEFAULT =
            "-fx-background-color: #ffffff; -fx-border-color: #ece6dd; -fx-border-width: 0.5; -fx-padding: 8 6 8 6; -fx-font-size: 12.5px; -fx-text-fill: #3b352e;";
    private static final String CELL_DIAG =
            "-fx-background-color: #f7f4ef; -fx-border-color: #ece6dd; -fx-border-width: 0.5; -fx-padding: 8 6 8 6; -fx-font-size: 12.5px; -fx-text-fill: #a39a8e;";
    private static final String CELL_HIGHLIGHT =
            "-fx-background-color: #fff0e6; -fx-border-color: #e89b72; -fx-border-width: 1.5; -fx-padding: 8 6 8 6; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-text-fill: #b84a14;";

    private Label[][] priceCells;
    private Label lblMatrixTitle;

    @Override
    public void start(Stage stage) {
        HsrFare fare = new HsrFare();
        String[] stations = fare.getStations();

        VBox root = new VBox(15);
        root.getStyleClass().add("app-root");
        root.setPadding(new Insets(20, 24, 20, 24));
        root.setStyle("-fx-background-color: #f2ede4;");

        // ================= 1. 頂部橫幅卡片 =================
        HBox headerCard = new HBox(16);
        headerCard.setStyle(CARD_WHITE);
        headerCard.setPadding(new Insets(16, 24, 16, 24));
        headerCard.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label lblTitle = new Label("高鐵票價查詢小工具");
        lblTitle.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1f1b16;");

        Label lblSubtitle = new Label("JavaFX 介面：選擇起訖站與張數，即時試算全票、孩童票半價與全線票價對照");
        lblSubtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #6e665c;");
        titleBox.getChildren().addAll(lblTitle, lblSubtitle);

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Label lblPill = new Label("台北・台中・嘉義・左營");
        lblPill.setStyle("-fx-background-color: #f5efe6; -fx-text-fill: #6e5a47; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 6 14 6 14; -fx-background-radius: 999; -fx-border-color: #e3d9cb; -fx-border-radius: 999;");

        headerCard.getChildren().addAll(titleBox, headerSpacer, lblPill);

        // ================= 2. 中間行程設定卡片 =================
        VBox inputCard = new VBox(12);
        inputCard.setStyle(CARD_WHITE);
        inputCard.setPadding(new Insets(16, 24, 18, 24));

        HBox topInputBar = new HBox(10);
        topInputBar.setAlignment(Pos.CENTER_LEFT);

        Label lblInputSection = new Label("查詢條件設定");
        lblInputSection.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f1b16;");

        Region quickSpacer = new Region();
        HBox.setHgrow(quickSpacer, Priority.ALWAYS);

        Label lblQuickHint = new Label("熱門路線：");
        lblQuickHint.setStyle("-fx-font-size: 12px; -fx-text-fill: #7d7469;");

        Button btnQuick1 = new Button("台北 → 台中");
        Button btnQuick2 = new Button("台北 → 左營");
        Button btnQuick3 = new Button("台中 → 左營");
        btnQuick1.setStyle(BTN_QUICK);
        btnQuick2.setStyle(BTN_QUICK);
        btnQuick3.setStyle(BTN_QUICK);

        topInputBar.getChildren().addAll(lblInputSection, quickSpacer, lblQuickHint, btnQuick1, btnQuick2, btnQuick3);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER_LEFT);

        Label lblFrom = new Label("起點站");
        lblFrom.setMinWidth(Region.USE_PREF_SIZE);
        lblFrom.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #3b352e;");

        ComboBox<String> cboFrom = new ComboBox<>();
        cboFrom.getItems().addAll(stations);
        cboFrom.setValue("台北");
        cboFrom.setPrefWidth(150);
        cboFrom.setMaxWidth(Double.MAX_VALUE);

        Button btnSwap = new Button("⇄");
        btnSwap.setMinWidth(Region.USE_PREF_SIZE);
        btnSwap.setStyle(BTN_SWAP);

        Label lblTo = new Label("終點站");
        lblTo.setMinWidth(Region.USE_PREF_SIZE);
        lblTo.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #3b352e;");

        ComboBox<String> cboTo = new ComboBox<>();
        cboTo.getItems().addAll(stations);
        cboTo.setValue("台中");
        cboTo.setPrefWidth(150);
        cboTo.setMaxWidth(Double.MAX_VALUE);

        Label lblCount = new Label("購買張數");
        lblCount.setMinWidth(Region.USE_PREF_SIZE);
        lblCount.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #3b352e;");

        TextField txtCount = new TextField("1");
        txtCount.setPromptText("請輸入張數");
        txtCount.setPrefWidth(150);

        CheckBox chkChild = new CheckBox("孩童票（半價）");
        chkChild.setMinWidth(Region.USE_PREF_SIZE);
        chkChild.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #3b352e;");

        Button btnSearch = new Button("+ 查詢總票價");
        btnSearch.setMinWidth(Region.USE_PREF_SIZE);
        btnSearch.setStyle(BTN_GREEN);

        Button btnSingle = new Button("單張試算");
        btnSingle.setMinWidth(Region.USE_PREF_SIZE);
        btnSingle.setStyle(BTN_ORANGE);

        Button btnReset = new Button("重新整理");
        btnReset.setMinWidth(Region.USE_PREF_SIZE);
        btnReset.setStyle(BTN_BROWN);

        grid.add(lblFrom, 0, 0);
        grid.add(cboFrom, 1, 0);
        grid.add(btnSwap, 2, 0);
        grid.add(lblTo, 3, 0);
        grid.add(cboTo, 4, 0);

        grid.add(lblCount, 0, 1);
        grid.add(txtCount, 1, 1);
        grid.add(chkChild, 2, 1, 2, 1);

        HBox actionBox = new HBox(8, btnSearch, btnSingle, btnReset);
        actionBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(actionBox, 4, 1);

        GridPane.setHgrow(cboFrom, Priority.ALWAYS);
        GridPane.setHgrow(cboTo, Priority.ALWAYS);

        inputCard.getChildren().addAll(topInputBar, grid);

        // ================= 3. 下方左右雙欄卡片 =================
        HBox bottomRow = new HBox(16);
        VBox.setVgrow(bottomRow, Priority.ALWAYS);

        VBox ticketCard = new VBox(12);
        ticketCard.setStyle(CARD_WHITE);
        ticketCard.setPadding(new Insets(16, 22, 18, 22));
        ticketCard.setPrefWidth(430);
        HBox.setHgrow(ticketCard, Priority.ALWAYS);

        Label lblTicketHeader = new Label("票價試算明細");
        lblTicketHeader.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f1b16;");

        VBox ticketInner = new VBox(11);
        ticketInner.setStyle(INNER_NORMAL);
        ticketInner.setPadding(new Insets(16, 20, 16, 20));
        VBox.setVgrow(ticketInner, Priority.ALWAYS);

        HBox routeBanner = new HBox(10);
        routeBanner.setAlignment(Pos.CENTER_LEFT);
        Label lblRouteMain = new Label("台北  →  台中");
        lblRouteMain.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #1f1b16;");

        Region routeSpacer = new Region();
        HBox.setHgrow(routeSpacer, Priority.ALWAYS);

        Label lblTypeBadge = new Label("標準全票");
        lblTypeBadge.setStyle("-fx-background-color: #e8f1ee; -fx-text-fill: #2f5d50; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
        routeBanner.getChildren().addAll(lblRouteMain, routeSpacer, lblTypeBadge);

        Separator sep = new Separator();

        Label lblBigPrice = new Label("尚未查詢");
        lblBigPrice.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #b84a14;");

        Label lblFormula = new Label("請設定起訖站與張數，按下「查詢總票價」或「單張試算」");
        lblFormula.setStyle("-fx-font-size: 13.5px; -fx-text-fill: #574f46; -fx-wrap-text: true;");

        ticketInner.getChildren().addAll(routeBanner, sep, lblBigPrice, lblFormula);
        ticketCard.getChildren().addAll(lblTicketHeader, ticketInner);

        VBox matrixCard = new VBox(12);
        matrixCard.setStyle(CARD_WHITE);
        matrixCard.setPadding(new Insets(16, 22, 18, 22));
        matrixCard.setPrefWidth(390);

        HBox matrixHeader = new HBox(8);
        matrixHeader.setAlignment(Pos.CENTER_LEFT);
        lblMatrixTitle = new Label("全線票價速查表");
        lblMatrixTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f1b16;");
        Region matrixSpacer = new Region();
        HBox.setHgrow(matrixSpacer, Priority.ALWAYS);
        Label lblUnitHint = new Label("單位：元");
        lblUnitHint.setStyle("-fx-font-size: 12px; -fx-text-fill: #7d7469;");
        matrixHeader.getChildren().addAll(lblMatrixTitle, matrixSpacer, lblUnitHint);

        GridPane matrixGrid = buildFareMatrix(fare, stations, false);
        VBox.setVgrow(matrixGrid, Priority.ALWAYS);

        matrixCard.getChildren().addAll(matrixHeader, matrixGrid);
        bottomRow.getChildren().addAll(ticketCard, matrixCard);

        // ================= 事件綁定 =================
        btnSwap.setOnAction(e -> {
            String temp = cboFrom.getValue();
            cboFrom.setValue(cboTo.getValue());
            cboTo.setValue(temp);
        });

        btnQuick1.setOnAction(e -> {
            cboFrom.setValue("台北");
            cboTo.setValue("台中");
            handleQuery(fare, cboFrom, cboTo, txtCount, chkChild,
                    ticketInner, lblRouteMain, lblTypeBadge, lblBigPrice, lblFormula, false);
        });

        btnQuick2.setOnAction(e -> {
            cboFrom.setValue("台北");
            cboTo.setValue("左營");
            handleQuery(fare, cboFrom, cboTo, txtCount, chkChild,
                    ticketInner, lblRouteMain, lblTypeBadge, lblBigPrice, lblFormula, false);
        });

        btnQuick3.setOnAction(e -> {
            cboFrom.setValue("台中");
            cboTo.setValue("左營");
            handleQuery(fare, cboFrom, cboTo, txtCount, chkChild,
                    ticketInner, lblRouteMain, lblTypeBadge, lblBigPrice, lblFormula, false);
        });

        btnSearch.setOnAction(e -> handleQuery(
                fare, cboFrom, cboTo, txtCount, chkChild,
                ticketInner, lblRouteMain, lblTypeBadge, lblBigPrice, lblFormula, false));

        btnSingle.setOnAction(e -> handleQuery(
                fare, cboFrom, cboTo, txtCount, chkChild,
                ticketInner, lblRouteMain, lblTypeBadge, lblBigPrice, lblFormula, true));

        btnReset.setOnAction(e -> {
            cboFrom.setValue("台北");
            cboTo.setValue("台中");
            txtCount.setText("1");
            chkChild.setSelected(false);
            ticketInner.setStyle(INNER_NORMAL);
            lblRouteMain.setText("台北  →  台中");
            lblTypeBadge.setText("標準全票");
            lblTypeBadge.setStyle("-fx-background-color: #e8f1ee; -fx-text-fill: #2f5d50; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
            lblBigPrice.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #b84a14;");
            lblBigPrice.setText("尚未查詢");
            lblFormula.setText("請設定起訖站與張數，按下「查詢總票價」或「單張試算」");
            updateMatrixValues(fare, stations.length, false, -1, -1);
        });

        root.getChildren().addAll(headerCard, inputCard, bottomRow);

        Scene scene = new Scene(root, 900, 585);
        if (getClass().getResource("style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        }

        stage.setTitle("高鐵票價查詢小工具（JavaFX）");
        stage.setScene(scene);
        stage.show();
    }

    private GridPane buildFareMatrix(HsrFare fare, String[] stations, boolean child) {
        int n = stations.length;
        priceCells = new Label[n][n];

        GridPane table = new GridPane();
        table.setAlignment(Pos.CENTER);
        table.setStyle("-fx-background-color: #ece6dd; -fx-background-radius: 10; -fx-border-color: #e2dad0; -fx-border-radius: 10; -fx-border-width: 1;");

        for (int c = 0; c <= n; c++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(100.0 / (n + 1));
            table.getColumnConstraints().add(cc);
        }

        Label corner = createCell("起 \\ 訖",
                "-fx-background-color: #ebe4d8; -fx-font-weight: bold; -fx-font-size: 12.5px; -fx-text-fill: #4a433b; -fx-padding: 9 4 9 4;");
        table.add(corner, 0, 0);

        for (int i = 0; i < n; i++) {
            Label colHeader = createCell(stations[i],
                    "-fx-background-color: #ebe4d8; -fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #3b352e; -fx-padding: 9 4 9 4;");
            table.add(colHeader, i + 1, 0);

            Label rowHeader = createCell(stations[i],
                    "-fx-background-color: #f3ede3; -fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #3b352e; -fx-padding: 8 4 8 4;");
            table.add(rowHeader, 0, i + 1);
        }

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                fare.setTrip(r, c);
                int p = fare.getFare(child);
                String text = (r == c) ? "—" : String.format("%,d", p);
                Label cell = createCell(text, (r == c) ? CELL_DIAG : CELL_DEFAULT);
                priceCells[r][c] = cell;
                table.add(cell, c + 1, r + 1);
            }
        }
        return table;
    }

    private void updateMatrixValues(HsrFare fare, int n, boolean child, int highlightFrom, int highlightTo) {
        lblMatrixTitle.setText(child ? "全線孩童半價速查表" : "全線全票速查表");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (r == c) {
                    priceCells[r][c].setText("—");
                    priceCells[r][c].setStyle(CELL_DIAG);
                } else {
                    fare.setTrip(r, c);
                    priceCells[r][c].setText(String.format("%,d", fare.getFare(child)));
                    boolean hit = (r == highlightFrom && c == highlightTo);
                    priceCells[r][c].setStyle(hit ? CELL_HIGHLIGHT : CELL_DEFAULT);
                }
            }
        }
    }

    private Label createCell(String text, String style) {
        Label lbl = new Label(text);
        lbl.setAlignment(Pos.CENTER);
        lbl.setMaxWidth(Double.MAX_VALUE);
        lbl.setStyle(style);
        return lbl;
    }

    private void handleQuery(
            HsrFare fare,
            ComboBox<String> cboFrom,
            ComboBox<String> cboTo,
            TextField txtCount,
            CheckBox chkChild,
            VBox ticketInner,
            Label lblRouteMain,
            Label lblTypeBadge,
            Label lblBigPrice,
            Label lblFormula,
            boolean onlySingle) {

        int from = cboFrom.getSelectionModel().getSelectedIndex();
        int to = cboTo.getSelectionModel().getSelectedIndex();
        String fromName = cboFrom.getValue();
        String toName = cboTo.getValue();
        boolean isChild = chkChild.isSelected();
        int n = fare.getStations().length;

        updateMatrixValues(fare, n, isChild, -1, -1);

        if (from == to) {
            ticketInner.setStyle(INNER_ERROR);
            lblRouteMain.setText(fromName + "  →  " + toName);
            lblTypeBadge.setText("路線重複");
            lblTypeBadge.setStyle("-fx-background-color: #fee2e2; -fx-text-fill: #b91c1c; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
            lblBigPrice.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #b91c1c;");
            lblBigPrice.setText("起點和終點不能相同");
            lblFormula.setText("請選擇不同的起點站與終點站後再進行查詢");
            return;
        }

        try {
            int count = onlySingle ? 1 : Integer.parseInt(txtCount.getText().trim());
            if (count <= 0) {
                ticketInner.setStyle(INNER_ERROR);
                lblRouteMain.setText(fromName + "  →  " + toName);
                lblTypeBadge.setText("張數錯誤");
                lblTypeBadge.setStyle("-fx-background-color: #fee2e2; -fx-text-fill: #b91c1c; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
                lblBigPrice.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #b91c1c;");
                lblBigPrice.setText("張數必須大於 0");
                lblFormula.setText("請輸入 1 以上的整數張數");
                return;
            }

            fare.setTrip(from, to);
            int unitPrice = fare.getFare(isChild);
            int totalPrice = unitPrice * count;

            updateMatrixValues(fare, n, isChild, from, to);

            ticketInner.setStyle(INNER_NORMAL);
            lblRouteMain.setText(fromName + "  →  " + toName);

            if (isChild) {
                lblTypeBadge.setText("孩童票（半價）");
                lblTypeBadge.setStyle("-fx-background-color: #fff0e6; -fx-text-fill: #b84a14; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
            } else {
                lblTypeBadge.setText("標準全票");
                lblTypeBadge.setStyle("-fx-background-color: #e8f1ee; -fx-text-fill: #2f5d50; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
            }

            lblBigPrice.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #b84a14;");
            if (onlySingle) {
                lblBigPrice.setText(String.format("單張 %,d 元", unitPrice));
                lblFormula.setText("計算明細：" + fromName + " 至 " + toName + (isChild ? " 孩童半價單張票價" : " 全票單張票價"));
            } else {
                lblBigPrice.setText(String.format("總計 %,d 元", totalPrice));
                lblFormula.setText(String.format("計算明細：單價 %,d 元 × %d 張 = %,d 元", unitPrice, count, totalPrice));
            }

        } catch (NumberFormatException ex) {
            ticketInner.setStyle(INNER_ERROR);
            lblRouteMain.setText(fromName + "  →  " + toName);
            lblTypeBadge.setText("格式提醒");
            lblTypeBadge.setStyle("-fx-background-color: #fee2e2; -fx-text-fill: #b91c1c; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4 11 4 11; -fx-background-radius: 999;");
            lblBigPrice.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #b91c1c;");
            lblBigPrice.setText("請輸入數字！");
            lblFormula.setText("購買張數欄位只能輸入阿拉伯整數（例如：1、2、3）");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
