package com.salesmanager.core.business.services.catalog.product.attribute;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.catalog.product.attribute.ProductOptionSetRepository;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionSet;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class ProductOptionSetServiceImplDiffblueTest {
  /**
   * Test {@link ProductOptionSetServiceImpl#listByStore(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductOptionSetServiceImpl#listByStore(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductOptionSetServiceImpl.listByStore(MerchantStore, Language)"})
  public void testListByStore() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductOptionSetRepository productOptionSetRepository = mock(ProductOptionSetRepository.class);
    when(productOptionSetRepository.findByStore(Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ProductOptionSetServiceImpl productOptionSetServiceImpl =
        new ProductOptionSetServiceImpl(productOptionSetRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<ProductOptionSet> actualListByStoreResult =
        productOptionSetServiceImpl.listByStore(store, language);

    // Assert
    verify(productOptionSetRepository).findByStore(1, 1);
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByStoreResult.isEmpty());
  }

  /**
   * Test {@link ProductOptionSetServiceImpl#getByProductType(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductOptionSetServiceImpl#getByProductType(Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ProductOptionSetServiceImpl.getByProductType(Long, MerchantStore, Language)"
  })
  public void testGetByProductType() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductOptionSetRepository productOptionSetRepository = mock(ProductOptionSetRepository.class);
    when(productOptionSetRepository.findByProductType(
            Mockito.<Long>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ProductOptionSetServiceImpl productOptionSetServiceImpl =
        new ProductOptionSetServiceImpl(productOptionSetRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language lang = mock(Language.class);
    when(lang.getId()).thenReturn(1);

    // Act
    List<ProductOptionSet> actualByProductType =
        productOptionSetServiceImpl.getByProductType(1L, store, lang);

    // Assert
    verify(productOptionSetRepository).findByProductType(1L, 1, 1);
    verify(store).getId();
    verify(lang).getId();
    assertTrue(actualByProductType.isEmpty());
  }
}
