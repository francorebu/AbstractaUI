package tests;

import org.testng.annotations.Test;
import utils.FileUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GetProductsInformationTest extends BaseTest {

    @Test
    public void getProductsInformation() throws IOException {
        List<Map<String, String>> allProducts = new ArrayList<>();

        allProducts.addAll(gridPage.getGridData());
        paginationPage.clickOnNext();
        allProducts.addAll(gridPage.getGridData());
        FileUtils.writeDataToTextFile("grid_data.txt", allProducts);
    }
}
