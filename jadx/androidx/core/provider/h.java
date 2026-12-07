package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.camera.core.a1;
import androidx.core.content.res.i;
import androidx.core.graphics.a0;
import androidx.core.graphics.h0;
import androidx.core.provider.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final String f43315a = "font_results";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    static final int f43316b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    static final int f43317c = -2;

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static final class a implements BaseColumns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f43318a = "file_id";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f43319b = "font_ttc_index";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f43320c = "font_variation_settings";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f43321d = "font_weight";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f43322e = "font_italic";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f43323f = "result_code";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f43324g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f43325h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f43326i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f43327j = 3;
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f43333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f43334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f43335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f43336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f43337e;

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public c(Uri uri, @g0(from = 0) int i10, @g0(from = 1, to = 1000) int i11, boolean z10, int i12) {
            uri.getClass();
            this.f43333a = uri;
            this.f43334b = i10;
            this.f43335c = i11;
            this.f43336d = z10;
            this.f43337e = i12;
        }

        static c a(Uri uri, @g0(from = 0) int i10, @g0(from = 1, to = 1000) int i11, boolean z10, int i12) {
            return new c(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f43337e;
        }

        @g0(from = 0)
        public int c() {
            return this.f43334b;
        }

        public Uri d() {
            return this.f43333a;
        }

        @g0(from = 1, to = 1000)
        public int e() {
            return this.f43335c;
        }

        public boolean f() {
            return this.f43336d;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static final int f43338a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f43339b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f43340c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f43341d = -2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f43342e = -3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f43343f = -4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f43344g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f43345h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f43346i = 3;

        /* JADX INFO: compiled from: FontsContractCompat.java */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public void a(int i10) {
        }

        public void b(Typeface typeface) {
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    private h() {
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, c[] cVarArr) {
        return a0.d(context, cancellationSignal, cVarArr, 0);
    }

    public static b b(Context context, CancellationSignal cancellationSignal, f fVar) throws PackageManager.NameNotFoundException {
        return androidx.core.provider.e.f(context, a1.a(fVar), cancellationSignal);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface c(Context context, f fVar, i.f fVar2, Handler handler, boolean z10, int i10, int i11) {
        a0.a aVar = new a0.a(fVar2);
        return g(context, a1.a(fVar), i11, z10, i10, i.f.e(handler), aVar);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @m1
    @Deprecated
    public static ProviderInfo d(PackageManager packageManager, f fVar, Resources resources) throws PackageManager.NameNotFoundException {
        return androidx.core.provider.e.g(packageManager, fVar, resources);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Map<Uri, ByteBuffer> e(Context context, c[] cVarArr, CancellationSignal cancellationSignal) {
        return h0.h(context, cVarArr, cancellationSignal);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static Typeface f(Context context, f fVar, int i10, boolean z10, @g0(from = 0) int i11, Handler handler, d dVar) {
        return g(context, a1.a(fVar), i10, z10, i11, handler, dVar);
    }

    @c1({c1.a.LIBRARY})
    public static Typeface g(Context context, List<f> list, int i10, boolean z10, @g0(from = 0) int i11, Handler handler, d dVar) {
        androidx.core.provider.a aVar = new androidx.core.provider.a(dVar, new i.b(handler));
        if (!z10) {
            return g.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return g.e(context, list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static void h(Context context, f fVar, int i10, Executor executor, Executor executor2, d dVar) {
        g.d(context.getApplicationContext(), a1.a(fVar), i10, executor, new androidx.core.provider.a(dVar, executor2));
    }

    @Deprecated
    public static void i(Context context, f fVar, d dVar, Handler handler) {
        androidx.core.provider.a aVar = new androidx.core.provider.a(dVar);
        g.d(context.getApplicationContext(), a1.a(fVar), 0, new i.b(handler), aVar);
    }

    public static void j(Context context, List<f> list, int i10, Executor executor, Executor executor2, d dVar) {
        g.d(context.getApplicationContext(), list, i10, executor, new androidx.core.provider.a(dVar, executor2));
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static void k() {
        g.f();
    }

    @c1({c1.a.LIBRARY})
    @m1
    public static void l() {
        g.f();
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f43328c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f43329d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f43330e = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f43331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<c[]> f43332b;

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public b(int i10, c[] cVarArr) {
            this.f43331a = i10;
            this.f43332b = Collections.singletonList(cVarArr);
        }

        static b a(int i10, List<c[]> list) {
            return new b(i10, list);
        }

        static b b(int i10, c[] cVarArr) {
            return new b(i10, cVarArr);
        }

        public c[] c() {
            return this.f43332b.get(0);
        }

        public List<c[]> d() {
            return this.f43332b;
        }

        public int e() {
            return this.f43331a;
        }

        boolean f() {
            return this.f43332b.size() > 1;
        }

        b(int i10, List<c[]> list) {
            this.f43331a = i10;
            this.f43332b = list;
        }
    }
}