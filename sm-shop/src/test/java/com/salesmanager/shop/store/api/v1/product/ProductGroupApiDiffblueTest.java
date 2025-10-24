package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.ReadableProductList;
import com.salesmanager.shop.model.catalog.product.group.ProductGroup;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.items.facade.ProductItemsFacade;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
      ProductGroupApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductGroupApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductGroupApi productGroupApi;

  @MockBean private ProductItemsFacade productItemsFacade;

  @MockBean private ProductService productService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductGroupApi#creteGroup(ProductGroup, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#creteGroup(ProductGroup, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductGroup ProductGroupApi.creteGroup(ProductGroup, MerchantStore, Language, HttpServletResponse)"
  })
  public void testCreteGroup() throws Exception {
    // Arrange
    ProductGroup productGroup = new ProductGroup();
    productGroup.setActive(true);
    productGroup.setCode("Code");
    productGroup.setId(1L);
    when(productItemsFacade.createProductGroup(
            Mockito.<ProductGroup>any(), Mockito.<MerchantStore>any()))
        .thenReturn(productGroup);

    ProductGroup productGroup2 = new ProductGroup();
    productGroup2.setActive(true);
    productGroup2.setCode("Code");
    productGroup2.setId(1L);
    String content = new ObjectMapper().writeValueAsString(productGroup2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/products/group")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"code\":\"Code\",\"active\":true,\"id\":1}"));
  }

  /**
   * Test {@link ProductGroupApi#updateGroup(ProductGroup, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#updateGroup(ProductGroup, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductGroupApi.updateGroup(ProductGroup, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testUpdateGroup() throws Exception {
    // Arrange
    doNothing()
        .when(productItemsFacade)
        .updateProductGroup(
            Mockito.<String>any(), Mockito.<ProductGroup>any(), Mockito.<MerchantStore>any());

    ProductGroup productGroup = new ProductGroup();
    productGroup.setActive(true);
    productGroup.setCode("Code");
    productGroup.setId(1L);
    String content = new ObjectMapper().writeValueAsString(productGroup);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/products/group/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductGroupApi#list(MerchantStore, Language, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#list(MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductGroupApi.list(MerchantStore, Language, HttpServletResponse)"
  })
  public void testList() throws Exception {
    // Arrange
    when(productItemsFacade.listProductGroups(
            Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/groups");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ProductGroupApi#getProductItemsByGroup(String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableProductList} (default constructor) Number is ten.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductGroupApi#getProductItemsByGroup(String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductGroupApi.getProductItemsByGroup(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetProductItemsByGroup_givenReadableProductListNumberIsTen_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productItemsFacade.listItemsByGroup(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products/group/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductGroupApi#getProductItemsByGroup(String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductGroupApi#getProductItemsByGroup(String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductGroupApi.getProductItemsByGroup(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetProductItemsByGroup_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    when(productItemsFacade.listItemsByGroup(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products/group/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductGroupApi#addProductToGroup(Long, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#addProductToGroup(Long, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductGroupApi.addProductToGroup(Long, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testAddProductToGroup() throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any())).thenThrow(new RuntimeException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post(
            "/api/v1/private/products/{productId}/group/{code}", 1L, "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductGroupApi#removeProductFromGroup(Long, String, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#removeProductFromGroup(Long, String,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductGroupApi.removeProductFromGroup(Long, String, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testRemoveProductFromGroup() throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any())).thenThrow(new RuntimeException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/products/{productId}/group/{code}", 1L, "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductGroupApi#deleteGroup(String, MerchantStore, Language, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductGroupApi#deleteGroup(String, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductGroupApi.deleteGroup(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testDeleteGroup() throws Exception {
    // Arrange
    doNothing()
        .when(productItemsFacade)
        .deleteGroup(Mockito.<String>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/products/group/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productGroupApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
