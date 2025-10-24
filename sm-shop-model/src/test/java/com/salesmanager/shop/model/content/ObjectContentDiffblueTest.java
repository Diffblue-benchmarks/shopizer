package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ObjectContentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ObjectContent}
   *   <li>{@link ObjectContent#setLanguage(String)}
   *   <li>{@link ObjectContent#setMetaDetails(String)}
   *   <li>{@link ObjectContent#setPageContent(String)}
   *   <li>{@link ObjectContent#setSlug(String)}
   *   <li>{@link ObjectContent#setTitle(String)}
   *   <li>{@link ObjectContent#getLanguage()}
   *   <li>{@link ObjectContent#getMetaDetails()}
   *   <li>{@link ObjectContent#getPageContent()}
   *   <li>{@link ObjectContent#getSlug()}
   *   <li>{@link ObjectContent#getTitle()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ObjectContent.<init>()",
    "String ObjectContent.getLanguage()",
    "String ObjectContent.getMetaDetails()",
    "String ObjectContent.getPageContent()",
    "String ObjectContent.getSlug()",
    "String ObjectContent.getTitle()",
    "void ObjectContent.setLanguage(String)",
    "void ObjectContent.setMetaDetails(String)",
    "void ObjectContent.setPageContent(String)",
    "void ObjectContent.setSlug(String)",
    "void ObjectContent.setTitle(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ObjectContent actualObjectContent = new ObjectContent();
    actualObjectContent.setLanguage("en");
    actualObjectContent.setMetaDetails("Meta Details");
    actualObjectContent.setPageContent("Not all who wander are lost");
    actualObjectContent.setSlug("Slug");
    actualObjectContent.setTitle("Dr");
    String actualLanguage = actualObjectContent.getLanguage();
    String actualMetaDetails = actualObjectContent.getMetaDetails();
    String actualPageContent = actualObjectContent.getPageContent();
    String actualSlug = actualObjectContent.getSlug();

    // Assert
    assertEquals("Dr", actualObjectContent.getTitle());
    assertEquals("Meta Details", actualMetaDetails);
    assertEquals("Not all who wander are lost", actualPageContent);
    assertEquals("Slug", actualSlug);
    assertEquals("en", actualLanguage);
    assertNull(actualObjectContent.getContentType());
    assertNull(actualObjectContent.getName());
    assertNull(actualObjectContent.getPath());
  }
}
