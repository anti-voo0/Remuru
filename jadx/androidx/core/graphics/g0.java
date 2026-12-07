package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.content.res.f;
import androidx.core.provider.h;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42978b = "TypefaceCompatBaseImpl";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f42979c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, f.d> f42980a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    class a implements d<h.c> {
        a() {
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(h.c cVar) {
            return cVar.e();
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(h.c cVar) {
            return cVar.f();
        }
    }

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    class b implements d<f.e> {
        b() {
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(f.e eVar) {
            return eVar.e();
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(f.e eVar) {
            return eVar.f();
        }
    }

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    class c implements d<f.e> {
        c() {
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(f.e eVar) {
            return eVar.e();
        }

        @Override // androidx.core.graphics.g0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(f.e eVar) {
            return eVar.f();
        }
    }

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    private interface d<T> {
        int a(T t10);

        boolean b(T t10);
    }

    g0() {
    }

    private void a(Typeface typeface, f.d dVar) {
        long jO = o(typeface);
        if (jO != 0) {
            this.f42980a.put(Long.valueOf(jO), dVar);
        }
    }

    private f.e i(f.d dVar, int i10) {
        return (f.e) k(dVar.a(), i10, new b());
    }

    private f.e j(f.d dVar, int i10, boolean z10) {
        return (f.e) l(dVar.a(), i10, z10, new c());
    }

    private static <T> T k(T[] tArr, int i10, d<T> dVar) {
        return (T) l(tArr, (i10 & 1) == 0 ? 400 : 700, (i10 & 2) != 0, dVar);
    }

    private static <T> T l(T[] tArr, int i10, boolean z10, d<T> dVar) {
        T t10 = null;
        int i11 = Integer.MAX_VALUE;
        for (T t11 : tArr) {
            int iAbs = (Math.abs(dVar.a(t11) - i10) * 2) + (dVar.b(t11) == z10 ? 0 : 1);
            if (t10 == null || i11 > iAbs) {
                t10 = t11;
                i11 = iAbs;
            }
        }
        return t10;
    }

    private static long o(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return 0L;
        }
    }

    public Typeface b(Context context, f.d dVar, Resources resources, int i10) {
        f.e eVarI = i(dVar, i10);
        if (eVarI == null) {
            return null;
        }
        Typeface typefaceI = a0.i(context, resources, eVarI.b(), eVarI.a(), 0, i10);
        a(typefaceI, dVar);
        return typefaceI;
    }

    Typeface c(Context context, f.d dVar, Resources resources, int i10, boolean z10) {
        f.e eVarJ = j(dVar, i10, z10);
        if (eVarJ == null) {
            return null;
        }
        Typeface typefaceI = a0.i(context, resources, eVarJ.b(), eVarJ.a(), 0, 0);
        a(typefaceI, dVar);
        return typefaceI;
    }

    public Typeface d(Context context, CancellationSignal cancellationSignal, h.c[] cVarArr, int i10) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(m(cVarArr, i10).d());
            try {
                Typeface typefaceF = f(context, inputStreamOpenInputStream);
                h0.a(inputStreamOpenInputStream);
                return typefaceF;
            } catch (IOException unused) {
                h0.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                h0.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @x0(29)
    public Typeface e(Context context, CancellationSignal cancellationSignal, List<h.c[]> list, int i10) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    protected Typeface f(Context context, InputStream inputStream) {
        File fileE = h0.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (h0.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface g(Context context, Resources resources, int i10, String str, int i11) {
        File fileE = h0.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (h0.c(fileE, resources, i10)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    Typeface h(Context context, Typeface typeface, int i10, boolean z10) {
        Typeface typefaceA;
        try {
            typefaceA = i0.a(this, context, typeface, i10, z10);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? typeface : typefaceA;
    }

    protected h.c m(h.c[] cVarArr, int i10) {
        return (h.c) k(cVarArr, i10, new a());
    }

    f.d n(Typeface typeface) {
        long jO = o(typeface);
        if (jO == 0) {
            return null;
        }
        return this.f42980a.get(Long.valueOf(jO));
    }
}