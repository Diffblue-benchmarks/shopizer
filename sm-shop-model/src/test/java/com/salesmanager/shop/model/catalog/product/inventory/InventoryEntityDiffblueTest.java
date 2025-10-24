package com.salesmanager.shop.model.catalog.product.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class InventoryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link InventoryEntity}
   *   <li>{@link InventoryEntity#setAvailable(boolean)}
   *   <li>{@link InventoryEntity#setDateAvailable(String)}
   *   <li>{@link InventoryEntity#setOwner(String)}
   *   <li>{@link InventoryEntity#setProductQuantityOrderMax(int)}
   *   <li>{@link InventoryEntity#setProductQuantityOrderMin(int)}
   *   <li>{@link InventoryEntity#setQuantity(int)}
   *   <li>{@link InventoryEntity#setRegion(String)}
   *   <li>{@link InventoryEntity#setRegionVariant(String)}
   *   <li>{@link InventoryEntity#getDateAvailable()}
   *   <li>{@link InventoryEntity#getOwner()}
   *   <li>{@link InventoryEntity#getProductQuantityOrderMax()}
   *   <li>{@link InventoryEntity#getProductQuantityOrderMin()}
   *   <li>{@link InventoryEntity#getQuantity()}
   *   <li>{@link InventoryEntity#getRegion()}
   *   <li>{@link InventoryEntity#getRegionVariant()}
   *   <li>{@link InventoryEntity#isAvailable()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void InventoryEntity.<init>()",
    "String InventoryEntity.getDateAvailable()",
    "String InventoryEntity.getOwner()",
    "int InventoryEntity.getProductQuantityOrderMax()",
    "int InventoryEntity.getProductQuantityOrderMin()",
    "int InventoryEntity.getQuantity()",
    "String InventoryEntity.getRegion()",
    "String InventoryEntity.getRegionVariant()",
    "boolean InventoryEntity.isAvailable()",
    "void InventoryEntity.setAvailable(boolean)",
    "void InventoryEntity.setDateAvailable(String)",
    "void InventoryEntity.setOwner(String)",
    "void InventoryEntity.setProductQuantityOrderMax(int)",
    "void InventoryEntity.setProductQuantityOrderMin(int)",
    "void InventoryEntity.setQuantity(int)",
    "void InventoryEntity.setRegion(String)",
    "void InventoryEntity.setRegionVariant(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    InventoryEntity actualInventoryEntity = new InventoryEntity();
    actualInventoryEntity.setAvailable(true);
    actualInventoryEntity.setDateAvailable("2020-03-01");
    actualInventoryEntity.setOwner("Owner");
    actualInventoryEntity.setProductQuantityOrderMax(1);
    actualInventoryEntity.setProductQuantityOrderMin(1);
    actualInventoryEntity.setQuantity(1);
    actualInventoryEntity.setRegion("us-east-2");
    actualInventoryEntity.setRegionVariant("us-east-2");
    String actualDateAvailable = actualInventoryEntity.getDateAvailable();
    String actualOwner = actualInventoryEntity.getOwner();
    int actualProductQuantityOrderMax = actualInventoryEntity.getProductQuantityOrderMax();
    int actualProductQuantityOrderMin = actualInventoryEntity.getProductQuantityOrderMin();
    int actualQuantity = actualInventoryEntity.getQuantity();
    String actualRegion = actualInventoryEntity.getRegion();
    String actualRegionVariant = actualInventoryEntity.getRegionVariant();
    boolean actualIsAvailableResult = actualInventoryEntity.isAvailable();

    // Assert
    assertEquals("2020-03-01", actualDateAvailable);
    assertEquals("Owner", actualOwner);
    assertEquals("us-east-2", actualRegion);
    assertEquals("us-east-2", actualRegionVariant);
    assertEquals(0L, actualInventoryEntity.getId().longValue());
    assertEquals(1, actualProductQuantityOrderMax);
    assertEquals(1, actualProductQuantityOrderMin);
    assertEquals(1, actualQuantity);
    assertTrue(actualIsAvailableResult);
  }
}
