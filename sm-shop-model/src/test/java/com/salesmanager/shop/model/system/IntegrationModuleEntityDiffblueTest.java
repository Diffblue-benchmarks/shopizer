package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationModuleEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link IntegrationModuleEntity}
   *   <li>{@link IntegrationModuleEntity#setActive(boolean)}
   *   <li>{@link IntegrationModuleEntity#setCode(String)}
   *   <li>{@link IntegrationModuleEntity#getCode()}
   *   <li>{@link IntegrationModuleEntity#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationModuleEntity.<init>()",
    "String IntegrationModuleEntity.getCode()",
    "boolean IntegrationModuleEntity.isActive()",
    "void IntegrationModuleEntity.setActive(boolean)",
    "void IntegrationModuleEntity.setCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    IntegrationModuleEntity actualIntegrationModuleEntity = new IntegrationModuleEntity();
    actualIntegrationModuleEntity.setActive(true);
    actualIntegrationModuleEntity.setCode("Code");
    String actualCode = actualIntegrationModuleEntity.getCode();

    // Assert
    assertEquals("Code", actualCode);
    assertTrue(actualIntegrationModuleEntity.isActive());
  }
}
