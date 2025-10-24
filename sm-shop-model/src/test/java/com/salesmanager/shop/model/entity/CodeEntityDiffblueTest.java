package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CodeEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CodeEntity}
   *   <li>{@link CodeEntity#setCode(String)}
   *   <li>{@link CodeEntity#getCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CodeEntity.<init>()",
    "String CodeEntity.getCode()",
    "void CodeEntity.setCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CodeEntity actualCodeEntity = new CodeEntity();
    actualCodeEntity.setCode("Code");

    // Assert
    assertEquals("Code", actualCodeEntity.getCode());
    assertEquals(0L, actualCodeEntity.getId().longValue());
  }
}
