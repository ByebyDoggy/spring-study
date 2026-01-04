package org.byebydoggy.staticproxy;

public class StaticProxy implements Service {
    private ServiceImpl serviceImpl;

    public StaticProxy(ServiceImpl serviceImpl) {
        this.serviceImpl = serviceImpl;
    }

    @Override
    public void doSomething() {
        System.out.println("before");
        serviceImpl.doSomething();
        System.out.println("after");
    }
}
