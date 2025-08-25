package ve.com.telefonica.application.libs.common.export;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class ExportUtil {

    private ExportUtil() {
        throw new UnsupportedOperationException(" ExportUtil constructor");
    }

    public static byte[] getBytesFromWorkbook(XSSFWorkbook workbook) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        workbook.write(bos);
        bos.close();
        return bos.toByteArray();
    }

    public static Sheet buildSheet(Workbook workbook, List<String> titles) {
        var sheet = workbook.createSheet("data");
        for (var i = 0; i < titles.size(); i++) {
            sheet.autoSizeColumn(i);
        }
        var rowTitle = sheet.createRow(0);
        var colNum = 0;
        for (var title : titles) {
            buildCell(null, rowTitle, colNum++, title);
        }
        return sheet;
    }

    public static void buildCell(CellStyle cellStyle, Row row, int colNum, Object field) {
        var cell = row.createCell(colNum);
        if (cellStyle != null)
            cell.setCellStyle(cellStyle);
        if (field instanceof Date dateItem) {
            cell.setCellValue(dateItem);
        } else if (field instanceof Integer integerItem) {
            cell.setCellValue(integerItem);
        } else if (field instanceof Double doubleItem) {
            cell.setCellValue(doubleItem);
        } else if (field instanceof BigDecimal bigDecimalItem) {
            cell.setCellValue((bigDecimalItem).doubleValue());
        } else if (field instanceof Long longItem) {
            cell.setCellValue(longItem);
        } else {
            cell.setCellValue(field != null ? ((String) field).toUpperCase() : "");
        }
    }

    public static void writeBytesToFile(String fileOutput, byte[] bytes) {
        try (FileOutputStream fos = new FileOutputStream(fileOutput)) {
            fos.write(bytes);
        } catch (Exception e) {
            throw new RuntimeException("Error generating file", e);
        }
    }
}
