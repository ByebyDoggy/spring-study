package org.byebydoggy.springaop.logs;

import org.springframework.aop.AfterReturningAdvice;

import java.lang.reflect.Method;

public class AfterInvokeLog implements AfterReturningAdvice {
    @Override
    public void afterReturning(Object returnValue, Method method, Object[] args, Object target) throws Throwable {
        System.out.println("after invoke " + method.getName());
    }
}
