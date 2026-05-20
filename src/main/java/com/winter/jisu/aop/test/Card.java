package com.winter.jisu.aop.test;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import jakarta.servlet.jsp.jstl.sql.Result;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect
@Component
public class Card {
	
	@Around("excution(* com.winter.jisu.aop.test.Transprot.take*(..))")
	public Object cardCheck(ProceedingJoinPoint proceedingJoinPoint)throws Throwable {
		
		log.info(" ====> [승차] 카드 체크 중 ...");
		
		Object[] args = proceedingJoinPoint.getArgs();
		log.info("입력 인자(Arguments: {}", Arrays.toString(args));
		
		Object result = null;
		try {
			   result = proceedingJoinPoint.proceed();
		    } catch (Throwable e) {
			      log.error ("교통수단 이용 중 에러 발생: {}", e.getMessage());
			      throw e;
		    }
		      
		      log.info("리턴 값(Return): {}" , result);
		      log.info("===> [하차] 카드 체크 완료(요금정산)");
		      
		      return result;
	         }
           }		