package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.CaseInfo;
import com.example.demo.mapper.CaseInfoMapper;
import com.example.demo.service.CaseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CaseInfoServiceImpl implements CaseInfoService {
    
    @Autowired
    private CaseInfoMapper caseInfoMapper;

    @Override
    public CaseInfo createCase(CaseInfo caseInfo) {
        if (caseInfo.getCaseStatus() == null || caseInfo.getCaseStatus().isEmpty()) {
            caseInfo.setCaseStatus("待处理");
        }
        caseInfo.setCreateTime(LocalDateTime.now());
        caseInfoMapper.insert(caseInfo);
        return caseInfo;
    }

    @Override
    public List<CaseInfo> getAllCases() {
        QueryWrapper<CaseInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("create_time");
        return caseInfoMapper.selectList(queryWrapper);
    }

    @Override
    public Page<CaseInfo> getCasesByStatus(String status, int pageNum, int pageSize) {
        Page<CaseInfo> page = new Page<>(pageNum, pageSize);
        QueryWrapper<CaseInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("case_status", status)
                    .orderByDesc("create_time");
        return caseInfoMapper.selectPage(page, queryWrapper);
    }
}
