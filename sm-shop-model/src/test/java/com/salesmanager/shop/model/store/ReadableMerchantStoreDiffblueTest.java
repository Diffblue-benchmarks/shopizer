package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.ReadableLanguage;
import com.salesmanager.shop.model.references.WeightUnit;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableMerchantStoreDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableMerchantStore}
   *   <li>{@link ReadableMerchantStore#setAddress(ReadableAddress)}
   *   <li>{@link ReadableMerchantStore#setCurrentUserLanguage(String)}
   *   <li>{@link ReadableMerchantStore#setLogo(ReadableImage)}
   *   <li>{@link ReadableMerchantStore#setParent(ReadableMerchantStore)}
   *   <li>{@link ReadableMerchantStore#setReadableAudit(ReadableAudit)}
   *   <li>{@link ReadableMerchantStore#setSupportedLanguages(List)}
   *   <li>{@link ReadableMerchantStore#getAddress()}
   *   <li>{@link ReadableMerchantStore#getCurrentUserLanguage()}
   *   <li>{@link ReadableMerchantStore#getLogo()}
   *   <li>{@link ReadableMerchantStore#getParent()}
   *   <li>{@link ReadableMerchantStore#getReadableAudit()}
   *   <li>{@link ReadableMerchantStore#getSupportedLanguages()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableMerchantStore.<init>()",
    "ReadableAddress ReadableMerchantStore.getAddress()",
    "String ReadableMerchantStore.getCurrentUserLanguage()",
    "ReadableImage ReadableMerchantStore.getLogo()",
    "ReadableMerchantStore ReadableMerchantStore.getParent()",
    "ReadableAudit ReadableMerchantStore.getReadableAudit()",
    "List ReadableMerchantStore.getSupportedLanguages()",
    "void ReadableMerchantStore.setAddress(ReadableAddress)",
    "void ReadableMerchantStore.setCurrentUserLanguage(String)",
    "void ReadableMerchantStore.setLogo(ReadableImage)",
    "void ReadableMerchantStore.setParent(ReadableMerchantStore)",
    "void ReadableMerchantStore.setReadableAudit(ReadableAudit)",
    "void ReadableMerchantStore.setSupportedLanguages(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableMerchantStore actualReadableMerchantStore = new ReadableMerchantStore();
    ReadableAddress address = new ReadableAddress();
    actualReadableMerchantStore.setAddress(address);
    actualReadableMerchantStore.setCurrentUserLanguage("en");
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");
    actualReadableMerchantStore.setLogo(logo);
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
    actualReadableMerchantStore.setParent(parent4);
    ReadableAudit audit4 = new ReadableAudit();
    audit4.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit4.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit4.setUser("User");
    actualReadableMerchantStore.setReadableAudit(audit4);
    ArrayList<ReadableLanguage> supportedLanguages = new ArrayList<>();
    actualReadableMerchantStore.setSupportedLanguages(supportedLanguages);
    ReadableAddress actualAddress = actualReadableMerchantStore.getAddress();
    String actualCurrentUserLanguage = actualReadableMerchantStore.getCurrentUserLanguage();
    ReadableImage actualLogo = actualReadableMerchantStore.getLogo();
    ReadableMerchantStore actualParent = actualReadableMerchantStore.getParent();
    ReadableAudit actualReadableAudit = actualReadableMerchantStore.getReadableAudit();
    List<ReadableLanguage> actualSupportedLanguages =
        actualReadableMerchantStore.getSupportedLanguages();

    // Assert
    assertEquals("en", actualCurrentUserLanguage);
    assertNull(actualReadableMerchantStore.getDimension());
    assertNull(actualReadableMerchantStore.getWeight());
    assertNull(actualReadableMerchantStore.getCode());
    assertNull(actualReadableMerchantStore.getCurrency());
    assertNull(actualReadableMerchantStore.getDefaultLanguage());
    assertNull(actualReadableMerchantStore.getEmail());
    assertNull(actualReadableMerchantStore.getInBusinessSince());
    assertNull(actualReadableMerchantStore.getName());
    assertNull(actualReadableMerchantStore.getPhone());
    assertNull(actualReadableMerchantStore.getTemplate());
    assertEquals(0, actualReadableMerchantStore.getId());
    assertFalse(actualReadableMerchantStore.isCurrencyFormatNational());
    assertFalse(actualReadableMerchantStore.isRetailer());
    assertFalse(actualReadableMerchantStore.isUseCache());
    assertTrue(actualSupportedLanguages.isEmpty());
    assertSame(logo, actualLogo);
    assertSame(audit4, actualReadableAudit);
    assertSame(address, actualAddress);
    assertSame(parent4, actualParent);
    assertSame(supportedLanguages, actualSupportedLanguages);
  }
}
