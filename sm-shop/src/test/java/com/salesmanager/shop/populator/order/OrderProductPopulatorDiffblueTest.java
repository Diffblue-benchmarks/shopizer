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
import com.salesmanager.core.business.repositories.catalog.product.file.DigitalProductRepository;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.ProductServiceImpl;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeService;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeServiceImpl;
import com.salesmanager.core.business.services.catalog.product.file.DigitalProductService;
import com.salesmanager.core.business.services.catalog.product.file.DigitalProductServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderProductPopulatorDiffblueTest {
  /**
   * Test {@link OrderProductPopulator#createTarget()}.
   *
   * <p>Method under test: {@link OrderProductPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.order.orderproduct.OrderProduct OrderProductPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new OrderProductPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderProductPopulator}
   *   <li>{@link OrderProductPopulator#setDigitalProductService(DigitalProductService)}
   *   <li>{@link OrderProductPopulator#setProductAttributeService(ProductAttributeService)}
   *   <li>{@link OrderProductPopulator#setProductService(ProductService)}
   *   <li>{@link OrderProductPopulator#getDigitalProductService()}
   *   <li>{@link OrderProductPopulator#getProductAttributeService()}
   *   <li>{@link OrderProductPopulator#getProductService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderProductPopulator.<init>()",
    "DigitalProductService OrderProductPopulator.getDigitalProductService()",
    "ProductAttributeService OrderProductPopulator.getProductAttributeService()",
    "ProductService OrderProductPopulator.getProductService()",
    "void OrderProductPopulator.setDigitalProductService(DigitalProductService)",
    "void OrderProductPopulator.setProductAttributeService(ProductAttributeService)",
    "void OrderProductPopulator.setProductService(ProductService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderProductPopulator actualOrderProductPopulator = new OrderProductPopulator();
    DigitalProductServiceImpl digitalProductService =
        new DigitalProductServiceImpl(mock(DigitalProductRepository.class));
    actualOrderProductPopulator.setDigitalProductService(digitalProductService);
    ProductAttributeServiceImpl productAttributeService =
        new ProductAttributeServiceImpl(mock(ProductAttributeRepository.class));
    actualOrderProductPopulator.setProductAttributeService(productAttributeService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualOrderProductPopulator.setProductService(productService);
    DigitalProductService actualDigitalProductService =
        actualOrderProductPopulator.getDigitalProductService();
    ProductAttributeService actualProductAttributeService =
        actualOrderProductPopulator.getProductAttributeService();
    ProductService actualProductService = actualOrderProductPopulator.getProductService();

    // Assert
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertTrue(actualProductAttributeService instanceof ProductAttributeServiceImpl);
    assertTrue(actualDigitalProductService instanceof DigitalProductServiceImpl);
    assertNull(actualOrderProductPopulator.getLocale());
    assertSame(productService, actualProductService);
    assertSame(productAttributeService, actualProductAttributeService);
    assertSame(digitalProductService, actualDigitalProductService);
  }
}
