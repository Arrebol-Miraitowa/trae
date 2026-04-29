package com.example.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.CaseInfo;
import com.example.demo.service.CaseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cases")
public class CaseInfoController {
    
    @Autowired
    private CaseInfoService caseInfoService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createCase(@RequestBody CaseInfo caseInfo) {
        Map<String, Object> result = new HashMap<>();
        try {
            CaseInfo createdCase = caseInfoService.createCase(caseInfo);
            result.put("success", true);
            result.put("message", "案件创建成功");
            result.put("data", createdCase);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "案件创建失败：" + e.getMessage());
            return ResponseEntity.internalServerError().body(result);
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCases() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<CaseInfo> cases = caseInfoService.getAllCases();
            result.put("success", true);
            result.put("message", "查询成功");
            result.put("data", cases);
            result.put("total", cases.size());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
            return ResponseEntity.internalServerError().body(result);
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getCasesByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> result = new HashMap<>();
        try {
            Page<CaseInfo> page = caseInfoService.getCasesByStatus(status, pageNum, pageSize);
            result.put("success", true);
            result.put("message", "查询成功");
            result.put("data", page.getRecords());
            result.put("total", page.getTotal());
            result.put("pageNum", page.getCurrent());
            result.put("pageSize", page.getSize());
            result.put("pages", page.getPages());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
            return ResponseEntity.internalServerError().body(result);
        }
    }
}
