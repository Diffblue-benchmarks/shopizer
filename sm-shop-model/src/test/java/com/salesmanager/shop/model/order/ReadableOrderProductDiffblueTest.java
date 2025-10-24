package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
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

public class ReadableOrderProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderProduct}
   *   <li>{@link ReadableOrderProduct#setAttributes(List)}
   *   <li>{@link ReadableOrderProduct#setImage(String)}
   *   <li>{@link ReadableOrderProduct#setPrice(String)}
   *   <li>{@link ReadableOrderProduct#setProductName(String)}
   *   <li>{@link ReadableOrderProduct#setSku(String)}
   *   <li>{@link ReadableOrderProduct#setSubTotal(String)}
   *   <li>{@link ReadableOrderProduct#getAttributes()}
   *   <li>{@link ReadableOrderProduct#getImage()}
   *   <li>{@link ReadableOrderProduct#getPrice()}
   *   <li>{@link ReadableOrderProduct#getProductName()}
   *   <li>{@link ReadableOrderProduct#getSku()}
   *   <li>{@link ReadableOrderProduct#getSubTotal()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderProduct.<init>()",
    "List ReadableOrderProduct.getAttributes()",
    "String ReadableOrderProduct.getImage()",
    "String ReadableOrderProduct.getPrice()",
    "String ReadableOrderProduct.getProductName()",
    "String ReadableOrderProduct.getSku()",
    "String ReadableOrderProduct.getSubTotal()",
    "void ReadableOrderProduct.setAttributes(List)",
    "void ReadableOrderProduct.setImage(String)",
    "void ReadableOrderProduct.setPrice(String)",
    "void ReadableOrderProduct.setProductName(String)",
    "void ReadableOrderProduct.setSku(String)",
    "void ReadableOrderProduct.setSubTotal(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderProduct actualReadableOrderProduct = new ReadableOrderProduct();
    ArrayList<ReadableOrderProductAttribute> attributes = new ArrayList<>();
    actualReadableOrderProduct.setAttributes(attributes);
    actualReadableOrderProduct.setImage("Image");
    actualReadableOrderProduct.setPrice("Price");
    actualReadableOrderProduct.setProductName("Product Name");
    actualReadableOrderProduct.setSku("Sku");
    actualReadableOrderProduct.setSubTotal("Sub Total");
    List<ReadableOrderProductAttribute> actualAttributes =
        actualReadableOrderProduct.getAttributes();
    String actualImage = actualReadableOrderProduct.getImage();
    String actualPrice = actualReadableOrderProduct.getPrice();
    String actualProductName = actualReadableOrderProduct.getProductName();
    String actualSku = actualReadableOrderProduct.getSku();

    // Assert
    assertEquals("Image", actualImage);
    assertEquals("Price", actualPrice);
    assertEquals("Product Name", actualProductName);
    assertEquals("Sku", actualSku);
    assertEquals("Sub Total", actualReadableOrderProduct.getSubTotal());
    assertNull(actualReadableOrderProduct.getProduct());
    assertEquals(0, actualReadableOrderProduct.getOrderedQuantity());
    assertEquals(0L, actualReadableOrderProduct.getId().longValue());
    assertTrue(actualAttributes.isEmpty());
    assertSame(attributes, actualAttributes);
  }
}
