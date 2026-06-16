package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.*;
import com.ruoyi.system.mapper.mes.TemuOrderMapper;
import com.ruoyi.system.service.mes.TemuOrderService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Service
public class TemuOrderServiceImpl implements TemuOrderService {
    @Autowired
    private TemuOrderMapper temuOrderMapper;
    @Qualifier("sqlSessionFactory")
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Override
    public TemuOrder getTemuOrder(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrder(temuOrder);
    }

    @Override
    public Integer saveOrUpdate(TemuOrder temuOrder) {
        if (temuOrder.getId() == null) {
            return temuOrderMapper.saveTemuOrder(temuOrder);
        }else {
            return temuOrderMapper.updateTemuOrder(temuOrder);
        }
    }

    @Override
    public List<TemuOrder> getTemuOrderList(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrderList(temuOrder);
    }

    @Override
    public List<TemuOrder> getTemuOrderList01(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrderList01(temuOrder);
    }

    @Override
    public TemuOrder totalNum(TemuOrder temuOrder) {
        return temuOrderMapper.totalNum(temuOrder);
    }

    @Override
    public List<TemuOrderUpload> getTemuOrderUploadList(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrderUploadList(temuOrder);
    }

    @Override
    public List<TemuOrder> getTemuOrderShopList(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrderShopList(temuOrder);
    }

    @Override
    public List<TemuOrder> getSkuCodeList(TemuOrder temuOrder) {
        return temuOrderMapper.getSkuCodeList(temuOrder);
    }

    @Override
    public void updateTemuOrder(TemuOrder temuOrder) {
        temuOrderMapper.updateTemuOrder(temuOrder);
        return ;
    }

    @Override
    public void updateViolationPrice(String parentOrderSn, BigDecimal violationPrice) {
        temuOrderMapper.updateViolationPrice(parentOrderSn,violationPrice);
        return ;
    }

    @Override
    public void updateTransaction(String orderSn, BigDecimal transaction) {
        temuOrderMapper.updateTransaction(orderSn,transaction);
        return ;
    }

    @Override
    public void updateAfterSales(String orderSn, BigDecimal afterSales) {
        temuOrderMapper.updateAfterSales(orderSn,afterSales);
        return ;
    }

    @Override
    public void updateFreightRevenue(String parentOrderSn, BigDecimal freightRevenue) {
        temuOrderMapper.updateFreightRevenue(parentOrderSn,freightRevenue);
        return ;
    }

    @Override
    public void updateFreightRefund(String parentOrderSn, BigDecimal freightRefund) {
        temuOrderMapper.updateFreightRefund(parentOrderSn,freightRefund);
        return ;
    }

    @Override
    public void updateCarriagePrice(String parentOrderSn, BigDecimal carriagePrice) {
        temuOrderMapper.updateCarriagePrice(parentOrderSn,carriagePrice);
        return ;
    }

    @Override
    public List<TemuOrder> getTemuOrderListByCarr(TemuOrder temuOrder) {
        return temuOrderMapper.getTemuOrderListByCarr(temuOrder);
    }

