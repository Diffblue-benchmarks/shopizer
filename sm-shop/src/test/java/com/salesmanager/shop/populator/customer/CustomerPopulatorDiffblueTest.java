package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.customer.attribute.CustomerOptionService;
import com.salesmanager.core.business.services.customer.attribute.CustomerOptionValueService;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.model.customer.Customer;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CustomerPopulator.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomerPopulatorDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private CustomerOptionService customerOptionService;

  @MockBean private CustomerOptionValueService customerOptionValueService;

  @Autowired private CustomerPopulator customerPopulator;

  @MockBean private LanguageService languageService;

  @MockBean private PasswordEncoder passwordEncoder;

  @MockBean private ZoneService zoneService;

  /**
   * Test {@link CustomerPopulator#createTarget()}.
   *
   * <p>Method under test: {@link CustomerPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Customer CustomerPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    Customer actualCreateTargetResult = customerPopulator.createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getBilling());
    assertNull(actualCreateTargetResult.getCredentialsResetRequest());
    assertNull(actualCreateTargetResult.getDelivery());
    assertNull(actualCreateTargetResult.getGender());
    assertNull(actualCreateTargetResult.getMerchantStore());
    assertNull(actualCreateTargetResult.getDefaultLanguage());
    assertNull(actualCreateTargetResult.getCustomerReviewCount());
    assertNull(actualCreateTargetResult.getId());
    assertNull(actualCreateTargetResult.getCompany());
    assertNull(actualCreateTargetResult.getEmailAddress());
    assertNull(actualCreateTargetResult.getNick());
    assertNull(actualCreateTargetResult.getPassword());
    assertNull(actualCreateTargetResult.getProvider());
    assertNull(actualCreateTargetResult.getShowBillingStateList());
    assertNull(actualCreateTargetResult.getShowCustomerStateList());
    assertNull(actualCreateTargetResult.getShowDeliveryStateList());
    assertNull(actualCreateTargetResult.getCustomerReviewAvg());
    assertNull(actualCreateTargetResult.getDateOfBirth());
    assertFalse(actualCreateTargetResult.isAnonymous());
    assertTrue(actualCreateTargetResult.isNew());
    assertTrue(actualCreateTargetResult.getGroups().isEmpty());
    assertTrue(actualCreateTargetResult.getReviews().isEmpty());
    assertTrue(actualCreateTargetResult.getAttributes().isEmpty());
  }
}
