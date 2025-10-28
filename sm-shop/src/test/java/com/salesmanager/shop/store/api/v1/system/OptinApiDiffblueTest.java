package com.salesmanager.shop.store.api.v1.system;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.system.PersistableOptin;
import com.salesmanager.shop.model.system.ReadableOptin;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.optin.OptinFacade;
import com.sun.security.auth.UserPrincipal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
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

    PersistableOptin persistableOptin = new PersistableOptin();
    persistableOptin.setCode("Code");
    persistableOptin.setDescription("The characteristics of someone or something");
    persistableOptin.setEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    persistableOptin.setId(1L);
    persistableOptin.setOptinType("Optin Type");
    persistableOptin.setStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    persistableOptin.setStore("Store");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableOptin));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(optinApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"id\":0,\"startDate\":null,\"endDate\":null,\"optinType\":null,\"store\":null,\"code\":null,\"description"
                        + "\":null}"));
  }
}
