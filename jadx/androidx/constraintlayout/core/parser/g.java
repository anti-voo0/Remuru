package androidx.constraintlayout.core.parser;

/* JADX INFO: compiled from: CLNumber.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f39559h;

    public g(char[] cArr) {
        super(cArr);
        this.f39559h = Float.NaN;
    }

    public static e Q(char[] cArr) {
        return new g(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        float fL = l();
        int i12 = (int) fL;
        if (i12 == fL) {
            sb2.append(i12);
        } else {
            sb2.append(fL);
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String O() {
        float fL = l();
        int i10 = (int) fL;
        if (i10 == fL) {
            return android.support.v4.media.a.a("", i10);
        }
        return "" + fL;
    }

    public boolean S() {
        float fL = l();
        return ((float) ((int) fL)) == fL;
    }

    public void T(float f10) {
        this.f39559h = f10;
    }

    @Override // androidx.constraintlayout.core.parser.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            float fL = l();
            float fL2 = ((g) obj).l();
            if ((Float.isNaN(fL) && Float.isNaN(fL2)) || fL == fL2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.e
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f10 = this.f39559h;
        return iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    @Override // androidx.constraintlayout.core.parser.e
    public float l() {
        if (Float.isNaN(this.f39559h) && s()) {
            this.f39559h = Float.parseFloat(e());
        }
        return this.f39559h;
    }

    @Override // androidx.constraintlayout.core.parser.e
    public int m() {
        if (Float.isNaN(this.f39559h) && s()) {
            this.f39559h = Integer.parseInt(e());
        }
        return (int) this.f39559h;
    }

    public g(float f10) {
        super(null);
        this.f39559h = f10;
    }
}