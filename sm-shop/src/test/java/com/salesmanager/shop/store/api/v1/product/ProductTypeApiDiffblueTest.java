package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.type.PersistableProductType;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductTypeList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductTypeFacade;
import java.util.ArrayList;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductTypeApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductTypeApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductTypeApi productTypeApi;

  @MockBean private ProductTypeFacade productTypeFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductTypeApi#list(int, int, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#list(int, int, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductTypeList ProductTypeApi.list(int, int, MerchantStore, Language)"
  })
  public void testList() throws Exception {
    // Arrange
    ReadableProductTypeList readableProductTypeList = new ReadableProductTypeList();
    readableProductTypeList.setList(new ArrayList<>());
    readableProductTypeList.setNumber(10);
    readableProductTypeList.setRecordsFiltered(1);
    readableProductTypeList.setRecordsTotal(1L);
    readableProductTypeList.setTotalPages(3);
    when(productTypeFacade.getByMerchant(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableProductTypeList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/product/types");
    MockHttpServletRequestBuilder paramResult = getResult.param("count", String.valueOf(1));
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"list\":[]}"));
  }

  /**
   * Test {@link ProductTypeApi#get(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProductType ProductTypeApi.get(Long, MerchantStore, Language)"})
  public void testGet() throws Exception {
    // Arrange
    ReadableProductType readableProductType = new ReadableProductType();
    readableProductType.setAllowAddToCart(true);
    readableProductType.setCode("Code");
    readableProductType.setDescription(new ProductTypeDescription());
    readableProductType.setId(1L);
    readableProductType.setVisible(true);
    when(productTypeFacade.get(
            Mockito.<MerchantStore>any(), Mockito.<Long>any(), Mockito.<Language>any()))
        .thenReturn(readableProductType);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/type/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"allowAddToCart\":true,\"description\":{\"id\":0,\"language\":null,\"name"
                        + "\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null"
                        + ",\"title\":null}}"));
  }

  /**
   * Test {@link ProductTypeApi#exists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductTypeApi.exists(String, MerchantStore, Language)"
  })
  public void testExists() throws Exception {
    // Arrange
    when(productTypeFacade.exists(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/type/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductTypeApi#create(PersistableProductType, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#create(PersistableProductType, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductTypeApi.create(PersistableProductType, MerchantStore, Language)"
  })
  public void testCreate() throws Exception {
    // Arrange
    when(productTypeFacade.save(
            Mockito.<PersistableProductType>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductType persistableProductType = new PersistableProductType();
    persistableProductType.setAllowAddToCart(true);
    persistableProductType.setCode("Code");
    persistableProductType.setDescriptions(new ArrayList<>());
    persistableProductType.setId(1L);
    persistableProductType.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductType);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/type")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductTypeApi#update(PersistableProductType, Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#update(PersistableProductType, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductTypeApi.update(PersistableProductType, Long, MerchantStore, Language)"
  })
  public void testUpdate() throws Exception {
    // Arrange
    doNothing()
        .when(productTypeFacade)
        .update(
            Mockito.<PersistableProductType>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableProductType persistableProductType = new PersistableProductType();
    persistableProductType.setAllowAddToCart(true);
    persistableProductType.setCode("Code");
    persistableProductType.setDescriptions(new ArrayList<>());
    persistableProductType.setId(1L);
    persistableProductType.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductType);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/type/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductTypeApi#delete(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductTypeApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductTypeApi.delete(Long, MerchantStore, Language)"})
  public void testDelete() throws Exception {
    // Arrange
    doNothing()
        .when(productTypeFacade)
        .delete(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/type/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productTypeApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
