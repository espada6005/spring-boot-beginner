package com.example.demo.service;

import java.util.Optional;

import com.example.demo.dto.UserEditResult;
import com.example.demo.dto.UserUpdateInfo;
import com.example.demo.entity.UserInfo;

/**
 * ユーザー編集画面Serviceクラス
 * 
 * @author yua48
 */
public interface UserEditService {

	/**
	 * ログインIDを使ってユーザー情報テーブルを検索し、検査結果を返します。
	 * 
	 * @param loginId ログインID
	 * @return 該当のユーザー情報テーブル登録情報
	 */
	Optional<UserInfo> searchUserInfo(String loginId);

	UserEditResult updateUserInfo(UserUpdateInfo userUpdateInfo);

}
