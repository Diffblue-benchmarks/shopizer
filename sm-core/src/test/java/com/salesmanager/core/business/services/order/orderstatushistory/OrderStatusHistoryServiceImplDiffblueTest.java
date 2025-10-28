package com.salesmanager.core.business.services.order.orderstatushistory;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.order.OrderStatusHistoryRepository;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.order.orderstatus.OrderStatusHistory;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class OrderStatusHistoryServiceImplDiffblueTest {
  @Mock private OrderStatusHistoryRepository orderStatusHistoryRepository;

  @InjectMocks private OrderStatusHistoryServiceImpl orderStatusHistoryServiceImpl;

  /**
   * Test {@link OrderStatusHistoryServiceImpl#findByOrder(Order)}.
   *
   * <p>Method under test: {@link OrderStatusHistoryServiceImpl#findByOrder(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderStatusHistoryServiceImpl.findByOrder(Order)"})
  public void testFindByOrder() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(orderStatusHistoryRepository.findByOrderId(Mockito.<Long>any()))
        .thenReturn(new ArrayList<>());

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act
    List<OrderStatusHistory> actualFindByOrderResult =
        orderStatusHistoryServiceImpl.findByOrder(order);

    // Assert
    verify(orderStatusHistoryRepository).findByOrderId(1L);
    verify(order).getId();
    assertTrue(actualFindByOrderResult.isEmpty());
  }
}
