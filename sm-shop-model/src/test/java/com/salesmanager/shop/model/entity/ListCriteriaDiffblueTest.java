package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ListCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ListCriteria}
   *   <li>{@link ListCriteria#setName(String)}
   *   <li>{@link ListCriteria#setType(String)}
   *   <li>{@link ListCriteria#getName()}
   *   <li>{@link ListCriteria#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ListCriteria.<init>()",
    "String ListCriteria.getName()",
    "String ListCriteria.getType()",
    "void ListCriteria.setName(String)",
    "void ListCriteria.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ListCriteria actualListCriteria = new ListCriteria();
    actualListCriteria.setName("Name");
    actualListCriteria.setType("Type");
    String actualName = actualListCriteria.getName();

    // Assert
    assertEquals("Name", actualName);
    assertEquals("Type", actualListCriteria.getType());
  }
}