    @Override
    public TemuOrderSkuCode getTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode) {
        return temuOrderMapper.getTemuOrderSkuCode(temuOrderSkuCode);
    }

    @Override
    public Integer saveOrUpdateTemuOrderSkuCode(TemuOrderSkuCode uptemuOrderSkuCode) {
        if (uptemuOrderSkuCode.getId() == null) {
            return temuOrderMapper.saveTemuOrderSkuCode(uptemuOrderSkuCode);
        }else {
            return temuOrderMapper.updateTemuOrderSkuCode(uptemuOrderSkuCode);
        }
    }

    @Override
    public BigDecimal saveOrUpdatetemuTargetAppeals(TemuTargetAppeals temuTargetAppeals) {
        TemuTargetAppeals temuTargetAppeal = temuOrderMapper.getTemuTargetAppeal(temuTargetAppeals);
        if (temuTargetAppeal == null && temuTargetAppeals.getId() == null){
            temuOrderMapper.saveTemuTargetAppeals(temuTargetAppeals);
        }else {
            temuTargetAppeals.setId(temuTargetAppeal.getId());
            temuOrderMapper.updateTemuTargetAppeals(temuTargetAppeals);
        }
        return temuOrderMapper.getViolationPrice(temuTargetAppeals.getParentOrderSn());
    }

    @Override
    public void updateCost(String parOrderSn, BigDecimal cost,String mappingEncoding) {
        if (mappingEncoding.contains("+")){
            temuOrderMapper.updateRealCost(parOrderSn);
        }
        temuOrderMapper.updateCost(parOrderSn,cost,mappingEncoding);
    }

    @Override
    public Integer updatePromotionPrice(String beginTime,String endTime, BigDecimal avgPrice, BigInteger mallId) {
        return temuOrderMapper.updatePromotionPrice(beginTime,endTime,avgPrice,mallId);
    }

    @Override
    public void insertTemuOrders(List<TemuOrder> temuOrderList) {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH); // 开启批处理模式
        TemuOrderMapper mapper = sqlSession.getMapper(TemuOrderMapper.class);
        try {
            int count = 0;
            for (TemuOrder temuOrder : temuOrderList) {
                mapper.saveOrUpTemuOrder(temuOrder);
                if (count % 1000 == 0) {
                    sqlSession.commit(); // 提交批处理操作，一次性执行所有插入操作
                    sqlSession.clearCache();
                }
                count++;
            }
            sqlSession.commit(); // 提交最后一次
        } finally {
            sqlSession.close(); // 关闭会话，释放资源
        }
    }



    @Override
    public void updateTemuOrders(List<TemuOrder> update) {

        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH); // 开启批处理模式
        TemuOrderMapper mapper = sqlSession.getMapper(TemuOrderMapper.class);
        try {
            int count = 0;
            for (TemuOrder temuOrder : update) {
                mapper.updateTemuOrder(temuOrder);
                if (count % 1000 == 0) {
                    sqlSession.commit(); // 提交批处理操作，一次性执行所有插入操作
                    sqlSession.clearCache();
                }
                count++;
            }
            sqlSession.commit(); // 提交最后一次
        } finally {
            sqlSession.close(); // 关闭会话，释放资源
        }


    }

    @Override
    public TemuSkuCode getExtCode(String extCode) {
        TemuSkuCode temuSkuCode = temuOrderMapper.getExtCode(extCode);
        if (temuSkuCode==null){
            temuSkuCode = new TemuSkuCode();
            temuSkuCode.setExtCode(extCode);
            temuSkuCode.setCost(new BigDecimal(0.00));
            temuSkuCode.setRealCost(new BigDecimal(0.00));
            temuOrderMapper.savetemuSkuCode(temuSkuCode);
        }
        return temuSkuCode;
    }


    /**
     * 查询货号库存
     *
     * @param id 货号库存主键
     * @return 货号库存
     */
    @Override
    public TemuOrderSkuCode selectTemuOrderSkuCodeById(Long id)
    {
        return temuOrderMapper.selectTemuOrderSkuCodeById(id);
    }

    /**
     * 新增货号库存
     *
     * @param temuOrderSkuCode 货号库存
     * @return 结果
     */
    @Override
    public int insertTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode)
    {
        return temuOrderMapper.insertTemuOrderSkuCode(temuOrderSkuCode);
    }

    /**
     * 修改货号库存
     *
     * @param temuOrderSkuCode 货号库存
     * @return 结果
     */
    @Override
    public int updateTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode)
    {
        return temuOrderMapper.updateTemuOrderSkuCode(temuOrderSkuCode);
    }

    /**
     * 批量删除货号库存
     *
     * @param ids 需要删除的货号库存主键
     * @return 结果
     */
    @Override
    public int deleteTemuOrderSkuCodeByIds(Long[] ids)
    {
        return temuOrderMapper.deleteTemuOrderSkuCodeByIds(ids);
    }

    /**
     * 删除货号库存信息
     *
     * @param id 货号库存主键
     * @return 结果
     */
    @Override
    public int deleteTemuOrderSkuCodeById(Long id)
    {
        return temuOrderMapper.deleteTemuOrderSkuCodeById(id);
    }



    @Override
    public List<TemuOrder> getTemuSpuId(String beginTime, String endTime, MesSys mesSys) {
        return temuOrderMapper.getTemuSpuId(beginTime,endTime,mesSys.getMallId());
    }

}
