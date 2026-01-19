package kr.co.kyobobook.aidemo2.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SparseToken {
    
    private Long index;
    
    // float 또는 double 사용 (정밀도에 따라 선택)
    private Float value;
}