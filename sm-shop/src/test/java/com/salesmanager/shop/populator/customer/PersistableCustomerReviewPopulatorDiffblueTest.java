package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.customer.CustomerRepository;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.customer.CustomerServiceImpl;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.language.LanguageServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerReviewPopulatorDiffblueTest {
  /**
   * Test {@link PersistableCustomerReviewPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCustomerReviewPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.customer.review.CustomerReview PersistableCustomerReviewPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerReviewPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerReviewPopulator}
   *   <li>{@link PersistableCustomerReviewPopulator#setCustomerService(CustomerService)}
   *   <li>{@link PersistableCustomerReviewPopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableCustomerReviewPopulator#getCustomerService()}
   *   <li>{@link PersistableCustomerReviewPopulator#getLanguageService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerReviewPopulator.<init>()",
    "CustomerService PersistableCustomerReviewPopulator.getCustomerService()",
    "LanguageService PersistableCustomerReviewPopulator.getLanguageService()",
    "void PersistableCustomerReviewPopulator.setCustomerService(CustomerService)",
    "void PersistableCustomerReviewPopulator.setLanguageService(LanguageService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerReviewPopulator actualPersistableCustomerReviewPopulator =
        new PersistableCustomerReviewPopulator();
    CustomerServiceImpl customerService = new CustomerServiceImpl(mock(CustomerRepository.class));
    actualPersistableCustomerReviewPopulator.setCustomerService(customerService);
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    actualPersistableCustomerReviewPopulator.setLanguageService(languageService);
    CustomerService actualCustomerService =
        actualPersistableCustomerReviewPopulator.getCustomerService();
    LanguageService actualLanguageService =
        actualPersistableCustomerReviewPopulator.getLanguageService();

    // Assert
    assertTrue(actualCustomerService instanceof CustomerServiceImpl);
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertNull(actualPersistableCustomerReviewPopulator.getLocale());
    assertSame(customerService, actualCustomerService);
    assertSame(languageService, actualLanguageService);
  }
}
