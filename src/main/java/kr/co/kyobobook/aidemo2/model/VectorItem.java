package kr.co.kyobobook.aidemo2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VectorItem {
    private String id;
    private String content;
    private String sparseVectorStr; // 업데이트할 변환된 문자열
}