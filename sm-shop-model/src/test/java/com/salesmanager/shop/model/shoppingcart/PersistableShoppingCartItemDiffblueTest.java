package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductAttribute;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableShoppingCartItemDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableShoppingCartItem}
   *   <li>{@link PersistableShoppingCartItem#setAttributes(List)}
   *   <li>{@link PersistableShoppingCartItem#setProduct(String)}
   *   <li>{@link PersistableShoppingCartItem#setPromoCode(String)}
   *   <li>{@link PersistableShoppingCartItem#setQuantity(int)}
   *   <li>{@link PersistableShoppingCartItem#getAttributes()}
   *   <li>{@link PersistableShoppingCartItem#getProduct()}
   *   <li>{@link PersistableShoppingCartItem#getPromoCode()}
   *   <li>{@link PersistableShoppingCartItem#getQuantity()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableShoppingCartItem.<init>()",
    "List PersistableShoppingCartItem.getAttributes()",
    "String PersistableShoppingCartItem.getProduct()",
    "String PersistableShoppingCartItem.getPromoCode()",
    "int PersistableShoppingCartItem.getQuantity()",
    "void PersistableShoppingCartItem.setAttributes(List)",
    "void PersistableShoppingCartItem.setProduct(String)",
    "void PersistableShoppingCartItem.setPromoCode(String)",
    "void PersistableShoppingCartItem.setQuantity(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableShoppingCartItem actualPersistableShoppingCartItem =
        new PersistableShoppingCartItem();
    ArrayList<ProductAttribute> attributes = new ArrayList<>();
    actualPersistableShoppingCartItem.setAttributes(attributes);
    actualPersistableShoppingCartItem.setProduct("Product");
    actualPersistableShoppingCartItem.setPromoCode("Promo Code");
    actualPersistableShoppingCartItem.setQuantity(1);
    List<ProductAttribute> actualAttributes = actualPersistableShoppingCartItem.getAttributes();
    String actualProduct = actualPersistableShoppingCartItem.getProduct();
    String actualPromoCode = actualPersistableShoppingCartItem.getPromoCode();

    // Assert
    assertEquals("Product", actualProduct);
    assertEquals("Promo Code", actualPromoCode);
    assertEquals(1, actualPersistableShoppingCartItem.getQuantity());
    assertTrue(actualAttributes.isEmpty());
    assertSame(attributes, actualAttributes);
  }
}
