package com.beamvex.selenium;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Service;

@Service
public interface BrowserFactoryService {

    @Lookup
    public Browser newBrowser();

}
