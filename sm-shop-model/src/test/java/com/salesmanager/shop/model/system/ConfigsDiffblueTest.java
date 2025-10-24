package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConfigsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Configs}
   *   <li>{@link Configs#setAllowOnlinePurchase(boolean)}
   *   <li>{@link Configs#setDisplayAddToCartOnFeaturedItems(boolean)}
   *   <li>{@link Configs#setDisplayContactUs(boolean)}
   *   <li>{@link Configs#setDisplayCustomerAgreement(boolean)}
   *   <li>{@link Configs#setDisplayCustomerSection(boolean)}
   *   <li>{@link Configs#setDisplayPagesMenu(boolean)}
   *   <li>{@link Configs#setDisplaySearchBox(boolean)}
   *   <li>{@link Configs#setDisplayShipping(boolean)}
   *   <li>{@link Configs#setFacebook(String)}
   *   <li>{@link Configs#setGa(String)}
   *   <li>{@link Configs#setInstagram(String)}
   *   <li>{@link Configs#setPinterest(String)}
   *   <li>{@link Configs#getFacebook()}
   *   <li>{@link Configs#getGa()}
   *   <li>{@link Configs#getInstagram()}
   *   <li>{@link Configs#getPinterest()}
   *   <li>{@link Configs#isAllowOnlinePurchase()}
   *   <li>{@link Configs#isDisplayAddToCartOnFeaturedItems()}
   *   <li>{@link Configs#isDisplayContactUs()}
   *   <li>{@link Configs#isDisplayCustomerAgreement()}
   *   <li>{@link Configs#isDisplayCustomerSection()}
   *   <li>{@link Configs#isDisplayPagesMenu()}
   *   <li>{@link Configs#isDisplaySearchBox()}
   *   <li>{@link Configs#isDisplayShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Configs.<init>()",
    "String Configs.getFacebook()",
    "String Configs.getGa()",
    "String Configs.getInstagram()",
    "String Configs.getPinterest()",
    "boolean Configs.isAllowOnlinePurchase()",
    "boolean Configs.isDisplayAddToCartOnFeaturedItems()",
    "boolean Configs.isDisplayContactUs()",
    "boolean Configs.isDisplayCustomerAgreement()",
    "boolean Configs.isDisplayCustomerSection()",
    "boolean Configs.isDisplayPagesMenu()",
    "boolean Configs.isDisplaySearchBox()",
    "boolean Configs.isDisplayShipping()",
    "void Configs.setAllowOnlinePurchase(boolean)",
    "void Configs.setDisplayAddToCartOnFeaturedItems(boolean)",
    "void Configs.setDisplayContactUs(boolean)",
    "void Configs.setDisplayCustomerAgreement(boolean)",
    "void Configs.setDisplayCustomerSection(boolean)",
    "void Configs.setDisplayPagesMenu(boolean)",
    "void Configs.setDisplaySearchBox(boolean)",
    "void Configs.setDisplayShipping(boolean)",
    "void Configs.setFacebook(String)",
    "void Configs.setGa(String)",
    "void Configs.setInstagram(String)",
    "void Configs.setPinterest(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Configs actualConfigs = new Configs();
    actualConfigs.setAllowOnlinePurchase(true);
    actualConfigs.setDisplayAddToCartOnFeaturedItems(true);
    actualConfigs.setDisplayContactUs(true);
    actualConfigs.setDisplayCustomerAgreement(true);
    actualConfigs.setDisplayCustomerSection(true);
    actualConfigs.setDisplayPagesMenu(true);
    actualConfigs.setDisplaySearchBox(true);
    actualConfigs.setDisplayShipping(true);
    actualConfigs.setFacebook("Facebook");
    actualConfigs.setGa("Ga");
    actualConfigs.setInstagram("Instagram");
    actualConfigs.setPinterest("Pinterest");
    String actualFacebook = actualConfigs.getFacebook();
    String actualGa = actualConfigs.getGa();
    String actualInstagram = actualConfigs.getInstagram();
    String actualPinterest = actualConfigs.getPinterest();
    boolean actualIsAllowOnlinePurchaseResult = actualConfigs.isAllowOnlinePurchase();
    boolean actualIsDisplayAddToCartOnFeaturedItemsResult =
        actualConfigs.isDisplayAddToCartOnFeaturedItems();
    boolean actualIsDisplayContactUsResult = actualConfigs.isDisplayContactUs();
    boolean actualIsDisplayCustomerAgreementResult = actualConfigs.isDisplayCustomerAgreement();
    boolean actualIsDisplayCustomerSectionResult = actualConfigs.isDisplayCustomerSection();
    boolean actualIsDisplayPagesMenuResult = actualConfigs.isDisplayPagesMenu();
    boolean actualIsDisplaySearchBoxResult = actualConfigs.isDisplaySearchBox();

    // Assert
    assertEquals("Facebook", actualFacebook);
    assertEquals("Ga", actualGa);
    assertEquals("Instagram", actualInstagram);
    assertEquals("Pinterest", actualPinterest);
    assertTrue(actualIsAllowOnlinePurchaseResult);
    assertTrue(actualIsDisplayAddToCartOnFeaturedItemsResult);
    assertTrue(actualIsDisplayContactUsResult);
    assertTrue(actualIsDisplayCustomerAgreementResult);
    assertTrue(actualIsDisplayCustomerSectionResult);
    assertTrue(actualIsDisplayPagesMenuResult);
    assertTrue(actualIsDisplaySearchBoxResult);
    assertTrue(actualConfigs.isDisplayShipping());
  }
}
