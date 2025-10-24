package com.salesmanager.shop.model.catalog.product.product.variant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.ReadableImage;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.inventory.ReadableInventory;
import com.salesmanager.shop.model.catalog.product.variation.ReadableProductVariation;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductVariantDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductVariant}
   *   <li>{@link ReadableProductVariant#setCode(String)}
   *   <li>{@link ReadableProductVariant#setImages(List)}
   *   <li>{@link ReadableProductVariant#setInventory(List)}
   *   <li>{@link ReadableProductVariant#setVariation(ReadableProductVariation)}
   *   <li>{@link ReadableProductVariant#setVariationValue(ReadableProductVariation)}
   *   <li>{@link ReadableProductVariant#getCode()}
   *   <li>{@link ReadableProductVariant#getImages()}
   *   <li>{@link ReadableProductVariant#getInventory()}
   *   <li>{@link ReadableProductVariant#getVariation()}
   *   <li>{@link ReadableProductVariant#getVariationValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductVariant.<init>()",
    "String ReadableProductVariant.getCode()",
    "List ReadableProductVariant.getImages()",
    "List ReadableProductVariant.getInventory()",
    "ReadableProductVariation ReadableProductVariant.getVariation()",
    "ReadableProductVariation ReadableProductVariant.getVariationValue()",
    "void ReadableProductVariant.setCode(String)",
    "void ReadableProductVariant.setImages(List)",
    "void ReadableProductVariant.setInventory(List)",
    "void ReadableProductVariant.setVariation(ReadableProductVariation)",
    "void ReadableProductVariant.setVariationValue(ReadableProductVariation)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductVariant actualReadableProductVariant = new ReadableProductVariant();
    actualReadableProductVariant.setCode("Code");
    ArrayList<ReadableImage> images = new ArrayList<>();
    actualReadableProductVariant.setImages(images);
    ArrayList<ReadableInventory> inventory = new ArrayList<>();
    actualReadableProductVariant.setInventory(inventory);
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);
    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription("The characteristics of someone or something");
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);
    ReadableProductVariation variation = new ReadableProductVariation();
    variation.setCode("Code");
    variation.setDate("2020-03-01");
    variation.setDefaultValue(true);
    variation.setId(1L);
    variation.setOption(option);
    variation.setOptionValue(optionValue);
    variation.setSortOrder(1);
    actualReadableProductVariant.setVariation(variation);
    ReadableProductOption option2 = new ReadableProductOption();
    option2.setCode("Code");
    option2.setId(1L);
    option2.setLang("Lang");
    option2.setName("Name");
    option2.setOptionValues(new ArrayList<>());
    option2.setReadOnly(true);
    option2.setType("Type");
    option2.setVariant(true);
    ReadableProductOptionValue optionValue2 = new ReadableProductOptionValue();
    optionValue2.setCode("Code");
    optionValue2.setDefaultValue(true);
    optionValue2.setDescription("The characteristics of someone or something");
    optionValue2.setId(1L);
    optionValue2.setImage("Image");
    optionValue2.setName("Name");
    optionValue2.setPrice("Price");
    optionValue2.setSortOrder(1);
    ReadableProductVariation variationValue = new ReadableProductVariation();
    variationValue.setCode("Code");
    variationValue.setDate("2020-03-01");
    variationValue.setDefaultValue(true);
    variationValue.setId(1L);
    variationValue.setOption(option2);
    variationValue.setOptionValue(optionValue2);
    variationValue.setSortOrder(1);
    actualReadableProductVariant.setVariationValue(variationValue);
    String actualCode = actualReadableProductVariant.getCode();
    List<ReadableImage> actualImages = actualReadableProductVariant.getImages();
    List<ReadableInventory> actualInventory = actualReadableProductVariant.getInventory();
    ReadableProductVariation actualVariation = actualReadableProductVariant.getVariation();
    ReadableProductVariation actualVariationValue =
        actualReadableProductVariant.getVariationValue();

    // Assert
    assertEquals("Code", actualCode);
    assertNull(actualReadableProductVariant.getProductId());
    assertNull(actualReadableProductVariant.getCreationDate());
    assertNull(actualReadableProductVariant.getDateAvailable());
    assertNull(actualReadableProductVariant.getSku());
    assertNull(actualReadableProductVariant.getStore());
    assertEquals(0, actualReadableProductVariant.getSortOrder());
    assertEquals(0L, actualReadableProductVariant.getId().longValue());
    assertFalse(actualReadableProductVariant.isProductShipeable());
    assertFalse(actualReadableProductVariant.isAvailable());
    assertFalse(actualReadableProductVariant.isDefaultSelection());
    assertTrue(actualReadableProductVariant.isVisible());
    assertTrue(actualImages.isEmpty());
    assertTrue(actualInventory.isEmpty());
    assertSame(variation, actualVariation);
    assertSame(variationValue, actualVariationValue);
    assertSame(images, actualImages);
    assertSame(inventory, actualInventory);
  }
}
