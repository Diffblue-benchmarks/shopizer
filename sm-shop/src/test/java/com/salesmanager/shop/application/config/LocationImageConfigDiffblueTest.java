package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.utils.ImageFilePath;
import com.salesmanager.shop.utils.LocalImageFilePathUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class LocationImageConfigDiffblueTest {
  /**
   * Test {@link LocationImageConfig#img()}.
   *
   * <p>Method under test: {@link LocationImageConfig#img()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ImageFilePath LocationImageConfig.img()"})
  public void testImg() {
    // Arrange and Act
    ImageFilePath actualImgResult = new LocationImageConfig().img();

    // Assert
    assertTrue(actualImgResult instanceof LocalImageFilePathUtils);
    assertNull(actualImgResult.getContextPath());
    assertTrue(((LocalImageFilePathUtils) actualImgResult).getProperties().isEmpty());
  }
}
