package com.salesmanager.core.business.services.catalog.product.variation;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.variation.ProductVariationRepository;
import com.salesmanager.core.model.catalog.product.variation.ProductVariation;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class ProductVariationServiceImplDiffblueTest {
  /**
   * Test {@link ProductVariationServiceImpl#getById(MerchantStore, Long)} with {@code store},
   * {@code id}.
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getById(MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional ProductVariationServiceImpl.getById(MerchantStore, Long)"})
  public void testGetByIdWithStoreId() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    Optional<ProductVariation> ofResult = Optional.of(mock(ProductVariation.class));
    when(productVariationSetRepository.findOne(Mockito.<Integer>any(), Mockito.<Long>any()))
        .thenReturn(ofResult);
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    Optional<ProductVariation> actualById = productVariationServiceImpl.getById(store, 1L);

    // Assert
    verify(productVariationSetRepository).findOne(1, 1L);
    verify(store).getId();
    assertTrue(actualById.isPresent());
    assertSame(ofResult, actualById);
  }

  /**
   * Test {@link ProductVariationServiceImpl#getById(MerchantStore, Long, Language)} with {@code
   * store}, {@code id}, {@code lang}.
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getById(MerchantStore, Long,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional ProductVariationServiceImpl.getById(MerchantStore, Long, Language)"})
  public void testGetByIdWithStoreIdLang() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    Optional<ProductVariation> ofResult = Optional.of(mock(ProductVariation.class));
    when(productVariationSetRepository.findOne(
            Mockito.<Integer>any(), Mockito.<Long>any(), Mockito.<Integer>any()))
        .thenReturn(ofResult);
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language lang = mock(Language.class);
    when(lang.getId()).thenReturn(1);

    // Act
    Optional<ProductVariation> actualById = productVariationServiceImpl.getById(store, 1L, lang);

    // Assert
    verify(productVariationSetRepository).findOne(1, 1L, 1);
    verify(store).getId();
    verify(lang).getId();
    assertTrue(actualById.isPresent());
    assertSame(ofResult, actualById);
  }

  /**
   * Test {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}.
   *
   * <ul>
   *   <li>Given two.
   *   <li>When {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductVariationServiceImpl.getByIds(List, MerchantStore)"})
  public void testGetByIds_givenTwo_whenArrayListAddOne() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    when(productVariationSetRepository.findByIds(Mockito.<Integer>any(), Mockito.<List<Long>>any()))
        .thenReturn(new ArrayList<>());
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);

    ArrayList<Long> ids = new ArrayList<>();
    ids.add(1L);
    ids.add(2L);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<ProductVariation> actualByIds = productVariationServiceImpl.getByIds(ids, store);

    // Assert
    verify(productVariationSetRepository).findByIds(eq(1), isA(List.class));
    verify(store).getId();
    assertTrue(actualByIds.isEmpty());
  }

  /**
   * Test {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}.
   *
   * <ul>
   *   <li>Given two.
   *   <li>When {@link ArrayList#ArrayList()} add two.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductVariationServiceImpl.getByIds(List, MerchantStore)"})
  public void testGetByIds_givenTwo_whenArrayListAddTwo() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    when(productVariationSetRepository.findByIds(Mockito.<Integer>any(), Mockito.<List<Long>>any()))
        .thenReturn(new ArrayList<>());
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);

    ArrayList<Long> ids = new ArrayList<>();
    ids.add(2L);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<ProductVariation> actualByIds = productVariationServiceImpl.getByIds(ids, store);

    // Assert
    verify(productVariationSetRepository).findByIds(eq(1), isA(List.class));
    verify(store).getId();
    assertTrue(actualByIds.isEmpty());
  }

  /**
   * Test {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getByIds(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductVariationServiceImpl.getByIds(List, MerchantStore)"})
  public void testGetByIds_whenArrayList() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    when(productVariationSetRepository.findByIds(Mockito.<Integer>any(), Mockito.<List<Long>>any()))
        .thenReturn(new ArrayList<>());
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);
    ArrayList<Long> ids = new ArrayList<>();
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<ProductVariation> actualByIds = productVariationServiceImpl.getByIds(ids, store);

    // Assert
    verify(productVariationSetRepository).findByIds(eq(1), isA(List.class));
    verify(store).getId();
    assertTrue(actualByIds.isEmpty());
  }

  /**
   * Test {@link ProductVariationServiceImpl#getByCode(MerchantStore, String)}.
   *
   * <p>Method under test: {@link ProductVariationServiceImpl#getByCode(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional ProductVariationServiceImpl.getByCode(MerchantStore, String)"})
  public void testGetByCode() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductVariationRepository productVariationSetRepository =
        mock(ProductVariationRepository.class);
    Optional<ProductVariation> ofResult = Optional.of(mock(ProductVariation.class));
    when(productVariationSetRepository.findByCode(Mockito.<String>any(), Mockito.<Integer>any()))
        .thenReturn(ofResult);
    ProductVariationServiceImpl productVariationServiceImpl =
        new ProductVariationServiceImpl(productVariationSetRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    Optional<ProductVariation> actualByCode = productVariationServiceImpl.getByCode(store, "Code");

    // Assert
    verify(productVariationSetRepository).findByCode("Code", 1);
    verify(store).getId();
    assertTrue(actualByCode.isPresent());
    assertSame(ofResult, actualByCode);
  }
}
