package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.catalog.product.manufacturer.ManufacturerService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.manufacturer.ManufacturerDescription;
import com.salesmanager.shop.model.catalog.manufacturer.PersistableManufacturer;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturerList;
import com.salesmanager.shop.model.entity.ListCriteria;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.manufacturer.facade.ManufacturerFacade;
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
      ProductManufacturerApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductManufacturerApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private ManufacturerFacade manufacturerFacade;

  @MockBean private ManufacturerService manufacturerService;

  @Autowired private ProductManufacturerApi productManufacturerApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductManufacturerApi#create(PersistableManufacturer, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#create(PersistableManufacturer,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableManufacturer ProductManufacturerApi.create(PersistableManufacturer, MerchantStore, Language, HttpServletResponse)"
  })
  public void testCreate_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    doThrow(new Exception())
        .when(manufacturerFacade)
        .saveOrUpdateManufacturer(
            Mockito.<PersistableManufacturer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableManufacturer persistableManufacturer = new PersistableManufacturer();
    persistableManufacturer.setCode("Code");
    persistableManufacturer.setDescriptions(new ArrayList<>());
    persistableManufacturer.setId(1L);
    persistableManufacturer.setOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableManufacturer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/manufacturer")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductManufacturerApi#create(PersistableManufacturer, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#create(PersistableManufacturer,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableManufacturer ProductManufacturerApi.create(PersistableManufacturer, MerchantStore, Language, HttpServletResponse)"
  })
  public void testCreate_thenStatusIsCreated() throws Exception {
    // Arrange
    doNothing()
        .when(manufacturerFacade)
        .saveOrUpdateManufacturer(
            Mockito.<PersistableManufacturer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableManufacturer persistableManufacturer = new PersistableManufacturer();
    persistableManufacturer.setCode("Code");
    persistableManufacturer.setDescriptions(new ArrayList<>());
    persistableManufacturer.setId(1L);
    persistableManufacturer.setOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableManufacturer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/manufacturer")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"id\":1,\"code\":\"Code\",\"order\":1,\"descriptions\":[]}"));
  }

  /**
   * Test {@link ProductManufacturerApi#get(Long, MerchantStore, Language, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableManufacturer} (default constructor) Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#get(Long, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableManufacturer ProductManufacturerApi.get(Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGet_givenReadableManufacturerCodeIsCode_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableManufacturer readableManufacturer = new ReadableManufacturer();
    readableManufacturer.setCode("Code");
    readableManufacturer.setDescription(new ManufacturerDescription());
    readableManufacturer.setId(1L);
    readableManufacturer.setOrder(1);
    when(manufacturerFacade.getManufacturer(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableManufacturer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/manufacturer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null"
                        + ",\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ProductManufacturerApi#get(Long, MerchantStore, Language, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#get(Long, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableManufacturer ProductManufacturerApi.get(Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGet_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    when(manufacturerFacade.getManufacturer(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/manufacturer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductManufacturerApi#listByStore(MerchantStore, Language, String, Integer,
   * Integer)}.
   *
   * <p>Method under test: {@link ProductManufacturerApi#listByStore(MerchantStore, Language,
   * String, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableManufacturerList ProductManufacturerApi.listByStore(MerchantStore, Language, String, Integer, Integer)"
  })
  public void testListByStore() throws Exception {
    // Arrange
    ReadableManufacturerList readableManufacturerList = new ReadableManufacturerList();
    readableManufacturerList.setManufacturers(new ArrayList<>());
    readableManufacturerList.setNumber(10);
    readableManufacturerList.setRecordsFiltered(1);
    readableManufacturerList.setRecordsTotal(1L);
    readableManufacturerList.setTotalPages(3);
    when(manufacturerFacade.listByStore(
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableManufacturerList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/manufacturers");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"manufacturers\":[]}"));
  }

  /**
   * Test {@link ProductManufacturerApi#list(Long, MerchantStore, Language, HttpServletResponse)}
   * with {@code id}, {@code merchantStore}, {@code language}, {@code response}.
   *
   * <p>Method under test: {@link ProductManufacturerApi#list(Long, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductManufacturerApi.list(Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testListWithIdMerchantStoreLanguageResponse() throws Exception {
    // Arrange
    when(manufacturerFacade.getByProductInCategory(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<Long>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{id}/manufacturer", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ProductManufacturerApi#list(MerchantStore, Language, String, Integer, Integer)}
   * with {@code merchantStore}, {@code language}, {@code name}, {@code page}, {@code count}.
   *
   * <p>Method under test: {@link ProductManufacturerApi#list(MerchantStore, Language, String,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableManufacturerList ProductManufacturerApi.list(MerchantStore, Language, String, Integer, Integer)"
  })
  public void testListWithMerchantStoreLanguageNamePageCount() throws Exception {
    // Arrange
    ReadableManufacturerList readableManufacturerList = new ReadableManufacturerList();
    readableManufacturerList.setManufacturers(new ArrayList<>());
    readableManufacturerList.setNumber(10);
    readableManufacturerList.setRecordsFiltered(1);
    readableManufacturerList.setRecordsTotal(1L);
    readableManufacturerList.setTotalPages(3);
    when(manufacturerFacade.getAllManufacturers(
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableManufacturerList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/manufacturers");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"manufacturers\":[]}"));
  }

  /**
   * Test {@link ProductManufacturerApi#exists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductManufacturerApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductManufacturerApi.exists(String, MerchantStore, Language)"
  })
  public void testExists() throws Exception {
    // Arrange
    when(manufacturerFacade.manufacturerExist(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/manufacturer/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductManufacturerApi#update(Long, PersistableManufacturer, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#update(Long, PersistableManufacturer,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductManufacturerApi.update(Long, PersistableManufacturer, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdate_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    doThrow(new Exception())
        .when(manufacturerFacade)
        .saveOrUpdateManufacturer(
            Mockito.<PersistableManufacturer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableManufacturer persistableManufacturer = new PersistableManufacturer();
    persistableManufacturer.setCode("Code");
    persistableManufacturer.setDescriptions(new ArrayList<>());
    persistableManufacturer.setId(1L);
    persistableManufacturer.setOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableManufacturer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/manufacturer/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link ProductManufacturerApi#update(Long, PersistableManufacturer, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductManufacturerApi#update(Long, PersistableManufacturer,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductManufacturerApi.update(Long, PersistableManufacturer, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdate_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(manufacturerFacade)
        .saveOrUpdateManufacturer(
            Mockito.<PersistableManufacturer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableManufacturer persistableManufacturer = new PersistableManufacturer();
    persistableManufacturer.setCode("Code");
    persistableManufacturer.setDescriptions(new ArrayList<>());
    persistableManufacturer.setId(1L);
    persistableManufacturer.setOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableManufacturer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/manufacturer/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductManufacturerApi#delete(Long, MerchantStore, Language, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductManufacturerApi#delete(Long, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductManufacturerApi.delete(Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testDelete() throws Exception {
    // Arrange
    when(manufacturerService.getById(Mockito.<Long>any())).thenThrow(new RuntimeException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/manufacturer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productManufacturerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }
}
