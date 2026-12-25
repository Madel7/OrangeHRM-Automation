package tests.social;

import org.example.pages.social.BuzzPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.AuthenticatedTest;

public class BuzzTest extends AuthenticatedTest {

    private BuzzPage buzzPage;

    @BeforeMethod
    public void initializeBuzzPage() {
        buzzPage = new BuzzPage(driver);
        buzzPage.navigateToBuzz();

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
    }

    @Test
    public void verifyCreateTextPost() {

        String postText = "Automation text post " + System.currentTimeMillis();
        buzzPage.createPost(postText);


    }
    @Test
    public void verifyEmptyPost() {

        buzzPage.createEmptyPost();

    }

    @Test
    public void verifyLikePost() {

        System.out.println("Like buttons: " + buzzPage.getLikeButtonsCount());

        buzzPage.clickLikeButton(0);
        System.out.println("Like buttons: " + buzzPage.getLikeButtonsCount());
    }
    @Test
    public void verifyAddComment() {

        String comment = "Great work!";

        buzzPage.clickCommentButton(0);

        buzzPage.addComment(0, comment);

        Assert.assertTrue(
                buzzPage.isCommentDisplayed(comment),
                "Comment was not displayed"
        );
    }
    @Test
    public void verifyEditPost() {

        String updatedText = "Updated automation post";

        buzzPage.clickEditPost(0);

        buzzPage.editPost(updatedText);

        buzzPage.saveEditedPost();

        buzzPage.printAllPosts();
    }
    @Test
    public void verifyDeletePost() {

        String postText = "Post to delete " + System.currentTimeMillis();

        buzzPage.createPost(postText);

        buzzPage.deletePost(0);

        Assert.assertFalse(
                buzzPage.isPostDisplayed(postText),
                "Post was not deleted"
        );
    }
    @Test
    public void verifyShareImagePost() {

        String postText = "Automation Image Post " + System.currentTimeMillis();

        String imagePath = "C:\\Users\\M sayed\\Pictures\\NTI.jpeg";
        buzzPage.shareImage(postText, imagePath);


    }
}