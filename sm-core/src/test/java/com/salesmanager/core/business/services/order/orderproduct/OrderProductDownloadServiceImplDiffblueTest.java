package com.salesmanager.core.business.services.order.orderproduct;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.order.orderproduct.OrderProductDownloadRepository;
import com.salesmanager.core.model.order.orderproduct.OrderProductDownload;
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

@ContextConfiguration(classes = {OrderProductDownloadServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderProductDownloadServiceImplDiffblueTest {
  @MockBean private OrderProductDownloadRepository orderProductDownloadRepository;

  @Autowired private OrderProductDownloadServiceImpl orderProductDownloadServiceImpl;

  /**
   * Test {@link OrderProductDownloadServiceImpl#getByOrderId(Long)}.
   *
   * <p>Method under test: {@link OrderProductDownloadServiceImpl#getByOrderId(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderProductDownloadServiceImpl.getByOrderId(Long)"})
  public void testGetByOrderId() {
    // Arrange
    when(orderProductDownloadRepository.findByOrderId(Mockito.<Long>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<OrderProductDownload> actualByOrderId = orderProductDownloadServiceImpl.getByOrderId(1L);

    // Assert
    verify(orderProductDownloadRepository).findByOrderId(1L);
    assertTrue(actualByOrderId.isEmpty());
  }
}
