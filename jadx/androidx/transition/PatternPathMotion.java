package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class PatternPathMotion extends PathMotion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Path f63465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f63466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f63467c;

    public PatternPathMotion() {
        Path path = new Path();
        this.f63466b = path;
        this.f63467c = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.f63465a = path;
    }

    private static float b(float f10, float f11) {
        return (float) Math.sqrt((f11 * f11) + (f10 * f10));
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float fB = b(f14, f15);
        double dAtan2 = Math.atan2(f15, f14);
        this.f63467c.setScale(fB, fB);
        this.f63467c.postRotate((float) Math.toDegrees(dAtan2));
        this.f63467c.postTranslate(f10, f11);
        Path path = new Path();
        this.f63466b.transform(this.f63467c, path);
        return path;
    }

    public Path c() {
        return this.f63465a;
    }

    public void d(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f10 = fArr[0];
        float f11 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f12 = fArr[0];
        float f13 = fArr[1];
        if (f12 == f10 && f13 == f11) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f63467c.setTranslate(-f12, -f13);
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fB = 1.0f / b(f14, f15);
        this.f63467c.postScale(fB, fB);
        this.f63467c.postRotate((float) Math.toDegrees(-Math.atan2(f15, f14)));
        path.transform(this.f63467c, this.f63466b);
        this.f63465a = path;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f63466b = new Path();
        this.f63467c = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63690k);
        try {
            String strM = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strM != null) {
                d(androidx.core.graphics.r.e(strM));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f63466b = new Path();
        this.f63467c = new Matrix();
        d(path);
    }
}