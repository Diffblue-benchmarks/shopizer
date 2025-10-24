package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SizeReferencesDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SizeReferences}
   *   <li>{@link SizeReferences#setMeasures(List)}
   *   <li>{@link SizeReferences#setWeights(List)}
   *   <li>{@link SizeReferences#getMeasures()}
   *   <li>{@link SizeReferences#getWeights()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SizeReferences.<init>()",
    "List SizeReferences.getMeasures()",
    "List SizeReferences.getWeights()",
    "void SizeReferences.setMeasures(List)",
    "void SizeReferences.setWeights(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SizeReferences actualSizeReferences = new SizeReferences();
    ArrayList<MeasureUnit> measures = new ArrayList<>();
    actualSizeReferences.setMeasures(measures);
    ArrayList<WeightUnit> weights = new ArrayList<>();
    actualSizeReferences.setWeights(weights);
    List<MeasureUnit> actualMeasures = actualSizeReferences.getMeasures();
    List<WeightUnit> actualWeights = actualSizeReferences.getWeights();

    // Assert
    assertTrue(actualMeasures.isEmpty());
    assertTrue(actualWeights.isEmpty());
    assertSame(measures, actualMeasures);
    assertSame(weights, actualWeights);
  }
}
