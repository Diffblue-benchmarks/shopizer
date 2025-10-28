package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductImageCropUtilsDiffblueTest {
  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>Then CroppedImage ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_thenCroppedImageColorModelReturnDirectColorModel()
      throws IOException {
    // Arrange, Act and Assert
    BufferedImage croppedImage =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, 1).getCroppedImage();
    ColorModel colorModel = croppedImage.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = croppedImage.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, croppedImage.getData().getSampleModel());
    assertSame(sampleModel, croppedImage.getRaster().getSampleModel());
    assertArrayEquals(new int[] {16711680, 65280, 255}, ((DirectColorModel) colorModel).getMasks());
    assertArrayEquals(
        new int[] {16711680, 65280, 255},
        ((SinglePixelPackedSampleModel) sampleModel).getBitMasks());
    assertArrayEquals(new int[] {8, 8, 8}, colorModel.getComponentSize());
    assertArrayEquals(new int[] {8, 8, 8}, sampleModel.getSampleSize());
    assertArrayEquals(
        new int[] {Short.SIZE, 8, 0}, ((SinglePixelPackedSampleModel) sampleModel).getBitOffsets());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>Then return CropAreaWidth is {@code -4.6566128730773926E-10}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_thenReturnCropAreaWidthIs46566128730773926e10() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, Integer.MIN_VALUE);

    // Assert
    assertEquals(-4.6566128730773926E-10d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertEquals(1.0d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertFalse(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When {@code -2147483647}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_when2147483647() throws IOException {
    // Arrange, Act and Assert
    BufferedImage croppedImage =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), -2147483647, Integer.MIN_VALUE)
            .getCroppedImage();
    ColorModel colorModel = croppedImage.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = croppedImage.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, croppedImage.getData().getSampleModel());
    assertSame(sampleModel, croppedImage.getRaster().getSampleModel());
    assertArrayEquals(new int[] {16711680, 65280, 255}, ((DirectColorModel) colorModel).getMasks());
    assertArrayEquals(
        new int[] {16711680, 65280, 255},
        ((SinglePixelPackedSampleModel) sampleModel).getBitMasks());
    assertArrayEquals(new int[] {8, 8, 8}, colorModel.getComponentSize());
    assertArrayEquals(new int[] {8, 8, 8}, sampleModel.getSampleSize());
    assertArrayEquals(
        new int[] {Short.SIZE, 8, 0}, ((SinglePixelPackedSampleModel) sampleModel).getBitOffsets());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When minus one.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenMinusOne() throws IOException {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), Integer.MIN_VALUE, -1);

    // Assert
    BufferedImage croppedImage = actualProductImageCropUtils.getCroppedImage();
    ColorModel colorModel = croppedImage.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = croppedImage.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, croppedImage.getData().getSampleModel());
    assertSame(sampleModel, croppedImage.getRaster().getSampleModel());
    assertArrayEquals(new int[] {16711680, 65280, 255}, ((DirectColorModel) colorModel).getMasks());
    assertArrayEquals(
        new int[] {16711680, 65280, 255},
        ((SinglePixelPackedSampleModel) sampleModel).getBitMasks());
    assertArrayEquals(new int[] {8, 8, 8}, colorModel.getComponentSize());
    assertArrayEquals(new int[] {8, 8, 8}, sampleModel.getSampleSize());
    assertArrayEquals(
        new int[] {Short.SIZE, 8, 0}, ((SinglePixelPackedSampleModel) sampleModel).getBitOffsets());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When minus one.
   *   <li>Then return CropAreaWidth is minus one.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenMinusOne_thenReturnCropAreaWidthIsMinusOne() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, -1);

    // Assert
    assertEquals(-1.0d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertEquals(1.0d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertFalse(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return CropAreaHeight is zero.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenNull_thenReturnCropAreaHeightIsZero() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils = new ProductImageCropUtils(null, 1, 1);

    // Assert
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertTrue(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When two.
   *   <li>Then return CropAreaHeight is {@code 0.5}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenTwo_thenReturnCropAreaHeightIs05() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 2, 1);

    // Assert
    assertEquals(0.5d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertEquals(1.0d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertFalse(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then return CropAreaHeight is zero.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenZero_thenReturnCropAreaHeightIsZero() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 0, 1);

    // Assert
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertTrue(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then return CropAreaHeight is zero.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#ProductImageCropUtils(BufferedImage, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductImageCropUtils.<init>(BufferedImage, int, int)"})
  public void testNewProductImageCropUtils_whenZero_thenReturnCropAreaHeightIsZero2() {
    // Arrange and Act
    ProductImageCropUtils actualProductImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, 0);

    // Assert
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaHeight(), 0.0);
    assertEquals(0.0d, actualProductImageCropUtils.getCropAreaWidth(), 0.0);
    assertTrue(actualProductImageCropUtils.isCropeable());
  }

  /**
   * Test {@link ProductImageCropUtils#getCroppedImage(File, int, int, int, int)} with {@code File},
   * {@code int}, {@code int}, {@code int}, {@code int}.
   *
   * <p>Method under test: {@link ProductImageCropUtils#getCroppedImage(File, int, int, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"File ProductImageCropUtils.getCroppedImage(File, int, int, int, int)"})
  public void testGetCroppedImageWithFileIntIntIntInt() throws Exception {
    // Arrange
    File originalFile = Paths.get(System.getProperty("java.io.tmpdir"), "test.txt").toFile();

    // Act
    File actualCroppedImage =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, 1)
            .getCroppedImage(originalFile, 1, 3, 1, 1);

    // Assert
    assertSame(originalFile, actualCroppedImage);
  }

  /**
   * Test {@link ProductImageCropUtils#getCroppedImage()}.
   *
   * <ul>
   *   <li>Then ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageCropUtils#getCroppedImage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BufferedImage ProductImageCropUtils.getCroppedImage()"})
  public void testGetCroppedImage_thenColorModelReturnDirectColorModel() throws IOException {
    // Arrange and Act
    BufferedImage actualCroppedImage =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, 1).getCroppedImage();

    // Assert
    assertTrue(actualCroppedImage.getColorModel() instanceof DirectColorModel);
    assertTrue(actualCroppedImage.getSampleModel() instanceof SinglePixelPackedSampleModel);
    assertNull(actualCroppedImage.getAlphaRaster());
    assertNull(actualCroppedImage.getPropertyNames());
    assertNull(actualCroppedImage.getSources());
    assertEquals(0, actualCroppedImage.getMinTileX());
    assertEquals(0, actualCroppedImage.getMinTileY());
    assertEquals(0, actualCroppedImage.getMinX());
    assertEquals(0, actualCroppedImage.getMinY());
    assertEquals(0, actualCroppedImage.getTileGridXOffset());
    assertEquals(0, actualCroppedImage.getTileGridYOffset());
    assertEquals(0.5f, actualCroppedImage.getAccelerationPriority(), 0.0f);
    assertEquals(1, actualCroppedImage.getHeight());
    assertEquals(1, actualCroppedImage.getNumXTiles());
    assertEquals(1, actualCroppedImage.getNumYTiles());
    assertEquals(1, actualCroppedImage.getTileHeight());
    assertEquals(1, actualCroppedImage.getTileWidth());
    assertEquals(1, actualCroppedImage.getTransparency());
    assertEquals(1, actualCroppedImage.getType());
    assertEquals(1, actualCroppedImage.getWidth());
    assertEquals(1, actualCroppedImage.getWritableTileIndices().length);
    assertFalse(actualCroppedImage.isAlphaPremultiplied());
    assertTrue(actualCroppedImage.hasTileWriters());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ProductImageCropUtils#setCropAreaHeight(int)}
   *   <li>{@link ProductImageCropUtils#setCropAreaWidth(int)}
   *   <li>{@link ProductImageCropUtils#setCropeable(boolean)}
   *   <li>{@link ProductImageCropUtils#getCropAreaHeight()}
   *   <li>{@link ProductImageCropUtils#getCropAreaWidth()}
   *   <li>{@link ProductImageCropUtils#isCropeable()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "double ProductImageCropUtils.getCropAreaHeight()",
    "double ProductImageCropUtils.getCropAreaWidth()",
    "boolean ProductImageCropUtils.isCropeable()",
    "void ProductImageCropUtils.setCropAreaHeight(int)",
    "void ProductImageCropUtils.setCropAreaWidth(int)",
    "void ProductImageCropUtils.setCropeable(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ProductImageCropUtils productImageCropUtils =
        new ProductImageCropUtils(new BufferedImage(1, 1, 1), 1, 1);

    // Act
    productImageCropUtils.setCropAreaHeight(1);
    productImageCropUtils.setCropAreaWidth(1);
    productImageCropUtils.setCropeable(true);
    double actualCropAreaHeight = productImageCropUtils.getCropAreaHeight();
    double actualCropAreaWidth = productImageCropUtils.getCropAreaWidth();

    // Assert
    assertEquals(1.0d, actualCropAreaHeight, 0.0);
    assertEquals(1.0d, actualCropAreaWidth, 0.0);
    assertTrue(productImageCropUtils.isCropeable());
  }
}
