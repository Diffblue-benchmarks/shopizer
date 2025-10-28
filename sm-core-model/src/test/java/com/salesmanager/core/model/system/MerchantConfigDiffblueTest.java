package com.salesmanager.core.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantConfigDiffblueTest {
  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code displayCustomerSection} is {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenHashMapDisplayCustomerSectionIs42() {
    // Arrange
    HashMap<String, String> defaultSearchConfigPath = new HashMap<>();
    defaultSearchConfigPath.put("displayCustomerSection", "42");

    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(null);
    merchantConfig.setDefaultSearchConfigPath(defaultSearchConfigPath);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"defaultSearchConfigPath"
            + "\":{\"displayCustomerSection\":\"42\"},\"displayCustomerSection\":false,\"displayAddToCartOnFeaturedItems\""
            + ":false,\"displayPagesMenu\":true,\"testMode\":false,\"displayStoreAddress\":false,\"displaySearchBox\":true,"
            + "\"debugMode\":false}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code displayCustomerSection} is empty string.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenHashMapDisplayCustomerSectionIsEmptyString() {
    // Arrange
    HashMap<String, String> defaultSearchConfigPath = new HashMap<>();
    defaultSearchConfigPath.put("displayCustomerSection", "");

    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(null);
    merchantConfig.setDefaultSearchConfigPath(defaultSearchConfigPath);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"defaultSearchConfigPath"
            + "\":{},\"displayCustomerSection\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,"
            + "\"testMode\":false,\"displayStoreAddress\":false,\"displaySearchBox\":true,\"debugMode\":false}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code displayCustomerSection} is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenHashMapDisplayCustomerSectionIsNull() {
    // Arrange
    HashMap<String, Boolean> useDefaultSearchConfig = new HashMap<>();
    useDefaultSearchConfig.put("displayCustomerSection", null);

    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(useDefaultSearchConfig);
    merchantConfig.setDefaultSearchConfigPath(null);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"displayCustomerSection"
            + "\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,\"testMode\":false,\"displayStoreAddress"
            + "\":false,\"displaySearchBox\":true,\"debugMode\":false,\"useDefaultSearchConfig\":{}}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code displayCustomerSection} is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenHashMapDisplayCustomerSectionIsNull2() {
    // Arrange
    HashMap<String, String> defaultSearchConfigPath = new HashMap<>();
    defaultSearchConfigPath.put("displayCustomerSection", null);

    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(null);
    merchantConfig.setDefaultSearchConfigPath(defaultSearchConfigPath);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"defaultSearchConfigPath"
            + "\":{},\"displayCustomerSection\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,"
            + "\"testMode\":false,\"displayStoreAddress\":false,\"displaySearchBox\":true,\"debugMode\":false}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code displayCustomerSection} is {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenHashMapDisplayCustomerSectionIsTrue() {
    // Arrange
    HashMap<String, Boolean> useDefaultSearchConfig = new HashMap<>();
    useDefaultSearchConfig.put("displayCustomerSection", true);

    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(useDefaultSearchConfig);
    merchantConfig.setDefaultSearchConfigPath(null);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"displayCustomerSection"
            + "\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,\"testMode\":false,\"displayStoreAddress"
            + "\":false,\"displaySearchBox\":true,\"debugMode\":false,\"useDefaultSearchConfig\":{\"displayCustomerSection\""
            + ":true}}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link MerchantConfig} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenMerchantConfig() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"defaultSearchConfigPath"
            + "\":{},\"displayCustomerSection\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,"
            + "\"testMode\":false,\"displayStoreAddress\":false,\"displaySearchBox\":true,\"debugMode\":false,\"useDefaultSe"
            + "archConfig\":{}}",
        new MerchantConfig().toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link MerchantConfig} (default constructor) UseDefaultSearchConfig is {@link
   *       HashMap#HashMap()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenMerchantConfigUseDefaultSearchConfigIsHashMap() {
    // Arrange
    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(new HashMap<>());
    merchantConfig.setDefaultSearchConfigPath(null);

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"displayCustomerSection"
            + "\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,\"testMode\":false,\"displayStoreAddress"
            + "\":false,\"displaySearchBox\":true,\"debugMode\":false,\"useDefaultSearchConfig\":{}}",
        merchantConfig.toJSONString());
  }

  /**
   * Test {@link MerchantConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link MerchantConfig} (default constructor) UseDefaultSearchConfig is {@code
   *       null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String MerchantConfig.toJSONString()"})
  public void testToJSONString_givenMerchantConfigUseDefaultSearchConfigIsNull() {
    // Arrange
    MerchantConfig merchantConfig = new MerchantConfig();
    merchantConfig.setUseDefaultSearchConfig(null);
    merchantConfig.setDefaultSearchConfigPath(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"allowPurchaseItems\":true,\"displayContactUs\":false,\"displayCustomerAgreement\":false,\"defaultSearchConfigPath"
            + "\":{},\"displayCustomerSection\":false,\"displayAddToCartOnFeaturedItems\":false,\"displayPagesMenu\":true,"
            + "\"testMode\":false,\"displayStoreAddress\":false,\"displaySearchBox\":true,\"debugMode\":false}",
        merchantConfig.toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link MerchantConfig}
   *   <li>{@link MerchantConfig#setAllowPurchaseItems(boolean)}
   *   <li>{@link MerchantConfig#setDebugMode(boolean)}
   *   <li>{@link MerchantConfig#setDefaultSearchConfigPath(Map)}
   *   <li>{@link MerchantConfig#setDisplayAddToCartOnFeaturedItems(boolean)}
   *   <li>{@link MerchantConfig#setDisplayContactUs(boolean)}
   *   <li>{@link MerchantConfig#setDisplayCustomerAgreement(boolean)}
   *   <li>{@link MerchantConfig#setDisplayCustomerSection(boolean)}
   *   <li>{@link MerchantConfig#setDisplayPagesMenu(boolean)}
   *   <li>{@link MerchantConfig#setDisplaySearchBox(boolean)}
   *   <li>{@link MerchantConfig#setDisplayStoreAddress(boolean)}
   *   <li>{@link MerchantConfig#setTestMode(boolean)}
   *   <li>{@link MerchantConfig#setUseDefaultSearchConfig(Map)}
   *   <li>{@link MerchantConfig#getDefaultSearchConfigPath()}
   *   <li>{@link MerchantConfig#getUseDefaultSearchConfig()}
   *   <li>{@link MerchantConfig#isAllowPurchaseItems()}
   *   <li>{@link MerchantConfig#isDebugMode()}
   *   <li>{@link MerchantConfig#isDisplayAddToCartOnFeaturedItems()}
   *   <li>{@link MerchantConfig#isDisplayContactUs()}
   *   <li>{@link MerchantConfig#isDisplayCustomerAgreement()}
   *   <li>{@link MerchantConfig#isDisplayCustomerSection()}
   *   <li>{@link MerchantConfig#isDisplayPagesMenu()}
   *   <li>{@link MerchantConfig#isDisplaySearchBox()}
   *   <li>{@link MerchantConfig#isDisplayStoreAddress()}
   *   <li>{@link MerchantConfig#isTestMode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantConfig.<init>()",
    "Map MerchantConfig.getDefaultSearchConfigPath()",
    "Map MerchantConfig.getUseDefaultSearchConfig()",
    "boolean MerchantConfig.isAllowPurchaseItems()",
    "boolean MerchantConfig.isDebugMode()",
    "boolean MerchantConfig.isDisplayAddToCartOnFeaturedItems()",
    "boolean MerchantConfig.isDisplayContactUs()",
    "boolean MerchantConfig.isDisplayCustomerAgreement()",
    "boolean MerchantConfig.isDisplayCustomerSection()",
    "boolean MerchantConfig.isDisplayPagesMenu()",
    "boolean MerchantConfig.isDisplaySearchBox()",
    "boolean MerchantConfig.isDisplayStoreAddress()",
    "boolean MerchantConfig.isTestMode()",
    "void MerchantConfig.setAllowPurchaseItems(boolean)",
    "void MerchantConfig.setDebugMode(boolean)",
    "void MerchantConfig.setDefaultSearchConfigPath(Map)",
    "void MerchantConfig.setDisplayAddToCartOnFeaturedItems(boolean)",
    "void MerchantConfig.setDisplayContactUs(boolean)",
    "void MerchantConfig.setDisplayCustomerAgreement(boolean)",
    "void MerchantConfig.setDisplayCustomerSection(boolean)",
    "void MerchantConfig.setDisplayPagesMenu(boolean)",
    "void MerchantConfig.setDisplaySearchBox(boolean)",
    "void MerchantConfig.setDisplayStoreAddress(boolean)",
    "void MerchantConfig.setTestMode(boolean)",
    "void MerchantConfig.setUseDefaultSearchConfig(Map)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    MerchantConfig actualMerchantConfig = new MerchantConfig();
    actualMerchantConfig.setAllowPurchaseItems(true);
    actualMerchantConfig.setDebugMode(true);
    HashMap<String, String> defaultSearchConfigPath = new HashMap<>();
    actualMerchantConfig.setDefaultSearchConfigPath(defaultSearchConfigPath);
    actualMerchantConfig.setDisplayAddToCartOnFeaturedItems(true);
    actualMerchantConfig.setDisplayContactUs(true);
    actualMerchantConfig.setDisplayCustomerAgreement(true);
    actualMerchantConfig.setDisplayCustomerSection(true);
    actualMerchantConfig.setDisplayPagesMenu(true);
    actualMerchantConfig.setDisplaySearchBox(true);
    actualMerchantConfig.setDisplayStoreAddress(true);
    actualMerchantConfig.setTestMode(true);
    HashMap<String, Boolean> useDefaultSearchConfig = new HashMap<>();
    actualMerchantConfig.setUseDefaultSearchConfig(useDefaultSearchConfig);
    Map<String, String> actualDefaultSearchConfigPath =
        actualMerchantConfig.getDefaultSearchConfigPath();
    Map<String, Boolean> actualUseDefaultSearchConfig =
        actualMerchantConfig.getUseDefaultSearchConfig();
    boolean actualIsAllowPurchaseItemsResult = actualMerchantConfig.isAllowPurchaseItems();
    boolean actualIsDebugModeResult = actualMerchantConfig.isDebugMode();
    boolean actualIsDisplayAddToCartOnFeaturedItemsResult =
        actualMerchantConfig.isDisplayAddToCartOnFeaturedItems();
    boolean actualIsDisplayContactUsResult = actualMerchantConfig.isDisplayContactUs();
    boolean actualIsDisplayCustomerAgreementResult =
        actualMerchantConfig.isDisplayCustomerAgreement();
    boolean actualIsDisplayCustomerSectionResult = actualMerchantConfig.isDisplayCustomerSection();
    boolean actualIsDisplayPagesMenuResult = actualMerchantConfig.isDisplayPagesMenu();
    boolean actualIsDisplaySearchBoxResult = actualMerchantConfig.isDisplaySearchBox();
    boolean actualIsDisplayStoreAddressResult = actualMerchantConfig.isDisplayStoreAddress();

    // Assert
    assertTrue(actualIsAllowPurchaseItemsResult);
    assertTrue(actualIsDebugModeResult);
    assertTrue(actualIsDisplayAddToCartOnFeaturedItemsResult);
    assertTrue(actualIsDisplayContactUsResult);
    assertTrue(actualIsDisplayCustomerAgreementResult);
    assertTrue(actualIsDisplayCustomerSectionResult);
    assertTrue(actualIsDisplayPagesMenuResult);
    assertTrue(actualIsDisplaySearchBoxResult);
    assertTrue(actualIsDisplayStoreAddressResult);
    assertTrue(actualMerchantConfig.isTestMode());
    assertTrue(actualDefaultSearchConfigPath.isEmpty());
    assertTrue(actualUseDefaultSearchConfig.isEmpty());
    assertSame(defaultSearchConfigPath, actualDefaultSearchConfigPath);
    assertSame(useDefaultSearchConfig, actualUseDefaultSearchConfig);
  }
}
