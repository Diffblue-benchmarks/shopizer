package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.language.LanguageServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerOptionPopulatorDiffblueTest {
  /**
   * Test {@link PersistableCustomerOptionPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCustomerOptionPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.customer.attribute.CustomerOption PersistableCustomerOptionPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerOptionPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerOptionPopulator}
   *   <li>{@link PersistableCustomerOptionPopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableCustomerOptionPopulator#getLanguageService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerOptionPopulator.<init>()",
    "LanguageService PersistableCustomerOptionPopulator.getLanguageService()",
    "void PersistableCustomerOptionPopulator.setLanguageService(LanguageService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerOptionPopulator actualPersistableCustomerOptionPopulator =
        new PersistableCustomerOptionPopulator();
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    actualPersistableCustomerOptionPopulator.setLanguageService(languageService);
    LanguageService actualLanguageService =
        actualPersistableCustomerOptionPopulator.getLanguageService();

    // Assert
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertNull(actualPersistableCustomerOptionPopulator.getLocale());
    assertSame(languageService, actualLanguageService);
  }
}
