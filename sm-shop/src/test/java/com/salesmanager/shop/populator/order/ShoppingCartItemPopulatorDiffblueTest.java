package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.ProductRepository;
import com.salesmanager.core.business.repositories.catalog.product.attribute.ProductAttributeRepository;
import com.salesmanager.core.business.repositories.shoppingcart.ShoppingCartRepository;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.ProductServiceImpl;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeService;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeServiceImpl;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartItemPopulatorDiffblueTest {
  /**
   * Test {@link ShoppingCartItemPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ShoppingCartItemPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.shoppingcart.ShoppingCartItem ShoppingCartItemPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ShoppingCartItemPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShoppingCartItemPopulator}
   *   <li>{@link ShoppingCartItemPopulator#setProductAttributeService(ProductAttributeService)}
   *   <li>{@link ShoppingCartItemPopulator#setProductService(ProductService)}
   *   <li>{@link ShoppingCartItemPopulator#setShoppingCartService(ShoppingCartService)}
   *   <li>{@link ShoppingCartItemPopulator#getProductAttributeService()}
   *   <li>{@link ShoppingCartItemPopulator#getProductService()}
   *   <li>{@link ShoppingCartItemPopulator#getShoppingCartService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShoppingCartItemPopulator.<init>()",
    "ProductAttributeService ShoppingCartItemPopulator.getProductAttributeService()",
    "ProductService ShoppingCartItemPopulator.getProductService()",
    "ShoppingCartService ShoppingCartItemPopulator.getShoppingCartService()",
    "void ShoppingCartItemPopulator.setProductAttributeService(ProductAttributeService)",
    "void ShoppingCartItemPopulator.setProductService(ProductService)",
    "void ShoppingCartItemPopulator.setShoppingCartService(ShoppingCartService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShoppingCartItemPopulator actualShoppingCartItemPopulator = new ShoppingCartItemPopulator();
    ProductAttributeServiceImpl productAttributeService =
        new ProductAttributeServiceImpl(mock(ProductAttributeRepository.class));
    actualShoppingCartItemPopulator.setProductAttributeService(productAttributeService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualShoppingCartItemPopulator.setProductService(productService);
    ShoppingCartServiceImpl shoppingCartService =
        new ShoppingCartServiceImpl(mock(ShoppingCartRepository.class));
    actualShoppingCartItemPopulator.setShoppingCartService(shoppingCartService);
    ProductAttributeService actualProductAttributeService =
        actualShoppingCartItemPopulator.getProductAttributeService();
    ProductService actualProductService = actualShoppingCartItemPopulator.getProductService();
    ShoppingCartService actualShoppingCartService =
        actualShoppingCartItemPopulator.getShoppingCartService();

    // Assert
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertTrue(actualProductAttributeService instanceof ProductAttributeServiceImpl);
    assertTrue(actualShoppingCartService instanceof ShoppingCartServiceImpl);
    assertNull(actualShoppingCartItemPopulator.getLocale());
    assertSame(productService, actualProductService);
    assertSame(productAttributeService, actualProductAttributeService);
    assertSame(shoppingCartService, actualShoppingCartService);
  }
}
