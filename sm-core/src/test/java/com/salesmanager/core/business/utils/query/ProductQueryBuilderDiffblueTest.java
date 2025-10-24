package com.salesmanager.core.business.utils.query;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductQueryBuilderDiffblueTest {
  /**
   * Test {@link ProductQueryBuilder#buildProductQuery()}.
   *
   * <p>Method under test: {@link ProductQueryBuilder#buildProductQuery()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.lang.String ProductQueryBuilder.buildProductQuery()"})
  public void testBuildProductQuery() {
    // Arrange, Act and Assert
    assertEquals(
        "select distinct p from Product as p join fetch p.availabilities pa join fetch p.descriptions pd join"
            + " fetch p.merchantStore pm left join fetch pa.prices pap left join fetch pap.descriptions papd left"
            + " join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po"
            + " left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch"
            + " pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left"
            + " join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx select"
            + " distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left"
            + " join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch"
            + " pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join"
            + " fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue"
            + " pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch"
            + " manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx ",
        ProductQueryBuilder.buildProductQuery());
  }
}
