package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableContentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableContent}
   *   <li>{@link PersistableContent#setCode(String)}
   *   <li>{@link PersistableContent#setDescriptions(List)}
   *   <li>{@link PersistableContent#setDisplayedInMenu(boolean)}
   *   <li>{@link PersistableContent#getCode()}
   *   <li>{@link PersistableContent#getDescriptions()}
   *   <li>{@link PersistableContent#isDisplayedInMenu()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableContent.<init>()",
    "String PersistableContent.getCode()",
    "List PersistableContent.getDescriptions()",
    "boolean PersistableContent.isDisplayedInMenu()",
    "void PersistableContent.setCode(String)",
    "void PersistableContent.setDescriptions(List)",
    "void PersistableContent.setDisplayedInMenu(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableContent actualPersistableContent = new PersistableContent();
    actualPersistableContent.setCode("Code");
    ArrayList<ObjectContent> descriptions = new ArrayList<>();
    actualPersistableContent.setDescriptions(descriptions);
    actualPersistableContent.setDisplayedInMenu(true);
    String actualCode = actualPersistableContent.getCode();
    List<ObjectContent> actualDescriptions = actualPersistableContent.getDescriptions();
    boolean actualIsDisplayedInMenuResult = actualPersistableContent.isDisplayedInMenu();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualPersistableContent.getId().longValue());
    assertTrue(actualIsDisplayedInMenuResult);
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
