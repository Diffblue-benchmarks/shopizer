package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Product}
   *   <li>{@link Product#setAvailable(boolean)}
   *   <li>{@link Product#setCreationDate(String)}
   *   <li>{@link Product#setDateAvailable(String)}
   *   <li>{@link Product#setProductShipeable(boolean)}
   *   <li>{@link Product#setSortOrder(int)}
   *   <li>{@link Product#setVisible(boolean)}
   *   <li>{@link Product#getCreationDate()}
   *   <li>{@link Product#getDateAvailable()}
   *   <li>{@link Product#getSortOrder()}
   *   <li>{@link Product#isAvailable()}
   *   <li>{@link Product#isProductShipeable()}
   *   <li>{@link Product#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Product.<init>()",
    "String Product.getCreationDate()",
    "String Product.getDateAvailable()",
    "int Product.getSortOrder()",
    "boolean Product.isAvailable()",
    "boolean Product.isProductShipeable()",
    "boolean Product.isVisible()",
    "void Product.setAvailable(boolean)",
    "void Product.setCreationDate(String)",
    "void Product.setDateAvailable(String)",
    "void Product.setProductShipeable(boolean)",
    "void Product.setSortOrder(int)",
    "void Product.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Product actualProduct = new Product();
    actualProduct.setAvailable(true);
    actualProduct.setCreationDate("2020-03-01");
    actualProduct.setDateAvailable("2020-03-01");
    actualProduct.setProductShipeable(true);
    actualProduct.setSortOrder(1);
    actualProduct.setVisible(true);
    String actualCreationDate = actualProduct.getCreationDate();
    String actualDateAvailable = actualProduct.getDateAvailable();
    int actualSortOrder = actualProduct.getSortOrder();
    boolean actualIsAvailableResult = actualProduct.isAvailable();
    boolean actualIsProductShipeableResult = actualProduct.isProductShipeable();
    boolean actualIsVisibleResult = actualProduct.isVisible();

    // Assert
    assertEquals("2020-03-01", actualCreationDate);
    assertEquals("2020-03-01", actualDateAvailable);
    assertEquals(0L, actualProduct.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsAvailableResult);
    assertTrue(actualIsProductShipeableResult);
    assertTrue(actualIsVisibleResult);
  }
}
