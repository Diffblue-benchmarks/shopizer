package com.salesmanager.shop.populator.manufacturer;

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

public class PersistableManufacturerPopulatorDiffblueTest {
  /**
   * Test {@link PersistableManufacturerPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableManufacturerPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer PersistableManufacturerPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableManufacturerPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableManufacturerPopulator}
   *   <li>{@link PersistableManufacturerPopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableManufacturerPopulator#getLanguageService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableManufacturerPopulator.<init>()",
    "LanguageService PersistableManufacturerPopulator.getLanguageService()",
    "void PersistableManufacturerPopulator.setLanguageService(LanguageService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableManufacturerPopulator actualPersistableManufacturerPopulator =
        new PersistableManufacturerPopulator();
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    actualPersistableManufacturerPopulator.setLanguageService(languageService);
    LanguageService actualLanguageService =
        actualPersistableManufacturerPopulator.getLanguageService();

    // Assert
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertNull(actualPersistableManufacturerPopulator.getLocale());
    assertSame(languageService, actualLanguageService);
  }
}
