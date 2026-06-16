package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleDetail;
import com.ruoyi.common.core.domain.temu.TemuSpuImg;
import com.ruoyi.system.mapper.mes.TemuMapper;
import com.ruoyi.system.service.mes.TemuService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;

@Service
public class TemuServiceImpl implements TemuService
{
    @Autowired
    private TemuMapper temuMapper;


    @Override
    public Integer updateStatus(Integer status,BigInteger mallId,Integer upStatus) {
        return temuMapper.updateStatus(status,mallId,upStatus);
    }

    @Override
    public int updateTemuSaleById(TemuSale temu) {
        return temuMapper.updateTemuSaleById(temu);
    }

    @Override
    public Long saveTemuSale(TemuSale temu) {
        return temuMapper.saveTemuSale(temu);
    }

    @Autowired
    private SqlSessionFactory sqlSessionFactory;
    @Override
    public void saveTemuSpuImg(List<TemuSpuImg> temuSpuImgs) {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH); // 开启批处理模式
        try {
            int count = 0;
            for (TemuSpuImg temuSpuImg : temuSpuImgs) {
                temuMapper.saveTemuSpuImg(temuSpuImg);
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
    public List<TemuSpuImg> getTemuSpuImg(String mallName) {
        return temuMapper.getTemuSpuImg(mallName);
    }

    @Override
    public TemuSale getTemuBySkc(String productSkcId,BigInteger mallId) {
        return temuMapper.getTemuBySkc(productSkcId,mallId);
    }

    @Override
    public TemuSaleDetail getTemuSaleDetailByClassName(Long id, String className) {
        return temuMapper.getTemuSaleDetailByClassName(id,className);
    }

    @Override
    public Integer saveOrUpdateTemuSaleDetail(TemuSaleDetail temuSaleDetail) {
        if (temuSaleDetail.getId()!=null){
            return temuMapper.updateTemuSaleDetail(temuSaleDetail);
        }
        return temuMapper.saveTemuSaleDetail(temuSaleDetail);
    }
}
