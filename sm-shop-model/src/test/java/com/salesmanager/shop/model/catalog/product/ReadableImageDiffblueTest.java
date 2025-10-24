package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableImageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableImage}
   *   <li>{@link ReadableImage#setDefaultImage(boolean)}
   *   <li>{@link ReadableImage#setExternalUrl(String)}
   *   <li>{@link ReadableImage#setImageName(String)}
   *   <li>{@link ReadableImage#setImageType(int)}
   *   <li>{@link ReadableImage#setImageUrl(String)}
   *   <li>{@link ReadableImage#setOrder(int)}
   *   <li>{@link ReadableImage#setVideoUrl(String)}
   *   <li>{@link ReadableImage#getExternalUrl()}
   *   <li>{@link ReadableImage#getImageName()}
   *   <li>{@link ReadableImage#getImageType()}
   *   <li>{@link ReadableImage#getImageUrl()}
   *   <li>{@link ReadableImage#getOrder()}
   *   <li>{@link ReadableImage#getVideoUrl()}
   *   <li>{@link ReadableImage#isDefaultImage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableImage.<init>()",
    "String ReadableImage.getExternalUrl()",
    "String ReadableImage.getImageName()",
    "int ReadableImage.getImageType()",
    "String ReadableImage.getImageUrl()",
    "int ReadableImage.getOrder()",
    "String ReadableImage.getVideoUrl()",
    "boolean ReadableImage.isDefaultImage()",
    "void ReadableImage.setDefaultImage(boolean)",
    "void ReadableImage.setExternalUrl(String)",
    "void ReadableImage.setImageName(String)",
    "void ReadableImage.setImageType(int)",
    "void ReadableImage.setImageUrl(String)",
    "void ReadableImage.setOrder(int)",
    "void ReadableImage.setVideoUrl(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableImage actualReadableImage = new ReadableImage();
    actualReadableImage.setDefaultImage(true);
    actualReadableImage.setExternalUrl("https://example.org/example");
    actualReadableImage.setImageName("Image Name");
    actualReadableImage.setImageType(1);
    actualReadableImage.setImageUrl("https://example.org/example");
    actualReadableImage.setOrder(1);
    actualReadableImage.setVideoUrl("https://example.org/example");
    String actualExternalUrl = actualReadableImage.getExternalUrl();
    String actualImageName = actualReadableImage.getImageName();
    int actualImageType = actualReadableImage.getImageType();
    String actualImageUrl = actualReadableImage.getImageUrl();
    int actualOrder = actualReadableImage.getOrder();
    String actualVideoUrl = actualReadableImage.getVideoUrl();
    boolean actualIsDefaultImageResult = actualReadableImage.isDefaultImage();

    // Assert
    assertEquals("Image Name", actualImageName);
    assertEquals("https://example.org/example", actualExternalUrl);
    assertEquals("https://example.org/example", actualImageUrl);
    assertEquals("https://example.org/example", actualVideoUrl);
    assertEquals(0L, actualReadableImage.getId().longValue());
    assertEquals(1, actualImageType);
    assertEquals(1, actualOrder);
    assertTrue(actualIsDefaultImageResult);
  }
}
