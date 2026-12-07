package androidx.constraintlayout.core.motion;

import androidx.core.view.y1;

/* JADX INFO: compiled from: CustomAttribute.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f38876i = "TransitionLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f38877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f38878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumC0312a f38879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f38881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f38883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38884h;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomAttribute.java */
    public enum EnumC0312a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public a(String str, EnumC0312a enumC0312a) {
        this.f38877a = false;
        this.f38878b = str;
        this.f38879c = enumC0312a;
    }

    private static int a(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static int f(float f10, float f11, float f12) {
        float f13 = f10 * 6.0f;
        int i10 = (int) f13;
        float f14 = f13 - i10;
        float f15 = f12 * 255.0f;
        int iA = (int) androidx.appcompat.graphics.drawable.d.a(1.0f, f11, f15, 0.5f);
        int i11 = (int) (((1.0f - (f14 * f11)) * f15) + 0.5f);
        int i12 = (int) (((1.0f - ((1.0f - f14) * f11)) * f15) + 0.5f);
        int i13 = (int) (f15 + 0.5f);
        if (i10 == 0) {
            return ((i13 << 16) + (i12 << 8) + iA) | (-16777216);
        }
        if (i10 == 1) {
            return ((i11 << 16) + (i13 << 8) + iA) | (-16777216);
        }
        if (i10 == 2) {
            return ((iA << 16) + (i13 << 8) + i12) | (-16777216);
        }
        if (i10 == 3) {
            return ((iA << 16) + (i11 << 8) + i13) | (-16777216);
        }
        if (i10 == 4) {
            return ((i12 << 16) + (iA << 8) + i13) | (-16777216);
        }
        if (i10 != 5) {
            return 0;
        }
        return ((i13 << 16) + (iA << 8) + i11) | (-16777216);
    }

    public boolean b(a aVar) {
        EnumC0312a enumC0312a;
        if (aVar != null && (enumC0312a = this.f38879c) == aVar.f38879c) {
            switch (enumC0312a) {
                case INT_TYPE:
                case REFERENCE_TYPE:
                    if (this.f38880d == aVar.f38880d) {
                        return true;
                    }
                    break;
                case FLOAT_TYPE:
                    return this.f38881e == aVar.f38881e;
                case COLOR_TYPE:
                case COLOR_DRAWABLE_TYPE:
                    return this.f38884h == aVar.f38884h;
                case STRING_TYPE:
                    return this.f38880d == aVar.f38880d;
                case BOOLEAN_TYPE:
                    return this.f38883g == aVar.f38883g;
                case DIMENSION_TYPE:
                    return this.f38881e == aVar.f38881e;
                default:
                    return false;
            }
        }
        return false;
    }

    public EnumC0312a c() {
        return this.f38879c;
    }

    public float d() {
        switch (this.f38879c) {
            case INT_TYPE:
                return this.f38880d;
            case FLOAT_TYPE:
                return this.f38881e;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case STRING_TYPE:
                throw new RuntimeException("Cannot interpolate String");
            case BOOLEAN_TYPE:
                return this.f38883g ? 1.0f : 0.0f;
            case DIMENSION_TYPE:
                return this.f38881e;
            default:
                return Float.NaN;
        }
    }

    public void e(float[] fArr) {
        switch (this.f38879c) {
            case INT_TYPE:
                fArr[0] = this.f38880d;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.f38881e;
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i10 = (this.f38884h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.f38883g ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.f38881e;
                return;
            default:
                return;
        }
    }

    public boolean g() {
        int iOrdinal = this.f38879c.ordinal();
        return (iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 7) ? false : true;
    }

    public int h() {
        int iOrdinal = this.f38879c.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public void i(int i10) {
        this.f38884h = i10;
    }

    public void j(float f10) {
        this.f38881e = f10;
    }

    public void k(int i10) {
        this.f38880d = i10;
    }

    public void l(String str) {
        this.f38882f = str;
    }

    public void m(Object obj) {
        switch (this.f38879c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f38880d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f38881e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f38884h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f38882f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f38883g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f38881e = ((Float) obj).floatValue();
                break;
        }
    }

    public void n(float[] fArr) {
        switch (this.f38879c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f38880d = (int) fArr[0];
                return;
            case FLOAT_TYPE:
                this.f38881e = fArr[0];
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int iF = f(fArr[0], fArr[1], fArr[2]);
                this.f38884h = iF;
                this.f38884h = (a((int) (fArr[3] * 255.0f)) << 24) | (iF & y1.f44346x);
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                this.f38883g = ((double) fArr[0]) > 0.5d;
                return;
            case DIMENSION_TYPE:
                this.f38881e = fArr[0];
                return;
            default:
                return;
        }
    }

    public a(String str, EnumC0312a enumC0312a, Object obj, boolean z10) {
        this.f38878b = str;
        this.f38879c = enumC0312a;
        this.f38877a = z10;
        m(obj);
    }

    public a(a aVar, Object obj) {
        this.f38877a = false;
        this.f38878b = aVar.f38878b;
        this.f38879c = aVar.f38879c;
        m(obj);
    }
}