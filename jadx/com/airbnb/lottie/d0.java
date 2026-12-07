package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.annotation.n1;
import androidx.media3.common.util.q1;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, e1<k>> f70238a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<f1> f70239b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f70240c = {80, 75, 3, 4};

    private d0() {
    }

    public static e1<k> A(final InputStream inputStream, @androidx.annotation.q0 final String str) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.w
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.e(inputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.x
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.utils.j.c(inputStream);
            }
        });
    }

    public static e1<k> B(final InputStream inputStream, @androidx.annotation.q0 final String str, final boolean z10) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.D(inputStream, str, z10);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.a0
            @Override // java.lang.Runnable
            public final void run() {
                d0.g(z10, inputStream);
            }
        });
    }

    @n1
    public static c1<k> C(InputStream inputStream, @androidx.annotation.q0 String str) {
        return D(inputStream, str, true);
    }

    @n1
    public static c1<k> D(InputStream inputStream, @androidx.annotation.q0 String str, boolean z10) {
        try {
            return G(com.airbnb.lottie.parser.moshi.c.p(okio.m0.e(okio.m0.u(inputStream))), str, true);
        } finally {
            if (z10) {
                com.airbnb.lottie.utils.j.c(inputStream);
            }
        }
    }

    public static e1<k> E(final com.airbnb.lottie.parser.moshi.c cVar, @androidx.annotation.q0 final String str) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.c0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.p(cVar, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.m
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.utils.j.c(cVar);
            }
        });
    }

    @n1
    public static c1<k> F(com.airbnb.lottie.parser.moshi.c cVar, @androidx.annotation.q0 String str) {
        return G(cVar, str, true);
    }

    private static c1<k> G(com.airbnb.lottie.parser.moshi.c cVar, @androidx.annotation.q0 String str, boolean z10) {
        try {
            try {
                k kVarA = com.airbnb.lottie.parser.w.a(cVar);
                if (str != null) {
                    com.airbnb.lottie.model.g.c().d(str, kVarA);
                }
                c1<k> c1Var = new c1<>(kVarA);
                if (z10) {
                    com.airbnb.lottie.utils.j.c(cVar);
                }
                return c1Var;
            } catch (Exception e10) {
                c1<k> c1Var2 = new c1<>(e10);
                if (z10) {
                    com.airbnb.lottie.utils.j.c(cVar);
                }
                return c1Var2;
            }
        } catch (Throwable th) {
            if (z10) {
                com.airbnb.lottie.utils.j.c(cVar);
            }
            throw th;
        }
    }

    public static e1<k> H(final String str, @androidx.annotation.q0 final String str2) {
        return s(str2, new Callable() { // from class: com.airbnb.lottie.b0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.I(str, str2);
            }
        }, null);
    }

    @n1
    public static c1<k> I(String str, @androidx.annotation.q0 String str2) {
        return G(com.airbnb.lottie.parser.moshi.c.p(okio.m0.e(okio.m0.u(new ByteArrayInputStream(str.getBytes())))), str2, true);
    }

    @n1
    @Deprecated
    public static c1<k> J(JSONObject jSONObject, @androidx.annotation.q0 String str) {
        return I(jSONObject.toString(), str);
    }

    public static e1<k> K(Context context, @androidx.annotation.v0 int i10) {
        return L(context, i10, e0(context, i10));
    }

    public static e1<k> L(Context context, @androidx.annotation.v0 final int i10, @androidx.annotation.q0 final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return s(str, new Callable() { // from class: com.airbnb.lottie.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.a(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    @n1
    public static c1<k> M(Context context, @androidx.annotation.v0 int i10) {
        return N(context, i10, e0(context, i10));
    }

    @n1
    public static c1<k> N(Context context, @androidx.annotation.v0 int i10, @androidx.annotation.q0 String str) {
        try {
            okio.n nVarE = okio.m0.e(okio.m0.u(context.getResources().openRawResource(i10)));
            return c0(nVarE).booleanValue() ? X(context, new ZipInputStream(((okio.w0) nVarE).r0()), str, true) : D(((okio.w0) nVarE).r0(), str, true);
        } catch (Resources.NotFoundException e10) {
            return new c1<>((Throwable) e10);
        }
    }

    public static e1<k> O(Context context, String str) {
        return P(context, str, "url_" + str);
    }

    public static e1<k> P(final Context context, final String str, @androidx.annotation.q0 final String str2) {
        return s(str2, new Callable() { // from class: com.airbnb.lottie.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.b(context, str, str2);
            }
        }, null);
    }

    @n1
    public static c1<k> Q(Context context, String str) {
        return R(context, str, str);
    }

    @n1
    public static c1<k> R(Context context, String str, @androidx.annotation.q0 String str2) {
        c1<k> c1VarC = f.g(context).c(context, str, str2);
        if (str2 != null && c1VarC.b() != null) {
            com.airbnb.lottie.model.g.c().d(str2, c1VarC.b());
        }
        return c1VarC;
    }

    public static e1<k> S(final Context context, final ZipInputStream zipInputStream, @androidx.annotation.q0 final String str) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.d(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.p
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.utils.j.c(zipInputStream);
            }
        });
    }

    public static e1<k> T(final Context context, final ZipInputStream zipInputStream, @androidx.annotation.q0 final String str, boolean z10) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.r(context, zipInputStream, str);
            }
        }, z10 ? new Runnable() { // from class: com.airbnb.lottie.u
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.utils.j.c(zipInputStream);
            }
        } : null);
    }

    public static e1<k> U(ZipInputStream zipInputStream, @androidx.annotation.q0 String str) {
        return S(null, zipInputStream, str);
    }

    public static e1<k> V(ZipInputStream zipInputStream, @androidx.annotation.q0 String str, boolean z10) {
        return T(null, zipInputStream, str, z10);
    }

    @n1
    public static c1<k> W(@androidx.annotation.q0 Context context, ZipInputStream zipInputStream, @androidx.annotation.q0 String str) {
        return X(context, zipInputStream, str, true);
    }

    @n1
    public static c1<k> X(@androidx.annotation.q0 Context context, ZipInputStream zipInputStream, @androidx.annotation.q0 String str, boolean z10) {
        try {
            return a0(context, zipInputStream, str);
        } finally {
            if (z10) {
                com.airbnb.lottie.utils.j.c(zipInputStream);
            }
        }
    }

    public static c1<k> Y(ZipInputStream zipInputStream, @androidx.annotation.q0 String str) {
        return X(null, zipInputStream, str, true);
    }

    public static c1<k> Z(ZipInputStream zipInputStream, @androidx.annotation.q0 String str, boolean z10) {
        return X(null, zipInputStream, str, z10);
    }

    public static /* synthetic */ c1 a(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return N(context, i10, str);
    }

    @n1
    private static c1<k> a0(Context context, ZipInputStream zipInputStream, @androidx.annotation.q0 String str) {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            k kVarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    kVarB = G(com.airbnb.lottie.parser.moshi.c.p(okio.m0.e(okio.m0.u(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    new FileOutputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th) {
                        com.airbnb.lottie.utils.d.f("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                    }
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i10 = zipInputStream.read(bArr);
                            if (i10 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i10);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            com.airbnb.lottie.utils.d.e("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile);
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (kVarB == null) {
                return new c1<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                x0 x0VarU = u(kVarB, (String) entry.getKey());
                if (x0VarU != null) {
                    x0VarU.h(com.airbnb.lottie.utils.j.m((Bitmap) entry.getValue(), x0VarU.f(), x0VarU.d()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z10 = false;
                for (com.airbnb.lottie.model.c cVar : kVarB.g().values()) {
                    if (cVar.b().equals(entry2.getKey())) {
                        cVar.f((Typeface) entry2.getValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    com.airbnb.lottie.utils.d.e("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, x0>> it = kVarB.j().entrySet().iterator();
                while (it.hasNext()) {
                    x0 value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strC = value.c();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                            value.h(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e10) {
                            com.airbnb.lottie.utils.d.f("data URL did not have correct base64 format.", e10);
                            return null;
                        }
                    }
                }
            }
            if (str != null) {
                com.airbnb.lottie.model.g.c().d(str, kVarB);
            }
            return new c1<>(kVarB);
        } catch (IOException e11) {
            return new c1<>((Throwable) e11);
        }
    }

    public static /* synthetic */ c1 b(Context context, String str, String str2) {
        c1<k> c1VarC = f.g(context).c(context, str, str2);
        if (str2 != null && c1VarC.b() != null) {
            com.airbnb.lottie.model.g.c().d(str2, c1VarC.b());
        }
        return c1VarC;
    }

    private static boolean b0(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static /* synthetic */ void c(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map<String, e1<k>> map = f70238a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            d0(true);
        }
    }

    private static Boolean c0(okio.n nVar) {
        try {
            okio.n nVarPeek = nVar.peek();
            for (byte b10 : f70240c) {
                if (((okio.w0) nVarPeek).readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            ((okio.w0) nVarPeek).close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            com.airbnb.lottie.utils.d.c("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static c1 d(Context context, ZipInputStream zipInputStream, String str) {
        return X(context, zipInputStream, str, true);
    }

    private static void d0(boolean z10) {
        ArrayList arrayList = new ArrayList(f70239b);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((f1) arrayList.get(i10)).a(z10);
        }
    }

    public static c1 e(InputStream inputStream, String str) {
        return D(inputStream, str, true);
    }

    private static String e0(Context context, @androidx.annotation.v0 int i10) {
        return q1.a(new StringBuilder("rawRes"), b0(context) ? "_night_" : "_day_", i10);
    }

    public static /* synthetic */ c1 f(k kVar) {
        return new c1(kVar);
    }

    public static void f0(f1 f1Var) {
        f70239b.add(f1Var);
        f1Var.a(f70238a.size() == 0);
    }

    public static /* synthetic */ void g(boolean z10, InputStream inputStream) {
        if (z10) {
            com.airbnb.lottie.utils.j.c(inputStream);
        }
    }

    public static void g0(int i10) {
        com.airbnb.lottie.model.g.c().e(i10);
    }

    public static void h0(f1 f1Var) {
        f70239b.remove(f1Var);
    }

    public static /* synthetic */ void l(String str, AtomicBoolean atomicBoolean, k kVar) {
        Map<String, e1<k>> map = f70238a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            d0(true);
        }
    }

    public static c1 p(com.airbnb.lottie.parser.moshi.c cVar, String str) {
        return G(cVar, str, true);
    }

    public static c1 r(Context context, ZipInputStream zipInputStream, String str) {
        return X(context, zipInputStream, str, true);
    }

    private static e1<k> s(@androidx.annotation.q0 final String str, Callable<c1<k>> callable, @androidx.annotation.q0 Runnable runnable) {
        final k kVarB = str == null ? null : com.airbnb.lottie.model.g.c().b(str);
        e1<k> e1Var = kVarB != null ? new e1<>(new Callable() { // from class: com.airbnb.lottie.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.f(kVarB);
            }
        }, false) : null;
        if (str != null) {
            Map<String, e1<k>> map = f70238a;
            if (map.containsKey(str)) {
                e1Var = map.get(str);
            }
        }
        if (e1Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return e1Var;
        }
        e1<k> e1Var2 = new e1<>(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e1Var2.d(new y0() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.y0
                public final void onResult(Object obj) {
                    d0.l(str, atomicBoolean, (k) obj);
                }
            });
            e1Var2.c(new y0() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.y0
                public final void onResult(Object obj) {
                    d0.c(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, e1<k>> map2 = f70238a;
                map2.put(str, e1Var2);
                if (map2.size() == 1) {
                    d0(false);
                }
            }
        }
        return e1Var2;
    }

    public static void t(Context context) {
        f70238a.clear();
        com.airbnb.lottie.model.g.c().a();
        com.airbnb.lottie.network.g gVarF = f.f(context);
        if (gVarF != null) {
            gVarF.a();
        }
    }

    @androidx.annotation.q0
    private static x0 u(k kVar, String str) {
        for (x0 x0Var : kVar.j().values()) {
            if (x0Var.c().equals(str)) {
                return x0Var;
            }
        }
        return null;
    }

    public static e1<k> v(Context context, String str) {
        return w(context, str, "asset_" + str);
    }

    public static e1<k> w(Context context, final String str, @androidx.annotation.q0 final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return s(str2, new Callable() { // from class: com.airbnb.lottie.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.y(applicationContext, str, str2);
            }
        }, null);
    }

    @n1
    public static c1<k> x(Context context, String str) {
        return y(context, str, "asset_" + str);
    }

    @n1
    public static c1<k> y(Context context, String str, @androidx.annotation.q0 String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return D(context.getAssets().open(str), str2, true);
            }
            return X(context, new ZipInputStream(context.getAssets().open(str)), str2, true);
        } catch (IOException e10) {
            return new c1<>((Throwable) e10);
        }
    }

    @Deprecated
    public static e1<k> z(final JSONObject jSONObject, @androidx.annotation.q0 final String str) {
        return s(str, new Callable() { // from class: com.airbnb.lottie.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d0.J(jSONObject, str);
            }
        }, null);
    }
}