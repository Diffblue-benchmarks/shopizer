package com.salesmanager.shop.store.api.v2.product;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.product.variantGroup.PersistableProductVariantGroup;
import com.salesmanager.shop.model.catalog.product.product.variantGroup.ReadableProductVariantGroup;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductVariantGroupFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductVariantGroupApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductVariantGroupApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductVariantGroupApi productVariantGroupApi;

  @MockBean private ProductVariantGroupFacade productVariantGroupFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link ProductVariantGroupApi#create(PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link
   *       ProductVariantGroupFacade#create(PersistableProductVariantGroup, MerchantStore,
   *       Language)} return one.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#create(PersistableProductVariantGroup,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantGroupApi.create(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantGroupFacadeCreateReturnOne_thenStatusIsCreated()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.create(
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/productVariantGroup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#create(PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link
   *       ProductVariantGroupFacade#create(PersistableProductVariantGroup, MerchantStore,
   *       Language)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#create(PersistableProductVariantGroup,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantGroupApi.create(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantGroupFacadeCreateThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.create(
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/productVariantGroup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#create(PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#create(PersistableProductVariantGroup,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantGroupApi.create(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantGroupFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/productVariantGroup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#create(PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#create(PersistableProductVariantGroup,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantGroupApi.create(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.create(
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/productVariantGroup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#create(PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#create(PersistableProductVariantGroup,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantGroupApi.create(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.create(
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/productVariantGroup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#update(Long, PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#update(Long,
   *       PersistableProductVariantGroup, MerchantStore, Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#update(Long,
   * PersistableProductVariantGroup, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.update(Long, PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantGroupFacadeUpdateDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/productVariantGroup/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductVariantGroupApi#update(Long, PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#update(Long,
   *       PersistableProductVariantGroup, MerchantStore, Language)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#update(Long,
   * PersistableProductVariantGroup, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.update(Long, PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantGroupFacadeUpdateThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(productVariantGroupFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/productVariantGroup/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#update(Long, PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#update(Long,
   * PersistableProductVariantGroup, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.update(Long, PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantGroupFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/productVariantGroup/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#update(Long, PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#update(Long,
   * PersistableProductVariantGroup, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.update(Long, PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testUpdate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/productVariantGroup/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#update(Long, PersistableProductVariantGroup, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#update(Long,
   * PersistableProductVariantGroup, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.update(Long, PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testUpdate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariantGroup>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductVariantGroup persistableProductVariantGroup =
        new PersistableProductVariantGroup();
    persistableProductVariantGroup.setId(1L);
    persistableProductVariantGroup.setproductVariants(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableProductVariantGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/productVariantGroup/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#get(Long,
   *       MerchantStore, Language)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariantGroup ProductVariantGroupApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenProductVariantGroupFacadeGetThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariantGroup ProductVariantGroupApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenProductVariantGroupFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableProductVariantGroup} (default constructor) Id is one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariantGroup ProductVariantGroupApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenReadableProductVariantGroupIdIsOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductVariantGroup readableProductVariantGroup = new ReadableProductVariantGroup();
    readableProductVariantGroup.setId(1L);
    readableProductVariantGroup.setImages(new ArrayList<>());
    readableProductVariantGroup.setproductVariants(new ArrayList<>());
    when(productVariantGroupFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductVariantGroup);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"id\":1,\"images\":[],\"productVariants\":[]}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariantGroup ProductVariantGroupApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    ReadableProductVariantGroup readableProductVariantGroup = new ReadableProductVariantGroup();
    readableProductVariantGroup.setId(1L);
    readableProductVariantGroup.setImages(new ArrayList<>());
    readableProductVariantGroup.setproductVariants(new ArrayList<>());
    when(productVariantGroupFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductVariantGroup);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariantGroup ProductVariantGroupApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenUserFacadeAuthorizedGroupThrowUnauthorizedException() throws Exception {
    // Arrange
    ReadableProductVariantGroup readableProductVariantGroup = new ReadableProductVariantGroup();
    readableProductVariantGroup.setId(1L);
    readableProductVariantGroup.setImages(new ArrayList<>());
    readableProductVariantGroup.setproductVariants(new ArrayList<>());
    when(productVariantGroupFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductVariantGroup);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#delete(Long,
   *       Long, MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroupApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenProductVariantGroupFacadeDeleteDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#delete(Long,
   *       Long, MerchantStore)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroupApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenProductVariantGroupFacadeDeleteThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(productVariantGroupFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroupApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenProductVariantGroupFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroupApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroupApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/productVariantGroup/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade} {@link ProductVariantGroupFacade#list(Long,
   *       MerchantStore, Language, int, int)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#list(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantGroupApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenProductVariantGroupFacadeListThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantGroupFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/productVariantGroup", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#list(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantGroupApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenProductVariantGroupFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/productVariantGroup", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#list(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantGroupApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenReadableEntityListItemsIsArrayList_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableEntityList<ReadableProductVariantGroup> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productVariantGroupFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/productVariantGroup", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"items\":[]}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#list(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantGroupApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableProductVariantGroup> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productVariantGroupFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/productVariantGroup", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#list(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantGroupApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenUserFacadeAuthorizedGroupThrowUnauthorizedException() throws Exception {
    // Arrange
    ReadableEntityList<ReadableProductVariantGroup> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productVariantGroupFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/productVariantGroup", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.removeImage(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveImage() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(productVariantGroupFacade)
        .removeImage(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v2/private/product/productVariantGroup/{id}/image/{imageId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantGroupFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.removeImage(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveImage_givenProductVariantGroupFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v2/private/product/productVariantGroup/{id}/image/{imageId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.removeImage(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveImage_givenUserFacadeAuthenticatedUserReturnNull() throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .removeImage(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v2/private/product/productVariantGroup/{id}/image/{imageId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.removeImage(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveImage_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .removeImage(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v2/private/product/productVariantGroup/{id}/image/{imageId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantGroupApi#removeImage(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantGroupApi.removeImage(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveImage_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(productVariantGroupFacade)
        .removeImage(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v2/private/product/productVariantGroup/{id}/image/{imageId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
