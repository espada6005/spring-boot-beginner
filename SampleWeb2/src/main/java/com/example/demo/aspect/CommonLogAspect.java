package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * ログ出力共通クラス
 * 
 * @author yua48
 */
@Aspect
@Component
public class CommonLogAspect {

	/** ロガー(Logback) */
	private final Logger log = LoggerFactory.getLogger(CommonLogAspect.class);

	/**
	 * 指定下メソッドの開始、終了ログを出力します。
	 * 
	 * @param jp 処理を挿入する場所の情報
	 * @return 指定したメソッドの戻り値
	 * @throws Throwable メソッド実行時にcatchした例外
	 */
	@Around("execution(* com.example.demo..*(..))")
	public Object writeLog(ProceedingJoinPoint jp) throws Throwable {
		Object targetMethodReturn = null;

		log.info("start:" + jp.getSignature().toString());

		try {
			targetMethodReturn = jp.proceed();
		} catch (Throwable t) {
			log.error(t.toString());
			throw t;
		}

		log.info("end:" + jp.getSignature().toString());

		return targetMethodReturn;
	}

}
