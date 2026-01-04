package com.yunji.aggregate.mapper;

import com.yunji.aggregate.model.dto.analysis.HomeDataParam;
import com.yunji.aggregate.model.dto.analysis.WalletTurnoverParam;
import com.yunji.aggregate.model.dto.container.FillCargoParam;
import com.yunji.aggregate.model.dto.order.TradeParam;
import com.yunji.aggregate.model.dto.stock.StatisticsDataParam;
import com.yunji.aggregate.model.vo.analysis.EarnTrendVO;
import com.yunji.aggregate.model.vo.analysis.SaleTrendVO;
import com.yunji.aggregate.model.vo.base.WalletTurnoverVO;
import com.yunji.aggregate.model.vo.container.CabinetCellVO;
import com.yunji.aggregate.model.vo.container.FillCargoContainerVO;
import com.yunji.aggregate.model.vo.container.FillCargoProductVO;
import com.yunji.aggregate.model.vo.product.PricingProductStatisticsVO;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/16 16:42
 * @description : TODO
 **/
public interface IAnalysisComplexMapper {

    List<SaleTrendVO> salesStatsByMonth(StatisticsDataParam param);

    List<SaleTrendVO> salesStatsByDay(StatisticsDataParam param);

    /**
     * 根据param查看成功订单数据
     *
     * @return
     */
    Integer selectCountByTradeParam(@Param("param") TradeParam tradeParam);

    Integer countPricingProduct(@Param("param") PricingProductStatisticsVO response);
    /*-------------------------------------------管理端数据统计------------------------------------------*/

    BigDecimal countOrderEarns(HomeDataParam param);

    List<EarnTrendVO> countOrderEarnsOfDay(@Param("param") HomeDataParam param, @Param("beginTime") LocalDateTime beginTime, @Param("closeTime") LocalDateTime closeTime);

    List<EarnTrendVO> countOrderEarnsOfMonth(@Param("param") HomeDataParam param, @Param("beginTime") LocalDateTime beginTime, @Param("closeTime") LocalDateTime closeTime);

    List<EarnTrendVO> earnsStatsByMonth(StatisticsDataParam param);

    List<EarnTrendVO> earnsStatsByDay(StatisticsDataParam param);

    List<WalletTurnoverVO> walletTurnoverList(WalletTurnoverParam param);

    List<FillCargoContainerVO> fillCargoContainerList(FillCargoParam cabinetParam);

    List<CabinetCellVO> getCellsById(@Param("cabinetIds") List<Long> cabinetIds);

    List<FillCargoProductVO> fillCargoProductList(FillCargoParam cabinetParam);

    List<FillCargoContainerVO> searchFillCargoList(FillCargoParam fillCargoParam);
}
