package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.WeightUnit;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantStoreEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link MerchantStoreEntity}
   *   <li>{@link MerchantStoreEntity#setCode(String)}
   *   <li>{@link MerchantStoreEntity#setCurrency(String)}
   *   <li>{@link MerchantStoreEntity#setCurrencyFormatNational(boolean)}
   *   <li>{@link MerchantStoreEntity#setDefaultLanguage(String)}
   *   <li>{@link MerchantStoreEntity#setDimension(MeasureUnit)}
   *   <li>{@link MerchantStoreEntity#setEmail(String)}
   *   <li>{@link MerchantStoreEntity#setId(int)}
   *   <li>{@link MerchantStoreEntity#setInBusinessSince(String)}
   *   <li>{@link MerchantStoreEntity#setName(String)}
   *   <li>{@link MerchantStoreEntity#setPhone(String)}
   *   <li>{@link MerchantStoreEntity#setRetailer(boolean)}
   *   <li>{@link MerchantStoreEntity#setTemplate(String)}
   *   <li>{@link MerchantStoreEntity#setUseCache(boolean)}
   *   <li>{@link MerchantStoreEntity#setWeight(WeightUnit)}
   *   <li>{@link MerchantStoreEntity#getCode()}
   *   <li>{@link MerchantStoreEntity#getCurrency()}
   *   <li>{@link MerchantStoreEntity#getDefaultLanguage()}
   *   <li>{@link MerchantStoreEntity#getDimension()}
   *   <li>{@link MerchantStoreEntity#getEmail()}
   *   <li>{@link MerchantStoreEntity#getId()}
   *   <li>{@link MerchantStoreEntity#getInBusinessSince()}
   *   <li>{@link MerchantStoreEntity#getName()}
   *   <li>{@link MerchantStoreEntity#getPhone()}
   *   <li>{@link MerchantStoreEntity#getTemplate()}
   *   <li>{@link MerchantStoreEntity#getWeight()}
   *   <li>{@link MerchantStoreEntity#isCurrencyFormatNational()}
   *   <li>{@link MerchantStoreEntity#isRetailer()}
   *   <li>{@link MerchantStoreEntity#isUseCache()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreEntity.<init>()",
    "String MerchantStoreEntity.getCode()",
    "String MerchantStoreEntity.getCurrency()",
    "String MerchantStoreEntity.getDefaultLanguage()",
    "MeasureUnit MerchantStoreEntity.getDimension()",
    "String MerchantStoreEntity.getEmail()",
    "int MerchantStoreEntity.getId()",
    "String MerchantStoreEntity.getInBusinessSince()",
    "String MerchantStoreEntity.getName()",
    "String MerchantStoreEntity.getPhone()",
    "String MerchantStoreEntity.getTemplate()",
    "WeightUnit MerchantStoreEntity.getWeight()",
    "boolean MerchantStoreEntity.isCurrencyFormatNational()",
    "boolean MerchantStoreEntity.isRetailer()",
    "boolean MerchantStoreEntity.isUseCache()",
    "void MerchantStoreEntity.setCode(String)",
    "void MerchantStoreEntity.setCurrency(String)",
    "void MerchantStoreEntity.setCurrencyFormatNational(boolean)",
    "void MerchantStoreEntity.setDefaultLanguage(String)",
    "void MerchantStoreEntity.setDimension(MeasureUnit)",
    "void MerchantStoreEntity.setEmail(String)",
    "void MerchantStoreEntity.setId(int)",
    "void MerchantStoreEntity.setInBusinessSince(String)",
    "void MerchantStoreEntity.setName(String)",
    "void MerchantStoreEntity.setPhone(String)",
    "void MerchantStoreEntity.setRetailer(boolean)",
    "void MerchantStoreEntity.setTemplate(String)",
    "void MerchantStoreEntity.setUseCache(boolean)",
    "void MerchantStoreEntity.setWeight(WeightUnit)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    MerchantStoreEntity actualMerchantStoreEntity = new MerchantStoreEntity();
    actualMerchantStoreEntity.setCode("Code");
    actualMerchantStoreEntity.setCurrency("GBP");
    actualMerchantStoreEntity.setCurrencyFormatNational(true);
    actualMerchantStoreEntity.setDefaultLanguage("en");
    actualMerchantStoreEntity.setDimension(MeasureUnit.CM);
    actualMerchantStoreEntity.setEmail("jane.doe@example.org");
    actualMerchantStoreEntity.setId(1);
    actualMerchantStoreEntity.setInBusinessSince("In Business Since");
    actualMerchantStoreEntity.setName("Name");
    actualMerchantStoreEntity.setPhone("6625550144");
    actualMerchantStoreEntity.setRetailer(true);
    actualMerchantStoreEntity.setTemplate("Template");
    actualMerchantStoreEntity.setUseCache(true);
    actualMerchantStoreEntity.setWeight(WeightUnit.LB);
    String actualCode = actualMerchantStoreEntity.getCode();
    String actualCurrency = actualMerchantStoreEntity.getCurrency();
    String actualDefaultLanguage = actualMerchantStoreEntity.getDefaultLanguage();
    MeasureUnit actualDimension = actualMerchantStoreEntity.getDimension();
    String actualEmail = actualMerchantStoreEntity.getEmail();
    int actualId = actualMerchantStoreEntity.getId();
    String actualInBusinessSince = actualMerchantStoreEntity.getInBusinessSince();
    String actualName = actualMerchantStoreEntity.getName();
    String actualPhone = actualMerchantStoreEntity.getPhone();
    String actualTemplate = actualMerchantStoreEntity.getTemplate();
    WeightUnit actualWeight = actualMerchantStoreEntity.getWeight();
    boolean actualIsCurrencyFormatNationalResult =
        actualMerchantStoreEntity.isCurrencyFormatNational();
    boolean actualIsRetailerResult = actualMerchantStoreEntity.isRetailer();

    // Assert
    assertEquals("6625550144", actualPhone);
    assertEquals("Code", actualCode);
    assertEquals("GBP", actualCurrency);
    assertEquals("In Business Since", actualInBusinessSince);
    assertEquals("Name", actualName);
    assertEquals("Template", actualTemplate);
    assertEquals("en", actualDefaultLanguage);
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(1, actualId);
    assertEquals(MeasureUnit.CM, actualDimension);
    assertEquals(WeightUnit.LB, actualWeight);
    assertTrue(actualIsCurrencyFormatNationalResult);
    assertTrue(actualIsRetailerResult);
    assertTrue(actualMerchantStoreEntity.isUseCache());
  }
}
