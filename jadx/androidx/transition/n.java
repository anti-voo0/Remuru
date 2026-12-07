package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: compiled from: PathProperty.java */
/* JADX INFO: loaded from: classes3.dex */
class n<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Property<T, PointF> f63641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathMeasure f63642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f63643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f63644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PointF f63645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f63646f;

    n(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f63644d = new float[2];
        this.f63645e = new PointF();
        this.f63641a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f63642b = pathMeasure;
        this.f63643c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t10) {
        return Float.valueOf(this.f63646f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(T t10, Float f10) {
        this.f63646f = f10.floatValue();
        this.f63642b.getPosTan(f10.floatValue() * this.f63643c, this.f63644d, null);
        PointF pointF = this.f63645e;
        float[] fArr = this.f63644d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f63641a.set(t10, pointF);
    }
}