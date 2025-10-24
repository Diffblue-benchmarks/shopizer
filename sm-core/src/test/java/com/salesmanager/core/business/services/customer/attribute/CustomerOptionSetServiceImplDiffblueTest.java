package com.salesmanager.core.business.services.customer.attribute;

import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.customer.attribute.CustomerOptionSetRepository;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.attribute.CustomerOption;
import com.salesmanager.core.model.customer.attribute.CustomerOptionSet;
import com.salesmanager.core.model.customer.attribute.CustomerOptionValue;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CustomerOptionSetServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomerOptionSetServiceImplDiffblueTest {
  @MockBean private CustomerOptionSetRepository customerOptionSetRepository;

  @Autowired private CustomerOptionSetServiceImpl customerOptionSetServiceImpl;

  /**
   * Test {@link CustomerOptionSetServiceImpl#listByOption(CustomerOption, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerOptionSetServiceImpl#listByOption(CustomerOption,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomerOptionSetServiceImpl.listByOption(CustomerOption, MerchantStore)"
  })
  public void testListByOption_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerOptionSetRepository customerOptionSetRepository =
        mock(CustomerOptionSetRepository.class);
    when(customerOptionSetRepository.findByOptionId(Mockito.<Integer>any(), Mockito.<Long>any()))
        .thenReturn(new ArrayList<>());
    CustomerOptionSetServiceImpl customerOptionSetServiceImpl =
        new CustomerOptionSetServiceImpl(customerOptionSetRepository);
    CustomerOption option = mock(CustomerOption.class);
    when(option.getId()).thenReturn(1L);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<CustomerOptionSet> actualListByOptionResult =
        customerOptionSetServiceImpl.listByOption(option, store);

    // Assert
    verify(customerOptionSetRepository).findByOptionId(1, 1L);
    verify(option).getId();
    verify(store).getId();
    assertTrue(actualListByOptionResult.isEmpty());
  }

  /**
   * Test {@link CustomerOptionSetServiceImpl#listByStore(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerOptionSetServiceImpl#listByStore(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CustomerOptionSetServiceImpl.listByStore(MerchantStore, Language)"})
  public void testListByStore_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(customerOptionSetRepository.findByStore(Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    MerchantStore store = new MerchantStore();

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<CustomerOptionSet> actualListByStoreResult =
        customerOptionSetServiceImpl.listByStore(store, language);

    // Assert
    verify(customerOptionSetRepository).findByStore(isNull(), eq(1));
    assertTrue(actualListByStoreResult.isEmpty());
  }

  /**
   * Test {@link CustomerOptionSetServiceImpl#listByOptionValue(CustomerOptionValue,
   * MerchantStore)}.
   *
   * <p>Method under test: {@link
   * CustomerOptionSetServiceImpl#listByOptionValue(CustomerOptionValue, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomerOptionSetServiceImpl.listByOptionValue(CustomerOptionValue, MerchantStore)"
  })
  public void testListByOptionValue() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerOptionSetRepository customerOptionSetRepository =
        mock(CustomerOptionSetRepository.class);
    when(customerOptionSetRepository.findByOptionValueId(
            Mockito.<Integer>any(), Mockito.<Long>any()))
        .thenReturn(new ArrayList<>());
    CustomerOptionSetServiceImpl customerOptionSetServiceImpl =
        new CustomerOptionSetServiceImpl(customerOptionSetRepository);
    CustomerOptionValue optionValue = mock(CustomerOptionValue.class);
    when(optionValue.getId()).thenReturn(1L);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<CustomerOptionSet> actualListByOptionValueResult =
        customerOptionSetServiceImpl.listByOptionValue(optionValue, store);

    // Assert
    verify(customerOptionSetRepository).findByOptionValueId(1, 1L);
    verify(optionValue).getId();
    verify(store).getId();
    assertTrue(actualListByOptionValueResult.isEmpty());
  }
}
