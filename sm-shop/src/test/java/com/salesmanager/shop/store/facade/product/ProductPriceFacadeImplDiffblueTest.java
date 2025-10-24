package com.salesmanager.shop.store.facade.product;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.product.price.ProductPriceService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ProductPriceFacadeImplDiffblueTest {
  @InjectMocks private ProductPriceFacadeImpl productPriceFacadeImpl;

  @Mock private ProductPriceService productPriceService;

  /**
   * Test {@link ProductPriceFacadeImpl#list(String, MerchantStore, Language)} with {@code sku},
   * {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceFacadeImpl#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductPriceFacadeImpl.list(String, MerchantStore, Language)"})
  public void testListWithSkuStoreLanguage_thenReturnEmpty() {
    // Arrange
    when(productPriceService.findByProductSku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MerchantStore store = new MerchantStore();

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

    // Act
    List<ReadableProductPrice> actualListResult =
        productPriceFacadeImpl.list("MerchantStore cannot be null", store, language);

    // Assert
    verify(productPriceService)
        .findByProductSku(eq("MerchantStore cannot be null"), isA(MerchantStore.class));
    assertTrue(actualListResult.isEmpty());
  }

  /**
   * Test {@link ProductPriceFacadeImpl#list(String, MerchantStore, Language)} with {@code sku},
   * {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceFacadeImpl#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductPriceFacadeImpl.list(String, MerchantStore, Language)"})
  public void testListWithSkuStoreLanguage_thenThrowServiceRuntimeException() {
    // Arrange
    when(productPriceService.findByProductSku(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    MerchantStore store = new MerchantStore();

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

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productPriceFacadeImpl.list("MerchantStore cannot be null", store, language));
    verify(productPriceService)
        .findByProductSku(eq("MerchantStore cannot be null"), isA(MerchantStore.class));
  }

  /**
   * Test {@link ProductPriceFacadeImpl#delete(Long, String, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceFacadeImpl#delete(Long, String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPriceFacadeImpl.delete(Long, String, MerchantStore)"})
  public void testDelete_thenThrowServiceRuntimeException() {
    // Arrange
    when(productPriceService.findById(
            Mockito.<Long>any(), Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            productPriceFacadeImpl.delete(
                1L, "Product Price id cannot be null", new MerchantStore()));
    verify(productPriceService)
        .findById(eq(1L), eq("Product Price id cannot be null"), isA(MerchantStore.class));
  }

  /**
   * Test {@link ProductPriceFacadeImpl#get(String, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPriceFacadeImpl#get(String, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductPrice ProductPriceFacadeImpl.get(String, Long, MerchantStore, Language)"
  })
  public void testGet_thenThrowServiceRuntimeException() {
    // Arrange
    when(productPriceService.findById(
            Mockito.<Long>any(), Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    MerchantStore store = new MerchantStore();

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

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productPriceFacadeImpl.get("Product Price id cannot be null", 1L, store, language));
    verify(productPriceService)
        .findById(eq(1L), eq("Product Price id cannot be null"), isA(MerchantStore.class));
  }
}
