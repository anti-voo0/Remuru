package com.loc;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: compiled from: AmapSensorManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fa implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SensorManager f92232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Sensor f92233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Sensor f92234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Sensor f92235d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Context f92250s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f92236e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f92237f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f92238g = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f92251t = 1013.25f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f92252u = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Handler f92239h = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    double f92240i = 0.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    double f92241j = 0.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    double f92242k = 0.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    double f92243l = 0.0d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    double[] f92244m = new double[3];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    volatile double f92245n = 0.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f92246o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f92247p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f92248q = 100;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f92249r = 30;

    public fa(Context context) {
        this.f92250s = null;
        this.f92232a = null;
        this.f92233b = null;
        this.f92234c = null;
        this.f92235d = null;
        try {
            this.f92250s = context;
            if (this.f92232a == null) {
                this.f92232a = (SensorManager) context.getSystemService("sensor");
            }
            try {
                this.f92233b = this.f92232a.getDefaultSensor(6);
            } catch (Throwable unused) {
            }
            try {
                this.f92234c = this.f92232a.getDefaultSensor(11);
            } catch (Throwable unused2) {
            }
            try {
                this.f92235d = this.f92232a.getDefaultSensor(1);
            } catch (Throwable unused3) {
            }
        } catch (Throwable th) {
            fv.a(th, "AMapSensorManager", "<init>");
        }
    }

    public final void a() {
        SensorManager sensorManager = this.f92232a;
        if (sensorManager == null || this.f92236e) {
            return;
        }
        this.f92236e = true;
        try {
            Sensor sensor = this.f92233b;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 3, this.f92239h);
            }
        } catch (Throwable th) {
            fv.a(th, "AMapSensorManager", "registerListener mPressure");
        }
        try {
            Sensor sensor2 = this.f92234c;
            if (sensor2 != null) {
                this.f92232a.registerListener(this, sensor2, 3, this.f92239h);
            }
        } catch (Throwable th2) {
            fv.a(th2, "AMapSensorManager", "registerListener mRotationVector");
        }
        try {
            Sensor sensor3 = this.f92235d;
            if (sensor3 != null) {
                this.f92232a.registerListener(this, sensor3, 3, this.f92239h);
            }
        } catch (Throwable th3) {
            fv.a(th3, "AMapSensorManager", "registerListener mAcceleroMeterVector");
        }
    }

    public final void b() {
        SensorManager sensorManager = this.f92232a;
        if (sensorManager == null || !this.f92236e) {
            return;
        }
        this.f92236e = false;
        try {
            Sensor sensor = this.f92233b;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
        } catch (Throwable unused) {
        }
        try {
            Sensor sensor2 = this.f92234c;
            if (sensor2 != null) {
                this.f92232a.unregisterListener(this, sensor2);
            }
        } catch (Throwable unused2) {
        }
        try {
            Sensor sensor3 = this.f92235d;
            if (sensor3 != null) {
                this.f92232a.unregisterListener(this, sensor3);
            }
        } catch (Throwable unused3) {
        }
    }

    public final double c() {
        return this.f92237f;
    }

    public final float d() {
        return this.f92252u;
    }

    public final double e() {
        return this.f92243l;
    }

    public final void f() {
        try {
            b();
            this.f92233b = null;
            this.f92234c = null;
            this.f92232a = null;
            this.f92235d = null;
            this.f92236e = false;
        } catch (Throwable th) {
            fv.a(th, "AMapSensorManager", "destroy");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        try {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                if (this.f92235d != null) {
                    a((float[]) sensorEvent.values.clone());
                }
            } else {
                if (type != 6) {
                    if (type == 11 && this.f92234c != null) {
                        c((float[]) sensorEvent.values.clone());
                        return;
                    }
                    return;
                }
                if (this.f92233b != null) {
                    float[] fArr = (float[]) sensorEvent.values.clone();
                    this.f92238g = fArr[0];
                    b(fArr);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void a(float[] fArr) {
        double[] dArr = this.f92244m;
        double d10 = dArr[0] * 0.800000011920929d;
        float f10 = fArr[0];
        double d11 = d10 + ((double) (f10 * 0.19999999f));
        dArr[0] = d11;
        double d12 = dArr[1] * 0.800000011920929d;
        float f11 = fArr[1];
        double d13 = d12 + ((double) (f11 * 0.19999999f));
        dArr[1] = d13;
        double d14 = dArr[2] * 0.800000011920929d;
        float f12 = fArr[2];
        double d15 = d14 + ((double) (0.19999999f * f12));
        dArr[2] = d15;
        this.f92240i = ((double) f10) - d11;
        this.f92241j = ((double) f11) - d13;
        this.f92242k = ((double) f12) - d15;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f92246o < 100) {
            return;
        }
        double d16 = this.f92240i;
        double d17 = this.f92241j;
        double d18 = (d17 * d17) + (d16 * d16);
        double d19 = this.f92242k;
        double dSqrt = Math.sqrt((d19 * d19) + d18);
        this.f92247p++;
        this.f92246o = jCurrentTimeMillis;
        this.f92245n += dSqrt;
        if (this.f92247p >= 30) {
            this.f92243l = this.f92245n / this.f92247p;
            this.f92245n = 0.0d;
            this.f92247p = 0L;
        }
    }

    private void b(float[] fArr) {
        if (fArr != null) {
            this.f92237f = gd.a(SensorManager.getAltitude(this.f92251t, fArr[0]));
        }
    }

    private void c(float[] fArr) {
        if (fArr != null) {
            float[] fArr2 = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            SensorManager.getOrientation(fArr2, new float[3]);
            float degrees = (float) Math.toDegrees(r3[0]);
            this.f92252u = degrees;
            if (degrees <= 0.0f) {
                degrees += 360.0f;
            }
            this.f92252u = (float) Math.floor(degrees);
        }
    }
}