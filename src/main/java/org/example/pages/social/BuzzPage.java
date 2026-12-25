package org.example.pages.social;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BuzzPage {

    private WebDriver driver;
    private WebDriverWait wait;



    public BuzzPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(css = "textarea.oxd-buzz-post-input")
    private WebElement postTextArea;

    @FindBy(css = ".oxd-buzz-post-slot button[type='submit']")
    private WebElement postButton;
    By toastMessage = By.cssSelector("#oxd-toaster_1 .oxd-toast");
    private By postButtonLocator = By.cssSelector(
            ".oxd-buzz-post-slot button[type='submit']"
    );
    private By postTextLocator =
            By.cssSelector(".orangehrm-buzz-post-body-text");
    private By postTextAreaLocator =
            By.cssSelector("textarea.oxd-buzz-post-input");

    // All Posts
    @FindBy(css = ".orangehrm-buzz")
    private List<WebElement> posts;

    // Post Text
    @FindBy(css = ".orangehrm-buzz-post-body-text")
    private List<WebElement> postTexts;

    // Employee Names
    @FindBy(css = ".orangehrm-buzz-post-emp-name")
    private List<WebElement> employeeNames;

    // Post Date and Time
    @FindBy(css = ".orangehrm-buzz-post-time")
    private List<WebElement> postTimes;

    // Three Dots Menu

    @FindBy(css = "button.oxd-icon-button i.bi-three-dots")
    private List<WebElement> postMenuButtons;
    // Like Buttons
    @FindBy(css = "svg#heart-svg")
    private List<WebElement> likeButtons;


    // Comment Buttons
    @FindBy(css = ".orangehrm-buzz-post-actions button:has(i.bi-chat-text-fill)")
    private List<WebElement> commentButtons;

    // Share Buttons
    @FindBy(css = ".orangehrm-buzz-post-actions button:has(i.bi-share-fill)")
    private List<WebElement> shareButtons;
    // Likes Count
    @FindBy(css = ".orangehrm-buzz-stats-row:first-child p")
    private List<WebElement> likesCount;
    // Comments Count
    @FindBy(css = ".orangehrm-buzz-stats-row:last-child p:first-child")
    private List<WebElement> commentsCount;

    // Shares Count
    @FindBy(css = ".orangehrm-buzz-stats-row:last-child p:last-child")
    private List<WebElement> sharesCount;
    @FindBy(css = ".orangehrm-buzz-comment input[placeholder='Write your comment...']")
    private List<WebElement> commentInputs;
    @FindBy(css = ".orangehrm-buzz-post-header-config-item i.bi-trash")

    private List<WebElement> deletePostButtons;
    @FindBy(xpath = "//li[contains(@class,'orangehrm-buzz-post-header-config-item')][.//i[contains(@class,'bi-pencil')]]")
    private List<WebElement> editPostButtons;

    @FindBy(css = ".orangehrm-dialog-popup")
    private WebElement deleteConfirmationPopup;
    @FindBy(css = ".orangehrm-modal-header p")
    private WebElement deletePopupTitle;
    @FindBy(xpath = "//div[contains(@class,'orangehrm-modal-footer')]//button[contains(.,'No, Cancel')]")
    private WebElement cancelDeleteButton;
    @FindBy(xpath = "//div[contains(@class,'orangehrm-modal-footer')]//button[contains(.,'Yes, Delete')]")
    private WebElement confirmDeleteButton;
    @FindBy(css = ".orangehrm-dialog-modal")
    private WebElement editPostPopup;
    @FindBy(xpath = "//div[contains(@class,'orangehrm-dialog-modal')]//p[text()='Edit Post']")
    private WebElement editPostTitle;
    @FindBy(css = ".orangehrm-dialog-modal textarea.oxd-buzz-post-input")
    private WebElement editPostTextArea;
    @FindBy(css = ".orangehrm-dialog-modal .orangehrm-buzz-post-modal-actions button[type='submit']")
    private WebElement updatePostButton;
    @FindBy(css = ".orangehrm-dialog-modal .oxd-dialog-close-button")
    private WebElement closeEditPostButton;

    private final By sharePhotosButton =
            By.xpath("//button[.//span[contains(@class,'cameraglass')]]");

    private final By photoDialog =
            By.cssSelector(".orangehrm-dialog-modal");

    private final By photoTextArea =
            By.cssSelector(".orangehrm-dialog-modal .oxd-buzz-post-input");

    private final By photoFileInput =
            By.cssSelector("input.oxd-file-input");
    private final By sharePostButton =
            By.cssSelector(".orangehrm-dialog-modal button[type='submit']");
    public void navigateToBuzz() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/buzz/viewBuzz");
    }

  public void createPost(String message) {

      WebElement textArea = wait.until(
              ExpectedConditions.visibilityOfElementLocated(postTextAreaLocator)
      );

      textArea.clear();
      textArea.sendKeys(message);

      String enteredText = wait.until(driver -> {
          WebElement currentTextArea = driver.findElement(postTextAreaLocator);
          String value = currentTextArea.getAttribute("value");

          return message.equals(value) ? value : null;
      });

      System.out.println("Entered text: " + enteredText);
  }

  public boolean isPostDisplayed(String expectedText) {

      By post = By.xpath(
              "//p[contains(@class,'orangehrm-buzz-post-body-text')" +
                      " and contains(.,'" + expectedText + "')]"
      );

      try {
          WebElement element = wait.until(
                  ExpectedConditions.visibilityOfElementLocated(post)
          );

          System.out.println("Found post: " + element.getText());

          return true;

      } catch (TimeoutException e) {
          System.out.println("Post not found: " + expectedText);
          printAllPosts();
          return false;
      }
  }

  public void createEmptyPost() {

        wait.until(ExpectedConditions.elementToBeClickable(postButton));

        postButton.click();

    }

    public void clickLikeButton(int postIndex) {

        wait.until(ExpectedConditions.visibilityOfAllElements(likeButtons));

        likeButtons.get(postIndex).click();

    }


    public int getLikeButtonsCount() {
        return likeButtons.size();
    }
    public void clickCommentButton(int postIndex) {

        wait.until(ExpectedConditions.visibilityOfAllElements(commentButtons));

        commentButtons.get(postIndex).click();
    }

    public void addComment(int postIndex, String comment) {

        wait.until(ExpectedConditions.visibilityOfAllElements(commentInputs));

        WebElement commentInput = commentInputs.get(postIndex);

        commentInput.sendKeys(comment);
        commentInput.sendKeys(Keys.ENTER);
    }
    public boolean isCommentDisplayed(String comment) {

        By commentText = By.xpath(
                "//div[contains(@class,'orangehrm-buzz-comment')]//*[normalize-space()='" + comment + "']"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(commentText)
        ).isDisplayed();
    }



    public void clickPostMenu(int postIndex) {

        wait.until(ExpectedConditions.visibilityOfAllElements(postMenuButtons));

        postMenuButtons.get(postIndex).click();
    }
    public void clickEditPost(int postIndex) {

        clickPostMenu(postIndex);

        wait.until(ExpectedConditions.visibilityOfAllElements(editPostButtons));

        editPostButtons.get(0).click();

        wait.until(ExpectedConditions.visibilityOf(editPostPopup));
    }
    public void editPost(String newText) {

        wait.until(ExpectedConditions.visibilityOf(editPostTextArea));

        editPostTextArea.clear();
        editPostTextArea.sendKeys(newText);
    }
    public void saveEditedPost() {

        wait.until(ExpectedConditions.elementToBeClickable(updatePostButton))
                .click();

        wait.until(ExpectedConditions.invisibilityOf(editPostPopup));

        System.out.println("Edit popup closed successfully");
    }
    public void printAllPosts() {

        List<WebElement> elements =
                driver.findElements(postTextLocator);

        for (WebElement element : elements) {
            try {
                System.out.println("Post text: " + element.getText());
            } catch (StaleElementReferenceException e) {
                System.out.println("Post changed during reading");
            }
        }
    }
    public void deletePost(int postIndex) {

        // Open post menu
        clickPostMenu(postIndex);

        // Click Delete
        wait.until(ExpectedConditions.visibilityOfAllElements(deletePostButtons));

        deletePostButtons.get(0).click();

        // Wait for confirmation popup
        wait.until(ExpectedConditions.visibilityOf(deleteConfirmationPopup));

        // Confirm Delete
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton))
                .click();

        // Wait until popup disappears
        wait.until(ExpectedConditions.invisibilityOf(deleteConfirmationPopup));
    }
    public boolean isPostDeleted(String text) {

        By post = By.xpath(
                "//p[contains(@class,'orangehrm-buzz-post-body-text') and normalize-space()='" + text + "']"
        );

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(post)
        );
    }
    public void shareImage(String postText, String imagePath) {

        wait.until(ExpectedConditions.elementToBeClickable(sharePhotosButton))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(photoDialog));

        WebElement textArea = wait.until(
                ExpectedConditions.visibilityOfElementLocated(photoTextArea)
        );

        textArea.sendKeys(postText);

        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(photoFileInput)
        );

        fileInput.sendKeys(imagePath);

        wait.until(ExpectedConditions.elementToBeClickable(sharePostButton))
                .click();
    }

}