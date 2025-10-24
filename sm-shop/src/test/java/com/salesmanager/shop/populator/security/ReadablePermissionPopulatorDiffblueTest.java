package com.salesmanager.shop.populator.security;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.user.Permission;
import com.salesmanager.shop.model.security.ReadablePermission;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadablePermissionPopulatorDiffblueTest {
  /**
   * Test {@link ReadablePermissionPopulator#populate(Permission, ReadablePermission, MerchantStore,
   * Language)} with {@code Permission}, {@code ReadablePermission}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadablePermissionPopulator#populate(Permission,
   * ReadablePermission, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadablePermission ReadablePermissionPopulator.populate(Permission, ReadablePermission, MerchantStore, Language)"
  })
  public void testPopulateWithPermissionReadablePermissionMerchantStoreLanguage()
      throws ConversionException {
    // Arrange, Act and Assert
    assertNull(
        new ReadablePermissionPopulator()
            .populate(
                mock(Permission.class),
                mock(ReadablePermission.class),
                mock(MerchantStore.class),
                mock(Language.class)));
  }

  /**
   * Test {@link ReadablePermissionPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadablePermissionPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadablePermission ReadablePermissionPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadablePermissionPopulator().createTarget());
  }

  /**
   * Test new {@link ReadablePermissionPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadablePermissionPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadablePermissionPopulator.<init>()"})
  public void testNewReadablePermissionPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadablePermissionPopulator().getLocale());
  }
}
