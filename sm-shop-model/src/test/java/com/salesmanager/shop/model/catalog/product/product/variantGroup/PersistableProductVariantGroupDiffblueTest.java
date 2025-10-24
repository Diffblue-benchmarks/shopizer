package com.salesmanager.shop.model.catalog.product.product.variantGroup;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductVariantGroupDiffblueTest {
  /**
   * Test {@link PersistableProductVariantGroup#getproductVariants()}.
   *
   * <p>Method under test: {@link PersistableProductVariantGroup#getproductVariants()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PersistableProductVariantGroup.getproductVariants()"})
  public void testGetproductVariants() {
    // Arrange, Act and Assert
    assertNull(new PersistableProductVariantGroup().getproductVariants());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductVariantGroup}
   *   <li>{@link PersistableProductVariantGroup#setproductVariants(List)}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductVariantGroup.<init>()",
    "void PersistableProductVariantGroup.setproductVariants(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductVariantGroup actualPersistableProductVariantGroup =
        new PersistableProductVariantGroup();
    actualPersistableProductVariantGroup.setproductVariants(new ArrayList<>());

    // Assert
    assertEquals(0L, actualPersistableProductVariantGroup.getId().longValue());
    assertTrue(actualPersistableProductVariantGroup.productVariants.isEmpty());
  }
}
