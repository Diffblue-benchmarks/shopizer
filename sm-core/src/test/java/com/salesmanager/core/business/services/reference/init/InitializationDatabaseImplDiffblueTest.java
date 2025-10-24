package com.salesmanager.core.business.services.reference.init;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.product.manufacturer.ManufacturerService;
import com.salesmanager.core.business.services.catalog.product.type.ProductTypeService;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.loader.IntegrationModulesLoader;
import com.salesmanager.core.business.services.reference.loader.ZonesLoader;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.system.ModuleConfigurationService;
import com.salesmanager.core.business.services.system.optin.OptinService;
import com.salesmanager.core.business.services.tax.TaxClassService;
import com.salesmanager.core.business.services.user.GroupService;
import com.salesmanager.core.business.services.user.PermissionService;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.Permission;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {InitializationDatabaseImpl.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@RunWith(SpringJUnit4ClassRunner.class)
public class InitializationDatabaseImplDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private CurrencyService currencyService;

  @MockBean private GroupService groupService;

  @Autowired private InitializationDatabaseImpl initializationDatabaseImpl;

  @MockBean private IntegrationModulesLoader integrationModulesLoader;

  @MockBean private LanguageService languageService;

  @MockBean private ManufacturerService manufacturerService;

  @MockBean private MerchantStoreService merchantStoreService;

  @MockBean private ModuleConfigurationService moduleConfigurationService;

  @MockBean private OptinService optinService;

  @MockBean private PermissionService permissionService;

  @MockBean private ProductTypeService productTypeService;

  @MockBean private TaxClassService taxClassService;

  @MockBean private ZoneService zoneService;

  @MockBean private ZonesLoader zonesLoader;

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Given {@link LanguageService} {@link LanguageService#count()} return three.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_givenLanguageServiceCountReturnThree_thenReturnFalse() {
    // Arrange
    when(languageService.count()).thenReturn(3L);

    // Act
    boolean actualIsEmptyResult = initializationDatabaseImpl.isEmpty();

    // Assert
    verify(languageService).count();
    assertFalse(actualIsEmptyResult);
  }

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Given {@link LanguageService} {@link LanguageService#count()} return zero.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_givenLanguageServiceCountReturnZero_thenReturnTrue() {
    // Arrange
    when(languageService.count()).thenReturn(0L);

    // Act
    boolean actualIsEmptyResult = initializationDatabaseImpl.isEmpty();

    // Assert
    verify(languageService).count();
    assertTrue(actualIsEmptyResult);
  }

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_thenThrowIllegalArgumentException() {
    // Arrange
    when(languageService.count()).thenThrow(new IllegalArgumentException());

    // Act and Assert
    assertThrows(IllegalArgumentException.class, () -> initializationDatabaseImpl.isEmpty());
    verify(languageService).count();
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link GroupService}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenGroupService() throws ServiceException {
    // Arrange
    doThrow(new IllegalArgumentException())
        .when(permissionService)
        .create(Mockito.<Permission>any());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(permissionService).create(isA(Permission.class));
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link LanguageService} {@link LanguageService#create(SalesManagerEntity)} throw
   *       {@link IllegalArgumentException#IllegalArgumentException()}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenLanguageServiceCreateThrowIllegalArgumentException()
      throws ServiceException {
    // Arrange
    doNothing().when(groupService).create(Mockito.<Group>any());
    doThrow(new IllegalArgumentException()).when(languageService).create(Mockito.<Language>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(languageService).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Then calls {@link CountryService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_thenCallsCreate() throws ServiceException {
    // Arrange
    doThrow(new IllegalArgumentException()).when(countryService).create(Mockito.<Country>any());
    doNothing().when(groupService).create(Mockito.<Group>any());
    when(languageService.list()).thenReturn(new ArrayList<>());
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(countryService).create(isA(Country.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(languageService).list();
  }
}
