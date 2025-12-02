package com.example.demo.form;

import lombok.Data;

/**
 * ログイン画面 form
 * 
 * @author yua48
 *
 */
@Data
public class LoginForm {

	/** ログインID */
	private String loginId;

	/** パスワード */
	private String password;

}
