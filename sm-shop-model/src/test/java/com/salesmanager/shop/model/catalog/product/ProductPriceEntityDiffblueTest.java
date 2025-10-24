package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductPriceEntityDiffblueTest {
  /**
   * Test {@link ProductPriceEntity#getCode()}.
   *
   * <ul>
   *   <li>Given {@link ProductPriceEntity} (default constructor) Code is empty string.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceEntity#getCode()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductPriceEntity.getCode()"})
  public void testGetCode_givenProductPriceEntityCodeIsEmptyString() {
    // Arrange
    ProductPriceEntity productPriceEntity = new ProductPriceEntity();
    productPriceEntity.setDefaultPrice(true);
    productPriceEntity.setDiscountEndDate("2020-03-01");
    productPriceEntity.setDiscountStartDate("2020-03-01");
    productPriceEntity.setDiscounted(true);
    productPriceEntity.setDiscountedPrice(new BigDecimal("2.3"));
    productPriceEntity.setId(1L);
    productPriceEntity.setPrice(new BigDecimal("2.3"));
    productPriceEntity.setCode("");

    // Act and Assert
    assertEquals(ProductPrice.DEFAULT_PRICE_CODE, productPriceEntity.getCode());
  }

  /**
   * Test {@link ProductPriceEntity#getCode()}.
   *
   * <ul>
   *   <li>Given {@link ProductPriceEntity} (default constructor) Code is {@code foo}.
   *   <li>Then return {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceEntity#getCode()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductPriceEntity.getCode()"})
  public void testGetCode_givenProductPriceEntityCodeIsFoo_thenReturnFoo() {
    // Arrange
    ProductPriceEntity productPriceEntity = new ProductPriceEntity();
    productPriceEntity.setDefaultPrice(true);
    productPriceEntity.setDiscountEndDate("2020-03-01");
    productPriceEntity.setDiscountStartDate("2020-03-01");
    productPriceEntity.setDiscounted(true);
    productPriceEntity.setDiscountedPrice(new BigDecimal("2.3"));
    productPriceEntity.setId(1L);
    productPriceEntity.setPrice(new BigDecimal("2.3"));
    productPriceEntity.setCode("foo");

    // Act and Assert
    assertEquals("foo", productPriceEntity.getCode());
  }

  /**
   * Test {@link ProductPriceEntity#getCode()}.
   *
   * <ul>
   *   <li>Given {@link ProductPriceEntity} (default constructor) Code is space.
   *   <li>Then return {@link ProductPrice#DEFAULT_PRICE_CODE}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceEntity#getCode()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductPriceEntity.getCode()"})
  public void testGetCode_givenProductPriceEntityCodeIsSpace_thenReturnDefault_price_code() {
    // Arrange
    ProductPriceEntity productPriceEntity = new ProductPriceEntity();
    productPriceEntity.setDefaultPrice(true);
    productPriceEntity.setDiscountEndDate("2020-03-01");
    productPriceEntity.setDiscountStartDate("2020-03-01");
    productPriceEntity.setDiscounted(true);
    productPriceEntity.setDiscountedPrice(new BigDecimal("2.3"));
    productPriceEntity.setId(1L);
    productPriceEntity.setPrice(new BigDecimal("2.3"));
    productPriceEntity.setCode(" ");

    // Act and Assert
    assertEquals(ProductPrice.DEFAULT_PRICE_CODE, productPriceEntity.getCode());
  }

  /**
   * Test {@link ProductPriceEntity#getCode()}.
   *
   * <ul>
   *   <li>Given {@link ProductPriceEntity} (default constructor).
   *   <li>Then return {@link ProductPrice#DEFAULT_PRICE_CODE}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceEntity#getCode()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductPriceEntity.getCode()"})
  public void testGetCode_givenProductPriceEntity_thenReturnDefault_price_code() {
    // Arrange, Act and Assert
    assertEquals(ProductPrice.DEFAULT_PRICE_CODE, new ProductPriceEntity().getCode());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductPriceEntity}
   *   <li>{@link ProductPriceEntity#setCode(String)}
   *   <li>{@link ProductPriceEntity#setDefaultPrice(boolean)}
   *   <li>{@link ProductPriceEntity#setDiscountEndDate(String)}
   *   <li>{@link ProductPriceEntity#setDiscountStartDate(String)}
   *   <li>{@link ProductPriceEntity#setDiscounted(boolean)}
   *   <li>{@link ProductPriceEntity#setDiscountedPrice(BigDecimal)}
   *   <li>{@link ProductPriceEntity#setPrice(BigDecimal)}
   *   <li>{@link ProductPriceEntity#getDiscountEndDate()}
   *   <li>{@link ProductPriceEntity#getDiscountStartDate()}
   *   <li>{@link ProductPriceEntity#getDiscountedPrice()}
   *   <li>{@link ProductPriceEntity#getPrice()}
   *   <li>{@link ProductPriceEntity#isDefaultPrice()}
   *   <li>{@link ProductPriceEntity#isDiscounted()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPriceEntity.<init>()",
    "String ProductPriceEntity.getDiscountEndDate()",
    "String ProductPriceEntity.getDiscountStartDate()",
    "BigDecimal ProductPriceEntity.getDiscountedPrice()",
    "BigDecimal ProductPriceEntity.getPrice()",
    "boolean ProductPriceEntity.isDefaultPrice()",
    "boolean ProductPriceEntity.isDiscounted()",
    "void ProductPriceEntity.setCode(String)",
    "void ProductPriceEntity.setDefaultPrice(boolean)",
    "void ProductPriceEntity.setDiscountEndDate(String)",
    "void ProductPriceEntity.setDiscountStartDate(String)",
    "void ProductPriceEntity.setDiscounted(boolean)",
    "void ProductPriceEntity.setDiscountedPrice(BigDecimal)",
    "void ProductPriceEntity.setPrice(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductPriceEntity actualProductPriceEntity = new ProductPriceEntity();
    actualProductPriceEntity.setCode("Code");
    actualProductPriceEntity.setDefaultPrice(true);
    actualProductPriceEntity.setDiscountEndDate("2020-03-01");
    actualProductPriceEntity.setDiscountStartDate("2020-03-01");
    actualProductPriceEntity.setDiscounted(true);
    BigDecimal discountedPrice = new BigDecimal("2.3");
    actualProductPriceEntity.setDiscountedPrice(discountedPrice);
    BigDecimal price = new BigDecimal("2.3");
    actualProductPriceEntity.setPrice(price);
    String actualDiscountEndDate = actualProductPriceEntity.getDiscountEndDate();
    String actualDiscountStartDate = actualProductPriceEntity.getDiscountStartDate();
    BigDecimal actualDiscountedPrice = actualProductPriceEntity.getDiscountedPrice();
    BigDecimal actualPrice = actualProductPriceEntity.getPrice();
    boolean actualIsDefaultPriceResult = actualProductPriceEntity.isDefaultPrice();
    boolean actualIsDiscountedResult = actualProductPriceEntity.isDiscounted();

    // Assert
    assertEquals("2020-03-01", actualDiscountEndDate);
    assertEquals("2020-03-01", actualDiscountStartDate);
    assertEquals(0L, actualProductPriceEntity.getId().longValue());
    assertTrue(actualIsDefaultPriceResult);
    assertTrue(actualIsDiscountedResult);
    assertEquals(new BigDecimal("2.3"), actualDiscountedPrice);
    assertEquals(new BigDecimal("2.3"), actualPrice);
    assertSame(discountedPrice, actualDiscountedPrice);
    assertSame(price, actualPrice);
  }
}
