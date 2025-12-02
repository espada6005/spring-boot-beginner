package com.example.demo.constant.db;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ユーザー権限種別
 * 
 * @author yua48
 */
@Getter
@AllArgsConstructor
public enum AuthorityKind {

	UNKONWN("", "登録内容が不正"),

	/* 商品情報の確認が可能 */
	ITEM_WATCHER("1", "商品情報の確認が可能"),

	/* 商品情報の確認、更新が可能 */
	ITEM_MANAGER("2", "商品情報の確認、更新が可能"),

	/* 商品情報の確認、更新、全ユーザー情報の管理が可能 */
	ITEM_AND_USER_MANAGER("3", "商品情報の確認、更新、全ユーザー情報の管理が可能");

	private String code;

	private String displayValue;

	public static AuthorityKind from(String code) {
		return Arrays.stream(AuthorityKind.values())
				.filter(AuthorityKind -> AuthorityKind.getCode().equals(code))
				.findFirst()
				.orElse(UNKONWN);
	}

}
