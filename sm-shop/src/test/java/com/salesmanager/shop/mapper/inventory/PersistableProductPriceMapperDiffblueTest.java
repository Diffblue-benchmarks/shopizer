package com.salesmanager.shop.mapper.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.availability.ProductAvailabilityService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductDimensions;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.attribute.ProductOption;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionValue;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.price.ProductPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPriceType;
import com.salesmanager.core.model.catalog.product.type.ProductType;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
import com.salesmanager.core.model.catalog.product.variant.ProductVariantGroup;
import com.salesmanager.core.model.catalog.product.variation.ProductVariation;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.CredentialsReset;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.customer.CustomerGender;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.ProductPriceDescription;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.web.multipart.MultipartFile;

@RunWith(MockitoJUnitRunner.class)
public class PersistableProductPriceMapperDiffblueTest {
  @Mock private LanguageService languageService;

  @InjectMocks private PersistableProductPriceMapper persistableProductPriceMapper;

  @Mock private ProductAvailabilityService productAvailabilityService;

  @Mock private ProductService productService;

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(new ArrayList<>());
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals("2020-03-01", actualFormatResult);
    String actualFormatResult2 =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals("2020-03-01", actualFormatResult2);
    assertEquals("Code", actualConvertResult.getCode());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertTrue(actualConvertResult.getDescriptions().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage4() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage5() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices())
        .thenThrow(new ConversionRuntimeException("An error occurred"));
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(productAvailability).getPrices();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage6()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals("2020-03-01", actualFormatResult);
    String actualFormatResult2 =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals("2020-03-01", actualFormatResult2);
    assertEquals("Code", actualConvertResult.getCode());
    assertEquals(1, actualConvertResult.getDescriptions().size());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage7()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(languageService.getByCode(Mockito.<String>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage8()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(languageService.getByCode(Mockito.<String>any())).thenThrow(new ServiceException());

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage9()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(0L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals("2020-03-01", actualFormatResult);
    String actualFormatResult2 =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals("2020-03-01", actualFormatResult2);
    assertEquals("Code", actualConvertResult.getCode());
    assertEquals(1, actualConvertResult.getDescriptions().size());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage10()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(null);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals("2020-03-01", actualFormatResult);
    String actualFormatResult2 =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals("2020-03-01", actualFormatResult2);
    assertEquals("Code", actualConvertResult.getCode());
    assertEquals(1, actualConvertResult.getDescriptions().size());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage11()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    ProductDimensions dimensions = new ProductDimensions();
    dimensions.setLength(new BigDecimal("2.3"));
    dimensions.setWeight(new BigDecimal("2.3"));
    dimensions.setWidth(new BigDecimal("2.3"));

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("base");
    country.setName("base");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("base");
    currency.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("base");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("base");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("base");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("base");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("base");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("base");
    parent.setStoreTemplate("base");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("base");
    parent.setStorename("base");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("base");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("base");
    parent.setUseCache(true);
    parent.setWeightunitcode("base");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("base");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("base");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
    merchantStore.setCode("base");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("base");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("base");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("base");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("base");
    merchantStore.setStoreTemplate("base");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("base");
    merchantStore.setStorename("base");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("base");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("base");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("base");
    merchantStore.setZone(zone);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(new AuditSection());
    manufacturer.setCode("base");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("base");
    manufacturer.setMerchantStore(new MerchantStore());
    manufacturer.setOrder(1);

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("base");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("base");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("base");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("base");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("base");
    merchantStore2.setStoreTemplate("base");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("base");
    merchantStore2.setStorename("base");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("base");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("base");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("base");
    merchantStore2.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(new AuditSection());
    owner.setBilling(new Billing());
    owner.setCompany("base");
    owner.setCredentialsResetRequest(new CredentialsReset());
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(new Language());
    owner.setDelivery(new Delivery());
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(new MerchantStore());
    owner.setNick("base");
    owner.setPassword("iloveyou");
    owner.setProvider("base");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("base");
    owner.setShowCustomerStateList("base");
    owner.setShowDeliveryStateList("base");

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("base");
    taxClass.setId(1L);
    taxClass.setMerchantStore(new MerchantStore());
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(new AuditSection());
    type.setCode("base");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(new MerchantStore());
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore2);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("base");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("base");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(new AuditSection());
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(new Manufacturer());
    product2.setMerchantStore(new MerchantStore());
    product2.setOwner(new Customer());
    product2.setPreOrder(true);
    product2.setProductIsFree(true);
    product2.setProductOrdered(1);
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setRefSku("base");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("base");
    product2.setSortOrder(1);
    product2.setTaxClass(new TaxClass());
    product2.setType(new ProductType());
    product2.setVariants(new HashSet<>());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(new MerchantStore());
    productVariantGroup.setProductVariants(new HashSet<>());

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(new AuditSection());
    variation.setCode("base");
    variation.setId(1L);
    variation.setMerchantStore(new MerchantStore());
    variation.setProductOption(new ProductOption());
    variation.setProductOptionValue(new ProductOptionValue());
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(new AuditSection());
    variationValue.setCode("base");
    variationValue.setId(1L);
    variationValue.setMerchantStore(new MerchantStore());
    variationValue.setProductOption(new ProductOption());
    variationValue.setProductOptionValue(new ProductOptionValue());
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit3);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("base");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product2);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("base");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(dimensions);
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(merchantStore);
    productAvailability.setOwner("base");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(product);
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(productVariant);
    productAvailability.setRegion("us-east-2");
    productAvailability.setRegionVariant("us-east-2");
    productAvailability.setSku("base");

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode(ProductPrice.DEFAULT_PRICE_CODE);
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    HashSet<ProductPrice> productPriceSet = new HashSet<>();
    productPriceSet.add(productPrice);

