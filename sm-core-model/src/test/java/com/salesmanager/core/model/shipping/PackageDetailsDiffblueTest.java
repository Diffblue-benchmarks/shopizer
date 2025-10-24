package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PackageDetailsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PackageDetails}
   *   <li>{@link PackageDetails#setCode(String)}
   *   <li>{@link PackageDetails#setItemName(String)}
   *   <li>{@link PackageDetails#setShippingHeight(double)}
   *   <li>{@link PackageDetails#setShippingLength(double)}
   *   <li>{@link PackageDetails#setShippingMaxWeight(double)}
   *   <li>{@link PackageDetails#setShippingQuantity(int)}
   *   <li>{@link PackageDetails#setShippingWeight(double)}
   *   <li>{@link PackageDetails#setShippingWidth(double)}
   *   <li>{@link PackageDetails#setTreshold(int)}
   *   <li>{@link PackageDetails#setType(String)}
   *   <li>{@link PackageDetails#getCode()}
   *   <li>{@link PackageDetails#getItemName()}
   *   <li>{@link PackageDetails#getShippingHeight()}
   *   <li>{@link PackageDetails#getShippingLength()}
   *   <li>{@link PackageDetails#getShippingMaxWeight()}
   *   <li>{@link PackageDetails#getShippingQuantity()}
   *   <li>{@link PackageDetails#getShippingWeight()}
   *   <li>{@link PackageDetails#getShippingWidth()}
   *   <li>{@link PackageDetails#getTreshold()}
   *   <li>{@link PackageDetails#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PackageDetails.<init>()",
    "String PackageDetails.getCode()",
    "String PackageDetails.getItemName()",
    "double PackageDetails.getShippingHeight()",
    "double PackageDetails.getShippingLength()",
    "double PackageDetails.getShippingMaxWeight()",
    "int PackageDetails.getShippingQuantity()",
    "double PackageDetails.getShippingWeight()",
    "double PackageDetails.getShippingWidth()",
    "int PackageDetails.getTreshold()",
    "String PackageDetails.getType()",
    "void PackageDetails.setCode(String)",
    "void PackageDetails.setItemName(String)",
    "void PackageDetails.setShippingHeight(double)",
    "void PackageDetails.setShippingLength(double)",
    "void PackageDetails.setShippingMaxWeight(double)",
    "void PackageDetails.setShippingQuantity(int)",
    "void PackageDetails.setShippingWeight(double)",
    "void PackageDetails.setShippingWidth(double)",
    "void PackageDetails.setTreshold(int)",
    "void PackageDetails.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PackageDetails actualPackageDetails = new PackageDetails();
    actualPackageDetails.setCode("Code");
    actualPackageDetails.setItemName("Item Name");
    actualPackageDetails.setShippingHeight(10.0d);
    actualPackageDetails.setShippingLength(10.0d);
    actualPackageDetails.setShippingMaxWeight(10.0d);
    actualPackageDetails.setShippingQuantity(1);
    actualPackageDetails.setShippingWeight(10.0d);
    actualPackageDetails.setShippingWidth(10.0d);
    actualPackageDetails.setTreshold(1);
    actualPackageDetails.setType("Type");
    String actualCode = actualPackageDetails.getCode();
    String actualItemName = actualPackageDetails.getItemName();
    double actualShippingHeight = actualPackageDetails.getShippingHeight();
    double actualShippingLength = actualPackageDetails.getShippingLength();
    double actualShippingMaxWeight = actualPackageDetails.getShippingMaxWeight();
    int actualShippingQuantity = actualPackageDetails.getShippingQuantity();
    double actualShippingWeight = actualPackageDetails.getShippingWeight();
    double actualShippingWidth = actualPackageDetails.getShippingWidth();
    int actualTreshold = actualPackageDetails.getTreshold();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Item Name", actualItemName);
    assertEquals("Type", actualPackageDetails.getType());
    assertEquals(1, actualShippingQuantity);
    assertEquals(1, actualTreshold);
    assertEquals(10.0d, actualShippingHeight, 0.0);
    assertEquals(10.0d, actualShippingLength, 0.0);
    assertEquals(10.0d, actualShippingMaxWeight, 0.0);
    assertEquals(10.0d, actualShippingWeight, 0.0);
    assertEquals(10.0d, actualShippingWidth, 0.0);
  }
}
