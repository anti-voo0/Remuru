package com.airbnb.lottie.network;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.k;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final g f70606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final f f70607b;

    public h(@q0 g gVar, @o0 f fVar) {
        this.f70606a = gVar;
        this.f70607b = fVar;
    }

    @n1
    @q0
    private k a(Context context, @o0 String str, @q0 String str2) {
        g gVar;
        Pair<c, InputStream> pairB;
        if (str2 == null || (gVar = this.f70606a) == null || (pairB = gVar.b(str)) == null) {
            return null;
        }
        c cVar = (c) pairB.first;
        InputStream inputStream = (InputStream) pairB.second;
        com.airbnb.lottie.c1<k> c1VarW = cVar == c.ZIP ? d0.W(context, new ZipInputStream(inputStream), str2) : d0.C(inputStream, str2);
        if (c1VarW.b() != null) {
            return (k) c1VarW.b();
        }
        return null;
    }

    @n1
    @o0
    private com.airbnb.lottie.c1<k> b(Context context, @o0 String str, @q0 String str2) {
        com.airbnb.lottie.utils.d.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                a aVar = (a) this.f70607b.a(str);
                if (!aVar.z3()) {
                    com.airbnb.lottie.c1<k> c1Var = new com.airbnb.lottie.c1<>((Throwable) new IllegalArgumentException(aVar.n()));
                    try {
                        aVar.close();
                        return c1Var;
                    } catch (IOException e10) {
                        com.airbnb.lottie.utils.d.f("LottieFetchResult close failed ", e10);
                        return c1Var;
                    }
                }
                com.airbnb.lottie.c1<k> c1VarD = d(context, str, aVar.n3(), aVar.s(), str2);
                StringBuilder sb2 = new StringBuilder("Completed fetch from network. Success: ");
                sb2.append(c1VarD.b() != null);
                com.airbnb.lottie.utils.d.a(sb2.toString());
                try {
                    aVar.close();
                    return c1VarD;
                } catch (IOException e11) {
                    com.airbnb.lottie.utils.d.f("LottieFetchResult close failed ", e11);
                    return c1VarD;
                }
            } catch (Exception e12) {
                com.airbnb.lottie.c1<k> c1Var2 = new com.airbnb.lottie.c1<>((Throwable) e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        com.airbnb.lottie.utils.d.f("LottieFetchResult close failed ", e13);
                    }
                }
                return c1Var2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e14) {
                com.airbnb.lottie.utils.d.f("LottieFetchResult close failed ", e14);
                throw th;
            }
        }
    }

    @o0
    private com.airbnb.lottie.c1<k> d(Context context, @o0 String str, @o0 InputStream inputStream, @q0 String str2, @q0 String str3) throws IOException {
        com.airbnb.lottie.c1<k> c1VarF;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            com.airbnb.lottie.utils.d.a("Handling zip response.");
            c cVar2 = c.ZIP;
            c1VarF = f(context, str, inputStream, str3);
            cVar = cVar2;
        } else {
            com.airbnb.lottie.utils.d.a("Received json response.");
            cVar = c.JSON;
            c1VarF = e(str, inputStream, str3);
        }
        if (str3 != null && c1VarF.b() != null && (gVar = this.f70606a) != null) {
            gVar.g(str, cVar);
        }
        return c1VarF;
    }

    @o0
    private com.airbnb.lottie.c1<k> e(@o0 String str, @o0 InputStream inputStream, @q0 String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.f70606a) == null) ? d0.C(inputStream, null) : d0.C(new FileInputStream(gVar.h(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    @o0
    private com.airbnb.lottie.c1<k> f(Context context, @o0 String str, @o0 InputStream inputStream, @q0 String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.f70606a) == null) ? d0.W(context, new ZipInputStream(inputStream), null) : d0.W(context, new ZipInputStream(new FileInputStream(gVar.h(str, inputStream, c.ZIP))), str);
    }

    @n1
    @o0
    public com.airbnb.lottie.c1<k> c(Context context, @o0 String str, @q0 String str2) {
        k kVarA = a(context, str, str2);
        if (kVarA != null) {
            return new com.airbnb.lottie.c1<>(kVarA);
        }
        com.airbnb.lottie.utils.d.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}