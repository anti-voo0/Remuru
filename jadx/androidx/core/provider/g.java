package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import androidx.annotation.b0;
import androidx.camera.core.a1;
import androidx.collection.k1;
import androidx.collection.o3;
import androidx.core.graphics.a0;
import androidx.core.provider.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k1<String, Typeface> f43299a = new k1<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f43300b = i.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f43301c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("LOCK")
    static final o3<String, ArrayList<androidx.core.util.e<e>>> f43302d = new o3<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f43305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43306d;

        a(String str, Context context, f fVar, int i10) {
            this.f43303a = str;
            this.f43304b = context;
            this.f43305c = fVar;
            this.f43306d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return g.c(this.f43303a, this.f43304b, a1.a(this.f43305c), this.f43306d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements androidx.core.util.e<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.a f43307a;

        b(androidx.core.provider.a aVar) {
            this.f43307a = aVar;
        }

        @Override // androidx.core.util.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f43307a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f43310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43311d;

        c(String str, Context context, List list, int i10) {
            this.f43308a = str;
            this.f43309b = context;
            this.f43310c = list;
            this.f43311d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return g.c(this.f43308a, this.f43309b, this.f43310c, this.f43311d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements androidx.core.util.e<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43312a;

        d(String str) {
            this.f43312a = str;
        }

        @Override // androidx.core.util.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (g.f43301c) {
                try {
                    o3<String, ArrayList<androidx.core.util.e<e>>> o3Var = g.f43302d;
                    ArrayList arrayList = (ArrayList) o3Var.get(this.f43312a);
                    if (arrayList == null) {
                        return;
                    }
                    o3Var.remove(this.f43312a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((androidx.core.util.e) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private g() {
    }

    private static String a(List<f> list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    @SuppressLint({"WrongConstant"})
    private static int b(h.b bVar) {
        int i10 = 1;
        if (bVar.e() != 0) {
            return bVar.e() != 1 ? -3 : -2;
        }
        h.c[] cVarArrC = bVar.c();
        if (cVarArrC != null && cVarArrC.length != 0) {
            i10 = 0;
            for (h.c cVar : cVarArrC) {
                int iB = cVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, List<f> list, int i10) {
        androidx.tracing.b.c("getFontSync");
        try {
            k1<String, Typeface> k1Var = f43299a;
            Typeface typeface = (Typeface) k1Var.get(str);
            if (typeface != null) {
                return new e(typeface);
            }
            h.b bVarF = androidx.core.provider.e.f(context, list, null);
            int iB = b(bVarF);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceD = (!bVarF.f() || Build.VERSION.SDK_INT < 29) ? a0.d(context, null, bVarF.c(), i10) : a0.e(context, null, bVarF.d(), i10);
            if (typefaceD == null) {
                return new e(-3);
            }
            k1Var.put(str, typefaceD);
            return new e(typefaceD);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            Trace.endSection();
        }
    }

    static Typeface d(Context context, List<f> list, int i10, Executor executor, androidx.core.provider.a aVar) {
        String strA = a(list, i10);
        Typeface typeface = (Typeface) f43299a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f43301c) {
            try {
                o3<String, ArrayList<androidx.core.util.e<e>>> o3Var = f43302d;
                ArrayList arrayList = (ArrayList) o3Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                o3Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f43300b;
                }
                i.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, f fVar, androidx.core.provider.a aVar, int i10, int i11) {
        String strA = a(a1.a(fVar), i10);
        Typeface typeface = (Typeface) f43299a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, a1.a(fVar), i10);
            aVar.b(eVarC);
            return eVarC.f43313a;
        }
        try {
            e eVar = (e) i.d(f43300b, new a(strA, context, fVar, i10), i11);
            aVar.b(eVar);
            return eVar.f43313a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static void f() {
        f43299a.evictAll();
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f43313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f43314b;

        e(int i10) {
            this.f43313a = null;
            this.f43314b = i10;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f43314b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f43313a = typeface;
            this.f43314b = 0;
        }
    }
}