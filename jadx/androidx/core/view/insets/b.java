package androidx.core.view.insets;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.PathInterpolator;
import androidx.annotation.l;

/* JADX INFO: compiled from: GradientProtection.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float[] f44051w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final GradientDrawable f44052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f44053s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f44054t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    private int f44055u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f44056v;

    static {
        float[] fArr = new float[100];
        f44051w = fArr;
        PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
        int length = fArr.length - 1;
        for (int i10 = length; i10 >= 0; i10--) {
            f44051w[i10] = pathInterpolator.getInterpolation((length - i10) / length);
        }
    }

    public b(int i10) {
        super(i10);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f44052r = gradientDrawable;
        this.f44053s = new int[f44051w.length];
        this.f44055u = 0;
        this.f44056v = 1.2f;
        if (i10 == 1) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            return;
        }
        if (i10 == 2) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        } else if (i10 == 4) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
        } else {
            if (i10 != 8) {
                return;
            }
            gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        }
    }

    private void E(@l int i10) {
        if (this.f44055u != i10) {
            this.f44055u = i10;
            G(i10, this.f44053s);
            this.f44052r.setColors(this.f44053s);
            s(this.f44052r);
        }
    }

    private static void G(int i10, int[] iArr) {
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr[length] = Color.argb((int) (f44051w[length] * Color.alpha(i10)), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
    }

    @l
    public int B() {
        return this.f44055u;
    }

    public float C() {
        return this.f44056v;
    }

    public void D(@l int i10) {
        this.f44054t = true;
        E(i10);
    }

    public void F(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Scale must not be negative.");
        }
        this.f44056v = f10;
        A();
    }

    @Override // androidx.core.view.insets.e
    void g(@l int i10) {
        if (this.f44054t) {
            return;
        }
        E(i10);
    }

    @Override // androidx.core.view.insets.e
    int n(int i10) {
        return (int) (this.f44056v * i10);
    }

    public b(int i10, @l int i11) {
        this(i10);
        D(i11);
    }
}