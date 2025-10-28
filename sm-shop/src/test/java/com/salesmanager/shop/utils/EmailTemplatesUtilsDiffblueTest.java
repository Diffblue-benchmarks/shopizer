package com.salesmanager.shop.utils;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpResponseException.Builder;
import com.salesmanager.core.business.modules.email.Email;
import com.salesmanager.core.business.services.system.EmailService;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.shop.model.shop.ContactForm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class EmailTemplatesUtilsDiffblueTest {
  @Mock private EmailService emailService;

  @InjectMocks private EmailTemplatesUtils emailTemplatesUtils;

  @Mock private EmailUtils emailUtils;

  @Mock private FilePathUtils filePathUtils;

  @Mock private LabelUtils labelUtils;

  /**
   * Test {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore, Locale, String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore,
   * Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendContactEmail(ContactForm, MerchantStore, Locale, String)"
  })
  public void testSendContactEmail() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    doThrow(httpResponseException)
        .when(emailService)
        .sendHtmlEmail(Mockito.<MerchantStore>any(), Mockito.<Email>any());
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    ContactForm contact = mock(ContactForm.class);
    when(contact.getComment()).thenReturn("Comment");
    when(contact.getEmail()).thenReturn("jane.doe@example.org");
    when(contact.getName()).thenReturn("Name");
    when(contact.getSubject()).thenReturn("Hello from the Dreaming Spires");

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenReturn("42 Main St");

    // Act
    emailTemplatesUtils.sendContactEmail(
        contact, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(emailService).sendHtmlEmail(isA(MerchantStore.class), isA(Email.class));
    verify(merchantStore, atLeast(1)).getStoreEmailAddress();
    verify(contact).getComment();
    verify(contact).getEmail();
    verify(contact, atLeast(1)).getName();
    verify(contact).getSubject();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils).getMessage(eq("email.contact"), isA(String[].class), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore, Locale, String)}.
   *
   * <ul>
   *   <li>Given {@link EmailService} {@link EmailService#sendHtmlEmail(MerchantStore, Email)} does
   *       nothing.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore,
   * Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendContactEmail(ContactForm, MerchantStore, Locale, String)"
  })
  public void testSendContactEmail_givenEmailServiceSendHtmlEmailDoesNothing() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    doNothing()
        .when(emailService)
        .sendHtmlEmail(Mockito.<MerchantStore>any(), Mockito.<Email>any());
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    ContactForm contact = mock(ContactForm.class);
    when(contact.getComment()).thenReturn("Comment");
    when(contact.getEmail()).thenReturn("jane.doe@example.org");
    when(contact.getName()).thenReturn("Name");
    when(contact.getSubject()).thenReturn("Hello from the Dreaming Spires");

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenReturn("42 Main St");

    // Act
    emailTemplatesUtils.sendContactEmail(
        contact, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(emailService).sendHtmlEmail(isA(MerchantStore.class), isA(Email.class));
    verify(merchantStore, atLeast(1)).getStoreEmailAddress();
    verify(contact).getComment();
    verify(contact).getEmail();
    verify(contact, atLeast(1)).getName();
    verify(contact).getSubject();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils).getMessage(eq("email.contact"), isA(String[].class), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore, Locale, String)}.
   *
   * <ul>
   *   <li>Given {@link LabelUtils} {@link LabelUtils#getMessage(String, String[], Locale)} throw
   *       {@link RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore,
   * Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendContactEmail(ContactForm, MerchantStore, Locale, String)"
  })
  public void testSendContactEmail_givenLabelUtilsGetMessageThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenThrow(new RuntimeException());

    ContactForm contact = mock(ContactForm.class);
    when(contact.getComment()).thenReturn("Comment");
    when(contact.getEmail()).thenReturn("jane.doe@example.org");
    when(contact.getName()).thenReturn("Name");
    when(contact.getSubject()).thenReturn("Hello from the Dreaming Spires");

    // Act
    emailTemplatesUtils.sendContactEmail(
        contact, mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(contact).getComment();
    verify(contact).getEmail();
    verify(contact).getName();
    verify(contact).getSubject();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("email.contact"), isA(String[].class), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore, Locale, String)}.
   *
   * <ul>
   *   <li>When {@link MerchantStore} {@link MerchantStore#getStoreEmailAddress()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendContactEmail(ContactForm, MerchantStore,
   * Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendContactEmail(ContactForm, MerchantStore, Locale, String)"
  })
  public void testSendContactEmail_whenMerchantStoreGetStoreEmailAddressThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    ContactForm contact = mock(ContactForm.class);
    when(contact.getComment()).thenReturn("Comment");
    when(contact.getEmail()).thenReturn("jane.doe@example.org");
    when(contact.getName()).thenReturn("Name");
    when(contact.getSubject()).thenReturn("Hello from the Dreaming Spires");

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.sendContactEmail(
        contact, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(merchantStore).getStoreEmailAddress();
    verify(contact).getComment();
    verify(contact).getEmail();
    verify(contact, atLeast(1)).getName();
    verify(contact).getSubject();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils).getMessage(eq("email.contact"), isA(String[].class), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(filePathUtils.buildCustomerUri(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new RuntimeException());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenReturn(billing);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        customer, order, mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(customer, atLeast(1)).getBilling();
    verify(order).getId();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(filePathUtils).buildCustomerUri(isA(MerchantStore.class), eq("Context Path"));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(filePathUtils.buildCustomerUri(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Customer Uri");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenReturn(billing);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        customer, order, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(customer, atLeast(1)).getBilling();
    verify(merchantStore).getStoreEmailAddress();
    verify(order).getId();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(filePathUtils).buildCustomerUri(isA(MerchantStore.class), eq("Context Path"));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <ul>
   *   <li>Given {@link LabelUtils} {@link LabelUtils#getMessage(String, Locale)} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail_givenLabelUtilsGetMessageThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        mock(Customer.class),
        mock(Order.class),
        mock(MerchantStore.class),
        Locale.getDefault(),
        "Context Path");

    // Assert
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <ul>
   *   <li>Then calls {@link EmailService#sendHtmlEmail(MerchantStore, Email)}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail_thenCallsSendHtmlEmail() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    doNothing()
        .when(emailService)
        .sendHtmlEmail(Mockito.<MerchantStore>any(), Mockito.<Email>any());
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(filePathUtils.buildCustomerUri(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Customer Uri");
    when(filePathUtils.buildStoreUri(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Store Uri");
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getEmailAddress()).thenReturn("42 Main St");
    when(customer.getBilling()).thenReturn(billing);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenReturn("42 Main St");
    when(merchantStore.getStorename()).thenReturn("Storename");

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        customer, order, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(emailService).sendHtmlEmail(isA(MerchantStore.class), isA(Email.class));
    verify(customer, atLeast(1)).getBilling();
    verify(customer, atLeast(1)).getEmailAddress();
    verify(merchantStore, atLeast(1)).getStoreEmailAddress();
    verify(merchantStore).getStorename();
    verify(order, atLeast(1)).getId();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(filePathUtils).buildCustomerUri(isA(MerchantStore.class), eq("Context Path"));
    verify(filePathUtils).buildStoreUri(isA(MerchantStore.class), eq("Context Path"));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils, atLeast(1))
        .getMessage(Mockito.<String>any(), Mockito.<String[]>any(), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <ul>
   *   <li>When {@link Customer} {@link Customer#getBilling()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail_whenCustomerGetBillingThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        customer,
        mock(Order.class),
        mock(MerchantStore.class),
        Locale.getDefault(),
        "Context Path");

    // Assert
    verify(customer).getBilling();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale,
   * String)}.
   *
   * <ul>
   *   <li>When {@link Order} {@link Order#getId()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#sendOrderDownloadEmail(Customer, Order,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.sendOrderDownloadEmail(Customer, Order, MerchantStore, Locale, String)"
  })
  public void testSendOrderDownloadEmail_whenOrderGetIdThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenReturn(billing);

    Order order = mock(Order.class);
    when(order.getId()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.sendOrderDownloadEmail(
        customer, order, mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(customer, atLeast(1)).getBilling();
    verify(order).getId();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        mock(Customer.class), mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenThrow(new RuntimeException());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenReturn(billing);

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        customer, mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(customer, atLeast(1)).getBilling();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
    verify(labelUtils)
        .getMessage(
            eq("label.notification.message.passwordchanged"),
            isA(String[].class),
            isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenReturn(billing);

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStorename()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        customer, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(customer, atLeast(1)).getBilling();
    verify(merchantStore).getStorename();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
    verify(labelUtils)
        .getMessage(
            eq("label.notification.message.passwordchanged"),
            isA(String[].class),
            isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail4() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    doThrow(httpResponseException)
        .when(emailService)
        .sendHtmlEmail(Mockito.<MerchantStore>any(), Mockito.<Email>any());
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getEmailAddress()).thenReturn("42 Main St");
    when(customer.getBilling()).thenReturn(billing);

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenReturn("42 Main St");
    when(merchantStore.getStorename()).thenReturn("Storename");

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        customer, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(emailService).sendHtmlEmail(isA(MerchantStore.class), isA(Email.class));
    verify(customer, atLeast(1)).getBilling();
    verify(customer).getEmailAddress();
    verify(merchantStore).getStoreEmailAddress();
    verify(merchantStore).getStorename();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils)
        .getMessage(
            eq("label.notification.message.passwordchanged"),
            isA(String[].class),
            isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <ul>
   *   <li>Given {@link EmailService} {@link EmailService#sendHtmlEmail(MerchantStore, Email)} does
   *       nothing.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail_givenEmailServiceSendHtmlEmailDoesNothing()
      throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    doNothing()
        .when(emailService)
        .sendHtmlEmail(Mockito.<MerchantStore>any(), Mockito.<Email>any());
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(
            Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    Customer customer = mock(Customer.class);
    when(customer.getEmailAddress()).thenReturn("42 Main St");
    when(customer.getBilling()).thenReturn(billing);

    MerchantStore merchantStore = mock(MerchantStore.class);
    when(merchantStore.getStoreEmailAddress()).thenReturn("42 Main St");
    when(merchantStore.getStorename()).thenReturn("Storename");

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        customer, merchantStore, Locale.getDefault(), "Context Path");

    // Assert
    verify(emailService).sendHtmlEmail(isA(MerchantStore.class), isA(Email.class));
    verify(customer, atLeast(1)).getBilling();
    verify(customer).getEmailAddress();
    verify(merchantStore).getStoreEmailAddress();
    verify(merchantStore).getStorename();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils, atLeast(1)).getMessage(Mockito.<String>any(), isA(Locale.class));
    verify(labelUtils)
        .getMessage(
            eq("label.notification.message.passwordchanged"),
            isA(String[].class),
            isA(Locale.class));
  }

  /**
   * Test {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer, MerchantStore,
   * Locale, String)}.
   *
   * <ul>
   *   <li>When {@link Customer} {@link Customer#getBilling()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link EmailTemplatesUtils#changePasswordNotificationEmail(Customer,
   * MerchantStore, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailTemplatesUtils.changePasswordNotificationEmail(Customer, MerchantStore, Locale, String)"
  })
  public void testChangePasswordNotificationEmail_whenCustomerGetBillingThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(emailUtils.createEmailObjectsMap(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<LabelUtils>any(),
            Mockito.<Locale>any()))
        .thenReturn(new HashMap<>());
    when(labelUtils.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    Customer customer = mock(Customer.class);
    when(customer.getBilling()).thenThrow(new RuntimeException());

    // Act
    emailTemplatesUtils.changePasswordNotificationEmail(
        customer, mock(MerchantStore.class), Locale.getDefault(), "Context Path");

    // Assert
    verify(customer).getBilling();
    verify(emailUtils)
        .createEmailObjectsMap(
            eq("Context Path"), isA(MerchantStore.class), isA(LabelUtils.class), isA(Locale.class));
    verify(labelUtils).getMessage(eq("label.generic.hi"), isA(Locale.class));
  }
}
