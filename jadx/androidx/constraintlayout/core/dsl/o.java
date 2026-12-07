package androidx.constraintlayout.core.dsl;

import androidx.compose.material3.ob;
import java.util.Arrays;

/* JADX INFO: compiled from: KeyPositions.java */
/* JADX INFO: loaded from: classes2.dex */
public class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f38717a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f38720d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38718b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f38719c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f38721e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f38722f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f38723g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f38724h = null;

    /* JADX INFO: compiled from: KeyPositions.java */
    public enum a {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public o(int i10, String... strArr) {
        this.f38720d = null;
        this.f38717a = strArr;
        this.f38720d = new int[i10];
        float length = 100.0f / (r3.length + 1);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f38720d;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = (int) ((i11 * length) + length);
            i11++;
        }
    }

    public int[] g() {
        return this.f38720d;
    }

    public float[] h() {
        return this.f38722f;
    }

    public float[] i() {
        return this.f38721e;
    }

    public float[] j() {
        return this.f38723g;
    }

    public float[] k() {
        return this.f38724h;
    }

    public a l() {
        return this.f38719c;
    }

    public String[] m() {
        return this.f38717a;
    }

    public String n() {
        return this.f38718b;
    }

    public void o(int... iArr) {
        this.f38720d = iArr;
    }

    public void p(float... fArr) {
        this.f38722f = fArr;
    }

    public void q(float... fArr) {
        this.f38721e = fArr;
    }

    public void r(float... fArr) {
        this.f38723g = fArr;
    }

    public void s(float... fArr) {
        this.f38724h = fArr;
    }

    public void t(a aVar) {
        this.f38719c = aVar;
    }

    public String toString() {
        StringBuilder sbA = ob.a("KeyPositions:{\n");
        e(sbA, "target", this.f38717a);
        sbA.append("frame:");
        sbA.append(Arrays.toString(this.f38720d));
        sbA.append(",\n");
        if (this.f38719c != null) {
            sbA.append("type:'");
            sbA.append(this.f38719c);
            sbA.append("',\n");
        }
        c(sbA, "easing", this.f38718b);
        d(sbA, "percentX", this.f38723g);
        d(sbA, "percentX", this.f38724h);
        d(sbA, "percentWidth", this.f38721e);
        d(sbA, "percentHeight", this.f38722f);
        sbA.append("},\n");
        return sbA.toString();
    }

    public void u(String str) {
        this.f38718b = str;
    }
}