    ProductAvailability productAvailability2 = mock(ProductAvailability.class);
    when(productAvailability2.getPrices()).thenReturn(productPriceSet);
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability2);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability2).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertEquals(productPrice, actualConvertResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage12() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> emptyResult = Optional.empty();
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(emptyResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage13() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("base");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage14()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn(null);
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals("2020-03-01", actualFormatResult);
    assertEquals("Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals(1, actualConvertResult.getDescriptions().size());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage15() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountStartDate()).thenReturn("base");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage16()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn(null);
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    String actualFormatResult =
        new SimpleDateFormat("yyyy-MM-dd")
            .format(actualConvertResult.getProductPriceSpecialEndDate());
    assertEquals("2020-03-01", actualFormatResult);
    assertEquals("Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getProductPriceSpecialStartDate());
    assertEquals(1, actualConvertResult.getDescriptions().size());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(ProductPriceType.ONE_TIME, actualConvertResult.getProductPriceType());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.isDefaultPrice());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceAmount());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getProductPriceSpecialAmount());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage17() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage18()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection4);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit2);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone2);

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection5);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(auditSection6);
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country6);
    parent4.setCurrency(currency5);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage5);
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(parent3);
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("Store Logo");
    parent4.setStoreTemplate("Store Template");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("Storecity");
    parent4.setStorename("Storename");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("Storestateprovince");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit4);
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country5);
    parent5.setCurrency(currency4);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage4);
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(parent4);
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(zone4);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone4);
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country8);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit3);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent5);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone5);

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone5);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country10);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country9);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone6);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(auditSection8);
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone6);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());

    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(country12);
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country11);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone7);

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(geoZone7);
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());

    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);

    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");

    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection9);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());

    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);

    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);

    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(new AuditSection());
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(new Country());
    parent6.setCurrency(new Currency());
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(new Language());
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(new MerchantStore());
    parent6.setRetailer(true);
    parent6.setSeizeunitcode("42");
    parent6.setStoreEmailAddress("42 Main St");
    parent6.setStoreLogo("Store Logo");
    parent6.setStoreTemplate("Store Template");
    parent6.setStoreaddress("42 Main St");
    parent6.setStorecity("Storecity");
    parent6.setStorename("Storename");
    parent6.setStorephone("6625550144");
    parent6.setStorepostalcode("Storepostalcode");
    parent6.setStores(new HashSet<>());
    parent6.setStorestateprovince("Storestateprovince");
    parent6.setUseCache(true);
    parent6.setWeightunitcode("42");
    parent6.setZone(new Zone());

    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");

    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(audit7);
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(country14);
    parent7.setCurrency(currency7);
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(defaultLanguage8);
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(parent6);
    parent7.setRetailer(true);
    parent7.setSeizeunitcode("42");
    parent7.setStoreEmailAddress("42 Main St");
    parent7.setStoreLogo("Store Logo");
    parent7.setStoreTemplate("Store Template");
    parent7.setStoreaddress("42 Main St");
    parent7.setStorecity("Storecity");
    parent7.setStorename("Storename");
    parent7.setStorephone("6625550144");
    parent7.setStorepostalcode("Storepostalcode");
    parent7.setStores(new HashSet<>());
    parent7.setStorestateprovince("Storestateprovince");
    parent7.setUseCache(true);
    parent7.setWeightunitcode("42");
    parent7.setZone(zone8);

    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());

    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(country15);
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country13);
    merchantStore3.setCurrency(currency6);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage7);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent7);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone9);

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection7);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage6);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore3);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");

    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");

    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");

    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(geoZone8);
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());

    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);

    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");

    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(auditSection10);
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);

    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");

    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());

    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);

    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);

    MerchantStore parent8 = new MerchantStore();
    parent8.setAuditSection(new AuditSection());
    parent8.setCode("Code");
    parent8.setContinueshoppingurl("https://example.org/example");
    parent8.setCountry(new Country());
    parent8.setCurrency(new Currency());
    parent8.setCurrencyFormatNational(true);
    parent8.setDateBusinessSince("2020-03-01");
    parent8.setDefaultLanguage(new Language());
    parent8.setDomainName("Domain Name");
    parent8.setId(1);
    parent8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent8.setInvoiceTemplate("Invoice Template");
    parent8.setLanguages(new ArrayList<>());
    parent8.setParent(new MerchantStore());
    parent8.setRetailer(true);
    parent8.setSeizeunitcode("42");
    parent8.setStoreEmailAddress("42 Main St");
    parent8.setStoreLogo("Store Logo");
    parent8.setStoreTemplate("Store Template");
    parent8.setStoreaddress("42 Main St");
    parent8.setStorecity("Storecity");
    parent8.setStorename("Storename");
    parent8.setStorephone("6625550144");
    parent8.setStorepostalcode("Storepostalcode");
    parent8.setStores(new HashSet<>());
    parent8.setStorestateprovince("Storestateprovince");
    parent8.setUseCache(true);
    parent8.setWeightunitcode("42");
    parent8.setZone(new Zone());

    Zone zone10 = new Zone();
    zone10.setCode("Code");
    zone10.setCountry(new Country());
    zone10.setDescriptons(new ArrayList<>());
    zone10.setId(1L);
    zone10.setName("Name");

    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(audit9);
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(country17);
    parent9.setCurrency(currency9);
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(defaultLanguage10);
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(parent8);
    parent9.setRetailer(true);
    parent9.setSeizeunitcode("42");
    parent9.setStoreEmailAddress("42 Main St");
    parent9.setStoreLogo("Store Logo");
    parent9.setStoreTemplate("Store Template");
    parent9.setStoreaddress("42 Main St");
    parent9.setStorecity("Storecity");
    parent9.setStorename("Storename");
    parent9.setStorephone("6625550144");
    parent9.setStorepostalcode("Storepostalcode");
    parent9.setStores(new HashSet<>());
    parent9.setStorestateprovince("Storestateprovince");
    parent9.setUseCache(true);
    parent9.setWeightunitcode("42");
    parent9.setZone(zone10);

    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());

    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(country18);
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country16);
    merchantStore4.setCurrency(currency8);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage9);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent9);
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(zone11);

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");

    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");

    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");

    Country country19 = new Country();
    country19.setDescriptions(new HashSet<>());
    country19.setGeoZone(geoZone9);
    country19.setId(1);
    country19.setIsoCode("Iso Code");
    country19.setName("Name");
    country19.setSupported(true);
    country19.setZones(new HashSet<>());

    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);

    AuditSection auditSection12 = new AuditSection();
    auditSection12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setModifiedBy("JaneDoe");

    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(auditSection12);
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);

    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");

    Country country20 = new Country();
    country20.setDescriptions(new HashSet<>());
    country20.setGeoZone(new GeoZone());
    country20.setId(1);
    country20.setIsoCode("Iso Code");
    country20.setName("Name");
    country20.setSupported(true);
    country20.setZones(new HashSet<>());

    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);

    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);

    MerchantStore parent10 = new MerchantStore();
    parent10.setAuditSection(new AuditSection());
    parent10.setCode("Code");
    parent10.setContinueshoppingurl("https://example.org/example");
    parent10.setCountry(new Country());
    parent10.setCurrency(new Currency());
    parent10.setCurrencyFormatNational(true);
    parent10.setDateBusinessSince("2020-03-01");
    parent10.setDefaultLanguage(new Language());
    parent10.setDomainName("Domain Name");
    parent10.setId(1);
    parent10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent10.setInvoiceTemplate("Invoice Template");
    parent10.setLanguages(new ArrayList<>());
    parent10.setParent(new MerchantStore());
    parent10.setRetailer(true);
    parent10.setSeizeunitcode("42");
    parent10.setStoreEmailAddress("42 Main St");
    parent10.setStoreLogo("Store Logo");
    parent10.setStoreTemplate("Store Template");
    parent10.setStoreaddress("42 Main St");
    parent10.setStorecity("Storecity");
    parent10.setStorename("Storename");
    parent10.setStorephone("6625550144");
    parent10.setStorepostalcode("Storepostalcode");
    parent10.setStores(new HashSet<>());
    parent10.setStorestateprovince("Storestateprovince");
    parent10.setUseCache(true);
    parent10.setWeightunitcode("42");
    parent10.setZone(new Zone());

    Zone zone12 = new Zone();
    zone12.setCode("Code");
    zone12.setCountry(new Country());
    zone12.setDescriptons(new ArrayList<>());
    zone12.setId(1L);
    zone12.setName("Name");

    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(audit11);
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(country20);
    parent11.setCurrency(currency11);
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(defaultLanguage12);
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(parent10);
    parent11.setRetailer(true);
    parent11.setSeizeunitcode("42");
    parent11.setStoreEmailAddress("42 Main St");
    parent11.setStoreLogo("Store Logo");
    parent11.setStoreTemplate("Store Template");
    parent11.setStoreaddress("42 Main St");
    parent11.setStorecity("Storecity");
    parent11.setStorename("Storename");
    parent11.setStorephone("6625550144");
    parent11.setStorepostalcode("Storepostalcode");
    parent11.setStores(new HashSet<>());
    parent11.setStorestateprovince("Storestateprovince");
    parent11.setUseCache(true);
    parent11.setWeightunitcode("42");
    parent11.setZone(zone12);

    Country country21 = new Country();
    country21.setDescriptions(new HashSet<>());
    country21.setGeoZone(new GeoZone());
    country21.setId(1);
    country21.setIsoCode("Iso Code");
    country21.setName("Name");
    country21.setSupported(true);
    country21.setZones(new HashSet<>());

    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(country21);
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit10);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country19);
    merchantStore5.setCurrency(currency10);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage11);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent11);
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("Store Logo");
    merchantStore5.setStoreTemplate("Store Template");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("Storecity");
    merchantStore5.setStorename("Storename");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("Storestateprovince");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(zone13);

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection11);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore2);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("Ref Sku");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(product);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("base");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("base");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("base");
    productPriceDescription.setName("base");
    productPriceDescription.setPriceAppender("base");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act
    ProductPrice actualConvertResult =
        persistableProductPriceMapper.convert(
            source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(source).getDescriptions();
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    ProductAvailability productAvailability = actualConvertResult.getProductAvailability();
    assertEquals("*", productAvailability.getRegion());
    assertNull(productAvailability.getDimensions());
    assertNull(productAvailability.getProductVariant());
    assertNull(productAvailability.getMerchantStore());
    assertNull(productAvailability.getAvailable());
    assertNull(productAvailability.getId());
    assertNull(productAvailability.getOwner());
    assertNull(productAvailability.getRegionVariant());
    assertNull(productAvailability.getSku());
    assertNull(productAvailability.getProductDateAvailable());
    assertEquals(0, productAvailability.getProductQuantity().intValue());
    assertEquals(0, productAvailability.getProductQuantityOrderMax().intValue());
    assertEquals(0, productAvailability.getProductQuantityOrderMin().intValue());
    assertEquals(1, productAvailability.getPrices().size());
    assertFalse(productAvailability.getProductIsAlwaysFreeShipping());
    assertTrue(productAvailability.getProductStatus());
    assertTrue(productAvailability.isNew());
    assertSame(product, productAvailability.getProduct());
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage19()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage20()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    ProductDimensions dimensions = new ProductDimensions();
    dimensions.setLength(new BigDecimal("2.3"));
    dimensions.setWeight(new BigDecimal("2.3"));
    dimensions.setWidth(new BigDecimal("2.3"));

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("base");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("base");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("base");
    country.setName("base");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("base");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("base");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("base");
    country2.setName("base");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("base");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("base");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("base");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("base");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("base");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("base");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("base");
    parent.setStoreTemplate("base");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("base");
    parent.setStorename("base");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("base");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("base");
    parent.setUseCache(true);
    parent.setWeightunitcode("base");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("base");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("base");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("base");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("base");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("base");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("base");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("base");
    parent2.setStoreTemplate("base");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("base");
    parent2.setStorename("base");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("base");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("base");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("base");
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("base");
    country3.setName("base");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("base");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("base");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
    merchantStore.setCode("base");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("base");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("base");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("base");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("base");
    merchantStore.setStoreTemplate("base");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("base");
    merchantStore.setStorename("base");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("base");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("base");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("base");
    merchantStore.setZone(zone2);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("base");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("base");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("base");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("base");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("base");
    merchantStore2.setStoreTemplate("base");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("base");
    merchantStore2.setStorename("base");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("base");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("base");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("base");
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("base");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("base");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("base");
    country4.setName("base");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("base");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("base");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("base");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("base");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("base");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("base");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("base");
    parent3.setStoreTemplate("base");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("base");
    parent3.setStorename("base");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("base");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("base");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("base");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("base");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("base");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("base");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("base");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("base");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("base");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("base");
    merchantStore3.setStoreTemplate("base");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("base");
    merchantStore3.setStorename("base");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("base");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("base");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("base");
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("base");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("base");
    billing.setLongitude("base");
    billing.setPostalCode("base");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("base");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("base");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("base");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("base");
    delivery.setLongitude("base");
    delivery.setPostalCode("base");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("base");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("base");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("base");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("base");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("base");
    merchantStore4.setStoreTemplate("base");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("base");
    merchantStore4.setStorename("base");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("base");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("base");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("base");
    merchantStore4.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("base");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore4);
    owner.setNick("base");
    owner.setPassword("iloveyou");
    owner.setProvider("base");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("base");
    owner.setShowCustomerStateList("base");
    owner.setShowDeliveryStateList("base");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("base");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("base");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("base");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("base");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("base");
    merchantStore5.setStoreTemplate("base");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("base");
    merchantStore5.setStorename("base");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("base");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("base");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("base");
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("base");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("base");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("base");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("base");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
    merchantStore6.setRetailer(true);
    merchantStore6.setSeizeunitcode("base");
    merchantStore6.setStoreEmailAddress("42 Main St");
    merchantStore6.setStoreLogo("base");
    merchantStore6.setStoreTemplate("base");
    merchantStore6.setStoreaddress("42 Main St");
    merchantStore6.setStorecity("base");
    merchantStore6.setStorename("base");
    merchantStore6.setStorephone("6625550144");
    merchantStore6.setStorepostalcode("base");
    merchantStore6.setStores(new HashSet<>());
    merchantStore6.setStorestateprovince("base");
    merchantStore6.setUseCache(true);
    merchantStore6.setWeightunitcode("base");
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("base");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore3);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("base");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("base");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("base");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("base");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(new AuditSection());
    merchantStore7.setCode("base");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(new Country());
    merchantStore7.setCurrency(new Currency());
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(new Language());
    merchantStore7.setDomainName("base");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("base");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(new MerchantStore());
    merchantStore7.setRetailer(true);
    merchantStore7.setSeizeunitcode("base");
    merchantStore7.setStoreEmailAddress("42 Main St");
    merchantStore7.setStoreLogo("base");
    merchantStore7.setStoreTemplate("base");
    merchantStore7.setStoreaddress("42 Main St");
    merchantStore7.setStorecity("base");
    merchantStore7.setStorename("base");
    merchantStore7.setStorephone("6625550144");
    merchantStore7.setStorepostalcode("base");
    merchantStore7.setStores(new HashSet<>());
    merchantStore7.setStorestateprovince("base");
    merchantStore7.setUseCache(true);
    merchantStore7.setWeightunitcode("base");
    merchantStore7.setZone(new Zone());

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("base");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("base");
    owner2.setPassword("iloveyou");
    owner2.setProvider("base");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("base");
    owner2.setShowCustomerStateList("base");
    owner2.setShowDeliveryStateList("base");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("base");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("base");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(manufacturer2);
    product2.setMerchantStore(merchantStore7);
    product2.setOwner(owner2);
    product2.setPreOrder(true);
    product2.setProductHeight(new BigDecimal("2.3"));
    product2.setProductIsFree(true);
    product2.setProductLength(new BigDecimal("2.3"));
    product2.setProductOrdered(1);
    product2.setProductReviewAvg(new BigDecimal("2.3"));
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setProductWeight(new BigDecimal("2.3"));
    product2.setProductWidth(new BigDecimal("2.3"));
    product2.setRefSku("base");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("base");
    product2.setSortOrder(1);
    product2.setTaxClass(taxClass2);
    product2.setType(type2);
    product2.setVariants(new HashSet<>());

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("base");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("base");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("base");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
    merchantStore8.setRetailer(true);
    merchantStore8.setSeizeunitcode("base");
    merchantStore8.setStoreEmailAddress("42 Main St");
    merchantStore8.setStoreLogo("base");
    merchantStore8.setStoreTemplate("base");
    merchantStore8.setStoreaddress("42 Main St");
    merchantStore8.setStorecity("base");
    merchantStore8.setStorename("base");
    merchantStore8.setStorephone("6625550144");
    merchantStore8.setStorepostalcode("base");
    merchantStore8.setStores(new HashSet<>());
    merchantStore8.setStorestateprovince("base");
    merchantStore8.setUseCache(true);
    merchantStore8.setWeightunitcode("base");
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(new AuditSection());
    merchantStore9.setCode("base");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(new Country());
    merchantStore9.setCurrency(new Currency());
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(new Language());
    merchantStore9.setDomainName("base");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("base");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(new MerchantStore());
    merchantStore9.setRetailer(true);
    merchantStore9.setSeizeunitcode("base");
    merchantStore9.setStoreEmailAddress("42 Main St");
    merchantStore9.setStoreLogo("base");
    merchantStore9.setStoreTemplate("base");
    merchantStore9.setStoreaddress("42 Main St");
    merchantStore9.setStorecity("base");
    merchantStore9.setStorename("base");
    merchantStore9.setStorephone("6625550144");
    merchantStore9.setStorepostalcode("base");
    merchantStore9.setStores(new HashSet<>());
    merchantStore9.setStorestateprovince("base");
    merchantStore9.setUseCache(true);
    merchantStore9.setWeightunitcode("base");
    merchantStore9.setZone(new Zone());

    ProductOption productOption = new ProductOption();
    productOption.setCode("base");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("base");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("base");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("base");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    MerchantStore merchantStore10 = new MerchantStore();
    merchantStore10.setAuditSection(new AuditSection());
    merchantStore10.setCode("base");
    merchantStore10.setContinueshoppingurl("https://example.org/example");
    merchantStore10.setCountry(new Country());
    merchantStore10.setCurrency(new Currency());
    merchantStore10.setCurrencyFormatNational(true);
    merchantStore10.setDateBusinessSince("2020-03-01");
    merchantStore10.setDefaultLanguage(new Language());
    merchantStore10.setDomainName("base");
    merchantStore10.setId(1);
    merchantStore10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore10.setInvoiceTemplate("base");
    merchantStore10.setLanguages(new ArrayList<>());
    merchantStore10.setParent(new MerchantStore());
    merchantStore10.setRetailer(true);
    merchantStore10.setSeizeunitcode("base");
    merchantStore10.setStoreEmailAddress("42 Main St");
    merchantStore10.setStoreLogo("base");
    merchantStore10.setStoreTemplate("base");
    merchantStore10.setStoreaddress("42 Main St");
    merchantStore10.setStorecity("base");
    merchantStore10.setStorename("base");
    merchantStore10.setStorephone("6625550144");
    merchantStore10.setStorepostalcode("base");
    merchantStore10.setStores(new HashSet<>());
    merchantStore10.setStorestateprovince("base");
    merchantStore10.setUseCache(true);
    merchantStore10.setWeightunitcode("base");
    merchantStore10.setZone(new Zone());

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("base");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("base");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("base");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("base");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("base");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product2);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("base");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(dimensions);
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(merchantStore);
    productAvailability.setOwner("base");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(product);
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(productVariant);
    productAvailability.setRegion("us-east-2");
    productAvailability.setRegionVariant("us-east-2");
    productAvailability.setSku("base");

    ArrayList<ProductAvailability> productAvailabilityList = new ArrayList<>();
    productAvailabilityList.add(productAvailability);
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(productAvailabilityList);
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, mock(ProductPrice.class), mock(MerchantStore.class), mock(Language.class)));
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(destination).setId(1L);
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage4() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(new ArrayList<>());
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(productAvailability).getPrices();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage5() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(destination).setProductAvailability(isA(ProductAvailability.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage6() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(destination).setProductAvailability(isA(ProductAvailability.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage7() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions())
        .thenThrow(new ConversionRuntimeException("An error occurred"));
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage8()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage9()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(languageService.getByCode(Mockito.<String>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage10()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(languageService.getByCode(Mockito.<String>any())).thenThrow(new ServiceException());

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage11()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(0L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage12()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(null);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage13()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection3);
    language2.setCode("PersistableProductPrice cannot be null");
    language2.setId(1);
    language2.setSortOrder(1);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(new AuditSection());
    merchantStore.setCode("PersistableProductPrice cannot be null");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("PersistableProductPrice cannot be null");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("yyyy-MM-dd");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore.setStoreTemplate("yyyy-MM-dd");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("PersistableProductPrice cannot be null");
    merchantStore.setStorename("PersistableProductPrice cannot be null");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("yyyy-MM-dd");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(new Zone());

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(new AuditSection());
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(new Manufacturer());
    product.setMerchantStore(new MerchantStore());
    product.setOwner(new Customer());
    product.setPreOrder(true);
    product.setProductIsFree(true);
    product.setProductOrdered(1);
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setRefSku("PersistableProductPrice cannot be null");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("PersistableProductPrice cannot be null");
    product.setSortOrder(1);
    product.setTaxClass(new TaxClass());
    product.setType(new ProductType());
    product.setVariants(new HashSet<>());

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(new AuditSection());
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("PersistableProductPrice cannot be null");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(new Product());
    productVariant.setProductVariantGroup(new ProductVariantGroup());
    productVariant.setSku("PersistableProductPrice cannot be null");
    productVariant.setSortOrder(1);
    productVariant.setVariation(new ProductVariation());
    productVariant.setVariationValue(new ProductVariation());

    ProductAvailability productAvailability2 = new ProductAvailability();
    productAvailability2.setAuditSection(audit);
    productAvailability2.setAvailable(true);
    productAvailability2.setDimensions(new ProductDimensions());
    productAvailability2.setId(1L);
    productAvailability2.setMerchantStore(merchantStore);
    productAvailability2.setOwner("PersistableProductPrice cannot be null");
    productAvailability2.setPrices(new HashSet<>());
    productAvailability2.setProduct(product);
    productAvailability2.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability2.setProductIsAlwaysFreeShipping(true);
    productAvailability2.setProductQuantity(1);
    productAvailability2.setProductQuantityOrderMax(1);
    productAvailability2.setProductQuantityOrderMin(1);
    productAvailability2.setProductStatus(true);
    productAvailability2.setProductVariant(productVariant);
    productAvailability2.setRegion("us-east-2");
    productAvailability2.setRegionVariant("us-east-2");
    productAvailability2.setSku("PersistableProductPrice cannot be null");

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("PersistableProductPrice cannot be null");
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability2);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    com.salesmanager.core.model.catalog.product.price.ProductPriceDescription
        productPriceDescription2 =
            new com.salesmanager.core.model.catalog.product.price.ProductPriceDescription();
    productPriceDescription2.setAuditSection(auditSection2);
    productPriceDescription2.setDescription("The characteristics of someone or something");
    productPriceDescription2.setId(1L);
    productPriceDescription2.setLanguage(language2);
    productPriceDescription2.setName("PersistableProductPrice cannot be null");
    productPriceDescription2.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription2.setProductPrice(productPrice);
    productPriceDescription2.setTitle("Dr");

    HashSet<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>
        productPriceDescriptionSet = new HashSet<>();
    productPriceDescriptionSet.add(productPriceDescription2);

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(productPriceDescriptionSet);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination, atLeast(1)).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage14()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(languageService.getByCode(Mockito.<String>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Product sku cannot be null");
    language.setId(2);
    language.setSortOrder(14);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(new AuditSection());
    merchantStore.setCode("Product sku cannot be null");
    merchantStore.setContinueshoppingurl("PersistableProductPrice cannot be null");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(false);
    merchantStore.setDateBusinessSince("2020/03/01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("Product sku cannot be null");
    merchantStore.setId(2);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
    merchantStore.setRetailer(false);
    merchantStore.setSeizeunitcode("");
    merchantStore.setStoreEmailAddress("17 High St");
    merchantStore.setStoreLogo("Product sku cannot be null");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("17 High St");
    merchantStore.setStorecity("Product sku cannot be null");
    merchantStore.setStorename("Product sku cannot be null");
    merchantStore.setStorephone("8605550118");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Product sku cannot be null");
    merchantStore.setUseCache(false);
    merchantStore.setWeightunitcode("");
    merchantStore.setZone(new Zone());

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(new AuditSection());
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(false);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.USED);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(2L);
    product.setImages(new HashSet<>());
    product.setManufacturer(new Manufacturer());
    product.setMerchantStore(new MerchantStore());
    product.setOwner(new Customer());
    product.setPreOrder(false);
    product.setProductIsFree(false);
    product.setProductOrdered(14);
    product.setProductReviewCount(1);
    product.setProductShipeable(false);
    product.setProductVirtual(false);
    product.setRefSku("Product sku cannot be null");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(14);
    product.setRentalPeriod(14);
    product.setRentalStatus(RentalStatus.AVAILABLE);
    product.setSku("Product sku cannot be null");
    product.setSortOrder(14);
    product.setTaxClass(new TaxClass());
    product.setType(new ProductType());
    product.setVariants(new HashSet<>());

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(new AuditSection());
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(false);
    productVariant.setCode("Product sku cannot be null");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(false);
    productVariant.setId(2L);
    productVariant.setProduct(new Product());
    productVariant.setProductVariantGroup(new ProductVariantGroup());
    productVariant.setSku("Product sku cannot be null");
    productVariant.setSortOrder(14);
    productVariant.setVariation(new ProductVariation());
    productVariant.setVariationValue(new ProductVariation());

    ProductAvailability productAvailability2 = new ProductAvailability();
    productAvailability2.setAuditSection(audit);
    productAvailability2.setAvailable(false);
    productAvailability2.setDimensions(new ProductDimensions());
    productAvailability2.setId(2L);
    productAvailability2.setMerchantStore(merchantStore);
    productAvailability2.setOwner("Product sku cannot be null");
    productAvailability2.setPrices(new HashSet<>());
    productAvailability2.setProduct(product);
    productAvailability2.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability2.setProductIsAlwaysFreeShipping(false);
    productAvailability2.setProductQuantity(14);
    productAvailability2.setProductQuantityOrderMax(14);
    productAvailability2.setProductQuantityOrderMin(14);
    productAvailability2.setProductStatus(false);
    productAvailability2.setProductVariant(productVariant);
    productAvailability2.setRegion("PersistableProductPrice cannot be null");
    productAvailability2.setRegionVariant("PersistableProductPrice cannot be null");
    productAvailability2.setSku("Product sku cannot be null");

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("Product sku cannot be null");
    productPrice.setDefaultPrice(false);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(2L);
    productPrice.setProductAvailability(productAvailability2);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.MONTHLY);

    com.salesmanager.core.model.catalog.product.price.ProductPriceDescription
        productPriceDescription2 =
            new com.salesmanager.core.model.catalog.product.price.ProductPriceDescription();
    productPriceDescription2.setAuditSection(auditSection);
    productPriceDescription2.setDescription("PersistableProductPrice cannot be null");
    productPriceDescription2.setId(2L);
    productPriceDescription2.setLanguage(language);
    productPriceDescription2.setName("Product sku cannot be null");
    productPriceDescription2.setPriceAppender("Product sku cannot be null");
    productPriceDescription2.setProductPrice(productPrice);
    productPriceDescription2.setTitle("Mr");

    HashSet<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>
        productPriceDescriptionSet = new HashSet<>();
    productPriceDescriptionSet.add(productPriceDescription2);

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(productPriceDescriptionSet);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination, atLeast(1)).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage15() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> emptyResult = Optional.empty();
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(emptyResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage16() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("PersistableProductPrice cannot be null");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage17()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn(null);
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage18() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Optional<ProductAvailability> ofResult = Optional.of(mock(ProductAvailability.class));
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountStartDate()).thenReturn("PersistableProductPrice cannot be null");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(destination).setCode("Code");
    verify(destination).setDefaultPrice(true);
    verify(destination).setId(1L);
    verify(destination).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source).isDefaultPrice();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage19()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);

    ProductAvailability productAvailability = mock(ProductAvailability.class);
    when(productAvailability.getPrices()).thenReturn(new HashSet<>());
    Optional<ProductAvailability> ofResult = Optional.of(productAvailability);
    when(productAvailabilityService.getById(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(ofResult);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn(null);
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productAvailabilityService).getById(eq(1L), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(productAvailability).getPrices();
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source, atLeast(1)).getProductAvailabilityId();
    verify(source).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage20() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage21()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection4);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit2);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone2);

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection5);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(auditSection6);
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country6);
    parent4.setCurrency(currency5);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage5);
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(parent3);
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("Store Logo");
    parent4.setStoreTemplate("Store Template");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("Storecity");
    parent4.setStorename("Storename");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("Storestateprovince");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit4);
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country5);
    parent5.setCurrency(currency4);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage4);
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(parent4);
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(zone4);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone4);
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country8);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit3);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent5);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone5);

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone5);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country10);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country9);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone6);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(auditSection8);
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone6);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());

    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(country12);
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country11);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone7);

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(geoZone7);
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());

    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);

    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");

    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection9);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());

    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);

    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);

    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(new AuditSection());
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(new Country());
    parent6.setCurrency(new Currency());
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(new Language());
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(new MerchantStore());
    parent6.setRetailer(true);
    parent6.setSeizeunitcode("42");
    parent6.setStoreEmailAddress("42 Main St");
    parent6.setStoreLogo("Store Logo");
    parent6.setStoreTemplate("Store Template");
    parent6.setStoreaddress("42 Main St");
    parent6.setStorecity("Storecity");
    parent6.setStorename("Storename");
    parent6.setStorephone("6625550144");
    parent6.setStorepostalcode("Storepostalcode");
    parent6.setStores(new HashSet<>());
    parent6.setStorestateprovince("Storestateprovince");
    parent6.setUseCache(true);
    parent6.setWeightunitcode("42");
    parent6.setZone(new Zone());

    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");

    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(audit7);
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(country14);
    parent7.setCurrency(currency7);
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(defaultLanguage8);
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(parent6);
    parent7.setRetailer(true);
    parent7.setSeizeunitcode("42");
    parent7.setStoreEmailAddress("42 Main St");
    parent7.setStoreLogo("Store Logo");
    parent7.setStoreTemplate("Store Template");
    parent7.setStoreaddress("42 Main St");
    parent7.setStorecity("Storecity");
    parent7.setStorename("Storename");
    parent7.setStorephone("6625550144");
    parent7.setStorepostalcode("Storepostalcode");
    parent7.setStores(new HashSet<>());
    parent7.setStorestateprovince("Storestateprovince");
    parent7.setUseCache(true);
    parent7.setWeightunitcode("42");
    parent7.setZone(zone8);

    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());

    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(country15);
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country13);
    merchantStore3.setCurrency(currency6);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage7);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent7);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone9);

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection7);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage6);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore3);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");

    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");

    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");

    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(geoZone8);
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());

    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);

    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");

    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(auditSection10);
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);

    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");

    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());

    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);

    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);

    MerchantStore parent8 = new MerchantStore();
    parent8.setAuditSection(new AuditSection());
    parent8.setCode("Code");
    parent8.setContinueshoppingurl("https://example.org/example");
    parent8.setCountry(new Country());
    parent8.setCurrency(new Currency());
    parent8.setCurrencyFormatNational(true);
    parent8.setDateBusinessSince("2020-03-01");
    parent8.setDefaultLanguage(new Language());
    parent8.setDomainName("Domain Name");
    parent8.setId(1);
    parent8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent8.setInvoiceTemplate("Invoice Template");
    parent8.setLanguages(new ArrayList<>());
    parent8.setParent(new MerchantStore());
    parent8.setRetailer(true);
    parent8.setSeizeunitcode("42");
    parent8.setStoreEmailAddress("42 Main St");
    parent8.setStoreLogo("Store Logo");
    parent8.setStoreTemplate("Store Template");
    parent8.setStoreaddress("42 Main St");
    parent8.setStorecity("Storecity");
    parent8.setStorename("Storename");
    parent8.setStorephone("6625550144");
    parent8.setStorepostalcode("Storepostalcode");
    parent8.setStores(new HashSet<>());
    parent8.setStorestateprovince("Storestateprovince");
    parent8.setUseCache(true);
    parent8.setWeightunitcode("42");
    parent8.setZone(new Zone());

    Zone zone10 = new Zone();
    zone10.setCode("Code");
    zone10.setCountry(new Country());
    zone10.setDescriptons(new ArrayList<>());
    zone10.setId(1L);
    zone10.setName("Name");

    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(audit9);
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(country17);
    parent9.setCurrency(currency9);
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(defaultLanguage10);
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(parent8);
    parent9.setRetailer(true);
    parent9.setSeizeunitcode("42");
    parent9.setStoreEmailAddress("42 Main St");
    parent9.setStoreLogo("Store Logo");
    parent9.setStoreTemplate("Store Template");
    parent9.setStoreaddress("42 Main St");
    parent9.setStorecity("Storecity");
    parent9.setStorename("Storename");
    parent9.setStorephone("6625550144");
    parent9.setStorepostalcode("Storepostalcode");
    parent9.setStores(new HashSet<>());
    parent9.setStorestateprovince("Storestateprovince");
    parent9.setUseCache(true);
    parent9.setWeightunitcode("42");
    parent9.setZone(zone10);

    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());

    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(country18);
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country16);
    merchantStore4.setCurrency(currency8);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage9);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent9);
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(zone11);

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");

    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");

    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");

    Country country19 = new Country();
    country19.setDescriptions(new HashSet<>());
    country19.setGeoZone(geoZone9);
    country19.setId(1);
    country19.setIsoCode("Iso Code");
    country19.setName("Name");
    country19.setSupported(true);
    country19.setZones(new HashSet<>());

    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);

    AuditSection auditSection12 = new AuditSection();
    auditSection12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setModifiedBy("JaneDoe");

    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(auditSection12);
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);

    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");

    Country country20 = new Country();
    country20.setDescriptions(new HashSet<>());
    country20.setGeoZone(new GeoZone());
    country20.setId(1);
    country20.setIsoCode("Iso Code");
    country20.setName("Name");
    country20.setSupported(true);
    country20.setZones(new HashSet<>());

    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);

    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);

    MerchantStore parent10 = new MerchantStore();
    parent10.setAuditSection(new AuditSection());
    parent10.setCode("Code");
    parent10.setContinueshoppingurl("https://example.org/example");
    parent10.setCountry(new Country());
    parent10.setCurrency(new Currency());
    parent10.setCurrencyFormatNational(true);
    parent10.setDateBusinessSince("2020-03-01");
    parent10.setDefaultLanguage(new Language());
    parent10.setDomainName("Domain Name");
    parent10.setId(1);
    parent10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent10.setInvoiceTemplate("Invoice Template");
    parent10.setLanguages(new ArrayList<>());
    parent10.setParent(new MerchantStore());
    parent10.setRetailer(true);
    parent10.setSeizeunitcode("42");
    parent10.setStoreEmailAddress("42 Main St");
    parent10.setStoreLogo("Store Logo");
    parent10.setStoreTemplate("Store Template");
    parent10.setStoreaddress("42 Main St");
    parent10.setStorecity("Storecity");
    parent10.setStorename("Storename");
    parent10.setStorephone("6625550144");
    parent10.setStorepostalcode("Storepostalcode");
    parent10.setStores(new HashSet<>());
    parent10.setStorestateprovince("Storestateprovince");
    parent10.setUseCache(true);
    parent10.setWeightunitcode("42");
    parent10.setZone(new Zone());

    Zone zone12 = new Zone();
    zone12.setCode("Code");
    zone12.setCountry(new Country());
    zone12.setDescriptons(new ArrayList<>());
    zone12.setId(1L);
    zone12.setName("Name");

    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(audit11);
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(country20);
    parent11.setCurrency(currency11);
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(defaultLanguage12);
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(parent10);
    parent11.setRetailer(true);
    parent11.setSeizeunitcode("42");
    parent11.setStoreEmailAddress("42 Main St");
    parent11.setStoreLogo("Store Logo");
    parent11.setStoreTemplate("Store Template");
    parent11.setStoreaddress("42 Main St");
    parent11.setStorecity("Storecity");
    parent11.setStorename("Storename");
    parent11.setStorephone("6625550144");
    parent11.setStorepostalcode("Storepostalcode");
    parent11.setStores(new HashSet<>());
    parent11.setStorestateprovince("Storestateprovince");
    parent11.setUseCache(true);
    parent11.setWeightunitcode("42");
    parent11.setZone(zone12);

    Country country21 = new Country();
    country21.setDescriptions(new HashSet<>());
    country21.setGeoZone(new GeoZone());
    country21.setId(1);
    country21.setIsoCode("Iso Code");
    country21.setName("Name");
    country21.setSupported(true);
    country21.setZones(new HashSet<>());

    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(country21);
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit10);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country19);
    merchantStore5.setCurrency(currency10);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage11);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent11);
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("Store Logo");
    merchantStore5.setStoreTemplate("Store Template");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("Storecity");
    merchantStore5.setStorename("Storename");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("Storestateprovince");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(zone13);

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection11);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore2);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("Ref Sku");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(product);

    ProductPriceDescription productPriceDescription = new ProductPriceDescription();
    productPriceDescription.setDescription("The characteristics of someone or something");
    productPriceDescription.setFriendlyUrl("https://example.org/example");
    productPriceDescription.setHighlights("PersistableProductPrice cannot be null");
    productPriceDescription.setId(1L);
    productPriceDescription.setKeyWords("PersistableProductPrice cannot be null");
    productPriceDescription.setLanguage("en");
    productPriceDescription.setMetaDescription("PersistableProductPrice cannot be null");
    productPriceDescription.setName("PersistableProductPrice cannot be null");
    productPriceDescription.setPriceAppender("PersistableProductPrice cannot be null");
    productPriceDescription.setTitle("Dr");

    ArrayList<ProductPriceDescription> productPriceDescriptionList = new ArrayList<>();
    productPriceDescriptionList.add(productPriceDescription);

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.isDefaultPrice()).thenReturn(true);
    when(source.getCode()).thenReturn("Code");
    when(source.getDiscountEndDate()).thenReturn("2020-03-01");
    when(source.getDiscountStartDate()).thenReturn("2020-03-01");
    when(source.getDiscountedPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getPrice()).thenReturn(new BigDecimal("2.3"));
    when(source.getDescriptions()).thenReturn(productPriceDescriptionList);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    when(destination.getDescriptions()).thenReturn(new HashSet<>());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setDefaultPrice(anyBoolean());
    doNothing()
        .when(destination)
        .setDescriptions(
            Mockito
                .<Set<com.salesmanager.core.model.catalog.product.price.ProductPriceDescription>>
                    any());
    doNothing().when(destination).setProductAvailability(Mockito.<ProductAvailability>any());
    doNothing().when(destination).setProductPriceAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialAmount(Mockito.<BigDecimal>any());
    doNothing().when(destination).setProductPriceSpecialEndDate(Mockito.<Date>any());
    doNothing().when(destination).setProductPriceSpecialStartDate(Mockito.<Date>any());
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act
    ProductPrice actualMergeResult =
        persistableProductPriceMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(languageService).getByCode("en");
    verify(destination).getDescriptions();
    verify(destination).setCode("Code");
    verify(destination, atLeast(1)).setDefaultPrice(true);
    verify(destination).setDescriptions(isA(Set.class));
    verify(destination).setId(1L);
    verify(destination, atLeast(1)).setProductAvailability(isA(ProductAvailability.class));
    verify(destination).setProductPriceAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialAmount(isA(BigDecimal.class));
    verify(destination).setProductPriceSpecialEndDate(isA(Date.class));
    verify(destination).setProductPriceSpecialStartDate(isA(Date.class));
    verify(source).getDescriptions();
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getCode();
    verify(source, atLeast(1)).getDiscountEndDate();
    verify(source, atLeast(1)).getDiscountStartDate();
    verify(source).getDiscountedPrice();
    verify(source).getPrice();
    verify(source, atLeast(1)).isDefaultPrice();
    verify(source).getId();
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage22()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage23()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    ProductDimensions dimensions = new ProductDimensions();
    dimensions.setLength(new BigDecimal("2.3"));
    dimensions.setWeight(new BigDecimal("2.3"));
    dimensions.setWidth(new BigDecimal("2.3"));

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("PersistableProductPrice cannot be null");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("PersistableProductPrice cannot be null");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("PersistableProductPrice cannot be null");
    country.setName("PersistableProductPrice cannot be null");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("PersistableProductPrice cannot be null");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("PersistableProductPrice cannot be null");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("PersistableProductPrice cannot be null");
    country2.setName("PersistableProductPrice cannot be null");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("PersistableProductPrice cannot be null");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("PersistableProductPrice cannot be null");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("PersistableProductPrice cannot be null");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("PersistableProductPrice cannot be null");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("PersistableProductPrice cannot be null");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("PersistableProductPrice cannot be null");
    parent.setStorename("PersistableProductPrice cannot be null");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("PersistableProductPrice cannot be null");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("PersistableProductPrice cannot be null");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("PersistableProductPrice cannot be null");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("PersistableProductPrice cannot be null");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("PersistableProductPrice cannot be null");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("PersistableProductPrice cannot be null");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("PersistableProductPrice cannot be null");
    parent2.setStorename("PersistableProductPrice cannot be null");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("PersistableProductPrice cannot be null");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("PersistableProductPrice cannot be null");
    country3.setName("PersistableProductPrice cannot be null");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("PersistableProductPrice cannot be null");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("PersistableProductPrice cannot be null");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
    merchantStore.setCode("PersistableProductPrice cannot be null");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("PersistableProductPrice cannot be null");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("PersistableProductPrice cannot be null");
    merchantStore.setStorename("PersistableProductPrice cannot be null");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone2);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("PersistableProductPrice cannot be null");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("PersistableProductPrice cannot be null");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("PersistableProductPrice cannot be null");
    merchantStore2.setStorename("PersistableProductPrice cannot be null");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("PersistableProductPrice cannot be null");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("PersistableProductPrice cannot be null");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("PersistableProductPrice cannot be null");
    country4.setName("PersistableProductPrice cannot be null");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("PersistableProductPrice cannot be null");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("PersistableProductPrice cannot be null");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("PersistableProductPrice cannot be null");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("PersistableProductPrice cannot be null");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("PersistableProductPrice cannot be null");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("PersistableProductPrice cannot be null");
    parent3.setStorename("PersistableProductPrice cannot be null");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("PersistableProductPrice cannot be null");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("PersistableProductPrice cannot be null");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("PersistableProductPrice cannot be null");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("PersistableProductPrice cannot be null");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("PersistableProductPrice cannot be null");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("PersistableProductPrice cannot be null");
    merchantStore3.setStorename("PersistableProductPrice cannot be null");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("PersistableProductPrice cannot be null");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("PersistableProductPrice cannot be null");
    billing.setLongitude("PersistableProductPrice cannot be null");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("PersistableProductPrice cannot be null");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("PersistableProductPrice cannot be null");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("PersistableProductPrice cannot be null");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("PersistableProductPrice cannot be null");
    delivery.setLongitude("PersistableProductPrice cannot be null");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("PersistableProductPrice cannot be null");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("PersistableProductPrice cannot be null");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("PersistableProductPrice cannot be null");
    merchantStore4.setStorename("PersistableProductPrice cannot be null");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("PersistableProductPrice cannot be null");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore4);
    owner.setNick("PersistableProductPrice cannot be null");
    owner.setPassword("iloveyou");
    owner.setProvider("PersistableProductPrice cannot be null");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("PersistableProductPrice cannot be null");
    owner.setShowCustomerStateList("PersistableProductPrice cannot be null");
    owner.setShowDeliveryStateList("PersistableProductPrice cannot be null");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("PersistableProductPrice cannot be null");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("PersistableProductPrice cannot be null");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore5.setStoreTemplate("Store Template");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("PersistableProductPrice cannot be null");
    merchantStore5.setStorename("PersistableProductPrice cannot be null");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("PersistableProductPrice cannot be null");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("PersistableProductPrice cannot be null");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
    merchantStore6.setRetailer(true);
    merchantStore6.setSeizeunitcode("42");
    merchantStore6.setStoreEmailAddress("42 Main St");
    merchantStore6.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore6.setStoreTemplate("Store Template");
    merchantStore6.setStoreaddress("42 Main St");
    merchantStore6.setStorecity("PersistableProductPrice cannot be null");
    merchantStore6.setStorename("PersistableProductPrice cannot be null");
    merchantStore6.setStorephone("6625550144");
    merchantStore6.setStorepostalcode("Storepostalcode");
    merchantStore6.setStores(new HashSet<>());
    merchantStore6.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore6.setUseCache(true);
    merchantStore6.setWeightunitcode("42");
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("PersistableProductPrice cannot be null");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore3);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("PersistableProductPrice cannot be null");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("PersistableProductPrice cannot be null");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("PersistableProductPrice cannot be null");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("PersistableProductPrice cannot be null");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(new AuditSection());
    merchantStore7.setCode("PersistableProductPrice cannot be null");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(new Country());
    merchantStore7.setCurrency(new Currency());
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(new Language());
    merchantStore7.setDomainName("PersistableProductPrice cannot be null");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("Invoice Template");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(new MerchantStore());
    merchantStore7.setRetailer(true);
    merchantStore7.setSeizeunitcode("42");
    merchantStore7.setStoreEmailAddress("42 Main St");
    merchantStore7.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore7.setStoreTemplate("Store Template");
    merchantStore7.setStoreaddress("42 Main St");
    merchantStore7.setStorecity("PersistableProductPrice cannot be null");
    merchantStore7.setStorename("PersistableProductPrice cannot be null");
    merchantStore7.setStorephone("6625550144");
    merchantStore7.setStorepostalcode("Storepostalcode");
    merchantStore7.setStores(new HashSet<>());
    merchantStore7.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore7.setUseCache(true);
    merchantStore7.setWeightunitcode("42");
    merchantStore7.setZone(new Zone());

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("PersistableProductPrice cannot be null");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("PersistableProductPrice cannot be null");
    owner2.setPassword("iloveyou");
    owner2.setProvider("PersistableProductPrice cannot be null");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("PersistableProductPrice cannot be null");
    owner2.setShowCustomerStateList("PersistableProductPrice cannot be null");
    owner2.setShowDeliveryStateList("PersistableProductPrice cannot be null");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("PersistableProductPrice cannot be null");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(manufacturer2);
    product2.setMerchantStore(merchantStore7);
    product2.setOwner(owner2);
    product2.setPreOrder(true);
    product2.setProductHeight(new BigDecimal("2.3"));
    product2.setProductIsFree(true);
    product2.setProductLength(new BigDecimal("2.3"));
    product2.setProductOrdered(1);
    product2.setProductReviewAvg(new BigDecimal("2.3"));
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setProductWeight(new BigDecimal("2.3"));
    product2.setProductWidth(new BigDecimal("2.3"));
    product2.setRefSku("PersistableProductPrice cannot be null");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("PersistableProductPrice cannot be null");
    product2.setSortOrder(1);
    product2.setTaxClass(taxClass2);
    product2.setType(type2);
    product2.setVariants(new HashSet<>());

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("PersistableProductPrice cannot be null");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("PersistableProductPrice cannot be null");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
    merchantStore8.setRetailer(true);
    merchantStore8.setSeizeunitcode("42");
    merchantStore8.setStoreEmailAddress("42 Main St");
    merchantStore8.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore8.setStoreTemplate("Store Template");
    merchantStore8.setStoreaddress("42 Main St");
    merchantStore8.setStorecity("PersistableProductPrice cannot be null");
    merchantStore8.setStorename("PersistableProductPrice cannot be null");
    merchantStore8.setStorephone("6625550144");
    merchantStore8.setStorepostalcode("Storepostalcode");
    merchantStore8.setStores(new HashSet<>());
    merchantStore8.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore8.setUseCache(true);
    merchantStore8.setWeightunitcode("42");
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(new AuditSection());
    merchantStore9.setCode("PersistableProductPrice cannot be null");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(new Country());
    merchantStore9.setCurrency(new Currency());
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(new Language());
    merchantStore9.setDomainName("PersistableProductPrice cannot be null");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("Invoice Template");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(new MerchantStore());
    merchantStore9.setRetailer(true);
    merchantStore9.setSeizeunitcode("42");
    merchantStore9.setStoreEmailAddress("42 Main St");
    merchantStore9.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore9.setStoreTemplate("Store Template");
    merchantStore9.setStoreaddress("42 Main St");
    merchantStore9.setStorecity("PersistableProductPrice cannot be null");
    merchantStore9.setStorename("PersistableProductPrice cannot be null");
    merchantStore9.setStorephone("6625550144");
    merchantStore9.setStorepostalcode("Storepostalcode");
    merchantStore9.setStores(new HashSet<>());
    merchantStore9.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore9.setUseCache(true);
    merchantStore9.setWeightunitcode("42");
    merchantStore9.setZone(new Zone());

    ProductOption productOption = new ProductOption();
    productOption.setCode("PersistableProductPrice cannot be null");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("PersistableProductPrice cannot be null");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("PersistableProductPrice cannot be null");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    MerchantStore merchantStore10 = new MerchantStore();
    merchantStore10.setAuditSection(new AuditSection());
    merchantStore10.setCode("PersistableProductPrice cannot be null");
    merchantStore10.setContinueshoppingurl("https://example.org/example");
    merchantStore10.setCountry(new Country());
    merchantStore10.setCurrency(new Currency());
    merchantStore10.setCurrencyFormatNational(true);
    merchantStore10.setDateBusinessSince("2020-03-01");
    merchantStore10.setDefaultLanguage(new Language());
    merchantStore10.setDomainName("PersistableProductPrice cannot be null");
    merchantStore10.setId(1);
    merchantStore10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore10.setInvoiceTemplate("Invoice Template");
    merchantStore10.setLanguages(new ArrayList<>());
    merchantStore10.setParent(new MerchantStore());
    merchantStore10.setRetailer(true);
    merchantStore10.setSeizeunitcode("42");
    merchantStore10.setStoreEmailAddress("42 Main St");
    merchantStore10.setStoreLogo("PersistableProductPrice cannot be null");
    merchantStore10.setStoreTemplate("Store Template");
    merchantStore10.setStoreaddress("42 Main St");
    merchantStore10.setStorecity("PersistableProductPrice cannot be null");
    merchantStore10.setStorename("PersistableProductPrice cannot be null");
    merchantStore10.setStorephone("6625550144");
    merchantStore10.setStorepostalcode("Storepostalcode");
    merchantStore10.setStores(new HashSet<>());
    merchantStore10.setStorestateprovince("PersistableProductPrice cannot be null");
    merchantStore10.setUseCache(true);
    merchantStore10.setWeightunitcode("42");
    merchantStore10.setZone(new Zone());

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("PersistableProductPrice cannot be null");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("PersistableProductPrice cannot be null");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("PersistableProductPrice cannot be null");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("PersistableProductPrice cannot be null");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product2);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("PersistableProductPrice cannot be null");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(dimensions);
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(merchantStore);
    productAvailability.setOwner("PersistableProductPrice cannot be null");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(product);
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(productVariant);
    productAvailability.setRegion("us-east-2");
    productAvailability.setRegionVariant("us-east-2");
    productAvailability.setSku("PersistableProductPrice cannot be null");

    ArrayList<ProductAvailability> productAvailabilityList = new ArrayList<>();
    productAvailabilityList.add(productAvailability);
    when(productAvailabilityService.getBySku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(productAvailabilityList);
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getProductAvailabilityId()).thenReturn(0L);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");

    ProductPrice destination = mock(ProductPrice.class);
    doNothing().when(destination).setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(productAvailabilityService).getBySku(eq("Sku"), isA(MerchantStore.class));
    verify(destination).setId(1L);
    verify(source).getProductAvailabilityId();
    verify(source, atLeast(1)).getSku();
    verify(source).getId();
  }
}
