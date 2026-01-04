package org.byebydoggy.dynamicproxy;

public class Main {
    public static void main(String[] args) {
        ProxyInvocationHandler handler = new ProxyInvocationHandler();
        handler.setTarget(new ServiceImpl());
        Service service = (Service) handler.getProxy();
        service.doSomething();
    }
}
