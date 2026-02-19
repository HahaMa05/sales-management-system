package com.example.sales.controller;

import com.example.sales.entity.Product;              // DBの1行を表すクラス
import com.example.sales.repository.ProductRepository; // DB操作クラス

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


//このクラスは「画面リクエストを処理する」クラスですよとSpringに伝える
@Controller
//Webリクエストを処理するクラス
public class ProductController{
	
	// ─────────────────────────────
    // ▼ Repositoryとの接続部
    // ─────────────────────────────
	//  Springが自動でProductRepositoryのインスタンスを入れてくれる（DI）
	@Autowired
	
	//商品テーブルを操作するための部品（DB担当）
	private ProductRepository productRepository;
	
	
	// ─────────────────────────────
    // ▼ URLとメソッドの紐づけ
    // ─────────────────────────────
	// ブラウザで「/products」にアクセスされたらこのメソッドを実行
	@GetMapping("/products")
	
	//  戻り値String = 表示するHTMLの名前
    //  Model = 画面にデータを渡すための箱
	public String list(Model model) {
		
		
		// ─────────────────────────
        // ① DBから商品データを取得
        // ─────────────────────────
		List<Product> products = productRepository.findAll();
		
		// ─────────────────────────
        // ② 画面にデータを渡す
        // ─────────────────────────
		model.addAttribute("products", products);
		
		// ─────────────────────────
        // ③ 表示する画面を指定
        // ─────────────────────────
		return "product-List";
	}
}























