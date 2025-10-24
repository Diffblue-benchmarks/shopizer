package com.salesmanager.shop.model.shop;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PageInformationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PageInformation}
   *   <li>{@link PageInformation#setPageDescription(String)}
   *   <li>{@link PageInformation#setPageImageUrl(String)}
   *   <li>{@link PageInformation#setPageKeywords(String)}
   *   <li>{@link PageInformation#setPageTitle(String)}
   *   <li>{@link PageInformation#setPageUrl(String)}
   *   <li>{@link PageInformation#getPageDescription()}
   *   <li>{@link PageInformation#getPageImageUrl()}
   *   <li>{@link PageInformation#getPageKeywords()}
   *   <li>{@link PageInformation#getPageTitle()}
   *   <li>{@link PageInformation#getPageUrl()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PageInformation.<init>()",
    "String PageInformation.getPageDescription()",
    "String PageInformation.getPageImageUrl()",
    "String PageInformation.getPageKeywords()",
    "String PageInformation.getPageTitle()",
    "String PageInformation.getPageUrl()",
    "void PageInformation.setPageDescription(String)",
    "void PageInformation.setPageImageUrl(String)",
    "void PageInformation.setPageKeywords(String)",
    "void PageInformation.setPageTitle(String)",
    "void PageInformation.setPageUrl(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PageInformation actualPageInformation = new PageInformation();
    actualPageInformation.setPageDescription("Page Description");
    actualPageInformation.setPageImageUrl("https://example.org/example");
    actualPageInformation.setPageKeywords("Page Keywords");
    actualPageInformation.setPageTitle("Dr");
    actualPageInformation.setPageUrl("https://example.org/example");
    String actualPageDescription = actualPageInformation.getPageDescription();
    String actualPageImageUrl = actualPageInformation.getPageImageUrl();
    String actualPageKeywords = actualPageInformation.getPageKeywords();
    String actualPageTitle = actualPageInformation.getPageTitle();

    // Assert
    assertEquals("Dr", actualPageTitle);
    assertEquals("Page Description", actualPageDescription);
    assertEquals("Page Keywords", actualPageKeywords);
    assertEquals("https://example.org/example", actualPageImageUrl);
    assertEquals("https://example.org/example", actualPageInformation.getPageUrl());
  }
}
