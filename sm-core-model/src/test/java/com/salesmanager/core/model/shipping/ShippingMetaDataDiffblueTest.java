package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.country.Country;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingMetaDataDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingMetaData}
   *   <li>{@link ShippingMetaData#setModules(List)}
   *   <li>{@link ShippingMetaData#setPostProcessors(List)}
   *   <li>{@link ShippingMetaData#setPreProcessors(List)}
   *   <li>{@link ShippingMetaData#setShipToCountry(List)}
   *   <li>{@link ShippingMetaData#setUseDistanceModule(boolean)}
   *   <li>{@link ShippingMetaData#setUseAddressAutoComplete(boolean)}
   *   <li>{@link ShippingMetaData#getModules()}
   *   <li>{@link ShippingMetaData#getPostProcessors()}
   *   <li>{@link ShippingMetaData#getPreProcessors()}
   *   <li>{@link ShippingMetaData#getShipToCountry()}
   *   <li>{@link ShippingMetaData#isUseAddressAutoComplete()}
   *   <li>{@link ShippingMetaData#isUseDistanceModule()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingMetaData.<init>()",
    "List ShippingMetaData.getModules()",
    "List ShippingMetaData.getPostProcessors()",
    "List ShippingMetaData.getPreProcessors()",
    "List ShippingMetaData.getShipToCountry()",
    "boolean ShippingMetaData.isUseAddressAutoComplete()",
    "boolean ShippingMetaData.isUseDistanceModule()",
    "void ShippingMetaData.setModules(List)",
    "void ShippingMetaData.setPostProcessors(List)",
    "void ShippingMetaData.setPreProcessors(List)",
    "void ShippingMetaData.setShipToCountry(List)",
    "void ShippingMetaData.setUseAddressAutoComplete(boolean)",
    "void ShippingMetaData.setUseDistanceModule(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingMetaData actualShippingMetaData = new ShippingMetaData();
    ArrayList<String> modules = new ArrayList<>();
    actualShippingMetaData.setModules(modules);
    ArrayList<String> postProcessors = new ArrayList<>();
    actualShippingMetaData.setPostProcessors(postProcessors);
    ArrayList<String> preProcessors = new ArrayList<>();
    actualShippingMetaData.setPreProcessors(preProcessors);
    ArrayList<Country> shipToCountry = new ArrayList<>();
    actualShippingMetaData.setShipToCountry(shipToCountry);
    actualShippingMetaData.setUseDistanceModule(true);
    actualShippingMetaData.setUseAddressAutoComplete(true);
    List<String> actualModules = actualShippingMetaData.getModules();
    List<String> actualPostProcessors = actualShippingMetaData.getPostProcessors();
    List<String> actualPreProcessors = actualShippingMetaData.getPreProcessors();
    List<Country> actualShipToCountry = actualShippingMetaData.getShipToCountry();
    boolean actualIsUseAddressAutoCompleteResult =
        actualShippingMetaData.isUseAddressAutoComplete();

    // Assert
    assertTrue(actualIsUseAddressAutoCompleteResult);
    assertTrue(actualShippingMetaData.isUseDistanceModule());
    assertTrue(actualModules.isEmpty());
    assertTrue(actualPostProcessors.isEmpty());
    assertTrue(actualPreProcessors.isEmpty());
    assertTrue(actualShipToCountry.isEmpty());
    assertSame(modules, actualModules);
    assertSame(postProcessors, actualPostProcessors);
    assertSame(preProcessors, actualPreProcessors);
    assertSame(shipToCountry, actualShipToCountry);
  }
}
