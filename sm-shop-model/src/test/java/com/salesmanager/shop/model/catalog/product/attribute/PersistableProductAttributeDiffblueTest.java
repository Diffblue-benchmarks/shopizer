package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductAttribute}
   *   <li>{@link PersistableProductAttribute#setOption(ProductPropertyOption)}
   *   <li>{@link PersistableProductAttribute#setOptionValue(PersistableProductOptionValue)}
   *   <li>{@link PersistableProductAttribute#setProductAttributePrice(BigDecimal)}
   *   <li>{@link PersistableProductAttribute#setProductAttributeWeight(BigDecimal)}
   *   <li>{@link PersistableProductAttribute#setProductId(Long)}
   *   <li>{@link PersistableProductAttribute#getOption()}
   *   <li>{@link PersistableProductAttribute#getOptionValue()}
   *   <li>{@link PersistableProductAttribute#getProductAttributePrice()}
   *   <li>{@link PersistableProductAttribute#getProductAttributeWeight()}
   *   <li>{@link PersistableProductAttribute#getProductId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductAttribute.<init>()",
    "ProductPropertyOption PersistableProductAttribute.getOption()",
    "PersistableProductOptionValue PersistableProductAttribute.getOptionValue()",
    "BigDecimal PersistableProductAttribute.getProductAttributePrice()",
    "BigDecimal PersistableProductAttribute.getProductAttributeWeight()",
    "Long PersistableProductAttribute.getProductId()",
    "void PersistableProductAttribute.setOption(ProductPropertyOption)",
    "void PersistableProductAttribute.setOptionValue(PersistableProductOptionValue)",
    "void PersistableProductAttribute.setProductAttributePrice(BigDecimal)",
    "void PersistableProductAttribute.setProductAttributeWeight(BigDecimal)",
    "void PersistableProductAttribute.setProductId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductAttribute actualPersistableProductAttribute =
        new PersistableProductAttribute();
    ProductPropertyOption option = new ProductPropertyOption();
    option.setCode("Code");
    option.setId(1L);
    option.setReadOnly(true);
    option.setType("Type");
    actualPersistableProductAttribute.setOption(option);
    PersistableProductOptionValue optionValue = new PersistableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescriptions(new ArrayList<>());
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setOrder(1);
    optionValue.setSortOrder(1);
    actualPersistableProductAttribute.setOptionValue(optionValue);
    BigDecimal productAttributePrice = new BigDecimal("2.3");
    actualPersistableProductAttribute.setProductAttributePrice(productAttributePrice);
    BigDecimal productAttributeWeight = new BigDecimal("2.3");
    actualPersistableProductAttribute.setProductAttributeWeight(productAttributeWeight);
    actualPersistableProductAttribute.setProductId(1L);
    ProductPropertyOption actualOption = actualPersistableProductAttribute.getOption();
    PersistableProductOptionValue actualOptionValue =
        actualPersistableProductAttribute.getOptionValue();
    BigDecimal actualProductAttributePrice =
        actualPersistableProductAttribute.getProductAttributePrice();
    BigDecimal actualProductAttributeWeight =
        actualPersistableProductAttribute.getProductAttributeWeight();
    Long actualProductId = actualPersistableProductAttribute.getProductId();

    // Assert
    assertEquals(0, actualPersistableProductAttribute.getSortOrder());
    assertEquals(0L, actualPersistableProductAttribute.getId().longValue());
    assertEquals(1L, actualProductId.longValue());
    assertFalse(actualPersistableProductAttribute.isAttributeDefault());
    assertFalse(actualPersistableProductAttribute.isAttributeDisplayOnly());
    assertEquals(new BigDecimal("2.3"), actualProductAttributePrice);
    assertEquals(new BigDecimal("2.3"), actualProductAttributeWeight);
    assertSame(optionValue, actualOptionValue);
    assertSame(option, actualOption);
    assertSame(productAttributePrice, actualProductAttributePrice);
    assertSame(productAttributeWeight, actualProductAttributeWeight);
  }
}
