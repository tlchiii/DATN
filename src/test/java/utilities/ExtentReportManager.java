package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;

import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {


	//3 lớp đc cung cấp bởi thư viện extent report
	// ExtentSparkReporter
	// ExtentReports
	// ExtentTest

	public static ExtentSparkReporter sparkReporter; //xử lý UI( giao diện, màu sắc, căn chỉnh..) của báo cáo
	public static ExtentReports extent;
	public static ExtentTest test; //kiểm thử mở rộng

	// Thêm biến đếm số lượng <test> đã hoàn thành
	private static int finishedTestsCounter = 0;


	String repName;

	@Override
	public void onStart(ITestContext context) {

		if(extent == null)
		{
			//tạo dấu thời gian cho báo cáo
			String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			repName = "Test-Report-" + timeStamp +".html";

			sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);


			sparkReporter.config().setDocumentTitle("Báo cáo kiểm thử tự động"); //title
			sparkReporter.config().setReportName("ShoeShop Fucntional Testing"); //name
			sparkReporter.config().setTheme(Theme.STANDARD);

			extent = new ExtentReports();
			extent.attachReporter(sparkReporter);
			//đính kèm vào báo cáo
			// kết hợp UI  thông tin dc điền vào báo cáo

			extent.setSystemInfo("Project name", "ShoeShop");
			extent.setSystemInfo("Module", "User");
//		extent.setSystemInfo("Sub Module", "Customers");
			extent.setSystemInfo("User Name", "Chi");
			extent.setSystemInfo("Environment", "QA");
		}

		//lấy gia trị từ tệp xml
		String os = context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);

		String browser = context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);

		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
//		String testCaseName = result.getMethod().getMethodName();
//		test = extent.createTest(result.getTestClass().getName());
		test = extent.createTest(result.getMethod().getMethodName());

//		test.assignCategory(result.getMethod().getGroups());
		String className = result.getTestClass().getRealClass().getSimpleName();
		test.assignCategory(className);
		test.log(Status.PASS, result.getName()+ " got successfully executed.");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub

		test = extent.createTest(result.getMethod().getMethodName());
//		test.assignCategory(result.getMethod().getGroups());
		String className = result.getTestClass().getRealClass().getSimpleName();
		test.assignCategory(className);

		test.log(Status.FAIL, "Test class FAILED is: " + result.getName());
		test.log(Status.FAIL, "Test class FAILED cause is: " + result.getThrowable());

		try {
			//ảnh chụp màn hình khi bị lỗi
			//result.getName() :lấy tên test case lỗi
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		test = extent.createTest(result.getMethod().getMethodName());

//		test.assignCategory(result.getMethod().getGroups());
		String className = result.getTestClass().getRealClass().getSimpleName();
		test.assignCategory(className);

		test.log(Status.SKIP, "Test SKIPPED is: " + result.getName());
		test.log(Status.SKIP, "Test SKIPPED cause: " + result.getThrowable());

		try {
			//ảnh chụp màn hình khi bị lỗi
			//result.getName() :lấy tên test case lỗi
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Override
	public void onFinish(ITestContext context) {
		finishedTestsCounter++;

		// Kiểm tra xem đây có phải là thẻ <test> cuối cùng trong file XML không
		// context.getSuite().getSuiteState().getTestsSize() lấy tổng số <test> đã chạy xong
		// context.getSuite().getXmlSuite().getTests().size() lấy tổng số <test> khai báo trong file XML
		int totalTestsInXml = context.getSuite().getXmlSuite().getTests().size();
		if (finishedTestsCounter >= totalTestsInXml)
		{
			extent.flush();
			//sau khi thực hiện hết test ta cập nhật kết quả vào báo
			// bắt buộc phải gọi phương thức này thì báo cáo
			// mới dc cập nhật

			//tự động mở báo cáo sau khi test
			String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
			File extentReport = new File(pathOfExtentReport);

			try {
				Desktop.getDesktop().browse(extentReport.toURI());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}


	}

}
