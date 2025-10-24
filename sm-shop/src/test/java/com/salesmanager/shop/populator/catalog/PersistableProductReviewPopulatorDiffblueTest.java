package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.ProductRepository;
import com.salesmanager.core.business.repositories.customer.CustomerRepository;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.ProductServiceImpl;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.customer.CustomerServiceImpl;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.language.LanguageServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductReviewPopulatorDiffblueTest {
  /**
   * Test {@link PersistableProductReviewPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableProductReviewPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.review.ProductReview PersistableProductReviewPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableProductReviewPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductReviewPopulator}
   *   <li>{@link PersistableProductReviewPopulator#setCustomerService(CustomerService)}
   *   <li>{@link PersistableProductReviewPopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableProductReviewPopulator#setProductService(ProductService)}
   *   <li>{@link PersistableProductReviewPopulator#getCustomerService()}
   *   <li>{@link PersistableProductReviewPopulator#getLanguageService()}
   *   <li>{@link PersistableProductReviewPopulator#getProductService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductReviewPopulator.<init>()",
    "CustomerService PersistableProductReviewPopulator.getCustomerService()",
    "LanguageService PersistableProductReviewPopulator.getLanguageService()",
    "ProductService PersistableProductReviewPopulator.getProductService()",
    "void PersistableProductReviewPopulator.setCustomerService(CustomerService)",
    "void PersistableProductReviewPopulator.setLanguageService(LanguageService)",
    "void PersistableProductReviewPopulator.setProductService(ProductService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductReviewPopulator actualPersistableProductReviewPopulator =
        new PersistableProductReviewPopulator();
    CustomerServiceImpl customerService = new CustomerServiceImpl(mock(CustomerRepository.class));
    actualPersistableProductReviewPopulator.setCustomerService(customerService);
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    actualPersistableProductReviewPopulator.setLanguageService(languageService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualPersistableProductReviewPopulator.setProductService(productService);
    CustomerService actualCustomerService =
        actualPersistableProductReviewPopulator.getCustomerService();
    LanguageService actualLanguageService =
        actualPersistableProductReviewPopulator.getLanguageService();
    ProductService actualProductService =
        actualPersistableProductReviewPopulator.getProductService();

    // Assert
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertTrue(actualCustomerService instanceof CustomerServiceImpl);
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertNull(actualPersistableProductReviewPopulator.getLocale());
    assertSame(productService, actualProductService);
    assertSame(customerService, actualCustomerService);
    assertSame(languageService, actualLanguageService);
  }
}
