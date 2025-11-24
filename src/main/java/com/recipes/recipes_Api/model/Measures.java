package com.recipes.recipes_Api.model;

public class Measures {
    private MeasureInfo us;
    private MeasureInfo metric;

    public MeasureInfo getUs() {
        return us;
    }

    public void setUs(MeasureInfo us) {
        this.us = us;
    }

    public MeasureInfo getMetric() {
        return metric;
    }

    public void setMetric(MeasureInfo metric) {
        this.metric = metric;
    }
}
