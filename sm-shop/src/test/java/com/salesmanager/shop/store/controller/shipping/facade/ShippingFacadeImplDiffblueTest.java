package com.salesmanager.shop.store.controller.shipping.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.shipping.ShippingOriginService;
import com.salesmanager.core.business.services.shipping.ShippingService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.Package;
import com.salesmanager.core.model.shipping.PackageDetails;
import com.salesmanager.core.model.shipping.ShippingConfiguration;
import com.salesmanager.core.model.shipping.ShippingPackageType;
import com.salesmanager.shop.model.references.ReadableCountry;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ShippingFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ShippingFacadeImplDiffblueTest {
  @MockBean private CountryService countryService;

  @Autowired private ShippingFacadeImpl shippingFacadeImpl;

  @MockBean private ShippingOriginService shippingOriginService;

  @MockBean private ShippingService shippingService;

  @MockBean private ZoneService zoneService;

  /**
   * Test {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.createPackage(PackageDetails, MerchantStore)"})
  public void testCreatePackage() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    PackageDetails packaging = new PackageDetails();
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");
    packaging.setCode("Packaging");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.createPackage(packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.createPackage(PackageDetails, MerchantStore)"})
  public void testCreatePackage2() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    PackageDetails packaging = new PackageDetails();
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");
    packaging.setCode("Packaging");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.createPackage(packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}.
   *
   * <ul>
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#createPackage(PackageDetails, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.createPackage(PackageDetails, MerchantStore)"})
  public void testCreatePackage_thenCallsGetPackages() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages())
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    PackageDetails packaging = new PackageDetails();
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");
    packaging.setCode("Packaging");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.createPackage(packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(new ShippingConfiguration());

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage2() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage3() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages())
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is {@code 0.5}.
   *   <li>When {@code Code}.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage_givenPackageBoxHeightIs05_whenCode_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    Package resultPackage2 = new Package();
    resultPackage2.setBoxHeight(0.5d);
    resultPackage2.setBoxLength(0.5d);
    resultPackage2.setBoxWeight(0.5d);
    resultPackage2.setBoxWidth(0.5d);
    resultPackage2.setCode("Packaging unique code cannot be empty");
    resultPackage2.setDefaultPackaging(false);
    resultPackage2.setMaxWeight(0.5d);
    resultPackage2.setShipPackageType(ShippingPackageType.BOX);
    resultPackage2.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage2);
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is ten.
   *   <li>When {@code Code}.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage_givenPackageBoxHeightIsTen_whenCode_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ShippingService} {@link
   *       ShippingService#getShippingConfiguration(MerchantStore)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage_givenShippingServiceGetShippingConfigurationReturnNull()
      throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any())).thenReturn(null);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ShippingService} {@link
   *       ShippingService#getShippingConfiguration(MerchantStore)} throw {@link
   *       ServiceException#ServiceException()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage_givenShippingServiceGetShippingConfigurationThrowServiceException()
      throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#getPackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PackageDetails ShippingFacadeImpl.getPackage(String, MerchantStore)"})
  public void testGetPackage_thenCallsGetPackages() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(new ArrayList<>());
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.getPackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(new ShippingConfiguration());

    // Act
    List<PackageDetails> actualListPackagesResult =
        shippingFacadeImpl.listPackages(new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    assertTrue(actualListPackagesResult.isEmpty());
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages2() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> shippingFacadeImpl.listPackages(new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages3() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> shippingFacadeImpl.listPackages(new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages4() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages())
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> shippingFacadeImpl.listPackages(new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is {@code 0.5}.
   *   <li>When {@link MerchantStore#MerchantStore()}.
   *   <li>Then return size is two.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages_givenPackageBoxHeightIs05_whenMerchantStore_thenReturnSizeIsTwo()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    Package resultPackage2 = new Package();
    resultPackage2.setBoxHeight(0.5d);
    resultPackage2.setBoxLength(0.5d);
    resultPackage2.setBoxWeight(0.5d);
    resultPackage2.setBoxWidth(0.5d);
    resultPackage2.setCode("Code");
    resultPackage2.setDefaultPackaging(false);
    resultPackage2.setMaxWeight(0.5d);
    resultPackage2.setShipPackageType(ShippingPackageType.BOX);
    resultPackage2.setTreshold(0);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage2);
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    List<PackageDetails> actualListPackagesResult =
        shippingFacadeImpl.listPackages(new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
    assertEquals(2, actualListPackagesResult.size());
    PackageDetails getResult = actualListPackagesResult.get(1);
    assertEquals("", getResult.getItemName());
    PackageDetails getResult2 = actualListPackagesResult.get(0);
    assertEquals("BOX", getResult2.getType());
    assertEquals("Code", getResult2.getCode());
    assertEquals("ITEM", getResult.getType());
    assertEquals("MerchantStore cannot be null", getResult.getCode());
    assertEquals(0, getResult.getShippingQuantity());
    assertEquals(0, getResult2.getTreshold());
    assertEquals(0.5d, getResult2.getShippingHeight(), 0.0);
    assertEquals(0.5d, getResult2.getShippingLength(), 0.0);
    assertEquals(0.5d, getResult2.getShippingMaxWeight(), 0.0);
    assertEquals(0.5d, getResult2.getShippingWeight(), 0.0);
    assertEquals(0.5d, getResult2.getShippingWidth(), 0.0);
    assertEquals(1, getResult.getTreshold());
    assertEquals(10.0d, getResult.getShippingHeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingLength(), 0.0);
    assertEquals(10.0d, getResult.getShippingMaxWeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingWeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingWidth(), 0.0);
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is ten.
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages_givenPackageBoxHeightIsTen_thenReturnSizeIsOne()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    List<PackageDetails> actualListPackagesResult =
        shippingFacadeImpl.listPackages(new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
    assertEquals(1, actualListPackagesResult.size());
    PackageDetails getResult = actualListPackagesResult.get(0);
    assertEquals("ITEM", getResult.getType());
    assertEquals("MerchantStore cannot be null", getResult.getCode());
    assertEquals(1, getResult.getTreshold());
    assertEquals(10.0d, getResult.getShippingHeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingLength(), 0.0);
    assertEquals(10.0d, getResult.getShippingMaxWeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingWeight(), 0.0);
    assertEquals(10.0d, getResult.getShippingWidth(), 0.0);
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ShippingService} {@link
   *       ShippingService#getShippingConfiguration(MerchantStore)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages_givenShippingServiceGetShippingConfigurationReturnNull()
      throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any())).thenReturn(null);

    // Act
    List<PackageDetails> actualListPackagesResult =
        shippingFacadeImpl.listPackages(new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    assertTrue(actualListPackagesResult.isEmpty());
  }

  /**
   * Test {@link ShippingFacadeImpl#listPackages(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#listPackages(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingFacadeImpl.listPackages(MerchantStore)"})
  public void testListPackages_thenReturnEmpty() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(new ArrayList<>());
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    List<PackageDetails> actualListPackagesResult =
        shippingFacadeImpl.listPackages(new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
    assertTrue(actualListPackagesResult.isEmpty());
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(new ShippingConfiguration());

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage2() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage3() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage4() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages())
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is {@code 0.5}.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage_givenPackageBoxHeightIs05_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    Package resultPackage2 = new Package();
    resultPackage2.setBoxHeight(0.5d);
    resultPackage2.setBoxLength(0.5d);
    resultPackage2.setBoxWeight(0.5d);
    resultPackage2.setBoxWidth(0.5d);
    resultPackage2.setCode("PackageDetails cannot be null");
    resultPackage2.setDefaultPackaging(false);
    resultPackage2.setMaxWeight(0.5d);
    resultPackage2.setShipPackageType(ShippingPackageType.BOX);
    resultPackage2.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage2);
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is ten.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage_givenPackageBoxHeightIsTen_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ShippingService} {@link
   *       ShippingService#getShippingConfiguration(MerchantStore)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage_givenShippingServiceGetShippingConfigurationReturnNull()
      throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any())).thenReturn(null);

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#updatePackage(String, PackageDetails, MerchantStore)}.
   *
   * <ul>
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#updatePackage(String, PackageDetails,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingFacadeImpl.updatePackage(String, PackageDetails, MerchantStore)"
  })
  public void testUpdatePackage_thenCallsGetPackages() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(new ArrayList<>());
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    PackageDetails packaging = new PackageDetails();
    packaging.setCode("Code");
    packaging.setItemName("Item Name");
    packaging.setShippingHeight(10.0d);
    packaging.setShippingLength(10.0d);
    packaging.setShippingMaxWeight(10.0d);
    packaging.setShippingQuantity(1);
    packaging.setShippingWeight(10.0d);
    packaging.setShippingWidth(10.0d);
    packaging.setTreshold(1);
    packaging.setType("Type");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shippingFacadeImpl.updatePackage("Code", packaging, new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(new ShippingConfiguration());

    // Act
    shippingFacadeImpl.deletePackage("Code", new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage2() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.deletePackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage3() throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.deletePackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage4() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages())
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> shippingFacadeImpl.deletePackage("Code", new MerchantStore()));
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is {@code 0.5}.
   *   <li>When {@code Code}.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage_givenPackageBoxHeightIs05_whenCode_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    Package resultPackage2 = new Package();
    resultPackage2.setBoxHeight(0.5d);
    resultPackage2.setBoxLength(0.5d);
    resultPackage2.setBoxWeight(0.5d);
    resultPackage2.setBoxWidth(0.5d);
    resultPackage2.setCode("Packaging unique code cannot be empty");
    resultPackage2.setDefaultPackaging(false);
    resultPackage2.setMaxWeight(0.5d);
    resultPackage2.setShipPackageType(ShippingPackageType.BOX);
    resultPackage2.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage2);
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    shippingFacadeImpl.deletePackage("Code", new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration, atLeast(1)).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Package} (default constructor) BoxHeight is ten.
   *   <li>When {@code Code}.
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage_givenPackageBoxHeightIsTen_whenCode_thenCallsGetPackages()
      throws ServiceException {
    // Arrange
    Package resultPackage = new Package();
    resultPackage.setBoxHeight(10.0d);
    resultPackage.setBoxLength(10.0d);
    resultPackage.setBoxWeight(10.0d);
    resultPackage.setBoxWidth(10.0d);
    resultPackage.setCode("MerchantStore cannot be null");
    resultPackage.setDefaultPackaging(true);
    resultPackage.setMaxWeight(10.0d);
    resultPackage.setShipPackageType(ShippingPackageType.ITEM);
    resultPackage.setTreshold(1);

    ArrayList<Package> resultPackageList = new ArrayList<>();
    resultPackageList.add(resultPackage);

    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(resultPackageList);
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    shippingFacadeImpl.deletePackage("Code", new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration, atLeast(1)).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ShippingService} {@link
   *       ShippingService#getShippingConfiguration(MerchantStore)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage_givenShippingServiceGetShippingConfigurationReturnNull()
      throws ServiceException {
    // Arrange
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any())).thenReturn(null);

    // Act
    shippingFacadeImpl.deletePackage("Code", new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
  }

  /**
   * Test {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Then calls {@link ShippingConfiguration#getPackages()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingFacadeImpl#deletePackage(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShippingFacadeImpl.deletePackage(String, MerchantStore)"})
  public void testDeletePackage_thenCallsGetPackages() throws ServiceException {
    // Arrange
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);
    when(shippingConfiguration.getPackages()).thenReturn(new ArrayList<>());
    when(shippingService.getShippingConfiguration(Mockito.<MerchantStore>any()))
        .thenReturn(shippingConfiguration);

    // Act
    shippingFacadeImpl.deletePackage("Code", new MerchantStore());

    // Assert
    verify(shippingService).getShippingConfiguration(isA(MerchantStore.class));
    verify(shippingConfiguration, atLeast(1)).getPackages();
  }

  /**
   * Test {@link ShippingFacadeImpl#convert(Country, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingFacadeImpl#convert(Country, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ShippingFacadeImpl.convert(Country, MerchantStore, Language)"
  })
  public void testConvert() throws ConversionException {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country4);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country3);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone4);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country6);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country2);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone3);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language lang = new Language();
    lang.setAuditSection(auditSection3);
    lang.setCode("Code");
    lang.setId(1);
    lang.setSortOrder(1);

    // Act
    ReadableCountry actualConvertResult = shippingFacadeImpl.convert(country, store, lang);

    // Assert
    assertEquals("Iso Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getName());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertTrue(actualConvertResult.isSupported());
    assertTrue(actualConvertResult.getZones().isEmpty());
  }
}
