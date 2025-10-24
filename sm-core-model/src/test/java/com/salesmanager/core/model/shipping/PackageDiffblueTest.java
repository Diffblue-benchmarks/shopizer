package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PackageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Package}
   *   <li>{@link Package#setBoxHeight(double)}
   *   <li>{@link Package#setBoxLength(double)}
   *   <li>{@link Package#setBoxWeight(double)}
   *   <li>{@link Package#setBoxWidth(double)}
   *   <li>{@link Package#setCode(String)}
   *   <li>{@link Package#setDefaultPackaging(boolean)}
   *   <li>{@link Package#setMaxWeight(double)}
   *   <li>{@link Package#setShipPackageType(ShippingPackageType)}
   *   <li>{@link Package#setTreshold(int)}
   *   <li>{@link Package#getBoxHeight()}
   *   <li>{@link Package#getBoxLength()}
   *   <li>{@link Package#getBoxWeight()}
   *   <li>{@link Package#getBoxWidth()}
   *   <li>{@link Package#getCode()}
   *   <li>{@link Package#getMaxWeight()}
   *   <li>{@link Package#getShipPackageType()}
   *   <li>{@link Package#getTreshold()}
   *   <li>{@link Package#isDefaultPackaging()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Package.<init>()",
    "double Package.getBoxHeight()",
    "double Package.getBoxLength()",
    "double Package.getBoxWeight()",
    "double Package.getBoxWidth()",
    "String Package.getCode()",
    "double Package.getMaxWeight()",
    "ShippingPackageType Package.getShipPackageType()",
    "int Package.getTreshold()",
    "boolean Package.isDefaultPackaging()",
    "void Package.setBoxHeight(double)",
    "void Package.setBoxLength(double)",
    "void Package.setBoxWeight(double)",
    "void Package.setBoxWidth(double)",
    "void Package.setCode(String)",
    "void Package.setDefaultPackaging(boolean)",
    "void Package.setMaxWeight(double)",
    "void Package.setShipPackageType(ShippingPackageType)",
    "void Package.setTreshold(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Package actualResultPackage = new Package();
    actualResultPackage.setBoxHeight(10.0d);
    actualResultPackage.setBoxLength(10.0d);
    actualResultPackage.setBoxWeight(10.0d);
    actualResultPackage.setBoxWidth(10.0d);
    actualResultPackage.setCode("Code");
    actualResultPackage.setDefaultPackaging(true);
    actualResultPackage.setMaxWeight(10.0d);
    actualResultPackage.setShipPackageType(ShippingPackageType.ITEM);
    actualResultPackage.setTreshold(1);
    double actualBoxHeight = actualResultPackage.getBoxHeight();
    double actualBoxLength = actualResultPackage.getBoxLength();
    double actualBoxWeight = actualResultPackage.getBoxWeight();
    double actualBoxWidth = actualResultPackage.getBoxWidth();
    String actualCode = actualResultPackage.getCode();
    double actualMaxWeight = actualResultPackage.getMaxWeight();
    ShippingPackageType actualShipPackageType = actualResultPackage.getShipPackageType();
    int actualTreshold = actualResultPackage.getTreshold();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(1, actualTreshold);
    assertEquals(10.0d, actualBoxHeight, 0.0);
    assertEquals(10.0d, actualBoxLength, 0.0);
    assertEquals(10.0d, actualBoxWeight, 0.0);
    assertEquals(10.0d, actualBoxWidth, 0.0);
    assertEquals(10.0d, actualMaxWeight, 0.0);
    assertEquals(ShippingPackageType.ITEM, actualShipPackageType);
    assertTrue(actualResultPackage.isDefaultPackaging());
  }
}
