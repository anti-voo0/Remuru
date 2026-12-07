package androidx.media3.extractor.mp4;

import androidx.media3.common.ParserException;
import androidx.media3.common.g1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.metadata.mp4.c;
import androidx.media3.extractor.q0;
import com.google.common.base.o0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SefReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f56255d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f56256e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56257f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f56258g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56259h = 2192;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56260i = 2816;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56261j = 2817;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56262k = 2819;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56263l = 2820;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56265n = 1397048916;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56266o = 12;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56267p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56268q = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f56271a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56272b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56273c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f56264m = "SefReader";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final o0 f56269r = o0.h(':');

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final o0 f56270s = o0.h('*');

    /* JADX INFO: compiled from: SefReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f56275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56276c;

        public a(int i10, long j10, int i11) {
            this.f56274a = i10;
            this.f56275b = j10;
            this.f56276c = i11;
        }
    }

    private void a(androidx.media3.extractor.t tVar, q0 q0Var) throws IOException {
        s0 s0Var = new s0(8);
        tVar.readFully(s0Var.f(), 0, 8);
        this.f56273c = s0Var.F() + 8;
        if (s0Var.B() != f56265n) {
            q0Var.f56481a = 0L;
        } else {
            q0Var.f56481a = tVar.getPosition() - ((long) (this.f56273c - 12));
            this.f56272b = 2;
        }
    }

    private static int b(String str) throws ParserException {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return f56259h;
            case "Super_SlowMotion_Edit_Data":
                return f56262k;
            case "Super_SlowMotion_Data":
                return f56260i;
            case "Super_SlowMotion_Deflickering_On":
                return f56263l;
            case "Super_SlowMotion_BGM":
                return f56261j;
            default:
                throw ParserException.a("Invalid SEF name", null);
        }
    }

    private void d(androidx.media3.extractor.t tVar, q0 q0Var) throws IOException {
        long length = tVar.getLength();
        int i10 = this.f56273c - 20;
        s0 s0Var = new s0(i10);
        tVar.readFully(s0Var.f(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            s0Var.l0(2);
            short sI = s0Var.I();
            if (sI == f56259h || sI == f56260i || sI == f56261j || sI == f56262k || sI == f56263l) {
                this.f56271a.add(new a(sI, (length - ((long) this.f56273c)) - ((long) s0Var.F()), s0Var.F()));
            } else {
                s0Var.l0(8);
            }
        }
        if (this.f56271a.isEmpty()) {
            q0Var.f56481a = 0L;
        } else {
            this.f56272b = 3;
            q0Var.f56481a = this.f56271a.get(0).f56275b;
        }
    }

    private void e(androidx.media3.extractor.t tVar, List<g1.a> list) throws IOException {
        long position = tVar.getPosition();
        int length = (int) ((tVar.getLength() - tVar.getPosition()) - ((long) this.f56273c));
        s0 s0Var = new s0(length);
        tVar.readFully(s0Var.f(), 0, length);
        for (int i10 = 0; i10 < this.f56271a.size(); i10++) {
            a aVar = this.f56271a.get(i10);
            s0Var.j0((int) (aVar.f56275b - position));
            s0Var.l0(4);
            int iF = s0Var.F();
            int iB = b(s0Var.S(iF, StandardCharsets.UTF_8));
            int i11 = aVar.f56276c - (iF + 8);
            if (iB == f56259h) {
                list.add(f(s0Var, i11));
            } else if (iB != f56260i && iB != f56261j && iB != f56262k && iB != f56263l) {
                throw new IllegalStateException();
            }
        }
    }

    private static androidx.media3.extractor.metadata.mp4.c f(s0 s0Var, int i10) throws ParserException {
        ArrayList arrayList = new ArrayList();
        s0Var.getClass();
        List<String> listO = f56270s.o(s0Var.S(i10, StandardCharsets.UTF_8));
        for (int i11 = 0; i11 < listO.size(); i11++) {
            List<String> listO2 = f56269r.o(listO.get(i11));
            if (listO2.size() != 3) {
                throw ParserException.a(null, null);
            }
            try {
                arrayList.add(new c.a(Long.parseLong(listO2.get(0)), Long.parseLong(listO2.get(1)), 1 << (Integer.parseInt(listO2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw ParserException.a(null, e10);
            }
        }
        return new androidx.media3.extractor.metadata.mp4.c(arrayList);
    }

    public int c(androidx.media3.extractor.t tVar, q0 q0Var, List<g1.a> list) throws IOException {
        int i10 = this.f56272b;
        long j10 = 0;
        if (i10 == 0) {
            long length = tVar.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            q0Var.f56481a = j10;
            this.f56272b = 1;
        } else if (i10 == 1) {
            a(tVar, q0Var);
        } else if (i10 == 2) {
            d(tVar, q0Var);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            e(tVar, list);
            q0Var.f56481a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f56271a.clear();
        this.f56272b = 0;
    }
}