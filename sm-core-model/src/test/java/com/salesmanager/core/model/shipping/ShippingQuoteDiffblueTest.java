package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.system.IntegrationModule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingQuoteDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingQuote}
   *   <li>{@link ShippingQuote#setApplyTaxOnShipping(boolean)}
   *   <li>{@link ShippingQuote#setCurrentShippingModule(IntegrationModule)}
   *   <li>{@link ShippingQuote#setDeliveryAddress(Delivery)}
   *   <li>{@link ShippingQuote#setFreeShipping(boolean)}
   *   <li>{@link ShippingQuote#setFreeShippingAmount(BigDecimal)}
   *   <li>{@link ShippingQuote#setHandlingFees(BigDecimal)}
   *   <li>{@link ShippingQuote#setQuoteError(String)}
   *   <li>{@link ShippingQuote#setQuoteInformations(Map)}
   *   <li>{@link ShippingQuote#setSelectedShippingOption(ShippingOption)}
   *   <li>{@link ShippingQuote#setShippingModuleCode(String)}
   *   <li>{@link ShippingQuote#setShippingOptions(List)}
   *   <li>{@link ShippingQuote#setShippingReturnCode(String)}
   *   <li>{@link ShippingQuote#setWarnings(List)}
   *   <li>{@link ShippingQuote#getCurrentShippingModule()}
   *   <li>{@link ShippingQuote#getDeliveryAddress()}
   *   <li>{@link ShippingQuote#getFreeShippingAmount()}
   *   <li>{@link ShippingQuote#getHandlingFees()}
   *   <li>{@link ShippingQuote#getQuoteError()}
   *   <li>{@link ShippingQuote#getQuoteInformations()}
   *   <li>{@link ShippingQuote#getSelectedShippingOption()}
   *   <li>{@link ShippingQuote#getShippingModuleCode()}
   *   <li>{@link ShippingQuote#getShippingOptions()}
   *   <li>{@link ShippingQuote#getShippingReturnCode()}
   *   <li>{@link ShippingQuote#getWarnings()}
   *   <li>{@link ShippingQuote#isApplyTaxOnShipping()}
   *   <li>{@link ShippingQuote#isFreeShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingQuote.<init>()",
    "IntegrationModule ShippingQuote.getCurrentShippingModule()",
    "Delivery ShippingQuote.getDeliveryAddress()",
    "BigDecimal ShippingQuote.getFreeShippingAmount()",
    "BigDecimal ShippingQuote.getHandlingFees()",
    "String ShippingQuote.getQuoteError()",
    "Map ShippingQuote.getQuoteInformations()",
    "ShippingOption ShippingQuote.getSelectedShippingOption()",
    "String ShippingQuote.getShippingModuleCode()",
    "List ShippingQuote.getShippingOptions()",
    "String ShippingQuote.getShippingReturnCode()",
    "List ShippingQuote.getWarnings()",
    "boolean ShippingQuote.isApplyTaxOnShipping()",
    "boolean ShippingQuote.isFreeShipping()",
    "void ShippingQuote.setApplyTaxOnShipping(boolean)",
    "void ShippingQuote.setCurrentShippingModule(IntegrationModule)",
    "void ShippingQuote.setDeliveryAddress(Delivery)",
    "void ShippingQuote.setFreeShipping(boolean)",
    "void ShippingQuote.setFreeShippingAmount(BigDecimal)",
    "void ShippingQuote.setHandlingFees(BigDecimal)",
    "void ShippingQuote.setQuoteError(String)",
    "void ShippingQuote.setQuoteInformations(Map)",
    "void ShippingQuote.setSelectedShippingOption(ShippingOption)",
    "void ShippingQuote.setShippingModuleCode(String)",
    "void ShippingQuote.setShippingOptions(List)",
    "void ShippingQuote.setShippingReturnCode(String)",
    "void ShippingQuote.setWarnings(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingQuote actualShippingQuote = new ShippingQuote();
    actualShippingQuote.setApplyTaxOnShipping(true);
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
    IntegrationModule currentShippingModule = new IntegrationModule();
    currentShippingModule.setAuditSection(audit);
    currentShippingModule.setBinaryImage("Binary Image");
    currentShippingModule.setCode("Code");
    currentShippingModule.setConfigDetails("Config Details");
    currentShippingModule.setConfigurable("Configurable");
    currentShippingModule.setConfiguration("Configuration");
    currentShippingModule.setCustomModule(true);
    currentShippingModule.setDetails(new HashMap<>());
    currentShippingModule.setId(1L);
    currentShippingModule.setImage("Image");
    currentShippingModule.setModule("Module");
    currentShippingModule.setModuleConfigs(new HashMap<>());
    currentShippingModule.setRegions("us-east-2");
    currentShippingModule.setRegionsSet(new HashSet<>());
    currentShippingModule.setType("Type");
    actualShippingQuote.setCurrentShippingModule(currentShippingModule);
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
    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");
    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());
    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone);
    actualShippingQuote.setDeliveryAddress(deliveryAddress);
    actualShippingQuote.setFreeShipping(true);
    BigDecimal freeShippingAmount = new BigDecimal("2.3");
    actualShippingQuote.setFreeShippingAmount(freeShippingAmount);
    BigDecimal handlingFees = new BigDecimal("2.3");
    actualShippingQuote.setHandlingFees(handlingFees);
    actualShippingQuote.setQuoteError("An error occurred");
    HashMap<String, Object> quoteInformations = new HashMap<>();
    actualShippingQuote.setQuoteInformations(quoteInformations);
    ShippingOption selectedShippingOption = new ShippingOption();
    selectedShippingOption.setDescription("The characteristics of someone or something");
    selectedShippingOption.setEstimatedNumberOfDays("42");
    selectedShippingOption.setNote("Note");
    selectedShippingOption.setOptionCode("Option Code");
    selectedShippingOption.setOptionDeliveryDate("2020-03-01");
    selectedShippingOption.setOptionId("42");
    selectedShippingOption.setOptionName("Option Name");
    selectedShippingOption.setOptionPrice(new BigDecimal("2.3"));
    selectedShippingOption.setOptionPriceText("Option Price Text");
    selectedShippingOption.setOptionShippingDate("2020-03-01");
    selectedShippingOption.setShippingModuleCode("Shipping Module Code");
    selectedShippingOption.setShippingQuoteOptionId(1L);
    actualShippingQuote.setSelectedShippingOption(selectedShippingOption);
    actualShippingQuote.setShippingModuleCode("Shipping Module Code");
    ArrayList<ShippingOption> shippingOptions = new ArrayList<>();
    actualShippingQuote.setShippingOptions(shippingOptions);
    actualShippingQuote.setShippingReturnCode("Shipping Return Code");
    ArrayList<String> warnings = new ArrayList<>();
    actualShippingQuote.setWarnings(warnings);
    IntegrationModule actualCurrentShippingModule = actualShippingQuote.getCurrentShippingModule();
    Delivery actualDeliveryAddress = actualShippingQuote.getDeliveryAddress();
    BigDecimal actualFreeShippingAmount = actualShippingQuote.getFreeShippingAmount();
    BigDecimal actualHandlingFees = actualShippingQuote.getHandlingFees();
    String actualQuoteError = actualShippingQuote.getQuoteError();
    Map<String, Object> actualQuoteInformations = actualShippingQuote.getQuoteInformations();
    ShippingOption actualSelectedShippingOption = actualShippingQuote.getSelectedShippingOption();
    String actualShippingModuleCode = actualShippingQuote.getShippingModuleCode();
    List<ShippingOption> actualShippingOptions = actualShippingQuote.getShippingOptions();
    String actualShippingReturnCode = actualShippingQuote.getShippingReturnCode();
    List<String> actualWarnings = actualShippingQuote.getWarnings();
    boolean actualIsApplyTaxOnShippingResult = actualShippingQuote.isApplyTaxOnShipping();

    // Assert
    assertEquals("An error occurred", actualQuoteError);
    assertEquals("Shipping Module Code", actualShippingModuleCode);
    assertEquals("Shipping Return Code", actualShippingReturnCode);
    assertTrue(actualIsApplyTaxOnShippingResult);
    assertTrue(actualShippingQuote.isFreeShipping());
    assertTrue(actualShippingOptions.isEmpty());
    assertTrue(actualWarnings.isEmpty());
    assertTrue(actualQuoteInformations.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualFreeShippingAmount);
    assertEquals(new BigDecimal("2.3"), actualHandlingFees);
    assertSame(deliveryAddress, actualDeliveryAddress);
    assertSame(selectedShippingOption, actualSelectedShippingOption);
    assertSame(currentShippingModule, actualCurrentShippingModule);
    assertSame(freeShippingAmount, actualFreeShippingAmount);
    assertSame(handlingFees, actualHandlingFees);
    assertSame(shippingOptions, actualShippingOptions);
    assertSame(warnings, actualWarnings);
    assertSame(quoteInformations, actualQuoteInformations);
  }
}
