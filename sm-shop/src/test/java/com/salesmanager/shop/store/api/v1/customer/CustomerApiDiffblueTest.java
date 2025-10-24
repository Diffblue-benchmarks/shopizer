package com.salesmanager.shop.store.api.v1.customer;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.customer.CustomerCriteria;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.model.customer.PersistableCustomer;
import com.salesmanager.shop.model.customer.ReadableCustomer;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.populator.customer.ReadableCustomerList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import com.sun.security.auth.UserPrincipal;
import java.util.ArrayList;
import java.util.List;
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
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(
    classes = {
      CustomerApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomerApiDiffblueTest {
  @Autowired private CustomerApi customerApi;

  @MockBean private CustomerFacade customerFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link CustomerApi#create(MerchantStore, Language, PersistableCustomer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableCustomer} (default constructor) Attributes is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#create(MerchantStore, Language, PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomer CustomerApi.create(MerchantStore, Language, PersistableCustomer)"
  })
  public void testCreate_givenReadableCustomerAttributesIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    ReadableCustomer readableCustomer = new ReadableCustomer();
    readableCustomer.setAttributes(new ArrayList<>());
    readableCustomer.setBilling(billing);
    readableCustomer.setDelivery(delivery);
    readableCustomer.setEmailAddress("42 Main St");
    readableCustomer.setFirstName("Jane");
    readableCustomer.setGender("Gender");
    readableCustomer.setGroups(new ArrayList<>());
    readableCustomer.setId(1L);
    readableCustomer.setLanguage("en");
    readableCustomer.setLastName("Doe");
    readableCustomer.setProvider("Provider");
    readableCustomer.setRating(10.0d);
    readableCustomer.setRatingCount(3);
    readableCustomer.setStoreCode("Store Code");
    readableCustomer.setUserName("janedoe");
    when(customerFacade.create(
            Mockito.<PersistableCustomer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableCustomer);

    Address billing2 = new Address();
    billing2.setAddress("42 Main St");
    billing2.setBillingAddress(true);
    billing2.setBilstateOther("Bilstate Other");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry("GB");
    billing2.setCountryCode("GB");
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPhone("6625550144");
    billing2.setPostalCode("Postal Code");
    billing2.setStateProvince("MD");
    billing2.setZone("Zone");

    Address delivery2 = new Address();
    delivery2.setAddress("42 Main St");
    delivery2.setBillingAddress(true);
    delivery2.setBilstateOther("Bilstate Other");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry("GB");
    delivery2.setCountryCode("GB");
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPhone("6625550144");
    delivery2.setPostalCode("Postal Code");
    delivery2.setStateProvince("MD");
    delivery2.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing2);
    persistableCustomer.setDelivery(delivery2);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/customer")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"emailAddress\":\"42 Main St\",\"billing\":{\"postalCode\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName"
                        + "\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":\"Company\",\"phone\":\"6625550144\","
                        + "\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude"
                        + "\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"delivery\":{\"postalCode\":\"Postal Code\","
                        + "\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":"
                        + "\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress"
                        + "\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"gender\":\"Gender\""
                        + ",\"language\":\"en\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"provider\":\"Provider\",\"storeCode\":\"Store"
                        + " Code\",\"userName\":\"janedoe\",\"rating\":10.0,\"ratingCount\":3,\"attributes\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link CustomerApi#create(MerchantStore, Language, PersistableCustomer)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#create(MerchantStore, Language, PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomer CustomerApi.create(MerchantStore, Language, PersistableCustomer)"
  })
  public void testCreate_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(customerFacade.create(
            Mockito.<PersistableCustomer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/customer")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#update(Long, MerchantStore, PersistableCustomer)} with {@code id},
   * {@code merchantStore}, {@code customer}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#update(Long, MerchantStore, PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCustomer CustomerApi.update(Long, MerchantStore, PersistableCustomer)"
  })
  public void testUpdateWithIdMerchantStoreCustomer_thenStatusIsOk() throws Exception {
    // Arrange
    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    when(customerFacade.update(Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any()))
        .thenReturn(persistableCustomer);

    Address billing2 = new Address();
    billing2.setAddress("42 Main St");
    billing2.setBillingAddress(true);
    billing2.setBilstateOther("Bilstate Other");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry("GB");
    billing2.setCountryCode("GB");
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPhone("6625550144");
    billing2.setPostalCode("Postal Code");
    billing2.setStateProvince("MD");
    billing2.setZone("Zone");

    Address delivery2 = new Address();
    delivery2.setAddress("42 Main St");
    delivery2.setBillingAddress(true);
    delivery2.setBilstateOther("Bilstate Other");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry("GB");
    delivery2.setCountryCode("GB");
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPhone("6625550144");
    delivery2.setPostalCode("Postal Code");
    delivery2.setStateProvince("MD");
    delivery2.setZone("Zone");

    PersistableCustomer persistableCustomer2 = new PersistableCustomer();
    persistableCustomer2.setAttributes(new ArrayList<>());
    persistableCustomer2.setBilling(billing2);
    persistableCustomer2.setDelivery(delivery2);
    persistableCustomer2.setEmailAddress("42 Main St");
    persistableCustomer2.setFirstName("Jane");
    persistableCustomer2.setGender("Gender");
    persistableCustomer2.setGroups(new ArrayList<>());
    persistableCustomer2.setId(1L);
    persistableCustomer2.setLanguage("en");
    persistableCustomer2.setLastName("Doe");
    persistableCustomer2.setPassword("iloveyou");
    persistableCustomer2.setProvider("Provider");
    persistableCustomer2.setRating(10.0d);
    persistableCustomer2.setRatingCount(3);
    persistableCustomer2.setRepeatPassword("iloveyou");
    persistableCustomer2.setStoreCode("Store Code");
    persistableCustomer2.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/customer/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"emailAddress\":\"42 Main St\",\"billing\":{\"postalCode\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName"
                        + "\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":\"Company\",\"phone\":\"6625550144\","
                        + "\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude"
                        + "\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"delivery\":{\"postalCode\":\"Postal Code\","
                        + "\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":"
                        + "\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress"
                        + "\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"gender\":\"Gender\""
                        + ",\"language\":\"en\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"provider\":\"Provider\",\"storeCode\":\"Store"
                        + " Code\",\"userName\":\"janedoe\",\"rating\":10.0,\"ratingCount\":3,\"password\":\"iloveyou\",\"repeatPassword\":"
                        + "\"iloveyou\",\"attributes\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link CustomerApi#update(Long, MerchantStore, PersistableCustomer)} with {@code id},
   * {@code merchantStore}, {@code customer}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#update(Long, MerchantStore, PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCustomer CustomerApi.update(Long, MerchantStore, PersistableCustomer)"
  })
  public void testUpdateWithIdMerchantStoreCustomer_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(customerFacade.update(Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new UnauthorizedException());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/customer/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#update(MerchantStore, PersistableCustomer, HttpServletRequest)} with
   * {@code merchantStore}, {@code customer}, {@code request}.
   *
   * <ul>
   *   <li>Then throw {@link UnauthorizedException}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#update(MerchantStore, PersistableCustomer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCustomer CustomerApi.update(MerchantStore, PersistableCustomer, HttpServletRequest)"
  })
  public void testUpdateWithMerchantStoreCustomerRequest_thenThrowUnauthorizedException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerApi customerApi = new CustomerApi();
    MerchantStore merchantStore = mock(MerchantStore.class);
    PersistableCustomer customer = mock(PersistableCustomer.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenThrow(new UnauthorizedException());

    // Act and Assert
    assertThrows(
        UnauthorizedException.class,
        () ->
            customerApi.update(merchantStore, customer, new XssHttpServletRequestWrapper(request)));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link CustomerApi#updateAddress(Long, MerchantStore, PersistableCustomer)}.
   *
   * <ul>
   *   <li>Given {@link CustomerFacade} {@link CustomerFacade#updateAddress(PersistableCustomer,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#updateAddress(Long, MerchantStore,
   * PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.updateAddress(Long, MerchantStore, PersistableCustomer)"})
  public void testUpdateAddress_givenCustomerFacadeUpdateAddressDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .updateAddress(Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/customer/{id}/address", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CustomerApi#updateAddress(Long, MerchantStore, PersistableCustomer)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#updateAddress(Long, MerchantStore,
   * PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.updateAddress(Long, MerchantStore, PersistableCustomer)"})
  public void testUpdateAddress_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .updateAddress(Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch(
                "/api/v1/private/customer/{id}/address", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link CustomerApi#updateAddress(Long, MerchantStore, PersistableCustomer)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#updateAddress(Long, MerchantStore,
   * PersistableCustomer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.updateAddress(Long, MerchantStore, PersistableCustomer)"})
  public void testUpdateAddress_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(customerFacade)
        .updateAddress(Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/customer/{id}/address", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore() throws Exception {
    // Arrange
    doNothing().when(customerFacade).deleteById(Mockito.<Long>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore2() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException()).when(customerFacade).deleteById(Mockito.<Long>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <ul>
   *   <li>Given {@link CustomerFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore_givenCustomerFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore_givenOne_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    doNothing().when(customerFacade).deleteById(Mockito.<Long>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore_givenUserFacadeAuthenticatedUserReturnNull()
      throws Exception {
    // Arrange
    doNothing().when(customerFacade).deleteById(Mockito.<Long>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#delete(Long, MerchantStore)} with {@code id}, {@code merchantStore}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(Long, MerchantStore)"})
  public void testDeleteWithIdMerchantStore_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(customerFacade).deleteById(Mockito.<Long>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CustomerApi#delete(MerchantStore, Language, HttpServletRequest)} with {@code
   * merchantStore}, {@code language}, {@code request}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(MerchantStore, Language, HttpServletRequest)"})
  public void testDeleteWithMerchantStoreLanguageRequest_thenThrowServiceRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerApi customerApi = new CustomerApi();
    MerchantStore merchantStore = mock(MerchantStore.class);
    Language language = mock(Language.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenReturn(new UserPrincipal("userPrincipal"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            customerApi.delete(merchantStore, language, new XssHttpServletRequestWrapper(request)));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link CustomerApi#delete(MerchantStore, Language, HttpServletRequest)} with {@code
   * merchantStore}, {@code language}, {@code request}.
   *
   * <ul>
   *   <li>Then throw {@link UnauthorizedException}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#delete(MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerApi.delete(MerchantStore, Language, HttpServletRequest)"})
  public void testDeleteWithMerchantStoreLanguageRequest_thenThrowUnauthorizedException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerApi customerApi = new CustomerApi();
    MerchantStore merchantStore = mock(MerchantStore.class);
    Language language = mock(Language.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenThrow(new UnauthorizedException());

    // Act and Assert
    assertThrows(
        UnauthorizedException.class,
        () ->
            customerApi.delete(merchantStore, language, new XssHttpServletRequestWrapper(request)));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableCustomerList} (default constructor) Customers is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerList CustomerApi.list(Integer, Integer, MerchantStore, Language)"
  })
  public void testList_givenReadableCustomerListCustomersIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableCustomerList readableCustomerList = new ReadableCustomerList();
    readableCustomerList.setCustomers(new ArrayList<>());
    readableCustomerList.setNumber(10);
    readableCustomerList.setRecordsFiltered(1);
    readableCustomerList.setRecordsTotal(1L);
    readableCustomerList.setTotalPages(3);
    when(customerFacade.getListByStore(
            Mockito.<MerchantStore>any(), Mockito.<CustomerCriteria>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomerList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customers");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"customers\":[]}"));
  }

  /**
   * Test {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerList CustomerApi.list(Integer, Integer, MerchantStore, Language)"
  })
  public void testList_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(customerFacade.getListByStore(
            Mockito.<MerchantStore>any(), Mockito.<CustomerCriteria>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customers");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerList CustomerApi.list(Integer, Integer, MerchantStore, Language)"
  })
  public void testList_whenHttpsExampleOrgExample_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    ReadableCustomerList readableCustomerList = new ReadableCustomerList();
    readableCustomerList.setCustomers(new ArrayList<>());
    readableCustomerList.setNumber(10);
    readableCustomerList.setRecordsFiltered(1);
    readableCustomerList.setRecordsTotal(1L);
    readableCustomerList.setTotalPages(3);
    when(customerFacade.getListByStore(
            Mockito.<MerchantStore>any(), Mockito.<CustomerCriteria>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomerList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customers")
            .param("count", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Integer'; nested exception is java.lang.NumberFormatException: For input string:"
                        + " \\\"https://example.org/example\\\", For input string: \\\"https://example.org/example\\\"\"}"));
  }

  /**
   * Test {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code count} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerList CustomerApi.list(Integer, Integer, MerchantStore, Language)"
  })
  public void testList_whenParamCountIsValueOfOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableCustomerList readableCustomerList = new ReadableCustomerList();
    readableCustomerList.setCustomers(new ArrayList<>());
    readableCustomerList.setNumber(10);
    readableCustomerList.setRecordsFiltered(1);
    readableCustomerList.setRecordsTotal(1L);
    readableCustomerList.setTotalPages(3);
    when(customerFacade.getListByStore(
            Mockito.<MerchantStore>any(), Mockito.<CustomerCriteria>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomerList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/customers");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("count", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"customers\":[]}"));
  }

  /**
   * Test {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code page} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#list(Integer, Integer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerList CustomerApi.list(Integer, Integer, MerchantStore, Language)"
  })
  public void testList_whenParamPageIsValueOfOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableCustomerList readableCustomerList = new ReadableCustomerList();
    readableCustomerList.setCustomers(new ArrayList<>());
    readableCustomerList.setNumber(10);
    readableCustomerList.setRecordsFiltered(1);
    readableCustomerList.setRecordsTotal(1L);
    readableCustomerList.setTotalPages(3);
    when(customerFacade.getListByStore(
            Mockito.<MerchantStore>any(), Mockito.<CustomerCriteria>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomerList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/customers");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"customers\":[]}"));
  }

  /**
   * Test {@link CustomerApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link Address} (default constructor) Address is {@code 42 Main St}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCustomer CustomerApi.get(Long, MerchantStore, Language)"})
  public void testGet_givenAddressAddressIs42MainSt_thenStatusIsOk() throws Exception {
    // Arrange
    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    ReadableCustomer readableCustomer = new ReadableCustomer();
    readableCustomer.setAttributes(new ArrayList<>());
    readableCustomer.setBilling(billing);
    readableCustomer.setDelivery(delivery);
    readableCustomer.setEmailAddress("42 Main St");
    readableCustomer.setFirstName("Jane");
    readableCustomer.setGender("Gender");
    readableCustomer.setGroups(new ArrayList<>());
    readableCustomer.setId(1L);
    readableCustomer.setLanguage("en");
    readableCustomer.setLastName("Doe");
    readableCustomer.setProvider("Provider");
    readableCustomer.setRating(10.0d);
    readableCustomer.setRatingCount(3);
    readableCustomer.setStoreCode("Store Code");
    readableCustomer.setUserName("janedoe");
    when(customerFacade.getCustomerById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"emailAddress\":\"42 Main St\",\"billing\":{\"postalCode\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName"
                        + "\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":\"Company\",\"phone\":\"6625550144\","
                        + "\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude"
                        + "\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"delivery\":{\"postalCode\":\"Postal Code\","
                        + "\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":"
                        + "\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress"
                        + "\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"gender\":\"Gender\""
                        + ",\"language\":\"en\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"provider\":\"Provider\",\"storeCode\":\"Store"
                        + " Code\",\"userName\":\"janedoe\",\"rating\":10.0,\"ratingCount\":3,\"attributes\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link CustomerApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCustomer CustomerApi.get(Long, MerchantStore, Language)"})
  public void testGet_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(customerFacade.getCustomerById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customer/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#getAuthUser(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link Address} (default constructor) Address is {@code 42 Main St}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#getAuthUser(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomer CustomerApi.getAuthUser(MerchantStore, Language, HttpServletRequest)"
  })
  public void testGetAuthUser_givenAddressAddressIs42MainSt_thenStatusIsOk() throws Exception {
    // Arrange
    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    ReadableCustomer readableCustomer = new ReadableCustomer();
    readableCustomer.setAttributes(new ArrayList<>());
    readableCustomer.setBilling(billing);
    readableCustomer.setDelivery(delivery);
    readableCustomer.setEmailAddress("42 Main St");
    readableCustomer.setFirstName("Jane");
    readableCustomer.setGender("Gender");
    readableCustomer.setGroups(new ArrayList<>());
    readableCustomer.setId(1L);
    readableCustomer.setLanguage("en");
    readableCustomer.setLastName("Doe");
    readableCustomer.setProvider("Provider");
    readableCustomer.setRating(10.0d);
    readableCustomer.setRatingCount(3);
    readableCustomer.setStoreCode("Store Code");
    readableCustomer.setUserName("janedoe");
    when(customerFacade.getCustomerByNick(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableCustomer);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customer/profile");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"emailAddress\":\"42 Main St\",\"billing\":{\"postalCode\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName"
                        + "\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":\"Company\",\"phone\":\"6625550144\","
                        + "\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude"
                        + "\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"delivery\":{\"postalCode\":\"Postal Code\","
                        + "\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":"
                        + "\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress"
                        + "\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"gender\":\"Gender\""
                        + ",\"language\":\"en\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"provider\":\"Provider\",\"storeCode\":\"Store"
                        + " Code\",\"userName\":\"janedoe\",\"rating\":10.0,\"ratingCount\":3,\"attributes\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link CustomerApi#getAuthUser(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#getAuthUser(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomer CustomerApi.getAuthUser(MerchantStore, Language, HttpServletRequest)"
  })
  public void testGetAuthUser_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(customerFacade.getCustomerByNick(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/customer/profile");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerApi)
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
   * Test {@link CustomerApi#updateAuthUserAddress(MerchantStore, PersistableCustomer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then throw {@link UnauthorizedException}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerApi#updateAuthUserAddress(MerchantStore,
   * PersistableCustomer, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerApi.updateAuthUserAddress(MerchantStore, PersistableCustomer, HttpServletRequest)"
  })
  public void testUpdateAuthUserAddress_thenThrowUnauthorizedException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerApi customerApi = new CustomerApi();
    MerchantStore merchantStore = mock(MerchantStore.class);
    PersistableCustomer customer = mock(PersistableCustomer.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenThrow(new UnauthorizedException());

    // Act and Assert
    assertThrows(
        UnauthorizedException.class,
        () ->
            customerApi.updateAuthUserAddress(
                merchantStore, customer, new XssHttpServletRequestWrapper(request)));
    verify(request).getUserPrincipal();
  }
}
