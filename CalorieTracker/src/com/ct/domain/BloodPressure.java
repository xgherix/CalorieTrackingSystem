package com.ct.domain;

public class BloodPressure {

    private final int systolic;
    private final int diastolic;

    public BloodPressure(int systolic, int diastolic) {
        if (systolic < 50 || systolic > 250) {
            throw new IllegalArgumentException("Invalid systolic pressure");
        }
        if (diastolic < 30 || diastolic > 150) {
            throw new IllegalArgumentException("Invalid diastolic pressure");
        }
        if (diastolic >= systolic) {
            throw new IllegalArgumentException("Diastolic must be lower than systolic");
        }

        this.systolic = systolic;
        this.diastolic = diastolic;
    }

    public int getSystolic() {
        return systolic;
    }

    public int getDiastolic() {
        return diastolic;
    }

    @Override
    public String toString() {
        return systolic + "/" + diastolic;
    }
}
