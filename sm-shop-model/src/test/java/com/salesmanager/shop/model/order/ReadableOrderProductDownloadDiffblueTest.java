package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderProductDownloadDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderProductDownload}
   *   <li>{@link ReadableOrderProductDownload#setDownloadCount(int)}
   *   <li>{@link ReadableOrderProductDownload#setDownloadExpiryDays(int)}
   *   <li>{@link ReadableOrderProductDownload#setDownloadUrl(String)}
   *   <li>{@link ReadableOrderProductDownload#setFileName(String)}
   *   <li>{@link ReadableOrderProductDownload#setOrderId(long)}
   *   <li>{@link ReadableOrderProductDownload#setProductName(String)}
   *   <li>{@link ReadableOrderProductDownload#getDownloadCount()}
   *   <li>{@link ReadableOrderProductDownload#getDownloadExpiryDays()}
   *   <li>{@link ReadableOrderProductDownload#getDownloadUrl()}
   *   <li>{@link ReadableOrderProductDownload#getFileName()}
   *   <li>{@link ReadableOrderProductDownload#getOrderId()}
   *   <li>{@link ReadableOrderProductDownload#getProductName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderProductDownload.<init>()",
    "int ReadableOrderProductDownload.getDownloadCount()",
    "int ReadableOrderProductDownload.getDownloadExpiryDays()",
    "String ReadableOrderProductDownload.getDownloadUrl()",
    "String ReadableOrderProductDownload.getFileName()",
    "long ReadableOrderProductDownload.getOrderId()",
    "String ReadableOrderProductDownload.getProductName()",
    "void ReadableOrderProductDownload.setDownloadCount(int)",
    "void ReadableOrderProductDownload.setDownloadExpiryDays(int)",
    "void ReadableOrderProductDownload.setDownloadUrl(String)",
    "void ReadableOrderProductDownload.setFileName(String)",
    "void ReadableOrderProductDownload.setOrderId(long)",
    "void ReadableOrderProductDownload.setProductName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderProductDownload actualReadableOrderProductDownload =
        new ReadableOrderProductDownload();
    actualReadableOrderProductDownload.setDownloadCount(3);
    actualReadableOrderProductDownload.setDownloadExpiryDays(1);
    actualReadableOrderProductDownload.setDownloadUrl("https://example.org/example");
    actualReadableOrderProductDownload.setFileName("foo.txt");
    actualReadableOrderProductDownload.setOrderId(1L);
    actualReadableOrderProductDownload.setProductName("Product Name");
    int actualDownloadCount = actualReadableOrderProductDownload.getDownloadCount();
    int actualDownloadExpiryDays = actualReadableOrderProductDownload.getDownloadExpiryDays();
    String actualDownloadUrl = actualReadableOrderProductDownload.getDownloadUrl();
    String actualFileName = actualReadableOrderProductDownload.getFileName();
    long actualOrderId = actualReadableOrderProductDownload.getOrderId();

    // Assert
    assertEquals("Product Name", actualReadableOrderProductDownload.getProductName());
    assertEquals("foo.txt", actualFileName);
    assertEquals("https://example.org/example", actualDownloadUrl);
    assertEquals(0L, actualReadableOrderProductDownload.getId().longValue());
    assertEquals(1, actualDownloadExpiryDays);
    assertEquals(1L, actualOrderId);
    assertEquals(3, actualDownloadCount);
  }
}
