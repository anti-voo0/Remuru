package androidx.constraintlayout.core.motion;

import androidx.camera.core.k;
import androidx.compose.foundation.layout.bc;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.motion.utils.v;

/* JADX INFO: compiled from: CustomVariable.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f38885g = "TransitionLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f38886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f38889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f38891f;

    public b(b bVar) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = bVar.f38886a;
        this.f38887b = bVar.f38887b;
        this.f38888c = bVar.f38888c;
        this.f38889d = bVar.f38889d;
        this.f38890e = bVar.f38890e;
        this.f38891f = bVar.f38891f;
    }

    private static int b(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static String c(int i10) {
        return "#" + androidx.camera.core.processing.util.d.a(i10, new StringBuilder("00000000")).substring(r2.length() - 8);
    }

    public static int p(float f10, float f11, float f12) {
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

    public static int s(float f10, float f11, float f12, float f13) {
        int iB = b((int) (f10 * 255.0f));
        int iB2 = b((int) (f11 * 255.0f));
        return (iB << 16) | (b((int) (f13 * 255.0f)) << 24) | (iB2 << 8) | b((int) (f12 * 255.0f));
    }

    public void a(f fVar) {
        int i10 = this.f38887b;
        switch (i10) {
            case 900:
            case v.b.f39385l /* 902 */:
            case v.b.f39389p /* 906 */:
                fVar.J(this.f38886a, i10, this.f38888c);
                break;
            case v.b.f39384k /* 901 */:
            case v.b.f39388o /* 905 */:
                fVar.I(this.f38886a, i10, this.f38889d);
                break;
            case v.b.f39386m /* 903 */:
                fVar.K(this.f38886a, i10, this.f38890e);
                break;
            case v.b.f39387n /* 904 */:
                fVar.L(this.f38886a, i10, this.f38891f);
                break;
        }
    }

    public b d() {
        return new b(this);
    }

    public boolean e(b bVar) {
        int i10;
        if (bVar != null && (i10 = this.f38887b) == bVar.f38887b) {
            switch (i10) {
                case 900:
                case v.b.f39389p /* 906 */:
                    if (this.f38888c == bVar.f38888c) {
                        return true;
                    }
                    break;
                case v.b.f39384k /* 901 */:
                    return this.f38889d == bVar.f38889d;
                case v.b.f39385l /* 902 */:
                    return this.f38888c == bVar.f38888c;
                case v.b.f39386m /* 903 */:
                    return this.f38888c == bVar.f38888c;
                case v.b.f39387n /* 904 */:
                    return this.f38891f == bVar.f38891f;
                case v.b.f39388o /* 905 */:
                    return this.f38889d == bVar.f38889d;
                default:
                    return false;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f38891f;
    }

    public int g() {
        return this.f38888c;
    }

    public float h() {
        return this.f38889d;
    }

    public int i() {
        return this.f38888c;
    }

    public int j(float[] fArr) {
        return (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String k() {
        return this.f38886a;
    }

    public String l() {
        return this.f38890e;
    }

    public int m() {
        return this.f38887b;
    }

    public float n() {
        switch (this.f38887b) {
            case 900:
                return this.f38888c;
            case v.b.f39384k /* 901 */:
                return this.f38889d;
            case v.b.f39385l /* 902 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case v.b.f39386m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f39387n /* 904 */:
                return this.f38891f ? 1.0f : 0.0f;
            case v.b.f39388o /* 905 */:
                return this.f38889d;
            default:
                return Float.NaN;
        }
    }

    public void o(float[] fArr) {
        switch (this.f38887b) {
            case 900:
                fArr[0] = this.f38888c;
                return;
            case v.b.f39384k /* 901 */:
                fArr[0] = this.f38889d;
                return;
            case v.b.f39385l /* 902 */:
                int i10 = (this.f38888c >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case v.b.f39386m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f39387n /* 904 */:
                fArr[0] = this.f38891f ? 1.0f : 0.0f;
                return;
            case v.b.f39388o /* 905 */:
                fArr[0] = this.f38889d;
                return;
            default:
                return;
        }
    }

    public boolean q() {
        int i10 = this.f38887b;
        return (i10 == 903 || i10 == 904 || i10 == 906) ? false : true;
    }

    public int r() {
        return this.f38887b != 902 ? 1 : 4;
    }

    public void t(boolean z10) {
        this.f38891f = z10;
    }

    public String toString() {
        String strA = bc.a(new StringBuilder(), this.f38886a, ':');
        switch (this.f38887b) {
            case 900:
                StringBuilder sbA = ob.a(strA);
                sbA.append(this.f38888c);
                return sbA.toString();
            case v.b.f39384k /* 901 */:
                StringBuilder sbA2 = ob.a(strA);
                sbA2.append(this.f38889d);
                return sbA2.toString();
            case v.b.f39385l /* 902 */:
                StringBuilder sbA3 = ob.a(strA);
                sbA3.append(c(this.f38888c));
                return sbA3.toString();
            case v.b.f39386m /* 903 */:
                StringBuilder sbA4 = ob.a(strA);
                sbA4.append(this.f38890e);
                return sbA4.toString();
            case v.b.f39387n /* 904 */:
                StringBuilder sbA5 = ob.a(strA);
                sbA5.append(Boolean.valueOf(this.f38891f));
                return sbA5.toString();
            case v.b.f39388o /* 905 */:
                StringBuilder sbA6 = ob.a(strA);
                sbA6.append(this.f38889d);
                return sbA6.toString();
            default:
                return k.a(strA, "????");
        }
    }

    public void u(float f10) {
        this.f38889d = f10;
    }

    public void v(int i10) {
        this.f38888c = i10;
    }

    public void w(f fVar, float[] fArr) {
        int i10 = this.f38887b;
        switch (i10) {
            case 900:
                fVar.J(this.f38886a, i10, (int) fArr[0]);
                return;
            case v.b.f39384k /* 901 */:
            case v.b.f39388o /* 905 */:
                fVar.I(this.f38886a, i10, fArr[0]);
                return;
            case v.b.f39385l /* 902 */:
                fVar.J(this.f38886a, this.f38887b, (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case v.b.f39386m /* 903 */:
            case v.b.f39389p /* 906 */:
                throw new RuntimeException("unable to interpolate " + this.f38886a);
            case v.b.f39387n /* 904 */:
                fVar.L(this.f38886a, i10, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    public void x(String str) {
        this.f38890e = str;
    }

    public void y(Object obj) {
        switch (this.f38887b) {
            case 900:
            case v.b.f39389p /* 906 */:
                this.f38888c = ((Integer) obj).intValue();
                break;
            case v.b.f39384k /* 901 */:
                this.f38889d = ((Float) obj).floatValue();
                break;
            case v.b.f39385l /* 902 */:
                this.f38888c = ((Integer) obj).intValue();
                break;
            case v.b.f39386m /* 903 */:
                this.f38890e = (String) obj;
                break;
            case v.b.f39387n /* 904 */:
                this.f38891f = ((Boolean) obj).booleanValue();
                break;
            case v.b.f39388o /* 905 */:
                this.f38889d = ((Float) obj).floatValue();
                break;
        }
    }

    public void z(float[] fArr) {
        switch (this.f38887b) {
            case 900:
            case v.b.f39389p /* 906 */:
                this.f38888c = (int) fArr[0];
                return;
            case v.b.f39384k /* 901 */:
            case v.b.f39388o /* 905 */:
                this.f38889d = fArr[0];
                return;
            case v.b.f39385l /* 902 */:
                this.f38888c = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow(fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow(fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow(fArr[2], 0.5d)) * 255.0f) & 255);
                return;
            case v.b.f39386m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f39387n /* 904 */:
                this.f38891f = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
    }

    public b(String str, int i10, String str2) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38886a = str;
        this.f38887b = i10;
        this.f38890e = str2;
    }

    public b(String str, int i10, int i11) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = str;
        this.f38887b = i10;
        if (i10 == 901) {
            this.f38889d = i11;
        } else {
            this.f38888c = i11;
        }
    }

    public b(String str, int i10, float f10) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38890e = null;
        this.f38886a = str;
        this.f38887b = i10;
        this.f38889d = f10;
    }

    public b(String str, int i10, boolean z10) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = str;
        this.f38887b = i10;
        this.f38891f = z10;
    }

    public b(String str, int i10) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = str;
        this.f38887b = i10;
    }

    public b(String str, int i10, Object obj) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = str;
        this.f38887b = i10;
        y(obj);
    }

    public b(b bVar, Object obj) {
        this.f38888c = Integer.MIN_VALUE;
        this.f38889d = Float.NaN;
        this.f38890e = null;
        this.f38886a = bVar.f38886a;
        this.f38887b = bVar.f38887b;
        y(obj);
    }
}