package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.references.PersistableAddress;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableMerchantStoreDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableMerchantStore}
   *   <li>{@link PersistableMerchantStore#setAddress(PersistableAddress)}
   *   <li>{@link PersistableMerchantStore#setRetailerStore(String)}
   *   <li>{@link PersistableMerchantStore#setSupportedLanguages(List)}
   *   <li>{@link PersistableMerchantStore#getAddress()}
   *   <li>{@link PersistableMerchantStore#getRetailerStore()}
   *   <li>{@link PersistableMerchantStore#getSupportedLanguages()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableMerchantStore.<init>()",
    "PersistableAddress PersistableMerchantStore.getAddress()",
    "String PersistableMerchantStore.getRetailerStore()",
    "List PersistableMerchantStore.getSupportedLanguages()",
    "void PersistableMerchantStore.setAddress(PersistableAddress)",
    "void PersistableMerchantStore.setRetailerStore(String)",
    "void PersistableMerchantStore.setSupportedLanguages(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableMerchantStore actualPersistableMerchantStore = new PersistableMerchantStore();
    PersistableAddress address = new PersistableAddress();
    actualPersistableMerchantStore.setAddress(address);
    actualPersistableMerchantStore.setRetailerStore("Retailer Store");
    ArrayList<String> supportedLanguages = new ArrayList<>();
    actualPersistableMerchantStore.setSupportedLanguages(supportedLanguages);
    PersistableAddress actualAddress = actualPersistableMerchantStore.getAddress();
    String actualRetailerStore = actualPersistableMerchantStore.getRetailerStore();
    List<String> actualSupportedLanguages = actualPersistableMerchantStore.getSupportedLanguages();

    // Assert
    assertEquals("Retailer Store", actualRetailerStore);
    assertNull(actualPersistableMerchantStore.getDimension());
    assertNull(actualPersistableMerchantStore.getWeight());
    assertNull(actualPersistableMerchantStore.getCode());
    assertNull(actualPersistableMerchantStore.getCurrency());
    assertNull(actualPersistableMerchantStore.getDefaultLanguage());
    assertNull(actualPersistableMerchantStore.getEmail());
    assertNull(actualPersistableMerchantStore.getInBusinessSince());
    assertNull(actualPersistableMerchantStore.getName());
    assertNull(actualPersistableMerchantStore.getPhone());
    assertNull(actualPersistableMerchantStore.getTemplate());
    assertEquals(0, actualPersistableMerchantStore.getId());
    assertFalse(actualPersistableMerchantStore.isCurrencyFormatNational());
    assertFalse(actualPersistableMerchantStore.isRetailer());
    assertFalse(actualPersistableMerchantStore.isUseCache());
    assertTrue(actualSupportedLanguages.isEmpty());
    assertSame(address, actualAddress);
    assertSame(supportedLanguages, actualSupportedLanguages);
  }
}
