package com.salesmanager.shop.model.catalog.product.product.variantGroup;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.ReadableImage;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductVariantGroupDiffblueTest {
  /**
   * Test {@link ReadableProductVariantGroup#getproductVariants()}.
   *
   * <p>Method under test: {@link ReadableProductVariantGroup#getproductVariants()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ReadableProductVariantGroup.getproductVariants()"})
  public void testGetproductVariants() {
    // Arrange, Act and Assert
    assertTrue(new ReadableProductVariantGroup().getproductVariants().isEmpty());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductVariantGroup}
   *   <li>{@link ReadableProductVariantGroup#setImages(List)}
   *   <li>{@link ReadableProductVariantGroup#setproductVariants(List)}
   *   <li>{@link ReadableProductVariantGroup#getImages()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductVariantGroup.<init>()",
    "List ReadableProductVariantGroup.getImages()",
    "void ReadableProductVariantGroup.setImages(List)",
    "void ReadableProductVariantGroup.setproductVariants(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductVariantGroup actualReadableProductVariantGroup =
        new ReadableProductVariantGroup();
    ArrayList<ReadableImage> images = new ArrayList<>();
    actualReadableProductVariantGroup.setImages(images);
    actualReadableProductVariantGroup.setproductVariants(new ArrayList<>());
    List<ReadableImage> actualImages = actualReadableProductVariantGroup.getImages();

    // Assert
    assertEquals(0L, actualReadableProductVariantGroup.getId().longValue());
    assertTrue(actualImages.isEmpty());
    assertSame(images, actualImages);
  }
}
