package com.example.demo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.CaseInfo;

import java.util.List;

public interface CaseInfoService {
    CaseInfo createCase(CaseInfo caseInfo);
    
    List<CaseInfo> getAllCases();
    
    Page<CaseInfo> getCasesByStatus(String status, int pageNum, int pageSize);
}
