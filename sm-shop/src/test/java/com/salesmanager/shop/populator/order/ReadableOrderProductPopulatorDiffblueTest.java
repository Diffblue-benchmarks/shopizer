package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.ProductRepository;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.ProductServiceImpl;
import com.salesmanager.shop.utils.CloudFilePathUtils;
import com.salesmanager.shop.utils.ImageFilePath;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderProductPopulatorDiffblueTest {
  /**
   * Test {@link ReadableOrderProductPopulator#getimageUtils()}.
   *
   * <p>Method under test: {@link ReadableOrderProductPopulator#getimageUtils()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ImageFilePath ReadableOrderProductPopulator.getimageUtils()"})
  public void testGetimageUtils() {
    // Arrange, Act and Assert
    assertNull(new ReadableOrderProductPopulator().getimageUtils());
  }

  /**
   * Test {@link ReadableOrderProductPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableOrderProductPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.ReadableOrderProduct ReadableOrderProductPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableOrderProductPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderProductPopulator}
   *   <li>{@link ReadableOrderProductPopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableOrderProductPopulator#setProductService(ProductService)}
   *   <li>{@link ReadableOrderProductPopulator#setimageUtils(ImageFilePath)}
   *   <li>{@link ReadableOrderProductPopulator#getPricingService()}
   *   <li>{@link ReadableOrderProductPopulator#getProductService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderProductPopulator.<init>()",
    "PricingService ReadableOrderProductPopulator.getPricingService()",
    "ProductService ReadableOrderProductPopulator.getProductService()",
    "void ReadableOrderProductPopulator.setPricingService(PricingService)",
    "void ReadableOrderProductPopulator.setProductService(ProductService)",
    "void ReadableOrderProductPopulator.setimageUtils(ImageFilePath)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderProductPopulator actualReadableOrderProductPopulator =
        new ReadableOrderProductPopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableOrderProductPopulator.setPricingService(pricingService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualReadableOrderProductPopulator.setProductService(productService);
    actualReadableOrderProductPopulator.setimageUtils(new CloudFilePathUtils());
    PricingService actualPricingService = actualReadableOrderProductPopulator.getPricingService();
    ProductService actualProductService = actualReadableOrderProductPopulator.getProductService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertNull(actualReadableOrderProductPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(productService, actualProductService);
  }
}
