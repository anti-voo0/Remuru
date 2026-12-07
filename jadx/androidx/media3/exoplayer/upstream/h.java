package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.i1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.v;
import com.google.common.base.a0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.l6;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CmcdData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f54296f = "d";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f54297g = "h";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f54298h = "s";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f54299i = "v";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f54300j = "l";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f54301k = "i";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f54302l = "a";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f54303m = "v";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f54304n = "av";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f54305o = "m";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a0 f54306p = a0.p(",");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f54308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f54309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f54310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f54311e;

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f54314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final String f54315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final k6<String> f54316e;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @q0
            private String f54320d;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f54317a = -2147483647;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f54318b = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f54319c = -9223372036854775807L;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private k6<String> f54321e = k6.I();

            public b f() {
                return new b(this);
            }

            @y5.a
            public a g(int i10) {
                j0.d(i10 >= 0 || i10 == -2147483647);
                this.f54317a = i10;
                return this;
            }

            @y5.a
            public a h(List<String> list) {
                this.f54321e = k6.z(list);
                return this;
            }

            @y5.a
            public a i(long j10) {
                j0.d(j10 >= 0 || j10 == -9223372036854775807L);
                this.f54319c = j10;
                return this;
            }

            @y5.a
            public a j(@q0 String str) {
                this.f54320d = str;
                return this;
            }

            @y5.a
            public a k(int i10) {
                j0.d(i10 >= 0 || i10 == -2147483647);
                this.f54318b = i10;
                return this;
            }
        }

        public void a(com.google.common.collect.s<String, String> sVar) {
            ArrayList arrayList = new ArrayList();
            if (this.f54312a != -2147483647) {
                arrayList.add("br=" + this.f54312a);
            }
            if (this.f54313b != -2147483647) {
                arrayList.add("tb=" + this.f54313b);
            }
            if (this.f54314c != -9223372036854775807L) {
                arrayList.add("d=" + this.f54314c);
            }
            if (!TextUtils.isEmpty(this.f54315d)) {
                arrayList.add("ot=" + this.f54315d);
            }
            arrayList.addAll(this.f54316e);
            if (arrayList.isEmpty()) {
                return;
            }
            sVar.G3("CMCD-Object", arrayList);
        }

        private b(a aVar) {
            this.f54312a = aVar.f54317a;
            this.f54313b = aVar.f54318b;
            this.f54314c = aVar.f54319c;
            this.f54315d = aVar.f54320d;
            this.f54316e = aVar.f54321e;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f54322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f54323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f54324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f54325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        public final String f54326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        public final String f54327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final k6<String> f54328g;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f54332d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @q0
            private String f54333e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @q0
            private String f54334f;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f54329a = -9223372036854775807L;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f54330b = -2147483647L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f54331c = -9223372036854775807L;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private k6<String> f54335g = k6.I();

            public c h() {
                return new c(this);
            }

            @y5.a
            public a i(long j10) {
                if (j10 == -9223372036854775807L) {
                    this.f54329a = j10;
                    return this;
                }
                if (j10 < 0) {
                    throw new IllegalArgumentException();
                }
                this.f54329a = ((j10 + 50) / 100) * 100;
                return this;
            }

            @y5.a
            public a j(List<String> list) {
                this.f54335g = k6.z(list);
                return this;
            }

            @y5.a
            public a k(long j10) {
                if (j10 == -9223372036854775807L) {
                    this.f54331c = j10;
                    return this;
                }
                if (j10 < 0) {
                    throw new IllegalArgumentException();
                }
                this.f54331c = ((j10 + 50) / 100) * 100;
                return this;
            }

            @y5.a
            public a l(long j10) {
                if (j10 == -2147483647L) {
                    this.f54330b = j10;
                    return this;
                }
                if (j10 < 0) {
                    throw new IllegalArgumentException();
                }
                this.f54330b = ((j10 + 50) / 100) * 100;
                return this;
            }

            @y5.a
            public a m(@q0 String str) {
                this.f54333e = str == null ? null : Uri.encode(str);
                return this;
            }

            @y5.a
            public a n(@q0 String str) {
                this.f54334f = str;
                return this;
            }

            @y5.a
            public a o(boolean z10) {
                this.f54332d = z10;
                return this;
            }
        }

        public void a(com.google.common.collect.s<String, String> sVar) {
            ArrayList arrayList = new ArrayList();
            if (this.f54322a != -9223372036854775807L) {
                arrayList.add("bl=" + this.f54322a);
            }
            if (this.f54323b != -2147483647L) {
                arrayList.add("mtp=" + this.f54323b);
            }
            if (this.f54324c != -9223372036854775807L) {
                arrayList.add("dl=" + this.f54324c);
            }
            if (this.f54325d) {
                arrayList.add("su");
            }
            if (!TextUtils.isEmpty(this.f54326e)) {
                arrayList.add(r1.V("%s=\"%s\"", "nor", this.f54326e));
            }
            if (!TextUtils.isEmpty(this.f54327f)) {
                arrayList.add(r1.V("%s=\"%s\"", "nrr", this.f54327f));
            }
            arrayList.addAll(this.f54328g);
            if (arrayList.isEmpty()) {
                return;
            }
            sVar.G3("CMCD-Request", arrayList);
        }

        private c(a aVar) {
            this.f54322a = aVar.f54329a;
            this.f54323b = aVar.f54330b;
            this.f54324c = aVar.f54331c;
            this.f54325d = aVar.f54332d;
            this.f54326e = aVar.f54333e;
            this.f54327f = aVar.f54334f;
            this.f54328g = aVar.f54335g;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f54336g = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public final String f54337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public final String f54338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        public final String f54339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final String f54340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f54341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final k6<String> f54342f;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @q0
            private String f54343a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @q0
            private String f54344b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @q0
            private String f54345c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @q0
            private String f54346d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f54347e = -3.4028235E38f;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private k6<String> f54348f = k6.I();

            public d g() {
                return new d(this);
            }

            @y5.a
            public a h(@q0 String str) {
                j0.d(str == null || str.length() <= 64);
                this.f54343a = str;
                return this;
            }

            @y5.a
            public a i(List<String> list) {
                this.f54348f = k6.z(list);
                return this;
            }

            @y5.a
            public a j(float f10) {
                j0.d(f10 > 0.0f || f10 == -3.4028235E38f);
                this.f54347e = f10;
                return this;
            }

            @y5.a
            public a k(@q0 String str) {
                j0.d(str == null || str.length() <= 64);
                this.f54344b = str;
                return this;
            }

            @y5.a
            public a l(@q0 String str) {
                this.f54346d = str;
                return this;
            }

            @y5.a
            public a m(@q0 String str) {
                this.f54345c = str;
                return this;
            }
        }

        public void a(com.google.common.collect.s<String, String> sVar) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f54337a)) {
                arrayList.add(r1.V("%s=\"%s\"", "cid", this.f54337a));
            }
            if (!TextUtils.isEmpty(this.f54338b)) {
                arrayList.add(r1.V("%s=\"%s\"", "sid", this.f54338b));
            }
            if (!TextUtils.isEmpty(this.f54339c)) {
                arrayList.add("sf=" + this.f54339c);
            }
            if (!TextUtils.isEmpty(this.f54340d)) {
                arrayList.add("st=" + this.f54340d);
            }
            float f10 = this.f54341e;
            if (f10 != -3.4028235E38f && f10 != 1.0f) {
                arrayList.add(r1.V("%s=%.2f", "pr", Float.valueOf(f10)));
            }
            arrayList.addAll(this.f54342f);
            if (arrayList.isEmpty()) {
                return;
            }
            sVar.G3("CMCD-Session", arrayList);
        }

        private d(a aVar) {
            this.f54337a = aVar.f54343a;
            this.f54338b = aVar.f54344b;
            this.f54339c = aVar.f54345c;
            this.f54340d = aVar.f54346d;
            this.f54341e = aVar.f54347e;
            this.f54342f = aVar.f54348f;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k6<String> f54351c;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f54353b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f54352a = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private k6<String> f54354c = k6.I();

            public e d() {
                return new e(this);
            }

            @y5.a
            public a e(boolean z10) {
                this.f54353b = z10;
                return this;
            }

            @y5.a
            public a f(List<String> list) {
                this.f54354c = k6.z(list);
                return this;
            }

            @y5.a
            public a g(int i10) {
                j0.d(i10 >= 0 || i10 == -2147483647);
                if (i10 != -2147483647) {
                    i10 = ((i10 + 50) / 100) * 100;
                }
                this.f54352a = i10;
                return this;
            }
        }

        public void a(com.google.common.collect.s<String, String> sVar) {
            ArrayList arrayList = new ArrayList();
            if (this.f54349a != -2147483647) {
                arrayList.add("rtp=" + this.f54349a);
            }
            if (this.f54350b) {
                arrayList.add("bs");
            }
            arrayList.addAll(this.f54351c);
            if (arrayList.isEmpty()) {
                return;
            }
            sVar.G3("CMCD-Status", arrayList);
        }

        private e(a aVar) {
            this.f54349a = aVar.f54352a;
            this.f54350b = aVar.f54353b;
            this.f54351c = aVar.f54354c;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    public static final class f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Pattern f54355m = Pattern.compile(".*-.*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.exoplayer.upstream.f f54356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f54357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private androidx.media3.exoplayer.trackselection.v f54358c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private Boolean f54361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f54362g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f54363h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private String f54365j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @q0
        private String f54366k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @q0
        private String f54367l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f54359d = -9223372036854775807L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f54360e = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f54364i = -9223372036854775807L;

        public f(androidx.media3.exoplayer.upstream.f fVar, String str) {
            this.f54356a = fVar;
            this.f54357b = str;
        }

        @q0
        private static String b(m0 m0Var) {
            String strD = androidx.media3.common.h1.d(m0Var.f48323k);
            String strQ = androidx.media3.common.h1.q(m0Var.f48323k);
            if (strD != null && strQ != null) {
                return "av";
            }
            int iN = androidx.media3.common.h1.n(m0Var.f48328p);
            if (iN == -1) {
                iN = androidx.media3.common.h1.n(m0Var.f48327o);
            }
            if (iN == 1) {
                return "a";
            }
            if (iN == 2) {
                return "v";
            }
            return null;
        }

        private static boolean c(@q0 String str) {
            return Objects.equals(str, "m");
        }

        private static boolean d(@q0 String str) {
            return Objects.equals(str, "a") || Objects.equals(str, "v") || Objects.equals(str, "av");
        }

        private void o(List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                j0.g0(f54355m.matcher(r1.z2(it.next(), "=")[0]).matches());
            }
        }

        public h a() {
            int iQ;
            int iQ2;
            boolean zEquals = Objects.equals(this.f54365j, "m");
            if (!zEquals) {
                j0.F(this.f54358c, "Track selection must be set");
            }
            if (this.f54365j == null) {
                androidx.media3.exoplayer.trackselection.v vVar = this.f54358c;
                vVar.getClass();
                this.f54365j = b(vVar.n());
            }
            boolean zD = d(this.f54365j);
            boolean z10 = true;
            if (zD) {
                j0.h0(this.f54359d != -9223372036854775807L, "Buffered duration must be set");
                j0.h0(this.f54364i != -9223372036854775807L, "Chunk duration must be set");
            }
            l6<String, String> l6VarB = this.f54356a.f54293c.b();
            mb<String> it = l6VarB.keySet().iterator();
            while (it.hasNext()) {
                o(l6VarB.get(it.next()));
            }
            if (zEquals) {
                iQ = -2147483647;
                iQ2 = -2147483647;
            } else {
                androidx.media3.exoplayer.trackselection.v vVar2 = this.f54358c;
                vVar2.getClass();
                int iMax = vVar2.n().f48322j;
                iQ2 = r1.q(iMax, 1000);
                q4 q4VarI = vVar2.i();
                for (int i10 = 0; i10 < q4VarI.f48570a; i10++) {
                    iMax = Math.max(iMax, q4VarI.c(i10).f48322j);
                }
                iQ = r1.q(iMax, 1000);
                jR = vVar2.a() != -2147483647L ? r1.r(vVar2.a(), 1000L) : -2147483647L;
                this.f54356a.f54293c.getClass();
            }
            b.a aVar = new b.a();
            this.f54356a.a();
            aVar.g(iQ2);
            this.f54356a.q();
            aVar.k(iQ);
            if (zD) {
                this.f54356a.j();
                aVar.i(r1.Q2(this.f54364i));
            }
            this.f54356a.k();
            aVar.j(this.f54365j);
            if (l6VarB.containsKey("CMCD-Object")) {
                aVar.h(l6VarB.get("CMCD-Object"));
            }
            c.a aVar2 = new c.a();
            if (zD) {
                this.f54356a.b();
                aVar2.i(r1.Q2(this.f54359d));
                this.f54356a.e();
                aVar2.k(r1.Q2((long) (this.f54359d / this.f54360e)));
            }
            this.f54356a.g();
            aVar2.l(jR);
            this.f54356a.n();
            if (!this.f54362g && !this.f54363h) {
                z10 = false;
            }
            aVar2.o(z10);
            this.f54356a.h();
            aVar2.m(this.f54366k);
            this.f54356a.i();
            aVar2.n(this.f54367l);
            if (l6VarB.containsKey("CMCD-Request")) {
                aVar2.j(l6VarB.get("CMCD-Request"));
            }
            d.a aVar3 = new d.a();
            this.f54356a.d();
            aVar3.h(this.f54356a.f54292b);
            this.f54356a.m();
            aVar3.k(this.f54356a.f54291a);
            this.f54356a.p();
            aVar3.m(this.f54357b);
            if (this.f54361f != null) {
                this.f54356a.o();
                Boolean bool = this.f54361f;
                bool.getClass();
                aVar3.l(bool.booleanValue() ? "l" : "v");
            }
            this.f54356a.l();
            aVar3.j(this.f54360e);
            if (l6VarB.containsKey("CMCD-Session")) {
                aVar3.i(l6VarB.get("CMCD-Session"));
            }
            e.a aVar4 = new e.a();
            this.f54356a.f();
            aVar4.g(-2147483647);
            this.f54356a.c();
            aVar4.e(this.f54362g);
            if (l6VarB.containsKey("CMCD-Status")) {
                aVar4.f(l6VarB.get("CMCD-Status"));
            }
            return new h(aVar.f(), aVar2.h(), aVar3.g(), aVar4.d(), this.f54356a.f54294d);
        }

        @y5.a
        public f e(long j10) {
            j0.d(j10 >= 0);
            this.f54359d = j10;
            return this;
        }

        @y5.a
        public f f(long j10) {
            j0.d(j10 >= 0);
            this.f54364i = j10;
            return this;
        }

        @y5.a
        public f g(boolean z10) {
            this.f54362g = z10;
            return this;
        }

        @y5.a
        public f h(boolean z10) {
            this.f54363h = z10;
            return this;
        }

        @y5.a
        public f i(boolean z10) {
            this.f54361f = Boolean.valueOf(z10);
            return this;
        }

        @y5.a
        public f j(@q0 String str) {
            this.f54366k = str;
            return this;
        }

        @y5.a
        public f k(@q0 String str) {
            this.f54367l = str;
            return this;
        }

        @y5.a
        public f l(@q0 String str) {
            this.f54365j = str;
            return this;
        }

        @y5.a
        public f m(float f10) {
            j0.d(f10 == -3.4028235E38f || f10 > 0.0f);
            this.f54360e = f10;
            return this;
        }

        @y5.a
        public f n(androidx.media3.exoplayer.trackselection.v vVar) {
            this.f54358c = vVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CmcdData.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0454h {
    }

    /* JADX INFO: compiled from: CmcdData.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    @androidx.annotation.j
    public static androidx.media3.datasource.v b(androidx.media3.datasource.v vVar) {
        Uri uriC = c(vVar.f50129a);
        if (!Objects.equals(uriC, vVar.f50129a)) {
            vVar = vVar.i(uriC);
        }
        if (!vVar.f50133e.containsKey("CMCD-Object") && !vVar.f50133e.containsKey("CMCD-Request") && !vVar.f50133e.containsKey("CMCD-Status") && !vVar.f50133e.containsKey("CMCD-Session")) {
            return vVar;
        }
        m6.b bVar = new m6.b();
        for (Map.Entry entry : vVar.f50133e.entrySet()) {
            if (!((String) entry.getKey()).equals("CMCD-Object") && !((String) entry.getKey()).equals("CMCD-Request") && !((String) entry.getKey()).equals("CMCD-Status") && !((String) entry.getKey()).equals("CMCD-Session")) {
                bVar.j(entry);
            }
        }
        return vVar.h(bVar.d());
    }

    @androidx.annotation.j
    public static Uri c(Uri uri) {
        return (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) ? uri : i1.e(uri, "CMCD");
    }

    @androidx.annotation.j
    public androidx.media3.datasource.v a(androidx.media3.datasource.v vVar) {
        com.google.common.collect.s<String, String> sVarI = com.google.common.collect.s.I();
        this.f54307a.a(sVarI);
        this.f54308b.a(sVarI);
        this.f54309c.a(sVarI);
        this.f54310d.a(sVarI);
        if (this.f54311e == 0) {
            m6.b bVar = new m6.b();
            for (String str : sVarI.keySet()) {
                List list = sVarI.v((Object) str);
                Collections.sort(list);
                a0 a0Var = f54306p;
                a0Var.getClass();
                bVar.i(str, a0Var.m(list.iterator()));
            }
            return vVar.g(bVar.d());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = sVarI.e().values().iterator();
        while (it.hasNext()) {
            arrayList.addAll((Collection) it.next());
        }
        Collections.sort(arrayList);
        Uri.Builder builderBuildUpon = vVar.f50129a.buildUpon();
        a0 a0Var2 = f54306p;
        a0Var2.getClass();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("CMCD", a0Var2.m(arrayList.iterator()));
        v.b bVarA = vVar.a();
        bVarA.j(builderAppendQueryParameter.build());
        return bVarA.a();
    }

    private h(b bVar, c cVar, d dVar, e eVar, int i10) {
        this.f54307a = bVar;
        this.f54308b = cVar;
        this.f54309c = dVar;
        this.f54310d = eVar;
        this.f54311e = i10;
    }
}