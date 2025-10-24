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

public class PersistableOrderProductPopulatorDiffblueTest {
  /**
   * Test {@link PersistableOrderProductPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableOrderProductPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.order.orderproduct.OrderProduct PersistableOrderProductPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableOrderProductPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrderProductPopulator}
   *   <li>{@link PersistableOrderProductPopulator#setDigitalProductService(DigitalProductService)}
   *   <li>{@link
   *       PersistableOrderProductPopulator#setProductAttributeService(ProductAttributeService)}
   *   <li>{@link PersistableOrderProductPopulator#setProductService(ProductService)}
   *   <li>{@link PersistableOrderProductPopulator#getDigitalProductService()}
   *   <li>{@link PersistableOrderProductPopulator#getProductAttributeService()}
   *   <li>{@link PersistableOrderProductPopulator#getProductService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrderProductPopulator.<init>()",
    "DigitalProductService PersistableOrderProductPopulator.getDigitalProductService()",
    "ProductAttributeService PersistableOrderProductPopulator.getProductAttributeService()",
    "ProductService PersistableOrderProductPopulator.getProductService()",
    "void PersistableOrderProductPopulator.setDigitalProductService(DigitalProductService)",
    "void PersistableOrderProductPopulator.setProductAttributeService(ProductAttributeService)",
    "void PersistableOrderProductPopulator.setProductService(ProductService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrderProductPopulator actualPersistableOrderProductPopulator =
        new PersistableOrderProductPopulator();
    DigitalProductServiceImpl digitalProductService =
        new DigitalProductServiceImpl(mock(DigitalProductRepository.class));
    actualPersistableOrderProductPopulator.setDigitalProductService(digitalProductService);
    ProductAttributeServiceImpl productAttributeService =
        new ProductAttributeServiceImpl(mock(ProductAttributeRepository.class));
    actualPersistableOrderProductPopulator.setProductAttributeService(productAttributeService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualPersistableOrderProductPopulator.setProductService(productService);
    DigitalProductService actualDigitalProductService =
        actualPersistableOrderProductPopulator.getDigitalProductService();
    ProductAttributeService actualProductAttributeService =
        actualPersistableOrderProductPopulator.getProductAttributeService();
    ProductService actualProductService =
        actualPersistableOrderProductPopulator.getProductService();

    // Assert
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertTrue(actualProductAttributeService instanceof ProductAttributeServiceImpl);
    assertTrue(actualDigitalProductService instanceof DigitalProductServiceImpl);
    assertNull(actualPersistableOrderProductPopulator.getLocale());
    assertSame(productService, actualProductService);
    assertSame(productAttributeService, actualProductAttributeService);
    assertSame(digitalProductService, actualDigitalProductService);
  }
}
