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
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductImageSizeUtilsDiffblueTest {
  /**
   * Test {@link ProductImageSizeUtils#resize(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>Then ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resize(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BufferedImage ProductImageSizeUtils.resize(BufferedImage, int, int)"})
  public void testResize_thenColorModelReturnDirectColorModel() {
    // Arrange and Act
    BufferedImage actualResizeResult =
        ProductImageSizeUtils.resize(new BufferedImage(1, 1, 1), 1, 1);

    // Assert
    assertTrue(actualResizeResult.getColorModel() instanceof DirectColorModel);
    assertTrue(actualResizeResult.getSampleModel() instanceof SinglePixelPackedSampleModel);
    assertNull(actualResizeResult.getAlphaRaster());
    assertNull(actualResizeResult.getPropertyNames());
    assertNull(actualResizeResult.getSources());
    assertEquals(0, actualResizeResult.getMinTileX());
    assertEquals(0, actualResizeResult.getMinTileY());
    assertEquals(0, actualResizeResult.getMinX());
    assertEquals(0, actualResizeResult.getMinY());
    assertEquals(0, actualResizeResult.getTileGridXOffset());
    assertEquals(0, actualResizeResult.getTileGridYOffset());
    assertEquals(0.5f, actualResizeResult.getAccelerationPriority(), 0.0f);
    assertEquals(1, actualResizeResult.getHeight());
    assertEquals(1, actualResizeResult.getNumXTiles());
    assertEquals(1, actualResizeResult.getNumYTiles());
    assertEquals(1, actualResizeResult.getTileHeight());
    assertEquals(1, actualResizeResult.getTileWidth());
    assertEquals(1, actualResizeResult.getTransparency());
    assertEquals(1, actualResizeResult.getType());
    assertEquals(1, actualResizeResult.getWidth());
    assertEquals(1, actualResizeResult.getWritableTileIndices().length);
    assertFalse(actualResizeResult.isAlphaPremultiplied());
    assertTrue(actualResizeResult.hasTileWriters());
  }

  /**
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(
            ProductImageSizeUtils.resize(new BufferedImage(1, 1, 1), 2, 1), 1, 1);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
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
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio2() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(
            ProductImageSizeUtils.resize(new BufferedImage(1, 1, 1), 2, 2), 1, 1);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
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
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio3() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(
            ProductImageSizeUtils.resize(new BufferedImage(1, 1, 1), 1, 2), 1, 1);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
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
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>Then ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio_thenColorModelReturnDirectColorModel() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(new BufferedImage(1, 1, 1), 1, 1);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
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
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio_whenZero_thenColorModelReturnDirectColorModel() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(new BufferedImage(1, 1, 1), 0, 1);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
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
   * Test {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then ColorModel return {@link DirectColorModel}.
   * </ul>
   *
   * <p>Method under test: {@link ProductImageSizeUtils#resizeWithRatio(BufferedImage, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BufferedImage ProductImageSizeUtils.resizeWithRatio(BufferedImage, int, int)"
  })
  public void testResizeWithRatio_whenZero_thenColorModelReturnDirectColorModel2() {
    // Arrange and Act
    BufferedImage actualResizeWithRatioResult =
        ProductImageSizeUtils.resizeWithRatio(new BufferedImage(1, 1, 1), 1, 0);

    // Assert
    ColorModel colorModel = actualResizeWithRatioResult.getColorModel();
    assertTrue(colorModel instanceof DirectColorModel);
    SampleModel sampleModel = actualResizeWithRatioResult.getSampleModel();
    assertTrue(sampleModel instanceof SinglePixelPackedSampleModel);
    assertSame(sampleModel, actualResizeWithRatioResult.getData().getSampleModel());
    assertSame(sampleModel, actualResizeWithRatioResult.getRaster().getSampleModel());
    assertArrayEquals(new int[] {16711680, 65280, 255}, ((DirectColorModel) colorModel).getMasks());
    assertArrayEquals(
        new int[] {16711680, 65280, 255},
        ((SinglePixelPackedSampleModel) sampleModel).getBitMasks());
    assertArrayEquals(new int[] {8, 8, 8}, colorModel.getComponentSize());
    assertArrayEquals(new int[] {8, 8, 8}, sampleModel.getSampleSize());
    assertArrayEquals(
        new int[] {Short.SIZE, 8, 0}, ((SinglePixelPackedSampleModel) sampleModel).getBitOffsets());
  }
}
