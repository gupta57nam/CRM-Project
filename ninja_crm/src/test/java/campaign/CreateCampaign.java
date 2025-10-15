package campaign;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import Object_Repository.CampaignPage;
import Object_Repository.HomePage;
import base_utility.BaseClass;

public class CreateCampaign extends BaseClass {
//campaigns
	@Test
	public void createCampaign() throws IOException, InterruptedException, EncryptedDocumentException {

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignPage cp = new CampaignPage(driver);
		cp.getCreateCampaign().click();
//		//set data from excel file 
		FileInputStream fs = new FileInputStream("D:\\Java\\ninja_crm\\src\\test\\resources\\CampaignData.xlsx");
		Workbook wb = WorkbookFactory.create(fs);

		cp.getDate().sendKeys(wb.getSheet("campaign").getRow(1).getCell(0).getStringCellValue());

		cp.getCampaignName().sendKeys(wb.getSheet("campaign").getRow(1).getCell(1).getStringCellValue());
		cp.getTargetAudience().sendKeys(wb.getSheet("campaign").getRow(1).getCell(2).getStringCellValue());
		cp.getCampaignStatus().sendKeys(wb.getSheet("campaign").getRow(1).getCell(3).getStringCellValue());
		// cp.getDescription().sendKeys(wb.getSheet("campaign").getRow(1).getCell(4).getStringCellValue());
		cp.getTargetSize().sendKeys(wb.getSheet("campaign").getRow(1).getCell(5).getStringCellValue());
		cp.getCreate().click();

	}

}
