package okhttp3.internal.http;

import androidx.compose.material3.ob;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.f0;
import okhttp3.m;
import okhttp3.n;
import okhttp3.u;
import okhttp3.v;
import okio.o;
import qd.l;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u001f\"\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006&"}, d2 = {"Lokhttp3/u;", "", "headerName", "", "Lokhttp3/h;", "b", "(Lokhttp3/u;Ljava/lang/String;)Ljava/util/List;", "Lokio/l;", "", "result", "", "d", "(Lokio/l;Ljava/util/List;)V", "", "h", "(Lokio/l;)Z", "", "prefix", "i", "(Lokio/l;B)Z", "e", "(Lokio/l;)Ljava/lang/String;", "f", "Lokhttp3/n;", "Lokhttp3/v;", "url", "headers", "g", "(Lokhttp3/n;Lokhttp3/v;Lokhttp3/u;)V", "Lokhttp3/f0;", "c", "(Lokhttp3/f0;)Z", "response", "a", "Lokio/o;", "Lokio/o;", "QUOTED_STRING_DELIMITERS", "TOKEN_DELIMITERS", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "HttpHeaders")
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final o f115078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final o f115079b;

    static {
        o.a aVar = o.f115904d;
        f115078a = aVar.l("\"\\");
        f115079b = aVar.l("\t ,=");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "No longer supported", replaceWith = @ReplaceWith(expression = "response.promisesBody()", imports = {}))
    public static final boolean a(@l f0 response) {
        Intrinsics.p(response, "response");
        return c(response);
    }

    @l
    public static final List<okhttp3.h> b(@l u uVar, @l String headerName) {
        Intrinsics.p(uVar, "<this>");
        Intrinsics.p(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (StringsKt.c2(headerName, uVar.l(i10), true)) {
                okio.l lVar = new okio.l();
                lVar.h1(uVar.s(i10));
                try {
                    d(lVar, arrayList);
                } catch (EOFException e10) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.m("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean c(@l f0 f0Var) {
        Intrinsics.p(f0Var, "<this>");
        if (Intrinsics.g(f0Var.a0().m(), "HEAD")) {
            return false;
        }
        int iY = f0Var.y();
        return (((iY >= 100 && iY < 200) || iY == 204 || iY == 304) && gc.f.A(f0Var) == -1 && !StringsKt.c2("chunked", f0Var.D("Transfer-Encoding", null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void d(okio.l lVar, List<okhttp3.h> list) throws EOFException {
        String strF;
        int iW;
        LinkedHashMap linkedHashMap;
        while (true) {
            String strF2 = null;
            while (true) {
                if (strF2 == null) {
                    h(lVar);
                    strF2 = f(lVar);
                    if (strF2 == null) {
                        return;
                    }
                }
                boolean zH = h(lVar);
                strF = f(lVar);
                if (strF == null) {
                    if (lVar.c4()) {
                        list.add(new okhttp3.h(strF2, (Map<String, String>) MapsKt.z()));
                        return;
                    }
                    return;
                }
                iW = gc.f.W(lVar, (byte) 61);
                boolean zH2 = h(lVar);
                if (zH || (!zH2 && !lVar.c4())) {
                    linkedHashMap = new LinkedHashMap();
                    int iW2 = gc.f.W(lVar, (byte) 61) + iW;
                    while (true) {
                        if (strF == null) {
                            strF = f(lVar);
                            if (!h(lVar)) {
                                iW2 = gc.f.W(lVar, (byte) 61);
                                if (iW2 == 0) {
                                    if (iW2 > 1 || h(lVar)) {
                                        return;
                                    }
                                    String strE = i(lVar, (byte) 34) ? e(lVar) : f(lVar);
                                    if (strE == null || ((String) linkedHashMap.put(strF, strE)) != null) {
                                        return;
                                    }
                                    if (!h(lVar) && !lVar.c4()) {
                                        return;
                                    } else {
                                        strF = null;
                                    }
                                }
                            }
                        } else if (iW2 == 0) {
                            break;
                        }
                    }
                }
                list.add(new okhttp3.h(strF2, linkedHashMap));
                strF2 = strF;
            }
            StringBuilder sbA = ob.a(strF);
            sbA.append(StringsKt.v2("=", iW));
            Map mapSingletonMap = Collections.singletonMap(null, sbA.toString());
            Intrinsics.o(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
            list.add(new okhttp3.h(strF2, (Map<String, String>) mapSingletonMap));
        }
    }

    private static final String e(okio.l lVar) throws EOFException {
        if (lVar.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        okio.l lVar2 = new okio.l();
        while (true) {
            long jP0 = lVar.P0(f115078a);
            if (jP0 == -1) {
                return null;
            }
            if (lVar.y(jP0) == 34) {
                lVar2.m3(lVar, jP0);
                lVar.readByte();
                return lVar2.r2();
            }
            if (lVar.size() == jP0 + 1) {
                return null;
            }
            lVar2.m3(lVar, jP0);
            lVar.readByte();
            lVar2.m3(lVar, 1L);
        }
    }

    private static final String f(okio.l lVar) {
        long jP0 = lVar.P0(f115079b);
        if (jP0 == -1) {
            jP0 = lVar.size();
        }
        if (jP0 != 0) {
            return lVar.t2(jP0, Charsets.f108688b);
        }
        return null;
    }

    public static final void g(@l n nVar, @l v url, @l u headers) {
        Intrinsics.p(nVar, "<this>");
        Intrinsics.p(url, "url");
        Intrinsics.p(headers, "headers");
        if (nVar == n.f115597b) {
            return;
        }
        List<m> listG = m.f115573j.g(url, headers);
        if (listG.isEmpty()) {
            return;
        }
        nVar.b(url, listG);
    }

    private static final boolean h(okio.l lVar) throws EOFException {
        boolean z10 = false;
        while (!lVar.c4()) {
            byte bY = lVar.y(0L);
            if (bY == 44) {
                lVar.readByte();
                z10 = true;
            } else {
                if (bY != 32 && bY != 9) {
                    break;
                }
                lVar.readByte();
            }
        }
        return z10;
    }

    private static final boolean i(okio.l lVar, byte b10) {
        return !lVar.c4() && lVar.y(0L) == b10;
    }
}