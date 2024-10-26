package com.beamvex.web.controller.api;

import com.beamvex.analysis.AnalysisService;
import com.beamvex.utils.JSONService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allows all origins
public class AnalysisController {

    @Autowired
    private AnalysisService analysisService;

    @Autowired
    private JSONService jsonService;

    @GetMapping("/analysis")
    public String getGAnalysis() {
        return jsonService.stringify(analysisService.analyse());
    }
}
