package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import androidx.camera.core.k;
import androidx.compose.material3.ob;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: ConstraintLayoutStatistics.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f41066c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f41067d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f41068e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f41069f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f41070g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f41071h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f41072i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f41073j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f41074k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f41075l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f41076m = 25;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f41077n = new String(new char[25]).replace((char) 0, StringUtil.SPACE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.constraintlayout.core.f f41078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConstraintLayout f41079b;

    public c(ConstraintLayout constraintLayout) {
        this.f41078a = new androidx.constraintlayout.core.f();
        a(constraintLayout);
    }

    private String c(c cVar, int i10) {
        String str = h(i10) + " -> " + cVar.h(i10);
        String strA = android.support.v4.media.c.a(new StringBuilder(), f41077n, g(i10));
        return android.support.v4.media.d.a("CL Perf: ", k.a(strA.substring(strA.length() - f41076m), " = "), str);
    }

    private String d(DecimalFormat decimalFormat, c cVar, int i10) {
        String strA = android.support.v4.media.c.a(androidx.camera.core.processing.util.e.a(f(decimalFormat, h(i10) * 1.0E-6f, 7), " -> "), f(decimalFormat, cVar.h(i10) * 1.0E-6f, 7), "ms");
        String strA2 = android.support.v4.media.c.a(new StringBuilder(), f41077n, g(i10));
        return android.support.v4.media.d.a("CL Perf: ", k.a(strA2.substring(strA2.length() - f41076m), " = "), strA);
    }

    private String f(DecimalFormat decimalFormat, float f10, int i10) {
        StringBuilder sbA = ob.a(new String(new char[i10]).replace((char) 0, StringUtil.SPACE));
        sbA.append(decimalFormat.format(f10));
        String string = sbA.toString();
        return string.substring(string.length() - i10);
    }

    private String i(int i10) {
        String string = Long.toString(h(i10));
        String strA = android.support.v4.media.c.a(new StringBuilder(), f41077n, g(i10));
        return android.support.v4.media.d.a("CL Perf: ", k.a(strA.substring(strA.length() - f41076m), " = "), string);
    }

    private String j(DecimalFormat decimalFormat, int i10) {
        String strF = f(decimalFormat, h(i10) * 1.0E-6f, 7);
        String strA = android.support.v4.media.c.a(new StringBuilder(), f41077n, g(i10));
        return android.support.v4.media.d.a("CL Perf: ", k.a(strA.substring(strA.length() - f41076m), " = "), strF);
    }

    @SuppressLint({"LogConditional"})
    private void k(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
        DecimalFormat decimalFormat = new DecimalFormat("###.000");
        j(decimalFormat, 5);
        j(decimalFormat, 7);
        j(decimalFormat, 6);
        i(1);
        i(2);
        i(3);
        i(4);
        i(8);
        i(9);
        i(10);
    }

    public void a(ConstraintLayout constraintLayout) {
        constraintLayout.l(this.f41078a);
        this.f41079b = constraintLayout;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c clone() {
        return new c(this);
    }

    public void e() {
        ConstraintLayout constraintLayout = this.f41079b;
        if (constraintLayout != null) {
            constraintLayout.l(null);
        }
    }

    String g(int i10) {
        switch (i10) {
            case 1:
                return "NumberOfLayouts";
            case 2:
                return "MeasureCalls";
            case 3:
                return "ChildCount";
            case 4:
                return "ChildrenMeasures";
            case 5:
                return "MeasuresWidgetsDuration ";
            case 6:
                return "MeasureDuration";
            case 7:
                return "MeasuresLayoutDuration";
            case 8:
                return "SolverVariables";
            case 9:
                return "SolverEquations";
            case 10:
                return "SimpleEquations";
            default:
                return "";
        }
    }

    public long h(int i10) {
        switch (i10) {
            case 1:
                return this.f41078a.M;
            case 2:
                return this.f41078a.Q;
            case 3:
                return this.f41078a.P;
            case 4:
                return this.f41078a.N;
            case 5:
                return this.f41078a.f38792a;
            case 6:
                return this.f41078a.O;
            case 7:
                return this.f41078a.f38793b;
            case 8:
                return this.f41078a.T;
            case 9:
                return this.f41078a.S;
            case 10:
                return this.f41078a.U;
            default:
                return 0L;
        }
    }

    public void l(String str) {
        k(str);
    }

    @SuppressLint({"LogConditional"})
    public void m(String str, c cVar) {
        if (cVar == null) {
            k(str);
            return;
        }
        DecimalFormat decimalFormat = new DecimalFormat("###.000");
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
        d(decimalFormat, cVar, 5);
        d(decimalFormat, cVar, 7);
        d(decimalFormat, cVar, 6);
        c(cVar, 1);
        c(cVar, 2);
        c(cVar, 3);
        c(cVar, 4);
        c(cVar, 8);
        c(cVar, 9);
        c(cVar, 10);
    }

    public void n() {
        this.f41078a.b();
    }

    public c(c cVar) {
        androidx.constraintlayout.core.f fVar = new androidx.constraintlayout.core.f();
        this.f41078a = fVar;
        fVar.a(cVar.f41078a);
    }
}