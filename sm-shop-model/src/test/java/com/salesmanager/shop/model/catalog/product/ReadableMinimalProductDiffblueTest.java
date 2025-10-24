package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.entity.ReadableDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableMinimalProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableMinimalProduct}
   *   <li>{@link ReadableMinimalProduct#setDescription(ReadableDescription)}
   *   <li>{@link ReadableMinimalProduct#setFinalPrice(String)}
   *   <li>{@link ReadableMinimalProduct#setImage(ReadableImage)}
   *   <li>{@link ReadableMinimalProduct#setImages(List)}
   *   <li>{@link ReadableMinimalProduct#setOriginalPrice(String)}
   *   <li>{@link ReadableMinimalProduct#setProductPrice(ReadableProductPrice)}
   *   <li>{@link ReadableMinimalProduct#getDescription()}
   *   <li>{@link ReadableMinimalProduct#getFinalPrice()}
   *   <li>{@link ReadableMinimalProduct#getImage()}
   *   <li>{@link ReadableMinimalProduct#getImages()}
   *   <li>{@link ReadableMinimalProduct#getOriginalPrice()}
   *   <li>{@link ReadableMinimalProduct#getProductPrice()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableMinimalProduct.<init>()",
    "ReadableDescription ReadableMinimalProduct.getDescription()",
    "String ReadableMinimalProduct.getFinalPrice()",
    "ReadableImage ReadableMinimalProduct.getImage()",
    "List ReadableMinimalProduct.getImages()",
    "String ReadableMinimalProduct.getOriginalPrice()",
    "ReadableProductPrice ReadableMinimalProduct.getProductPrice()",
    "void ReadableMinimalProduct.setDescription(ReadableDescription)",
    "void ReadableMinimalProduct.setFinalPrice(String)",
    "void ReadableMinimalProduct.setImage(ReadableImage)",
    "void ReadableMinimalProduct.setImages(List)",
    "void ReadableMinimalProduct.setOriginalPrice(String)",
    "void ReadableMinimalProduct.setProductPrice(ReadableProductPrice)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableMinimalProduct actualReadableMinimalProduct = new ReadableMinimalProduct();
    ReadableDescription description = new ReadableDescription();
    actualReadableMinimalProduct.setDescription(description);
    actualReadableMinimalProduct.setFinalPrice("Final Price");
    ReadableImage image = new ReadableImage();
    image.setDefaultImage(true);
    image.setExternalUrl("https://example.org/example");
    image.setId(1L);
    image.setImageName("Image Name");
    image.setImageType(1);
    image.setImageUrl("https://example.org/example");
    image.setOrder(1);
    image.setVideoUrl("https://example.org/example");
    actualReadableMinimalProduct.setImage(image);
    ArrayList<ReadableImage> images = new ArrayList<>();
    actualReadableMinimalProduct.setImages(images);
    actualReadableMinimalProduct.setOriginalPrice("Original Price");
    ProductPriceDescription description2 = new ProductPriceDescription();
    description2.setDescription("The characteristics of someone or something");
    description2.setFriendlyUrl("https://example.org/example");
    description2.setHighlights("Highlights");
    description2.setId(1L);
    description2.setKeyWords("Key Words");
    description2.setLanguage("en");
    description2.setMetaDescription("Meta Description");
    description2.setName("Name");
    description2.setPriceAppender("Price Appender");
    description2.setTitle("Dr");
    ReadableProductPrice productPrice = new ReadableProductPrice();
    productPrice.setDefaultPrice(true);
    productPrice.setDescription(description2);
    productPrice.setDiscounted(true);
    productPrice.setFinalPrice("Final Price");
    productPrice.setId(1L);
    productPrice.setOriginalPrice("Original Price");
    actualReadableMinimalProduct.setProductPrice(productPrice);
    ReadableDescription actualDescription = actualReadableMinimalProduct.getDescription();
    String actualFinalPrice = actualReadableMinimalProduct.getFinalPrice();
    ReadableImage actualImage = actualReadableMinimalProduct.getImage();
    List<ReadableImage> actualImages = actualReadableMinimalProduct.getImages();
    String actualOriginalPrice = actualReadableMinimalProduct.getOriginalPrice();
    ReadableProductPrice actualProductPrice = actualReadableMinimalProduct.getProductPrice();

    // Assert
    assertEquals("Final Price", actualFinalPrice);
    assertEquals("Original Price", actualOriginalPrice);
    assertNull(actualReadableMinimalProduct.getProductSpecifications());
    assertNull(actualReadableMinimalProduct.getCreationDate());
    assertNull(actualReadableMinimalProduct.getDateAvailable());
    assertNull(actualReadableMinimalProduct.getRefSku());
    assertNull(actualReadableMinimalProduct.getSku());
    assertNull(actualReadableMinimalProduct.getPrice());
    assertEquals(-1, actualReadableMinimalProduct.getQuantityOrderMaximum());
    assertEquals(0, actualReadableMinimalProduct.getQuantity());
    assertEquals(0, actualReadableMinimalProduct.getRatingCount());
    assertEquals(0, actualReadableMinimalProduct.getRentalDuration());
    assertEquals(0, actualReadableMinimalProduct.getRentalPeriod());
    assertEquals(0, actualReadableMinimalProduct.getSortOrder());
    assertEquals(0.0d, actualReadableMinimalProduct.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableMinimalProduct.getId().longValue());
    assertEquals(1, actualReadableMinimalProduct.getQuantityOrderMinimum());
    assertFalse(actualReadableMinimalProduct.isAvailable());
    assertFalse(actualReadableMinimalProduct.isProductShipeable());
    assertFalse(actualReadableMinimalProduct.isPreOrder());
    assertFalse(actualReadableMinimalProduct.isProductIsFree());
    assertFalse(actualReadableMinimalProduct.isProductVirtual());
    assertTrue(actualReadableMinimalProduct.isVisible());
    assertTrue(actualImages.isEmpty());
    assertSame(image, actualImage);
    assertSame(productPrice, actualProductPrice);
    assertSame(description, actualDescription);
    assertSame(images, actualImages);
  }
}
