package com.example.demo.entity.converter;

import com.example.demo.constant.db.UserStatusKind;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * ユーザー情報　ユーザー情報状態種別フィールドConverterクラス
 * 
 * @author yua48
 */
@Converter
public class UserStatusConverter implements AttributeConverter<UserStatusKind, Boolean> {

	/**	引数で受け取ったユーザー状態種別Enumを、利用可否のbooleanに変換します。
	 * 
	 * @param ユーザー状態種別Enum
	 * @return 引数で受け取ったユーザー状態種別に保管されているboolean
	 */
	@Override
	public Boolean convertToDatabaseColumn(UserStatusKind userStatus) {
		return userStatus.isDisabled();
	}

	/**
	 * 引数で受け取った権限種別のコード値を、ユーザー状態種別Enumに変換します。
	 * 
	 * @param 利用可否(利用不可ならtrue)
	 * @return 引数で受け取った利用可否逆引きユーザー状態種別Enum
	 */
	@Override
	public UserStatusKind convertToEntityAttribute(Boolean isDisabled) {
		return isDisabled ? UserStatusKind.DISABLED : UserStatusKind.ENABLED;
	}

}
