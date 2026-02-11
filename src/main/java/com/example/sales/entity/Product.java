package com.example.sales.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
public class Product {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                  // 商品ID

    private String productCode;       // 商品コード
    private String productName;       // 商品名
    private Integer price;            // 単価
    private Integer stockQuantity;    // 在庫数

    private LocalDateTime createdAt;  // 登録日時
    private LocalDateTime updatedAt;  // 更新日時

    // コンストラクタ, getter/setter は後で追加（Eclipse自動生成でOK）
}

