package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AddressDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Address}
   *   <li>{@link Address#setCity(String)}
   *   <li>{@link Address#setCountry(String)}
   *   <li>{@link Address#setPostalCode(String)}
   *   <li>{@link Address#setStateProvince(String)}
   *   <li>{@link Address#setZone(String)}
   *   <li>{@link Address#getCity()}
   *   <li>{@link Address#getCountry()}
   *   <li>{@link Address#getPostalCode()}
   *   <li>{@link Address#getStateProvince()}
   *   <li>{@link Address#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Address.<init>()",
    "String Address.getCity()",
    "String Address.getCountry()",
    "String Address.getPostalCode()",
    "String Address.getStateProvince()",
    "String Address.getZone()",
    "void Address.setCity(String)",
    "void Address.setCountry(String)",
    "void Address.setPostalCode(String)",
    "void Address.setStateProvince(String)",
    "void Address.setZone(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Address actualAddress = new Address();
    actualAddress.setCity("Oxford");
    actualAddress.setCountry("GB");
    actualAddress.setPostalCode("Postal Code");
    actualAddress.setStateProvince("MD");
    actualAddress.setZone("Zone");
    String actualCity = actualAddress.getCity();
    String actualCountry = actualAddress.getCountry();
    String actualPostalCode = actualAddress.getPostalCode();
    String actualStateProvince = actualAddress.getStateProvince();

    // Assert
    assertEquals("GB", actualCountry);
    assertEquals("MD", actualStateProvince);
    assertEquals("Oxford", actualCity);
    assertEquals("Postal Code", actualPostalCode);
    assertEquals("Zone", actualAddress.getZone());
  }
}
