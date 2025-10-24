package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingConfigurationDiffblueTest {
  /**
   * Test {@link ShippingConfiguration#setShippingOptionPriceType(ShippingOptionPriceType)}.
   *
   * <p>Method under test: {@link
   * ShippingConfiguration#setShippingOptionPriceType(ShippingOptionPriceType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfiguration.setShippingOptionPriceType(ShippingOptionPriceType)"
  })
  public void testSetShippingOptionPriceType() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShippingOptionPriceType(ShippingOptionPriceType.LEAST);

    // Assert
    assertEquals("LEAST", shippingConfiguration.getShipOptionPriceType());
    assertEquals(ShippingOptionPriceType.LEAST, shippingConfiguration.getShippingOptionPriceType());
  }

  /**
   * Test {@link ShippingConfiguration#setShippingBasisType(ShippingBasisType)}.
   *
   * <p>Method under test: {@link ShippingConfiguration#setShippingBasisType(ShippingBasisType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShippingBasisType(ShippingBasisType)"})
  public void testSetShippingBasisType() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShippingBasisType(ShippingBasisType.BILLING);

    // Assert
    assertEquals("BILLING", shippingConfiguration.getShipBaseType());
    assertEquals(ShippingBasisType.BILLING, shippingConfiguration.getShippingBasisType());
  }

  /**
   * Test {@link ShippingConfiguration#setShippingType(ShippingType)}.
   *
   * <p>Method under test: {@link ShippingConfiguration#setShippingType(ShippingType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShippingType(ShippingType)"})
  public void testSetShippingType() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShippingType(ShippingType.NATIONAL);

    // Assert
    assertEquals("NATIONAL", shippingConfiguration.getShipType());
  }

  /**
   * Test {@link ShippingConfiguration#setShippingPackageType(ShippingPackageType)}.
   *
   * <p>Method under test: {@link ShippingConfiguration#setShippingPackageType(ShippingPackageType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShippingPackageType(ShippingPackageType)"})
  public void testSetShippingPackageType() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShippingPackageType(ShippingPackageType.ITEM);

    // Assert
    assertEquals("ITEM", shippingConfiguration.getShipPackageType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipType is {@code
   *       INTERNATIONAL}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipType(String)"})
  public void testSetShipType_thenShippingConfigurationShipTypeIsInternational() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipType("INTERNATIONAL");

    // Assert
    assertEquals("INTERNATIONAL", shippingConfiguration.getShipType());
    assertEquals(ShippingType.INTERNATIONAL, shippingConfiguration.getShippingType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipType(String)}.
   *
   * <ul>
   *   <li>When {@code Ship Type}.
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipType is {@code NATIONAL}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipType(String)"})
  public void testSetShipType_whenShipType_thenShippingConfigurationShipTypeIsNational() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipType("Ship Type");

    // Assert
    assertEquals("NATIONAL", shippingConfiguration.getShipType());
    assertEquals(ShippingType.NATIONAL, shippingConfiguration.getShippingType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipOptionPriceType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipOptionPriceType is {@code
   *       ALL}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipOptionPriceType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipOptionPriceType(String)"})
  public void testSetShipOptionPriceType_thenShippingConfigurationShipOptionPriceTypeIsAll() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipOptionPriceType("Ship Option Price Type");

    // Assert that nothing has changed
    assertEquals("ALL", shippingConfiguration.getShipOptionPriceType());
    assertEquals(ShippingOptionPriceType.ALL, shippingConfiguration.getShippingOptionPriceType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipOptionPriceType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipOptionPriceType is {@code
   *       HIGHEST}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipOptionPriceType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipOptionPriceType(String)"})
  public void testSetShipOptionPriceType_thenShippingConfigurationShipOptionPriceTypeIsHighest() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipOptionPriceType("HIGHEST");

    // Assert
    assertEquals("HIGHEST", shippingConfiguration.getShipOptionPriceType());
    assertEquals(
        ShippingOptionPriceType.HIGHEST, shippingConfiguration.getShippingOptionPriceType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipOptionPriceType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipOptionPriceType is {@code
   *       LEAST}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipOptionPriceType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipOptionPriceType(String)"})
  public void testSetShipOptionPriceType_thenShippingConfigurationShipOptionPriceTypeIsLeast() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipOptionPriceType("LEAST");

    // Assert
    assertEquals("LEAST", shippingConfiguration.getShipOptionPriceType());
    assertEquals(ShippingOptionPriceType.LEAST, shippingConfiguration.getShippingOptionPriceType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipBaseType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipBaseType is {@code
   *       SHIPPING}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipBaseType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipBaseType(String)"})
  public void testSetShipBaseType_thenShippingConfigurationShipBaseTypeIsShipping() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipBaseType("Ship Base Type");

    // Assert
    assertEquals("SHIPPING", shippingConfiguration.getShipBaseType());
    assertEquals(ShippingBasisType.SHIPPING, shippingConfiguration.getShippingBasisType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipBaseType(String)}.
   *
   * <ul>
   *   <li>When {@code BILLING}.
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipBaseType is {@code BILLING}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipBaseType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipBaseType(String)"})
  public void testSetShipBaseType_whenBilling_thenShippingConfigurationShipBaseTypeIsBilling() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipBaseType("BILLING");

    // Assert
    assertEquals("BILLING", shippingConfiguration.getShipBaseType());
    assertEquals(ShippingBasisType.BILLING, shippingConfiguration.getShippingBasisType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipPackageType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipPackageType is {@code ITEM}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipPackageType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipPackageType(String)"})
  public void testSetShipPackageType_thenShippingConfigurationShipPackageTypeIsItem() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipPackageType("java.text");

    // Assert
    assertEquals("ITEM", shippingConfiguration.getShipPackageType());
    assertEquals(ShippingPackageType.ITEM, shippingConfiguration.getShippingPackageType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipPackageType(String)}.
   *
   * <ul>
   *   <li>When {@code BOX}.
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipPackageType is {@code BOX}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipPackageType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipPackageType(String)"})
  public void testSetShipPackageType_whenBox_thenShippingConfigurationShipPackageTypeIsBox() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipPackageType("BOX");

    // Assert
    assertEquals("BOX", shippingConfiguration.getShipPackageType());
    assertEquals(ShippingPackageType.BOX, shippingConfiguration.getShippingPackageType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipDescription(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipDescription is {@code
   *       LONG_DESCRIPTION}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipDescription(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipDescription(String)"})
  public void testSetShipDescription_thenShippingConfigurationShipDescriptionIsLongDescription() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipDescription("LONG_DESCRIPTION");

    // Assert
    assertEquals("LONG_DESCRIPTION", shippingConfiguration.getShipDescription());
    assertEquals(
        ShippingDescription.LONG_DESCRIPTION, shippingConfiguration.getShippingDescription());
  }

  /**
   * Test {@link ShippingConfiguration#setShipDescription(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipDescription is {@code Ship
   *       Description}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipDescription(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipDescription(String)"})
  public void testSetShipDescription_thenShippingConfigurationShipDescriptionIsShipDescription() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipDescription("Ship Description");

    // Assert
    assertEquals("Ship Description", shippingConfiguration.getShipDescription());
    assertEquals(
        ShippingDescription.SHORT_DESCRIPTION, shippingConfiguration.getShippingDescription());
  }

  /**
   * Test {@link ShippingConfiguration#setShipFreeType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipFreeType is {@code
   *       INTERNATIONAL}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipFreeType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipFreeType(String)"})
  public void testSetShipFreeType_thenShippingConfigurationShipFreeTypeIsInternational() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipFreeType("INTERNATIONAL");

    // Assert
    assertEquals("INTERNATIONAL", shippingConfiguration.getShipFreeType());
    assertEquals(ShippingType.INTERNATIONAL, shippingConfiguration.getFreeShippingType());
  }

  /**
   * Test {@link ShippingConfiguration#setShipFreeType(String)}.
   *
   * <ul>
   *   <li>Then {@link ShippingConfiguration} (default constructor) ShipFreeType is {@code Ship Free
   *       Type}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#setShipFreeType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.setShipFreeType(String)"})
  public void testSetShipFreeType_thenShippingConfigurationShipFreeTypeIsShipFreeType() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setShipFreeType("Ship Free Type");

    // Assert
    assertEquals("Ship Free Type", shippingConfiguration.getShipFreeType());
    assertEquals(ShippingType.NATIONAL, shippingConfiguration.getFreeShippingType());
  }

  /**
   * Test {@link ShippingConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) ShipPackageType is {@code ITEM}.
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ShippingConfiguration.toJSONString()"})
  public void testToJSONString_givenPackageShipPackageTypeIsItem_thenReturnAString() {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("Code");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    ArrayList<Package> packages = new ArrayList<>();
    packages.add(resultPackage);

    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();
    shippingConfiguration.setShipFreeType("foo");
    shippingConfiguration.setPackages(packages);

    // Act and Assert
    assertEquals(
        "{\"boxLength\":0,\"orderTotalFreeShipping\":null,\"shipBaseType\":\"SHIPPING\",\"shipOptionPriceType\":\"ALL\","
            + "\"maxWeight\":0.0,\"boxHeight\":0,\"packages\":[{\"boxLength\":10.0,\"code\":\"Code\",\"shipPackageType\":\"ITEM\","
            + "\"boxWeight\":10.0,\"treshold\":1,\"maxWeight\":10.0,\"boxWidth\":10.0,\"boxHeight\":10.0,\"defaultPackaging\""
            + ":true}],\"shipFreeType\":\"NATIONAL\",\"taxOnShipping\":false,\"shipPackageType\":\"ITEM\",\"freeShippingEnabled"
            + "\":false,\"boxWeight\":0.0,\"shipType\":\"NATIONAL\",\"boxWidth\":0,\"handlingFees\":null,\"shipDescription\":\"SHORT"
            + "_DESCRIPTION\"}",
        shippingConfiguration.toJSONString());
  }

  /**
   * Test {@link ShippingConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link ShippingConfiguration} (default constructor).
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ShippingConfiguration.toJSONString()"})
  public void testToJSONString_givenShippingConfiguration_thenReturnAString() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"boxLength\":0,\"orderTotalFreeShipping\":null,\"shipBaseType\":\"SHIPPING\",\"shipOptionPriceType\":\"ALL\","
            + "\"maxWeight\":0.0,\"boxHeight\":0,\"packages\":[],\"taxOnShipping\":false,\"shipPackageType\":\"ITEM\","
            + "\"freeShippingEnabled\":false,\"boxWeight\":0.0,\"shipType\":\"NATIONAL\",\"boxWidth\":0,\"handlingFees\":null,"
            + "\"shipDescription\":\"SHORT_DESCRIPTION\"}",
        new ShippingConfiguration().toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ShippingConfiguration#setBoxHeight(int)}
   *   <li>{@link ShippingConfiguration#setBoxLength(int)}
   *   <li>{@link ShippingConfiguration#setBoxWeight(double)}
   *   <li>{@link ShippingConfiguration#setBoxWidth(int)}
   *   <li>{@link ShippingConfiguration#setFreeShippingEnabled(boolean)}
   *   <li>{@link ShippingConfiguration#setFreeShippingType(ShippingType)}
   *   <li>{@link ShippingConfiguration#setHandlingFees(BigDecimal)}
   *   <li>{@link ShippingConfiguration#setHandlingFeesText(String)}
   *   <li>{@link ShippingConfiguration#setMaxWeight(double)}
   *   <li>{@link ShippingConfiguration#setOrderTotalFreeShipping(BigDecimal)}
   *   <li>{@link ShippingConfiguration#setOrderTotalFreeShippingText(String)}
   *   <li>{@link ShippingConfiguration#setPackages(List)}
   *   <li>{@link ShippingConfiguration#setShippingDescription(ShippingDescription)}
   *   <li>{@link ShippingConfiguration#setTaxOnShipping(boolean)}
   *   <li>{@link ShippingConfiguration#getBoxHeight()}
   *   <li>{@link ShippingConfiguration#getBoxLength()}
   *   <li>{@link ShippingConfiguration#getBoxWeight()}
   *   <li>{@link ShippingConfiguration#getBoxWidth()}
   *   <li>{@link ShippingConfiguration#getFreeShippingType()}
   *   <li>{@link ShippingConfiguration#getHandlingFees()}
   *   <li>{@link ShippingConfiguration#getHandlingFeesText()}
   *   <li>{@link ShippingConfiguration#getMaxWeight()}
   *   <li>{@link ShippingConfiguration#getOrderTotalFreeShipping()}
   *   <li>{@link ShippingConfiguration#getOrderTotalFreeShippingText()}
   *   <li>{@link ShippingConfiguration#getPackages()}
   *   <li>{@link ShippingConfiguration#getShipBaseType()}
   *   <li>{@link ShippingConfiguration#getShipDescription()}
   *   <li>{@link ShippingConfiguration#getShipFreeType()}
   *   <li>{@link ShippingConfiguration#getShipOptionPriceType()}
   *   <li>{@link ShippingConfiguration#getShipPackageType()}
   *   <li>{@link ShippingConfiguration#getShipType()}
   *   <li>{@link ShippingConfiguration#getShippingBasisType()}
   *   <li>{@link ShippingConfiguration#getShippingDescription()}
   *   <li>{@link ShippingConfiguration#getShippingOptionPriceType()}
   *   <li>{@link ShippingConfiguration#getShippingPackageType()}
   *   <li>{@link ShippingConfiguration#getShippingType()}
   *   <li>{@link ShippingConfiguration#isFreeShippingEnabled()}
   *   <li>{@link ShippingConfiguration#isTaxOnShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "int ShippingConfiguration.getBoxHeight()",
    "int ShippingConfiguration.getBoxLength()",
    "double ShippingConfiguration.getBoxWeight()",
    "int ShippingConfiguration.getBoxWidth()",
    "ShippingType ShippingConfiguration.getFreeShippingType()",
    "BigDecimal ShippingConfiguration.getHandlingFees()",
    "String ShippingConfiguration.getHandlingFeesText()",
    "double ShippingConfiguration.getMaxWeight()",
    "BigDecimal ShippingConfiguration.getOrderTotalFreeShipping()",
    "String ShippingConfiguration.getOrderTotalFreeShippingText()",
    "List ShippingConfiguration.getPackages()",
    "String ShippingConfiguration.getShipBaseType()",
    "String ShippingConfiguration.getShipDescription()",
    "String ShippingConfiguration.getShipFreeType()",
    "String ShippingConfiguration.getShipOptionPriceType()",
    "String ShippingConfiguration.getShipPackageType()",
    "String ShippingConfiguration.getShipType()",
    "ShippingBasisType ShippingConfiguration.getShippingBasisType()",
    "ShippingDescription ShippingConfiguration.getShippingDescription()",
    "ShippingOptionPriceType ShippingConfiguration.getShippingOptionPriceType()",
    "ShippingPackageType ShippingConfiguration.getShippingPackageType()",
    "ShippingType ShippingConfiguration.getShippingType()",
    "boolean ShippingConfiguration.isFreeShippingEnabled()",
    "boolean ShippingConfiguration.isTaxOnShipping()",
    "void ShippingConfiguration.setBoxHeight(int)",
    "void ShippingConfiguration.setBoxLength(int)",
    "void ShippingConfiguration.setBoxWeight(double)",
    "void ShippingConfiguration.setBoxWidth(int)",
    "void ShippingConfiguration.setFreeShippingEnabled(boolean)",
    "void ShippingConfiguration.setFreeShippingType(ShippingType)",
    "void ShippingConfiguration.setHandlingFees(BigDecimal)",
    "void ShippingConfiguration.setHandlingFeesText(String)",
    "void ShippingConfiguration.setMaxWeight(double)",
    "void ShippingConfiguration.setOrderTotalFreeShipping(BigDecimal)",
    "void ShippingConfiguration.setOrderTotalFreeShippingText(String)",
    "void ShippingConfiguration.setPackages(List)",
    "void ShippingConfiguration.setShippingDescription(ShippingDescription)",
    "void ShippingConfiguration.setTaxOnShipping(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ShippingConfiguration shippingConfiguration = new ShippingConfiguration();

    // Act
    shippingConfiguration.setBoxHeight(1);
    shippingConfiguration.setBoxLength(3);
    shippingConfiguration.setBoxWeight(10.0d);
    shippingConfiguration.setBoxWidth(1);
    shippingConfiguration.setFreeShippingEnabled(true);
    shippingConfiguration.setFreeShippingType(ShippingType.NATIONAL);
    BigDecimal handlingFees = new BigDecimal("2.3");
    shippingConfiguration.setHandlingFees(handlingFees);
    shippingConfiguration.setHandlingFeesText("Handling Fees Text");
    shippingConfiguration.setMaxWeight(10.0d);
    BigDecimal orderTotalFreeShipping = new BigDecimal("2.3");
    shippingConfiguration.setOrderTotalFreeShipping(orderTotalFreeShipping);
    shippingConfiguration.setOrderTotalFreeShippingText("Order Total Free Shipping Text");
    ArrayList<Package> packages = new ArrayList<>();
    shippingConfiguration.setPackages(packages);
    shippingConfiguration.setShippingDescription(ShippingDescription.SHORT_DESCRIPTION);
    shippingConfiguration.setTaxOnShipping(true);
    int actualBoxHeight = shippingConfiguration.getBoxHeight();
    int actualBoxLength = shippingConfiguration.getBoxLength();
    double actualBoxWeight = shippingConfiguration.getBoxWeight();
    int actualBoxWidth = shippingConfiguration.getBoxWidth();
    ShippingType actualFreeShippingType = shippingConfiguration.getFreeShippingType();
    BigDecimal actualHandlingFees = shippingConfiguration.getHandlingFees();
    String actualHandlingFeesText = shippingConfiguration.getHandlingFeesText();
    double actualMaxWeight = shippingConfiguration.getMaxWeight();
    BigDecimal actualOrderTotalFreeShipping = shippingConfiguration.getOrderTotalFreeShipping();
    String actualOrderTotalFreeShippingText = shippingConfiguration.getOrderTotalFreeShippingText();
    List<Package> actualPackages = shippingConfiguration.getPackages();
    String actualShipBaseType = shippingConfiguration.getShipBaseType();
    String actualShipDescription = shippingConfiguration.getShipDescription();
    String actualShipFreeType = shippingConfiguration.getShipFreeType();
    String actualShipOptionPriceType = shippingConfiguration.getShipOptionPriceType();
    String actualShipPackageType = shippingConfiguration.getShipPackageType();
    String actualShipType = shippingConfiguration.getShipType();
    ShippingBasisType actualShippingBasisType = shippingConfiguration.getShippingBasisType();
    ShippingDescription actualShippingDescription = shippingConfiguration.getShippingDescription();
    ShippingOptionPriceType actualShippingOptionPriceType =
        shippingConfiguration.getShippingOptionPriceType();
    ShippingPackageType actualShippingPackageType = shippingConfiguration.getShippingPackageType();
    ShippingType actualShippingType = shippingConfiguration.getShippingType();
    boolean actualIsFreeShippingEnabledResult = shippingConfiguration.isFreeShippingEnabled();

    // Assert
    assertEquals("ALL", actualShipOptionPriceType);
    assertEquals("Handling Fees Text", actualHandlingFeesText);
    assertEquals("Order Total Free Shipping Text", actualOrderTotalFreeShippingText);
    assertNull(actualShipBaseType);
    assertNull(actualShipDescription);
    assertNull(actualShipFreeType);
    assertNull(actualShipPackageType);
    assertNull(actualShipType);
    assertEquals(1, actualBoxHeight);
    assertEquals(1, actualBoxWidth);
    assertEquals(10.0d, actualBoxWeight, 0.0);
    assertEquals(10.0d, actualMaxWeight, 0.0);
    assertEquals(3, actualBoxLength);
    assertEquals(ShippingBasisType.SHIPPING, actualShippingBasisType);
    assertEquals(ShippingDescription.SHORT_DESCRIPTION, actualShippingDescription);
    assertEquals(ShippingOptionPriceType.ALL, actualShippingOptionPriceType);
    assertEquals(ShippingPackageType.ITEM, actualShippingPackageType);
    assertEquals(ShippingType.NATIONAL, actualFreeShippingType);
    assertEquals(ShippingType.NATIONAL, actualShippingType);
    assertTrue(actualIsFreeShippingEnabledResult);
    assertTrue(shippingConfiguration.isTaxOnShipping());
    assertTrue(actualPackages.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualHandlingFees);
    assertEquals(new BigDecimal("2.3"), actualOrderTotalFreeShipping);
    assertSame(handlingFees, actualHandlingFees);
    assertSame(orderTotalFreeShipping, actualOrderTotalFreeShipping);
    assertSame(packages, actualPackages);
  }

  /**
   * Test new {@link ShippingConfiguration} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ShippingConfiguration}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingConfiguration.<init>()"})
  public void testNewShippingConfiguration() {
    // Arrange and Act
    ShippingConfiguration actualShippingConfiguration = new ShippingConfiguration();

    // Assert
    assertEquals("ALL", actualShippingConfiguration.getShipOptionPriceType());
    assertNull(actualShippingConfiguration.getFreeShippingType());
    assertNull(actualShippingConfiguration.getHandlingFeesText());
    assertNull(actualShippingConfiguration.getOrderTotalFreeShippingText());
    assertNull(actualShippingConfiguration.getShipBaseType());
    assertNull(actualShippingConfiguration.getShipDescription());
    assertNull(actualShippingConfiguration.getShipFreeType());
    assertNull(actualShippingConfiguration.getShipPackageType());
    assertNull(actualShippingConfiguration.getShipType());
    assertNull(actualShippingConfiguration.getHandlingFees());
    assertNull(actualShippingConfiguration.getOrderTotalFreeShipping());
    assertEquals(0, actualShippingConfiguration.getBoxHeight());
    assertEquals(0, actualShippingConfiguration.getBoxLength());
    assertEquals(0, actualShippingConfiguration.getBoxWidth());
    assertEquals(0.0d, actualShippingConfiguration.getBoxWeight(), 0.0);
    assertEquals(0.0d, actualShippingConfiguration.getMaxWeight(), 0.0);
    assertEquals(ShippingBasisType.SHIPPING, actualShippingConfiguration.getShippingBasisType());
    assertEquals(
        ShippingDescription.SHORT_DESCRIPTION,
        actualShippingConfiguration.getShippingDescription());
    assertEquals(
        ShippingOptionPriceType.ALL, actualShippingConfiguration.getShippingOptionPriceType());
    assertEquals(ShippingPackageType.ITEM, actualShippingConfiguration.getShippingPackageType());
    assertEquals(ShippingType.NATIONAL, actualShippingConfiguration.getShippingType());
    assertFalse(actualShippingConfiguration.isFreeShippingEnabled());
    assertFalse(actualShippingConfiguration.isTaxOnShipping());
    assertTrue(actualShippingConfiguration.getPackages().isEmpty());
  }
}
