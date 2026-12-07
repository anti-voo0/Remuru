package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: compiled from: OrientationListener.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f54891a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f54892b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f54893c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f54894d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f54895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f54896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f54897g;

    /* JADX INFO: compiled from: OrientationListener.java */
    public interface a {
        void a(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f54895e = display;
        this.f54896f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f54892b);
        SensorManager.getOrientation(this.f54892b, this.f54894d);
        return this.f54894d[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f54896f) {
            aVar.a(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f54897g) {
            c.a(this.f54893c, fArr);
            this.f54897g = true;
        }
        float[] fArr2 = this.f54892b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f54892b, 0, this.f54893c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f54892b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f54892b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    @androidx.annotation.g
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f54891a, sensorEvent.values);
        d(this.f54891a, this.f54895e.getRotation());
        float fA = a(this.f54891a);
        e(this.f54891a);
        c(this.f54891a);
        b(this.f54891a, fA);
    }
}