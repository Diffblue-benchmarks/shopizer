package com.salesmanager.core.business.services.shipping;

import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.shipping.ShippingQuoteRepository;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.shipping.Quote;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ShippingQuoteServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ShippingQuoteServiceImplDiffblueTest {
  @MockBean private ShippingQuoteRepository shippingQuoteRepository;

  @Autowired private ShippingQuoteServiceImpl shippingQuoteServiceImpl;

  @MockBean private ShippingService shippingService;

  /**
   * Test {@link ShippingQuoteServiceImpl#findByOrder(Order)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ShippingQuoteServiceImpl#findByOrder(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingQuoteServiceImpl.findByOrder(Order)"})
  public void testFindByOrder_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(shippingQuoteRepository.findByOrder(Mockito.<Long>any())).thenReturn(new ArrayList<>());

    // Act
    List<Quote> actualFindByOrderResult = shippingQuoteServiceImpl.findByOrder(new Order());

    // Assert
    verify(shippingQuoteRepository).findByOrder(isNull());
    assertTrue(actualFindByOrderResult.isEmpty());
  }
}
