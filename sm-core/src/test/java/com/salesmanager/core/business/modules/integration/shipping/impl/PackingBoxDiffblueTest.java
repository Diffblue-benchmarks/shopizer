package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PackingBoxDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PackingBox}
   *   <li>{@link PackingBox#setVolumeLeft(double)}
   *   <li>{@link PackingBox#setWeight(double)}
   *   <li>{@link PackingBox#setWeightLeft(double)}
   *   <li>{@link PackingBox#getVolumeLeft()}
   *   <li>{@link PackingBox#getWeight()}
   *   <li>{@link PackingBox#getWeightLeft()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PackingBox.<init>()",
    "double PackingBox.getVolumeLeft()",
    "double PackingBox.getWeight()",
    "double PackingBox.getWeightLeft()",
    "void PackingBox.setVolumeLeft(double)",
    "void PackingBox.setWeight(double)",
    "void PackingBox.setWeightLeft(double)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PackingBox actualPackingBox = new PackingBox();
    actualPackingBox.setVolumeLeft(10.0d);
    actualPackingBox.setWeight(10.0d);
    actualPackingBox.setWeightLeft(10.0d);
    double actualVolumeLeft = actualPackingBox.getVolumeLeft();
    double actualWeight = actualPackingBox.getWeight();

    // Assert
    assertEquals(10.0d, actualVolumeLeft, 0.0);
    assertEquals(10.0d, actualWeight, 0.0);
    assertEquals(10.0d, actualPackingBox.getWeightLeft(), 0.0);
  }
}
