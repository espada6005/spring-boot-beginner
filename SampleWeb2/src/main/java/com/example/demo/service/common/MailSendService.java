package com.example.demo.service.common;

/**
 * メール送信Serviceインターフェース
 * 
 */
public interface MailSendService {

	/**
	 * メールを送信します。
	 * 
	 * @param mailTo
	 * @param mailSubject
	 * @param mailText
	 * @return 送信結果（成功ならtrue）
	 */
	boolean sendMail(String mailTo, String mailSubject, String mailText);

}
