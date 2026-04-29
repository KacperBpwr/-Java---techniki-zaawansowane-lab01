package pl.edu.pwr.ZTJLab05.csv;

import ex.api.DataSet;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;

import java.util.Arrays;

public class TableViewMapper {

    public static void showDataSet(TableView<ObservableList<String>> table, DataSet dataSet) {
        table.getColumns().clear();
        String[][] data = dataSet.getData();
        String[] headers = dataSet.getHeader();

        int columnCount = data[0].length;

        for (int col = 0; col < columnCount; col++) {
            final int colID = col;
            TableColumn<ObservableList<String>, String> column = new TableColumn<>(headers[col].toUpperCase());

            column.setCellValueFactory(param ->
                    new SimpleStringProperty(param.getValue().get(colID)));

            column.setOnEditCommit(event -> {
                event.getRowValue().set(colID, event.getNewValue());
            });

            column.setCellFactory(TextFieldTableCell.forTableColumn());

            table.getColumns().add(column);
        }
        ObservableList<ObservableList<String>> rows = FXCollections.observableArrayList();

        for (String[] row : data) {
            ObservableList<String> rowData = FXCollections.observableArrayList();

            rowData.addAll(Arrays.asList(row));

            rows.add(rowData);
        }

        table.setItems(rows);
        table.setEditable(true);
    }

    public static void extractDataSet(TableView<ObservableList<String>> table, DataSet dataSet) {
        int rowCount = table.getItems().size();
        int colCount = table.getColumns().size();

        String[][] data = new String[rowCount][colCount];

        for (int i = 0; i < rowCount; i++) {
            ObservableList<String> row = table.getItems().get(i);
            for (int j = 0; j < colCount; j++) {
                data[i][j] = row.get(j);
            }
        }

        dataSet.setData(data);
    }
}
