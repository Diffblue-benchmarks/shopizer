package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.shop.model.catalog.manufacturer.Manufacturer;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class LocalImageFilePathUtilsDiffblueTest {
  @InjectMocks private LocalImageFilePathUtils localImageFilePathUtils;

  @Mock private ServerConfig serverConfig;

  /**
   * Test {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@code Domain Name}.
   *   <li>Then return {@code Domain Name/static}.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.getBasePath(MerchantStore)"})
  public void testGetBasePath_givenDomainName_thenReturnDomainNameStatic() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBasePath = localImageFilePathUtils.getBasePath(store);

    // Assert
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals("Domain Name/static", actualBasePath);
  }

  /**
   * Test {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>Then return {@code http://localhost/static}.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.getBasePath(MerchantStore)"})
  public void testGetBasePath_givenNull_thenReturnHttpLocalhostStatic() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBasePath = localImageFilePathUtils.getBasePath(store);

    // Assert
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals("http://localhost/static", actualBasePath);
  }

  /**
   * Test {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@code https://example.org/example/static}.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#getBasePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.getBasePath(MerchantStore)"})
  public void testGetBasePath_thenReturnHttpsExampleOrgExampleStatic() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    // Act and Assert
    assertEquals(
        "https://example.org/example/static",
        localImageFilePathUtils.getBasePath(mock(MerchantStore.class)));
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String)} with {@code
   * store}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String)"})
  public void testBuildStaticimageUtilsWithStoreImageName() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/IMAGE/Image Name",
        actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String)} with {@code
   * store}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String)"})
  public void testBuildStaticimageUtilsWithStoreImageName2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/files/Code/IMAGE/Image Name", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String)} with {@code
   * store}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String)"})
  public void testBuildStaticimageUtilsWithStoreImageName3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/files/Code/IMAGE/Image Name", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String)} with {@code
   * store}, {@code imageName}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String)"})
  public void testBuildStaticimageUtilsWithStoreImageName_whenEmptyString() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/IMAGE/", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String)} with {@code
   * store}, {@code imageName}.
   *
   * <ul>
   *   <li>When space.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String)"})
  public void testBuildStaticimageUtilsWithStoreImageName_whenSpace() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, " ");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/IMAGE/", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code type}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String, String)"
  })
  public void testBuildStaticimageUtilsWithStoreTypeImageName() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Type", "Image Name");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/Type/Image Name",
        actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code type}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String, String)"
  })
  public void testBuildStaticimageUtilsWithStoreTypeImageName2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Type", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/files/Code/Type/Image Name", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code type}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String, String)"
  })
  public void testBuildStaticimageUtilsWithStoreTypeImageName3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Type", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/files/Code/Type/Image Name", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code type}, {@code imageName}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String, String)"
  })
  public void testBuildStaticimageUtilsWithStoreTypeImageName_whenEmptyString() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Type", "");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/Type/", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code type}, {@code imageName}.
   *
   * <ul>
   *   <li>When space.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStaticimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildStaticimageUtils(MerchantStore, String, String)"
  })
  public void testBuildStaticimageUtilsWithStoreTypeImageName_whenSpace() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildStaticimageUtilsResult =
        localImageFilePathUtils.buildStaticimageUtils(store, "Type", " ");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/Type/", actualBuildStaticimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore, Manufacturer,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore,
   * Manufacturer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildManufacturerimageUtils(MerchantStore, Manufacturer, String)"
  })
  public void testBuildManufacturerimageUtils() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    Manufacturer manufacturer = mock(Manufacturer.class);
    when(manufacturer.getId()).thenReturn(1L);

    // Act
    String actualBuildManufacturerimageUtilsResult =
        localImageFilePathUtils.buildManufacturerimageUtils(store, manufacturer, "Image Name");

    // Assert
    verify(store).getCode();
    verify(manufacturer).getId();
    assertEquals(
        "https://example.org/example/static/Code/MANUFACTURER/1/Image Name",
        actualBuildManufacturerimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore, Manufacturer,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore,
   * Manufacturer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildManufacturerimageUtils(MerchantStore, Manufacturer, String)"
  })
  public void testBuildManufacturerimageUtils2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    Manufacturer manufacturer = mock(Manufacturer.class);
    when(manufacturer.getId()).thenReturn(1L);

    // Act
    String actualBuildManufacturerimageUtilsResult =
        localImageFilePathUtils.buildManufacturerimageUtils(store, manufacturer, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(manufacturer).getId();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/Code/MANUFACTURER/1/Image Name",
        actualBuildManufacturerimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore, Manufacturer,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildManufacturerimageUtils(MerchantStore,
   * Manufacturer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildManufacturerimageUtils(MerchantStore, Manufacturer, String)"
  })
  public void testBuildManufacturerimageUtils3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    Manufacturer manufacturer = mock(Manufacturer.class);
    when(manufacturer.getId()).thenReturn(1L);

    // Act
    String actualBuildManufacturerimageUtilsResult =
        localImageFilePathUtils.buildManufacturerimageUtils(store, manufacturer, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(manufacturer).getId();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/Code/MANUFACTURER/1/Image Name",
        actualBuildManufacturerimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, Product, String)}
   * with {@code store}, {@code product}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * Product, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, Product, String)"
  })
  public void testBuildProductimageUtilsWithStoreProductImageName() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    Product product = mock(Product.class);
    when(product.getSku()).thenReturn("Sku");

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, product, "Image Name");

    // Assert
    verify(product).getSku();
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, Product, String)}
   * with {@code store}, {@code product}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * Product, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, Product, String)"
  })
  public void testBuildProductimageUtilsWithStoreProductImageName2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    Product product = mock(Product.class);
    when(product.getSku()).thenReturn("Sku");

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, product, "Image Name");

    // Assert
    verify(product).getSku();
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, Product, String)}
   * with {@code store}, {@code product}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * Product, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, Product, String)"
  })
  public void testBuildProductimageUtilsWithStoreProductImageName3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    Product product = mock(Product.class);
    when(product.getSku()).thenReturn("Sku");

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, product, "Image Name");

    // Assert
    verify(product).getSku();
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code sku}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildProductimageUtilsWithStoreSkuImageName() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code sku}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildProductimageUtilsWithStoreSkuImageName2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore, String, String)} with
   * {@code store}, {@code sku}, {@code imageName}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildProductimageUtilsWithStoreSkuImageName3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBuildProductimageUtilsResult =
        localImageFilePathUtils.buildProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/products/Code/Sku/LARGE/Image Name",
        actualBuildProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore, String,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildLargeProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildLargeProductimageUtils() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildLargeProductimageUtilsResult =
        localImageFilePathUtils.buildLargeProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/products/Code/Sku/LARGE/Image Name",
        actualBuildLargeProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore, String,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildLargeProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildLargeProductimageUtils2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBuildLargeProductimageUtilsResult =
        localImageFilePathUtils.buildLargeProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/products/Code/Sku/LARGE/Image Name",
        actualBuildLargeProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore, String,
   * String)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildLargeProductimageUtils(MerchantStore,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildLargeProductimageUtils(MerchantStore, String, String)"
  })
  public void testBuildLargeProductimageUtils3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBuildLargeProductimageUtilsResult =
        localImageFilePathUtils.buildLargeProductimageUtils(store, "Sku", "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/products/Code/Sku/LARGE/Image Name",
        actualBuildLargeProductimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStoreLogoFilePath(MerchantStore)"})
  public void testBuildStoreLogoFilePath() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getStoreLogo()).thenReturn("Store Logo");

    // Act
    String actualBuildStoreLogoFilePathResult =
        localImageFilePathUtils.buildStoreLogoFilePath(store);

    // Assert
    verify(store).getCode();
    verify(store).getStoreLogo();
    assertEquals(
        "https://example.org/example/static/files/Code/LOGO/Store Logo",
        actualBuildStoreLogoFilePathResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@code Domain Name/static/files/Code/LOGO/Store Logo}.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStoreLogoFilePath(MerchantStore)"})
  public void testBuildStoreLogoFilePath_thenReturnDomainNameStaticFilesCodeLogoStoreLogo() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");
    when(store.getStoreLogo()).thenReturn("Store Logo");

    // Act
    String actualBuildStoreLogoFilePathResult =
        localImageFilePathUtils.buildStoreLogoFilePath(store);

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(store).getStoreLogo();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/files/Code/LOGO/Store Logo", actualBuildStoreLogoFilePathResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@code http://localhost/static/files/Code/LOGO/Store Logo}.
   * </ul>
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#buildStoreLogoFilePath(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.buildStoreLogoFilePath(MerchantStore)"})
  public void testBuildStoreLogoFilePath_thenReturnHttpLocalhostStaticFilesCodeLogoStoreLogo() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);
    when(store.getStoreLogo()).thenReturn("Store Logo");

    // Act
    String actualBuildStoreLogoFilePathResult =
        localImageFilePathUtils.buildStoreLogoFilePath(store);

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(store).getStoreLogo();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/files/Code/LOGO/Store Logo", actualBuildStoreLogoFilePathResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}.
   *
   * <p>Method under test: {@link
   * LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductPropertyimageUtils(MerchantStore, String)"
  })
  public void testBuildProductPropertyimageUtils() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    LocalImageFilePathUtils localImageFilePathUtils = new LocalImageFilePathUtils();
    localImageFilePathUtils.setContentUrlPath("https://example.org/example");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    String actualBuildProductPropertyimageUtilsResult =
        localImageFilePathUtils.buildProductPropertyimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    assertEquals(
        "https://example.org/example/static/files/Code/PROPERTY/Image Name",
        actualBuildProductPropertyimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}.
   *
   * <p>Method under test: {@link
   * LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductPropertyimageUtils(MerchantStore, String)"
  })
  public void testBuildProductPropertyimageUtils2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn("Domain Name");

    // Act
    String actualBuildProductPropertyimageUtilsResult =
        localImageFilePathUtils.buildProductPropertyimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store, atLeast(1)).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "Domain Name/static/files/Code/PROPERTY/Image Name",
        actualBuildProductPropertyimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}.
   *
   * <p>Method under test: {@link
   * LocalImageFilePathUtils#buildProductPropertyimageUtils(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String LocalImageFilePathUtils.buildProductPropertyimageUtils(MerchantStore, String)"
  })
  public void testBuildProductPropertyimageUtils3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(serverConfig.getApplicationHost()).thenReturn("localhost");

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");
    when(store.getDomainName()).thenReturn(null);

    // Act
    String actualBuildProductPropertyimageUtilsResult =
        localImageFilePathUtils.buildProductPropertyimageUtils(store, "Image Name");

    // Assert
    verify(store).getCode();
    verify(store).getDomainName();
    verify(serverConfig).getApplicationHost();
    assertEquals(
        "http://localhost/static/files/Code/PROPERTY/Image Name",
        actualBuildProductPropertyimageUtilsResult);
  }

  /**
   * Test {@link LocalImageFilePathUtils#getContextPath()}.
   *
   * <p>Method under test: {@link LocalImageFilePathUtils#getContextPath()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LocalImageFilePathUtils.getContextPath()"})
  public void testGetContextPath() {
    // Arrange, Act and Assert
    assertNull(new LocalImageFilePathUtils().getContextPath());
  }
}
