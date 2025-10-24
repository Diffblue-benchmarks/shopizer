package com.salesmanager.shop.model.catalog.product.product.definition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.Category;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductAttribute;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

public class PersistableProductDefinitionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductDefinition}
   *   <li>{@link PersistableProductDefinition#setCategories(List)}
   *   <li>{@link PersistableProductDefinition#setDescriptions(List)}
   *   <li>{@link PersistableProductDefinition#setManufacturer(String)}
   *   <li>{@link PersistableProductDefinition#setPrice(BigDecimal)}
   *   <li>{@link PersistableProductDefinition#setProperties(List)}
   *   <li>{@link PersistableProductDefinition#setQuantity(int)}
   *   <li>{@link PersistableProductDefinition#setType(String)}
   *   <li>{@link PersistableProductDefinition#getCategories()}
   *   <li>{@link PersistableProductDefinition#getDescriptions()}
   *   <li>{@link PersistableProductDefinition#getManufacturer()}
   *   <li>{@link PersistableProductDefinition#getPrice()}
   *   <li>{@link PersistableProductDefinition#getProperties()}
   *   <li>{@link PersistableProductDefinition#getQuantity()}
   *   <li>{@link PersistableProductDefinition#getType()}
   * </ul>
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductDefinition.<init>()",
    "List PersistableProductDefinition.getCategories()",
    "List PersistableProductDefinition.getDescriptions()",
    "String PersistableProductDefinition.getManufacturer()",
    "BigDecimal PersistableProductDefinition.getPrice()",
    "List PersistableProductDefinition.getProperties()",
    "int PersistableProductDefinition.getQuantity()",
    "String PersistableProductDefinition.getType()",
    "void PersistableProductDefinition.setCategories(List)",
    "void PersistableProductDefinition.setDescriptions(List)",
    "void PersistableProductDefinition.setManufacturer(String)",
    "void PersistableProductDefinition.setPrice(BigDecimal)",
    "void PersistableProductDefinition.setProperties(List)",
    "void PersistableProductDefinition.setQuantity(int)",
    "void PersistableProductDefinition.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductDefinition actualPersistableProductDefinition =
        new PersistableProductDefinition();
    ArrayList<Category> categories = new ArrayList<>();
    actualPersistableProductDefinition.setCategories(categories);
    ArrayList<ProductDescription> descriptions = new ArrayList<>();
    actualPersistableProductDefinition.setDescriptions(descriptions);
    actualPersistableProductDefinition.setManufacturer("Manufacturer");
    BigDecimal price = new BigDecimal("2.3");
    actualPersistableProductDefinition.setPrice(price);
    ArrayList<PersistableProductAttribute> properties = new ArrayList<>();
    actualPersistableProductDefinition.setProperties(properties);
    actualPersistableProductDefinition.setQuantity(1);
    actualPersistableProductDefinition.setType("Type");
    List<Category> actualCategories = actualPersistableProductDefinition.getCategories();
    List<ProductDescription> actualDescriptions =
        actualPersistableProductDefinition.getDescriptions();
    String actualManufacturer = actualPersistableProductDefinition.getManufacturer();
    BigDecimal actualPrice = actualPersistableProductDefinition.getPrice();
    List<PersistableProductAttribute> actualProperties =
        actualPersistableProductDefinition.getProperties();
    int actualQuantity = actualPersistableProductDefinition.getQuantity();

    // Assert
    assertEquals("Manufacturer", actualManufacturer);
    assertEquals("Type", actualPersistableProductDefinition.getType());
    assertNull(actualPersistableProductDefinition.getProductSpecifications());
    assertNull(actualPersistableProductDefinition.getDateAvailable());
    assertNull(actualPersistableProductDefinition.getIdentifier());
    assertNull(actualPersistableProductDefinition.getSku());
    assertEquals(0, actualPersistableProductDefinition.getSortOrder());
    assertEquals(0L, actualPersistableProductDefinition.getId().longValue());
    assertEquals(1, actualQuantity);
    assertFalse(actualPersistableProductDefinition.isVirtual());
    assertTrue(actualPersistableProductDefinition.isCanBePurchased());
    assertTrue(actualPersistableProductDefinition.isShipeable());
    assertTrue(actualPersistableProductDefinition.isVisible());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertTrue(actualProperties.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualPrice);
    assertSame(price, actualPrice);
    assertSame(categories, actualCategories);
    assertSame(descriptions, actualDescriptions);
    assertSame(properties, actualProperties);
  }
}
