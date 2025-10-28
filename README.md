# 🛒 Swiggy Order Automation using Selenium WebDriver

## 📘 1. Project Overview
This project automates the process of ordering food on the **Swiggy** website using **Selenium WebDriver, Java, Maven, and IntelliJ IDEA**.  

### 🔹 The automation script performs the following tasks:
1. Launches Swiggy and logs in (manual OTP entry).  
2. Enters delivery location.  
3. Searches for a restaurant (**Domino’s Pizza**).  
4. Selects a food item from the menu.  
5. Adds the item to the cart.  
6. Increases item quantity.  
7. Enters delivery address.  
8. Proceeds to the payment page (without making a payment).  


---

## 🧰 2. Tools & Technologies Used

| Tool / Component | Description |
|------------------|-------------|
| **Programming Language** | Java |
| **Automation Tool** | Selenium WebDriver |
| **Build Tool** | Maven |
| **IDE** | IntelliJ IDEA |
| **Browser** | Google Chrome |
| **Driver** | ChromeDriver |
| **Recording Tool** | ScreenRec / OBS Studio |
| **Operating System** | Windows 10 |

---

## ⚙️ 3. Project Setup (Environment Configuration)

1. **Install JDK 21** and configure the environment variable `JAVA_HOME`.  
2. **Install IntelliJ IDEA (Community Edition)**.  
3. **Create a Maven Project** named `SwiggyAutomation`.  
4. **Add the following dependency** in `pom.xml`:

   ```xml
   <dependency>
       <groupId>org.seleniumhq.selenium</groupId>
       <artifactId>selenium-java</artifactId>
       <version>4.36.0</version>
   </dependency>
### 🛠️ ChromeDriver Setup

| Step | Description | Example Command |
|------|--------------|-----------------|
| 1️⃣ | **Download ChromeDriver** matching your installed Chrome version | [Download ChromeDriver](https://chromedriver.chromium.org/downloads) |
| 2️⃣ | **Add ChromeDriver path** in your Java code before initializing WebDriver | ```java<br>System.setProperty("webdriver.chrome.driver", "path_to_chromedriver.exe");``` |

## 🔄 4. Automation Workflow

| Step | Description | Expected Output |
|------|--------------|----------------|
| **1** | Launch Swiggy and login manually (OTP) | Swiggy Home Page |
| **2** | Enter delivery location | ✅ Delivery location selected |
| **3** | Search for “Domino’s Pizza” | Search Results Page |
| **4** | Click first restaurant card | Restaurant Menu Page |
| **5** | Add pizza to cart | ✅ Pizza added to cart |
| **6** | Increase quantity | ✅ Quantity increased |
| **7** | Add address | ✅ ‘Deliver Here’ clicked |
| **8** | Proceed to payment | ✅ ‘Proceed to Pay’ clicked |


## 🎥 5. Screen Recording

| Item | Details |
|------|----------|
| **Filename** | `Swiggy_Automation_Execution.mp4` |
| **Google Drive Link** | https://drive.google.com/file/d/10Focxfp4g9kA-Q20B4bVZFgK5kB7DflW/view?usp=drive_link |

---

## 📚 6. Learnings & Observations

| Key Learning | Description |
|---------------|-------------|
| **Selenium Integration** | Learned to integrate Selenium with Maven and IntelliJ IDEA |
| **Dynamic Element Handling** | Managed dynamic web elements using *Explicit Waits* |
| **JavaScript Executor** | Used for reliable clicks on complex UI elements |
| **OTP Handling** | Managed manual OTP entry using `Thread.sleep()` delay |
| **Automation Reporting** | Gained experience in creating automation logs and reports |

---

## 🏁 7. Conclusion

This project demonstrates a **practical understanding of automation testing** using Selenium WebDriver.  
It simulates a real-world e-commerce flow, manages synchronization challenges, and maintains robust browser automation with meaningful logs and outputs.

---

