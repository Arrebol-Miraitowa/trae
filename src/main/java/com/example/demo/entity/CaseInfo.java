package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("case_info")
public class CaseInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String caseName;
    
    private String caseType;
    
    private String partyName;
    
    private String lawyerName;
    
    private String caseStatus;
    
    private LocalDateTime createTime;
}
