package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.z0;
import com.google.common.base.j0;
import com.google.common.collect.l6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

/* JADX INFO: compiled from: CmcdConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f {
    public static final int C = 0;
    public static final int D = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54269e = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final String f54291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f54292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f54293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54294d;
    public static final String A = "nor";
    public static final String B = "nrr";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f54270f = "CMCD-Object";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f54271g = "CMCD-Request";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f54272h = "CMCD-Session";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f54273i = "CMCD-Status";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f54274j = "CMCD";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f54275k = "br";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f54276l = "bl";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f54277m = "cid";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f54278n = "sid";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f54279o = "rtp";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f54280p = "sf";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f54281q = "st";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f54282r = "v";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f54283s = "tb";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f54284t = "d";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f54285u = "mtp";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f54286v = "ot";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f54287w = "bs";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f54288x = "dl";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f54289y = "pr";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f54290z = "su";

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f54295a = new g();

        /* JADX INFO: compiled from: CmcdConfiguration.java */
        class a implements e {
            a() {
            }
        }

        static f a(z0 z0Var) {
            String string = UUID.randomUUID().toString();
            String str = z0Var.f49336a;
            if (str == null) {
                str = "";
            }
            return new f(string, str, new a(), 0);
        }

        @q0
        f b(z0 z0Var);
    }

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    public interface e {
        default boolean a(String str) {
            return true;
        }

        default l6<String, String> b() {
            return l6.V();
        }

        default int c(int i10) {
            return -2147483647;
        }
    }

    public f(@q0 String str, @q0 String str2, e eVar) {
        this(str, str2, eVar, 0);
    }

    public boolean a() {
        this.f54293c.getClass();
        return true;
    }

    public boolean b() {
        this.f54293c.getClass();
        return true;
    }

    public boolean c() {
        this.f54293c.getClass();
        return true;
    }

    public boolean d() {
        this.f54293c.getClass();
        return true;
    }

    public boolean e() {
        this.f54293c.getClass();
        return true;
    }

    public boolean f() {
        this.f54293c.getClass();
        return true;
    }

    public boolean g() {
        this.f54293c.getClass();
        return true;
    }

    public boolean h() {
        this.f54293c.getClass();
        return true;
    }

    public boolean i() {
        this.f54293c.getClass();
        return true;
    }

    public boolean j() {
        this.f54293c.getClass();
        return true;
    }

    public boolean k() {
        this.f54293c.getClass();
        return true;
    }

    public boolean l() {
        this.f54293c.getClass();
        return true;
    }

    public boolean m() {
        this.f54293c.getClass();
        return true;
    }

    public boolean n() {
        this.f54293c.getClass();
        return true;
    }

    public boolean o() {
        this.f54293c.getClass();
        return true;
    }

    public boolean p() {
        this.f54293c.getClass();
        return true;
    }

    public boolean q() {
        this.f54293c.getClass();
        return true;
    }

    public f(@q0 String str, @q0 String str2, e eVar, int i10) {
        boolean z10 = true;
        j0.d(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z10 = false;
        }
        j0.d(z10);
        eVar.getClass();
        this.f54291a = str;
        this.f54292b = str2;
        this.f54293c = eVar;
        this.f54294d = i10;
    }
}