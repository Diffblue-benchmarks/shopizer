package com.salesmanager.core.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.attribute.AttributeCriteria;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ProductCriteria#setAttributeCriteria(List)}
   *   <li>{@link ProductCriteria#setAvailabilities(List)}
   *   <li>{@link ProductCriteria#setAvailable(Boolean)}
   *   <li>{@link ProductCriteria#setCategoryIds(List)}
   *   <li>{@link ProductCriteria#setManufacturerId(Long)}
   *   <li>{@link ProductCriteria#setOption(String)}
   *   <li>{@link ProductCriteria#setOptionValueCodes(List)}
   *   <li>{@link ProductCriteria#setOptionValueIds(List)}
   *   <li>{@link ProductCriteria#setOrigin(String)}
   *   <li>{@link ProductCriteria#setOwnerId(Long)}
   *   <li>{@link ProductCriteria#setProductIds(List)}
   *   <li>{@link ProductCriteria#setProductName(String)}
   *   <li>{@link ProductCriteria#setSku(String)}
   *   <li>{@link ProductCriteria#setStatus(String)}
   *   <li>{@link ProductCriteria#getAttributeCriteria()}
   *   <li>{@link ProductCriteria#getAvailabilities()}
   *   <li>{@link ProductCriteria#getAvailable()}
   *   <li>{@link ProductCriteria#getCategoryIds()}
   *   <li>{@link ProductCriteria#getManufacturerId()}
   *   <li>{@link ProductCriteria#getOption()}
   *   <li>{@link ProductCriteria#getOptionValueCodes()}
   *   <li>{@link ProductCriteria#getOptionValueIds()}
   *   <li>{@link ProductCriteria#getOrigin()}
   *   <li>{@link ProductCriteria#getOwnerId()}
   *   <li>{@link ProductCriteria#getProductIds()}
   *   <li>{@link ProductCriteria#getProductName()}
   *   <li>{@link ProductCriteria#getSku()}
   *   <li>{@link ProductCriteria#getStatus()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ProductCriteria.getAttributeCriteria()",
    "List ProductCriteria.getAvailabilities()",
    "Boolean ProductCriteria.getAvailable()",
    "List ProductCriteria.getCategoryIds()",
    "Long ProductCriteria.getManufacturerId()",
    "String ProductCriteria.getOption()",
    "List ProductCriteria.getOptionValueCodes()",
    "List ProductCriteria.getOptionValueIds()",
    "String ProductCriteria.getOrigin()",
    "Long ProductCriteria.getOwnerId()",
    "List ProductCriteria.getProductIds()",
    "String ProductCriteria.getProductName()",
    "String ProductCriteria.getSku()",
    "String ProductCriteria.getStatus()",
    "void ProductCriteria.setAttributeCriteria(List)",
    "void ProductCriteria.setAvailabilities(List)",
    "void ProductCriteria.setAvailable(Boolean)",
    "void ProductCriteria.setCategoryIds(List)",
    "void ProductCriteria.setManufacturerId(Long)",
    "void ProductCriteria.setOption(String)",
    "void ProductCriteria.setOptionValueCodes(List)",
    "void ProductCriteria.setOptionValueIds(List)",
    "void ProductCriteria.setOrigin(String)",
    "void ProductCriteria.setOwnerId(Long)",
    "void ProductCriteria.setProductIds(List)",
    "void ProductCriteria.setProductName(String)",
    "void ProductCriteria.setSku(String)",
    "void ProductCriteria.setStatus(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ProductCriteria productCriteria = new ProductCriteria();
    ArrayList<AttributeCriteria> attributeCriteria = new ArrayList<>();

    // Act
    productCriteria.setAttributeCriteria(attributeCriteria);
    ArrayList<String> availabilities = new ArrayList<>();
    productCriteria.setAvailabilities(availabilities);
    productCriteria.setAvailable(true);
    ArrayList<Long> categoryIds = new ArrayList<>();
    productCriteria.setCategoryIds(categoryIds);
    productCriteria.setManufacturerId(1L);
    productCriteria.setOption("Option");
    ArrayList<String> optionValueCodes = new ArrayList<>();
    productCriteria.setOptionValueCodes(optionValueCodes);
    ArrayList<Long> optionValueIds = new ArrayList<>();
    productCriteria.setOptionValueIds(optionValueIds);
    productCriteria.setOrigin("Origin");
    productCriteria.setOwnerId(1L);
    ArrayList<Long> productIds = new ArrayList<>();
    productCriteria.setProductIds(productIds);
    productCriteria.setProductName("Product Name");
    productCriteria.setSku("Sku");
    productCriteria.setStatus("Status");
    List<AttributeCriteria> actualAttributeCriteria = productCriteria.getAttributeCriteria();
    List<String> actualAvailabilities = productCriteria.getAvailabilities();
    Boolean actualAvailable = productCriteria.getAvailable();
    List<Long> actualCategoryIds = productCriteria.getCategoryIds();
    Long actualManufacturerId = productCriteria.getManufacturerId();
    String actualOption = productCriteria.getOption();
    List<String> actualOptionValueCodes = productCriteria.getOptionValueCodes();
    List<Long> actualOptionValueIds = productCriteria.getOptionValueIds();
    String actualOrigin = productCriteria.getOrigin();
    Long actualOwnerId = productCriteria.getOwnerId();
    List<Long> actualProductIds = productCriteria.getProductIds();
    String actualProductName = productCriteria.getProductName();
    String actualSku = productCriteria.getSku();

    // Assert
    assertEquals("Option", actualOption);
    assertEquals("Origin", actualOrigin);
    assertEquals("Product Name", actualProductName);
    assertEquals("Sku", actualSku);
    assertEquals("Status", productCriteria.getStatus());
    assertEquals(1L, actualManufacturerId.longValue());
    assertEquals(1L, actualOwnerId.longValue());
    assertTrue(actualAvailable);
    assertTrue(actualAttributeCriteria.isEmpty());
    assertTrue(actualAvailabilities.isEmpty());
    assertTrue(actualCategoryIds.isEmpty());
    assertTrue(actualOptionValueCodes.isEmpty());
    assertTrue(actualOptionValueIds.isEmpty());
    assertTrue(actualProductIds.isEmpty());
    assertSame(attributeCriteria, actualAttributeCriteria);
    assertSame(availabilities, actualAvailabilities);
    assertSame(categoryIds, actualCategoryIds);
    assertSame(optionValueCodes, actualOptionValueCodes);
    assertSame(optionValueIds, actualOptionValueIds);
    assertSame(productIds, actualProductIds);
  }

  /**
   * Test new {@link ProductCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductCriteria.<init>()"})
  public void testNewProductCriteria() {
    // Arrange and Act
    ProductCriteria actualProductCriteria = new ProductCriteria();

    // Assert
    assertNull(actualProductCriteria.getAvailable());
    assertNull(actualProductCriteria.getManufacturerId());
    assertNull(actualProductCriteria.getOwnerId());
    assertNull(actualProductCriteria.getOption());
    assertNull(actualProductCriteria.getProductName());
    assertNull(actualProductCriteria.getSku());
    assertNull(actualProductCriteria.getStatus());
    assertNull(actualProductCriteria.getCode());
    assertNull(actualProductCriteria.getCriteriaOrderByField());
    assertNull(actualProductCriteria.getLanguage());
    assertNull(actualProductCriteria.getName());
    assertNull(actualProductCriteria.getSearch());
    assertNull(actualProductCriteria.getStoreCode());
    assertNull(actualProductCriteria.getUser());
    assertNull(actualProductCriteria.getAttributeCriteria());
    assertNull(actualProductCriteria.getStoreIds());
    assertNull(actualProductCriteria.getCategoryIds());
    assertNull(actualProductCriteria.getOptionValueIds());
    assertNull(actualProductCriteria.getProductIds());
    assertNull(actualProductCriteria.getAvailabilities());
    assertNull(actualProductCriteria.getOptionValueCodes());
    assertEquals(0, actualProductCriteria.getMaxCount());
    assertEquals(0, actualProductCriteria.getStartIndex());
    assertEquals(0, actualProductCriteria.getStartPage());
    assertEquals(10, actualProductCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualProductCriteria.getOrderBy());
    assertTrue(actualProductCriteria.isLegacyPagination());
    assertEquals(ProductCriteria.ORIGIN_SHOP, actualProductCriteria.getOrigin());
  }
}
