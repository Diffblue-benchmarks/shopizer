package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.content.ReadableImage;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableBrandDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableBrand}
   *   <li>{@link ReadableBrand#setLogo(ReadableImage)}
   *   <li>{@link ReadableBrand#getLogo()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableBrand.<init>()",
    "ReadableImage ReadableBrand.getLogo()",
    "void ReadableBrand.setLogo(ReadableImage)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableBrand actualReadableBrand = new ReadableBrand();
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");
    actualReadableBrand.setLogo(logo);
    ReadableImage actualLogo = actualReadableBrand.getLogo();

    // Assert
    assertTrue(actualReadableBrand.getSocialNetworks().isEmpty());
    assertSame(logo, actualLogo);
  }
}
