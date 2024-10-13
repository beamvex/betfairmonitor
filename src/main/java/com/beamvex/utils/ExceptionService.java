package com.beamvex.utils;

import org.springframework.stereotype.Service;

@Service
public class ExceptionService {

    public void soften(Throwable t) {
        throw new RuntimeException(t);
    }
}
