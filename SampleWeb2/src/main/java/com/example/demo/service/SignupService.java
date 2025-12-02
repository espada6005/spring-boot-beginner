package com.example.demo.service;

import com.example.demo.constant.SignupResult;
import com.example.demo.dto.SignupInfo;

/**
 * ユーザー登録画面Serviceインターフェース
 * 
 * @author yua48
 * 
 */
public interface SignupService {

	/**
	 * 画面の入力情報をもとにユーザー情報テーブルの仮登登録を行います。
	 * 
	 * @param dto 仮登録用情報
	 * @return 登録情報(ユーザー情報Entity)、既に同じユーザーIDで登録がある場合はEmpty
	 */
	SignupResult signup(SignupInfo dto);

}