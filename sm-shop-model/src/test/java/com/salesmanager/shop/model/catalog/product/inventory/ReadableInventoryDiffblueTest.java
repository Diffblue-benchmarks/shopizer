package com.salesmanager.shop.model.catalog.product.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableInventoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableInventory}
   *   <li>{@link ReadableInventory#setCreationDate(String)}
   *   <li>{@link ReadableInventory#setPrice(String)}
   *   <li>{@link ReadableInventory#setPrices(List)}
   *   <li>{@link ReadableInventory#setSku(String)}
   *   <li>{@link ReadableInventory#setStore(ReadableMerchantStore)}
   *   <li>{@link ReadableInventory#getCreationDate()}
   *   <li>{@link ReadableInventory#getPrice()}
   *   <li>{@link ReadableInventory#getPrices()}
   *   <li>{@link ReadableInventory#getSku()}
   *   <li>{@link ReadableInventory#getStore()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableInventory.<init>()",
    "String ReadableInventory.getCreationDate()",
    "String ReadableInventory.getPrice()",
    "List ReadableInventory.getPrices()",
    "String ReadableInventory.getSku()",
    "ReadableMerchantStore ReadableInventory.getStore()",
    "void ReadableInventory.setCreationDate(String)",
    "void ReadableInventory.setPrice(String)",
    "void ReadableInventory.setPrices(List)",
    "void ReadableInventory.setSku(String)",
    "void ReadableInventory.setStore(ReadableMerchantStore)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableInventory actualReadableInventory = new ReadableInventory();
    actualReadableInventory.setCreationDate("2020-03-01");
    actualReadableInventory.setPrice("Price");
    ArrayList<ReadableProductPrice> prices = new ArrayList<>();
    actualReadableInventory.setPrices(prices);
    actualReadableInventory.setSku("Sku");
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");
    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");
    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");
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
    parent2.setLogo(logo3);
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
    parent3.setLogo(logo2);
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
    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);
    actualReadableInventory.setStore(store);
    String actualCreationDate = actualReadableInventory.getCreationDate();
    String actualPrice = actualReadableInventory.getPrice();
    List<ReadableProductPrice> actualPrices = actualReadableInventory.getPrices();
    String actualSku = actualReadableInventory.getSku();
    ReadableMerchantStore actualStore = actualReadableInventory.getStore();

    // Assert
    assertEquals("2020-03-01", actualCreationDate);
    assertEquals("Price", actualPrice);
    assertEquals("Sku", actualSku);
    assertNull(actualReadableInventory.getDateAvailable());
    assertNull(actualReadableInventory.getOwner());
    assertNull(actualReadableInventory.getRegion());
    assertNull(actualReadableInventory.getRegionVariant());
    assertEquals(0, actualReadableInventory.getProductQuantityOrderMax());
    assertEquals(0, actualReadableInventory.getProductQuantityOrderMin());
    assertEquals(0, actualReadableInventory.getQuantity());
    assertEquals(0L, actualReadableInventory.getId().longValue());
    assertFalse(actualReadableInventory.isAvailable());
    assertTrue(actualPrices.isEmpty());
    assertSame(store, actualStore);
    assertSame(prices, actualPrices);
  }
}
