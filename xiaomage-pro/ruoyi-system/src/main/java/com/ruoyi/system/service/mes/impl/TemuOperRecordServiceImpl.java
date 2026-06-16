package com.ruoyi.system.service.mes.impl;


import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.MarketingEnroll;
import com.ruoyi.common.core.domain.yinHe.OpOrder;
import com.ruoyi.system.mapper.mes.TemuOperRecordMapper;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemuOperRecordServiceImpl implements TemuOperRecordService {
    @Autowired
    private TemuOperRecordMapper temuOperRecordMapper;
    @Qualifier("sqlSessionFactory")
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Override
    public TemuOperRecord saveOrUpdateTemuOperRecord(TemuOperRecord temuOperRecord) {
        if (temuOperRecord.getId() == null) {
            temuOperRecordMapper.saveTemuOperRecord(temuOperRecord);
        }else {
            temuOperRecordMapper.updateTemuOperRecord(temuOperRecord);
        }
        return temuOperRecordMapper.getTemuOperRecord(temuOperRecord.getId());
    }

    @Override
    public List<TemuOperRecord> getTemuOperRecordList(TemuOperRecord temuOperRecord) {
        return temuOperRecordMapper.getTemuOperRecordList(temuOperRecord);
    }

    @Override
    public void insertOpOrders(List<OpOrder> insert) {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH); // 开启批处理模式
        TemuOperRecordMapper mapper = sqlSession.getMapper(TemuOperRecordMapper.class);
        try {
            int count = 0;
            for (OpOrder opOrder : insert) {
                mapper.saveOrUpOpOrder(opOrder);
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
    public void insertMarketingEnroll(MarketingEnroll marketingEnroll) {
        temuOperRecordMapper.insertMarketingEnroll(marketingEnroll);
    }


}
