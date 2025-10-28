package com.salesmanager.shop.store.facade.shoppingCart;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.shoppingCart.facade.ShoppingCartFacade;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ShoppingCartFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ShoppingCartFacadeImplDiffblueTest {
  @MockBean private CustomerFacade customerFacade;

  @MockBean private CustomerService customerService;

  @MockBean private ShoppingCartFacade shoppingCartFacade;

  @Autowired private ShoppingCartFacadeImpl shoppingCartFacadeImpl;

  @MockBean private ShoppingCartService shoppingCartService;

  /**
   * Test {@link ShoppingCartFacadeImpl#get(Optional, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#get(Optional, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart ShoppingCartFacadeImpl.get(Optional, Long, MerchantStore, Language)"
  })
  public void testGet_thenThrowServiceRuntimeException() {
    // Arrange
    when(customerService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    Optional<String> cart = Optional.empty();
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

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> shoppingCartFacadeImpl.get(cart, 1L, store, language));
    verify(customerService).getById(1L);
  }
}
