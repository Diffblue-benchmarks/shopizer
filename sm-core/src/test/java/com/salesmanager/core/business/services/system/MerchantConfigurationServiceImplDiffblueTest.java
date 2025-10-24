package com.salesmanager.core.business.services.system;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.system.MerchantConfigurationRepository;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.system.MerchantConfiguration;
import com.salesmanager.core.model.system.MerchantConfigurationType;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class MerchantConfigurationServiceImplDiffblueTest {
  /**
   * Test {@link MerchantConfigurationServiceImpl#listByStore(MerchantStore)}.
   *
   * <p>Method under test: {@link MerchantConfigurationServiceImpl#listByStore(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantConfigurationServiceImpl.listByStore(MerchantStore)"})
  public void testListByStore() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    MerchantConfigurationRepository merchantConfigurationRepository =
        mock(MerchantConfigurationRepository.class);
    when(merchantConfigurationRepository.findByMerchantStore(Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    MerchantConfigurationServiceImpl merchantConfigurationServiceImpl =
        new MerchantConfigurationServiceImpl(merchantConfigurationRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<MerchantConfiguration> actualListByStoreResult =
        merchantConfigurationServiceImpl.listByStore(store);

    // Assert
    verify(merchantConfigurationRepository).findByMerchantStore(1);
    verify(store).getId();
    assertTrue(actualListByStoreResult.isEmpty());
  }

  /**
   * Test {@link MerchantConfigurationServiceImpl#listByType(MerchantConfigurationType,
   * MerchantStore)}.
   *
   * <p>Method under test: {@link
   * MerchantConfigurationServiceImpl#listByType(MerchantConfigurationType, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantConfigurationServiceImpl.listByType(MerchantConfigurationType, MerchantStore)"
  })
  public void testListByType() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    MerchantConfigurationRepository merchantConfigurationRepository =
        mock(MerchantConfigurationRepository.class);
    when(merchantConfigurationRepository.findByMerchantStoreAndType(
            Mockito.<Integer>any(), Mockito.<MerchantConfigurationType>any()))
        .thenReturn(new ArrayList<>());
    MerchantConfigurationServiceImpl merchantConfigurationServiceImpl =
        new MerchantConfigurationServiceImpl(merchantConfigurationRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<MerchantConfiguration> actualListByTypeResult =
        merchantConfigurationServiceImpl.listByType(MerchantConfigurationType.INTEGRATION, store);

    // Assert
    verify(merchantConfigurationRepository)
        .findByMerchantStoreAndType(1, MerchantConfigurationType.INTEGRATION);
    verify(store).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link MerchantConfigurationServiceImpl#getMerchantConfig(MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantConfigurationServiceImpl#getMerchantConfig(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.MerchantConfig MerchantConfigurationServiceImpl.getMerchantConfig(MerchantStore)"
  })
  public void testGetMerchantConfig_thenThrowRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    MerchantConfigurationRepository merchantConfigurationRepository =
        mock(MerchantConfigurationRepository.class);
    when(merchantConfigurationRepository.findByMerchantStoreAndKey(
            Mockito.<Integer>any(), Mockito.<String>any()))
        .thenThrow(new RuntimeException());
    MerchantConfigurationServiceImpl merchantConfigurationServiceImpl =
        new MerchantConfigurationServiceImpl(merchantConfigurationRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> merchantConfigurationServiceImpl.getMerchantConfig(store));
    verify(merchantConfigurationRepository).findByMerchantStoreAndKey(1, "CONFIG");
    verify(store).getId();
  }
}
