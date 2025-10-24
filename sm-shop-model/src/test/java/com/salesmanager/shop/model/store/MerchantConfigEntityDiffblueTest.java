package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.system.MerchantConfigurationType;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantConfigEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link MerchantConfigEntity}
   *   <li>{@link MerchantConfigEntity#setActive(boolean)}
   *   <li>{@link MerchantConfigEntity#setKey(String)}
   *   <li>{@link MerchantConfigEntity#setType(MerchantConfigurationType)}
   *   <li>{@link MerchantConfigEntity#setValue(String)}
   *   <li>{@link MerchantConfigEntity#getKey()}
   *   <li>{@link MerchantConfigEntity#getType()}
   *   <li>{@link MerchantConfigEntity#getValue()}
   *   <li>{@link MerchantConfigEntity#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantConfigEntity.<init>()",
    "String MerchantConfigEntity.getKey()",
    "MerchantConfigurationType MerchantConfigEntity.getType()",
    "String MerchantConfigEntity.getValue()",
    "boolean MerchantConfigEntity.isActive()",
    "void MerchantConfigEntity.setActive(boolean)",
    "void MerchantConfigEntity.setKey(String)",
    "void MerchantConfigEntity.setType(MerchantConfigurationType)",
    "void MerchantConfigEntity.setValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    MerchantConfigEntity actualMerchantConfigEntity = new MerchantConfigEntity();
    actualMerchantConfigEntity.setActive(true);
    actualMerchantConfigEntity.setKey("Key");
    actualMerchantConfigEntity.setType(MerchantConfigurationType.INTEGRATION);
    actualMerchantConfigEntity.setValue("42");
    String actualKey = actualMerchantConfigEntity.getKey();
    MerchantConfigurationType actualType = actualMerchantConfigEntity.getType();
    String actualValue = actualMerchantConfigEntity.getValue();
    boolean actualIsActiveResult = actualMerchantConfigEntity.isActive();

    // Assert
    assertEquals("42", actualValue);
    assertEquals("Key", actualKey);
    assertEquals(0L, actualMerchantConfigEntity.getId().longValue());
    assertEquals(MerchantConfigurationType.INTEGRATION, actualType);
    assertTrue(actualIsActiveResult);
  }
}
