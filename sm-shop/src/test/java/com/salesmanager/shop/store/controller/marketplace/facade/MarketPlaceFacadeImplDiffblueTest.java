package com.salesmanager.shop.store.controller.marketplace.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.system.optin.OptinService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.system.optin.OptinType;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.marketplace.ReadableMarketPlace;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {MarketPlaceFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class MarketPlaceFacadeImplDiffblueTest {
  @Autowired private MarketPlaceFacadeImpl marketPlaceFacadeImpl;

  @MockBean private OptinService optinService;

  @MockBean private StoreFacade storeFacade;

  /**
   * Test {@link MarketPlaceFacadeImpl#get(String, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then return Id longValue is zero.
   * </ul>
   *
   * <p>Method under test: {@link MarketPlaceFacadeImpl#get(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMarketPlace MarketPlaceFacadeImpl.get(String, Language)"})
  public void testGet_givenReadableImageNameIsName_thenReturnIdLongValueIsZero() {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableImage logo4 = new ReadableImage();
    logo4.setName("Name");
    logo4.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo4);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo3);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore parent4 = new ReadableMerchantStore();
    parent4.setAddress(new ReadableAddress());
    parent4.setCode("Code");
    parent4.setCurrency("GBP");
    parent4.setCurrencyFormatNational(true);
    parent4.setCurrentUserLanguage("en");
    parent4.setDefaultLanguage("en");
    parent4.setDimension(MeasureUnit.CM);
    parent4.setEmail("jane.doe@example.org");
    parent4.setId(1);
    parent4.setInBusinessSince("In Business Since");
    parent4.setLogo(logo2);
    parent4.setName("Name");
    parent4.setParent(parent3);
    parent4.setPhone("6625550144");
    parent4.setReadableAudit(audit3);
    parent4.setRetailer(true);
    parent4.setSupportedLanguages(new ArrayList<>());
    parent4.setTemplate("Template");
    parent4.setUseCache(true);
    parent4.setWeight(WeightUnit.LB);

    ReadableAudit audit4 = new ReadableAudit();
    audit4.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit4.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit4.setUser("User");

    ReadableMerchantStore readableMerchantStore = new ReadableMerchantStore();
    readableMerchantStore.setAddress(new ReadableAddress());
    readableMerchantStore.setCode("Code");
    readableMerchantStore.setCurrency("GBP");
    readableMerchantStore.setCurrencyFormatNational(true);
    readableMerchantStore.setCurrentUserLanguage("en");
    readableMerchantStore.setDefaultLanguage("en");
    readableMerchantStore.setDimension(MeasureUnit.CM);
    readableMerchantStore.setEmail("jane.doe@example.org");
    readableMerchantStore.setId(1);
    readableMerchantStore.setInBusinessSince("In Business Since");
    readableMerchantStore.setLogo(logo);
    readableMerchantStore.setName("Name");
    readableMerchantStore.setParent(parent4);
    readableMerchantStore.setPhone("6625550144");
    readableMerchantStore.setReadableAudit(audit4);
    readableMerchantStore.setRetailer(true);
    readableMerchantStore.setSupportedLanguages(new ArrayList<>());
    readableMerchantStore.setTemplate("Template");
    readableMerchantStore.setUseCache(true);
    readableMerchantStore.setWeight(WeightUnit.LB);
    when(storeFacade.getByCode(Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableMerchantStore);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language lang = new Language();
    lang.setAuditSection(auditSection);
    lang.setCode("Code");
    lang.setId(1);
    lang.setSortOrder(1);

    // Act
    ReadableMarketPlace actualGetResult = marketPlaceFacadeImpl.get("Store", lang);

    // Assert
    verify(storeFacade).getByCode(eq("Store"), isA(Language.class));
    assertEquals(0L, actualGetResult.getId().longValue());
    assertSame(readableMerchantStore, actualGetResult.getStore());
  }

  /**
   * Test {@link MarketPlaceFacadeImpl#get(String, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link MarketPlaceFacadeImpl#get(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMarketPlace MarketPlaceFacadeImpl.get(String, Language)"})
  public void testGet_thenThrowServiceRuntimeException() {
    // Arrange
    when(storeFacade.getByCode(Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language lang = new Language();
    lang.setAuditSection(auditSection);
    lang.setCode("Code");
    lang.setId(1);
    lang.setSortOrder(1);

    // Act and Assert
    assertThrows(ServiceRuntimeException.class, () -> marketPlaceFacadeImpl.get("Store", lang));
    verify(storeFacade).getByCode(eq("Store"), isA(Language.class));
  }

  /**
   * Test {@link MarketPlaceFacadeImpl#findByMerchantAndType(MerchantStore, OptinType)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link MarketPlaceFacadeImpl#findByMerchantAndType(MerchantStore,
   * OptinType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.system.ReadableOptin MarketPlaceFacadeImpl.findByMerchantAndType(MerchantStore, OptinType)"
  })
  public void testFindByMerchantAndType_thenThrowServiceRuntimeException() throws ServiceException {
    // Arrange
    when(optinService.getOptinByMerchantAndType(
            Mockito.<MerchantStore>any(), Mockito.<OptinType>any()))
        .thenThrow(new ServiceException(1));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> marketPlaceFacadeImpl.findByMerchantAndType(null, OptinType.NEWSLETTER));
    verify(optinService).getOptinByMerchantAndType(isNull(), eq(OptinType.NEWSLETTER));
  }
}
