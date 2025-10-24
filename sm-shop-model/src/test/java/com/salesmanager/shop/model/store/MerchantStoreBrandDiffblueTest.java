package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantStoreBrandDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link MerchantStoreBrand}
   *   <li>{@link MerchantStoreBrand#setSocialNetworks(List)}
   *   <li>{@link MerchantStoreBrand#getSocialNetworks()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreBrand.<init>()",
    "List MerchantStoreBrand.getSocialNetworks()",
    "void MerchantStoreBrand.setSocialNetworks(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    MerchantStoreBrand actualMerchantStoreBrand = new MerchantStoreBrand();
    ArrayList<MerchantConfigEntity> socialNetworks = new ArrayList<>();
    actualMerchantStoreBrand.setSocialNetworks(socialNetworks);
    List<MerchantConfigEntity> actualSocialNetworks = actualMerchantStoreBrand.getSocialNetworks();

    // Assert
    assertTrue(actualSocialNetworks.isEmpty());
    assertSame(socialNetworks, actualSocialNetworks);
  }
}
