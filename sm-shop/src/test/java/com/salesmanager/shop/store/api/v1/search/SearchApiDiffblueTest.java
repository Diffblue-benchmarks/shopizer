package com.salesmanager.shop.store.api.v1.search;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.SearchProductRequest;
import com.salesmanager.shop.model.entity.ValueList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.search.facade.SearchFacade;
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
      SearchApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class SearchApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private SearchApi searchApi;

  @MockBean private SearchFacade searchFacade;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link SearchApi#search(SearchProductRequest, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link SearchApi#search(SearchProductRequest, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List SearchApi.search(SearchProductRequest, MerchantStore, Language)"
  })
  public void testSearch() throws Exception {
    // Arrange
    when(searchFacade.search(
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            Mockito.<SearchProductRequest>any()))
        .thenReturn(new ArrayList<>());

    SearchProductRequest searchProductRequest = new SearchProductRequest();
    searchProductRequest.setCount(3);
    searchProductRequest.setQuery("Query");
    searchProductRequest.setStart(1);
    String content = new ObjectMapper().writeValueAsString(searchProductRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/search")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link SearchApi#autocomplete(SearchProductRequest, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link SearchApi#autocomplete(SearchProductRequest, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchApi.autocomplete(SearchProductRequest, MerchantStore, Language)"
  })
  public void testAutocomplete() throws Exception {
    // Arrange
    ValueList valueList = new ValueList();
    valueList.setValues(new ArrayList<>());
    when(searchFacade.autocompleteRequest(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(valueList);

    SearchProductRequest searchProductRequest = new SearchProductRequest();
    searchProductRequest.setCount(3);
    searchProductRequest.setQuery("Query");
    searchProductRequest.setStart(1);
    String content = new ObjectMapper().writeValueAsString(searchProductRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/search/autocomplete")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"values\":[]}"));
  }
}
