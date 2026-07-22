package Task10p1.service.impl;

import Task10p1.service.Logger;

public class Processing<T> implements Logger<T> {
    @Override
    public void log(T logData) {
        System.out.println("Log: " + logData);
    }


}
