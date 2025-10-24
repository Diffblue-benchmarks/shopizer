package com.salesmanager.shop.store.api.v1.system;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.system.PersistableOptin;
import com.salesmanager.shop.model.system.ReadableOptin;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.optin.OptinFacade;
import com.sun.security.auth.UserPrincipal;
import java.sql.Date;
import javax.servlet.http.HttpServletRequest;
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
      OptinApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OptinApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private OptinApi optinApi;

  @MockBean private OptinFacade optinFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link OptinApi#create(PersistableOptin, MerchantStore, Language, HttpServletRequest)}.
   *
   * <p>Method under test: {@link OptinApi#create(PersistableOptin, MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOptin OptinApi.create(PersistableOptin, MerchantStore, Language, HttpServletRequest)"
  })
  public void testCreate() throws Exception {
    // Arrange
    when(optinFacade.create(
            Mockito.<PersistableOptin>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ReadableOptin());
    MockHttpServletRequestBuilder postResult = MockMvcRequestBuilders.post("/api/v1/private/optin");
    postResult.principal(new UserPrincipal("principal"));
    Date endDate = mock(Date.class);
    when(endDate.getTime()).thenReturn(10L);
    Date startDate = mock(Date.class);
    when(startDate.getTime()).thenReturn(10L);

    PersistableOptin persistableOptin = new PersistableOptin();
    persistableOptin.setCode("Code");
    persistableOptin.setDescription("The characteristics of someone or something");
    persistableOptin.setEndDate(endDate);
    persistableOptin.setId(1L);
    persistableOptin.setOptinType("Optin Type");
    persistableOptin.setStartDate(startDate);
    persistableOptin.setStore("Store");
    String content = new ObjectMapper().writeValueAsString(persistableOptin);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(optinApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":0,\"startDate\":null,\"endDate\":null,\"optinType\":null,\"store\":null,\"code\":null,\"description"
                        + "\":null}"));
  }
}
