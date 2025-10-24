package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationModuleSummaryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link IntegrationModuleSummaryEntity}
   *   <li>{@link IntegrationModuleSummaryEntity#setBinaryImage(String)}
   *   <li>{@link IntegrationModuleSummaryEntity#setConfigurable(String)}
   *   <li>{@link IntegrationModuleSummaryEntity#setConfigured(boolean)}
   *   <li>{@link IntegrationModuleSummaryEntity#setImage(String)}
   *   <li>{@link IntegrationModuleSummaryEntity#setRequiredKeys(List)}
   *   <li>{@link IntegrationModuleSummaryEntity#getBinaryImage()}
   *   <li>{@link IntegrationModuleSummaryEntity#getConfigurable()}
   *   <li>{@link IntegrationModuleSummaryEntity#getImage()}
   *   <li>{@link IntegrationModuleSummaryEntity#getRequiredKeys()}
   *   <li>{@link IntegrationModuleSummaryEntity#isConfigured()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationModuleSummaryEntity.<init>()",
    "String IntegrationModuleSummaryEntity.getBinaryImage()",
    "String IntegrationModuleSummaryEntity.getConfigurable()",
    "String IntegrationModuleSummaryEntity.getImage()",
    "List IntegrationModuleSummaryEntity.getRequiredKeys()",
    "boolean IntegrationModuleSummaryEntity.isConfigured()",
    "void IntegrationModuleSummaryEntity.setBinaryImage(String)",
    "void IntegrationModuleSummaryEntity.setConfigurable(String)",
    "void IntegrationModuleSummaryEntity.setConfigured(boolean)",
    "void IntegrationModuleSummaryEntity.setImage(String)",
    "void IntegrationModuleSummaryEntity.setRequiredKeys(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    IntegrationModuleSummaryEntity actualIntegrationModuleSummaryEntity =
        new IntegrationModuleSummaryEntity();
    actualIntegrationModuleSummaryEntity.setBinaryImage("Binary Image");
    actualIntegrationModuleSummaryEntity.setConfigurable("Configurable");
    actualIntegrationModuleSummaryEntity.setConfigured(true);
    actualIntegrationModuleSummaryEntity.setImage("Image");
    ArrayList<String> requiredKeys = new ArrayList<>();
    actualIntegrationModuleSummaryEntity.setRequiredKeys(requiredKeys);
    String actualBinaryImage = actualIntegrationModuleSummaryEntity.getBinaryImage();
    String actualConfigurable = actualIntegrationModuleSummaryEntity.getConfigurable();
    String actualImage = actualIntegrationModuleSummaryEntity.getImage();
    List<String> actualRequiredKeys = actualIntegrationModuleSummaryEntity.getRequiredKeys();
    boolean actualIsConfiguredResult = actualIntegrationModuleSummaryEntity.isConfigured();

    // Assert
    assertEquals("Binary Image", actualBinaryImage);
    assertEquals("Configurable", actualConfigurable);
    assertEquals("Image", actualImage);
    assertNull(actualIntegrationModuleSummaryEntity.getCode());
    assertFalse(actualIntegrationModuleSummaryEntity.isActive());
    assertTrue(actualIsConfiguredResult);
    assertTrue(actualRequiredKeys.isEmpty());
    assertSame(requiredKeys, actualRequiredKeys);
  }
}
