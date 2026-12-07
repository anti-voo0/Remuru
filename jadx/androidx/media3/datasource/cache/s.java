package androidx.media3.datasource.cache;

import android.os.ConditionVariable;
import androidx.annotation.n1;
import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.k;
import com.google.common.base.j0;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: SimpleCache.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s implements Cache {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f50031n = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f50034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f50035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f50036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final d f50037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, ArrayList<Cache.a>> f50038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Random f50039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f50040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f50041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f50042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Cache.CacheException f50044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f50030m = "SimpleCache";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f50032o = ".uid";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashSet<File> f50033p = new HashSet<>();

    /* JADX INFO: compiled from: SimpleCache.java */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f50045a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f50045a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (s.this) {
                this.f50045a.open();
                s.this.A();
                s.this.f50035c.getClass();
            }
        }
    }

    @Deprecated
    public s(File file, b bVar) {
        this(file, bVar, null, null, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (!this.f50034b.exists()) {
            try {
                w(this.f50034b);
            } catch (Cache.CacheException e10) {
                this.f50044l = e10;
                return;
            }
        }
        File[] fileArrListFiles = this.f50034b.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f50034b;
            c0.d("SimpleCache", str);
            this.f50044l = new Cache.CacheException(str);
            return;
        }
        long jD = D(fileArrListFiles);
        this.f50041i = jD;
        if (jD == -1) {
            try {
                this.f50041i = x(this.f50034b);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + this.f50034b;
                c0.e("SimpleCache", str2, e11);
                this.f50044l = new Cache.CacheException(str2, e11);
                return;
            }
        }
        try {
            this.f50036d.n(this.f50041i);
            d dVar = this.f50037e;
            if (dVar != null) {
                dVar.f(this.f50041i);
                Map mapC = this.f50037e.c();
                C(this.f50034b, true, fileArrListFiles, mapC);
                this.f50037e.h(((HashMap) mapC).keySet());
            } else {
                C(this.f50034b, true, fileArrListFiles, null);
            }
            this.f50036d.r();
            try {
                this.f50036d.s();
            } catch (IOException e12) {
                c0.e("SimpleCache", "Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + this.f50034b;
            c0.e("SimpleCache", str3, e13);
            this.f50044l = new Cache.CacheException(str3, e13);
        }
    }

    public static synchronized boolean B(File file) {
        return f50033p.contains(file.getAbsoluteFile());
    }

    private void C(File file, boolean z10, @q0 File[] fileArr, @q0 Map<String, c> map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z10) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z10 && name.indexOf(46) == -1) {
                C(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                c cVarRemove = map != null ? map.remove(name) : null;
                if (cVarRemove != null) {
                    j10 = cVarRemove.f49944a;
                    j11 = cVarRemove.f49945b;
                } else {
                    j10 = -1;
                    j11 = -9223372036854775807L;
                }
                t tVarE = t.e(file2, j10, j11, this.f50036d);
                if (tVarE != null) {
                    u(tVarE);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long D(File[] fileArr) {
        int length = fileArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            File file = fileArr[i10];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return I(name);
                } catch (NumberFormatException unused) {
                    c0.d("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean E(File file) {
        return f50033p.add(file.getAbsoluteFile());
    }

    private void F(t tVar) {
        ArrayList<Cache.a> arrayList = this.f50038f.get(tVar.f49960a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).e(this, tVar);
            }
        }
        this.f50035c.e(this, tVar);
    }

    private void G(g gVar) {
        ArrayList<Cache.a> arrayList = this.f50038f.get(gVar.f49960a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).f(this, gVar);
            }
        }
        this.f50035c.f(this, gVar);
    }

    private void H(t tVar, g gVar) {
        ArrayList<Cache.a> arrayList = this.f50038f.get(tVar.f49960a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).d(this, tVar, gVar);
            }
        }
        this.f50035c.d(this, tVar, gVar);
    }

    private static long I(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void J(g gVar) {
        i iVarG = this.f50036d.g(gVar.f49960a);
        if (iVarG == null || !iVarG.k(gVar)) {
            return;
        }
        this.f50042j -= gVar.f49962c;
        if (this.f50037e != null) {
            File file = gVar.f49964e;
            file.getClass();
            String name = file.getName();
            try {
                this.f50037e.g(name);
            } catch (IOException unused) {
                androidx.media3.common.util.l.a("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        this.f50036d.p(iVarG.f49979b);
        G(gVar);
    }

    private void K() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f50036d.h().iterator();
        while (it.hasNext()) {
            for (g gVar : ((i) it.next()).f()) {
                File file = gVar.f49964e;
                file.getClass();
                if (file.length() != gVar.f49962c) {
                    arrayList.add(gVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            J((g) arrayList.get(i10));
        }
    }

    private t L(String str, t tVar) {
        boolean z10;
        if (!this.f50040h) {
            return tVar;
        }
        File file = tVar.f49964e;
        file.getClass();
        String name = file.getName();
        long j10 = tVar.f49962c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.f50037e;
        if (dVar != null) {
            try {
                dVar.i(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                c0.n("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        i iVarG = this.f50036d.g(str);
        iVarG.getClass();
        t tVarL = iVarG.l(tVar, jCurrentTimeMillis, z10);
        H(tVar, tVarL);
        return tVarL;
    }

    private static synchronized void M(File file) {
        f50033p.remove(file.getAbsoluteFile());
    }

    private void u(t tVar) {
        this.f50036d.m(tVar.f49960a).a(tVar);
        this.f50042j += tVar.f49962c;
        F(tVar);
    }

    private static void w(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        c0.d("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    private static long x(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, androidx.camera.core.k.a(Long.toString(jAbs, 16), ".uid"));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException(androidx.core.content.h.a("Failed to create UID file: ", file2));
    }

    @n1
    public static void y(File file, @q0 androidx.media3.database.a aVar) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (aVar != null) {
                long jD = D(fileArrListFiles);
                if (jD != -1) {
                    try {
                        d.a(aVar, jD);
                    } catch (DatabaseIOException unused) {
                        c0.n("SimpleCache", "Failed to delete file metadata: " + jD);
                    }
                    try {
                        k.a.j(aVar, jD);
                    } catch (DatabaseIOException unused2) {
                        c0.n("SimpleCache", "Failed to delete file metadata: " + jD);
                    }
                }
            }
            r1.f2(file);
        }
    }

    private t z(String str, long j10, long j11) {
        t tVarE;
        i iVarG = this.f50036d.g(str);
        if (iVarG == null) {
            return t.g(str, j10, j11);
        }
        while (true) {
            tVarE = iVarG.e(j10, j11);
            if (!tVarE.f49963d) {
                break;
            }
            File file = tVarE.f49964e;
            file.getClass();
            if (file.length() == tVarE.f49962c) {
                break;
            }
            K();
        }
        return tVarE;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long a() {
        return this.f50041i;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized l b(String str) {
        j0.g0(!this.f50043k);
        return this.f50036d.i(str);
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void c(g gVar) {
        j0.g0(!this.f50043k);
        J(gVar);
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized NavigableSet<g> d(String str, Cache.a aVar) {
        try {
            j0.g0(!this.f50043k);
            str.getClass();
            aVar.getClass();
            ArrayList<Cache.a> arrayList = this.f50038f.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f50038f.put(str, arrayList);
            }
            arrayList.add(aVar);
        } catch (Throwable th) {
            throw th;
        }
        return r(str);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:? -> B:10:0x001e). Please report as a decompilation issue!!! */
    @Override // androidx.media3.datasource.cache.Cache
    public synchronized g e(String str, long j10, long j11) throws Throwable {
        try {
            j0.g0(!this.f50043k);
            v();
            while (true) {
                g gVarL = l(str, j10, j11);
                long j12 = j11;
                long j13 = j10;
                String str2 = str;
                if (gVarL != null) {
                    return gVarL;
                }
                try {
                    wait();
                    str = str2;
                    j10 = j13;
                    j11 = j12;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized Set<String> f() {
        j0.g0(!this.f50043k);
        return new HashSet(this.f50036d.k());
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void g(String str) {
        j0.g0(!this.f50043k);
        Iterator<g> it = r(str).iterator();
        while (it.hasNext()) {
            J(it.next());
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized boolean h(String str, long j10, long j11) {
        boolean z10;
        z10 = false;
        j0.g0(!this.f50043k);
        i iVarG = this.f50036d.g(str);
        if (iVarG != null) {
            if (iVarG.c(j10, j11) >= j11) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized File i(String str, long j10, long j11) throws Throwable {
        Throwable th;
        try {
            try {
                j0.g0(!this.f50043k);
                v();
                i iVarG = this.f50036d.g(str);
                iVarG.getClass();
                j0.g0(iVarG.h(j10, j11));
                if (!this.f50034b.exists()) {
                    try {
                        w(this.f50034b);
                        K();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f50035c.b(this, str, j10, j11);
                File file = new File(this.f50034b, Integer.toString(this.f50039g.nextInt(10)));
                if (!file.exists()) {
                    w(file);
                }
                return t.i(file, iVarG.f49978a, j10, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long j(String str, long j10, long j11) {
        long j12;
        long j13 = j11 == -1 ? Long.MAX_VALUE : j10 + j11;
        long j14 = j13 >= 0 ? j13 : Long.MAX_VALUE;
        long j15 = j10;
        j12 = 0;
        while (j15 < j14) {
            long jM = m(str, j15, j14 - j15);
            if (jM > 0) {
                j12 += jM;
            } else {
                jM = -jM;
            }
            j15 += jM;
        }
        return j12;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void k(String str, Cache.a aVar) {
        if (this.f50043k) {
            return;
        }
        ArrayList<Cache.a> arrayList = this.f50038f.get(str);
        if (arrayList != null) {
            arrayList.remove(aVar);
            if (arrayList.isEmpty()) {
                this.f50038f.remove(str);
            }
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    @q0
    public synchronized g l(String str, long j10, long j11) throws Throwable {
        try {
            try {
                j0.g0(!this.f50043k);
                v();
                t tVarZ = z(str, j10, j11);
                if (tVarZ.f49963d) {
                    return L(str, tVarZ);
                }
                if (this.f50036d.m(str).j(j10, tVarZ.f49962c)) {
                    return tVarZ;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long m(String str, long j10, long j11) {
        i iVarG;
        j0.g0(!this.f50043k);
        if (j11 == -1) {
            j11 = Long.MAX_VALUE;
        }
        iVarG = this.f50036d.g(str);
        return iVarG != null ? iVarG.c(j10, j11) : -j11;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long n() {
        j0.g0(!this.f50043k);
        return this.f50042j;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void o(g gVar) {
        j0.g0(!this.f50043k);
        i iVarG = this.f50036d.g(gVar.f49960a);
        iVarG.getClass();
        iVarG.m(gVar.f49961b);
        this.f50036d.p(iVarG.f49979b);
        notifyAll();
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void p(File file, long j10) throws Cache.CacheException {
        j0.g0(!this.f50043k);
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            t tVarF = t.f(file, j10, this.f50036d);
            tVarF.getClass();
            i iVarG = this.f50036d.g(tVarF.f49960a);
            iVarG.getClass();
            j0.g0(iVarG.h(tVarF.f49961b, tVarF.f49962c));
            long jE = l.e(iVarG.d());
            if (jE != -1) {
                j0.g0(tVarF.f49961b + tVarF.f49962c <= jE);
            }
            if (this.f50037e == null) {
                u(tVarF);
                this.f50036d.s();
                notifyAll();
                return;
            }
            try {
                this.f50037e.i(file.getName(), tVarF.f49962c, tVarF.f49965f);
                u(tVarF);
                try {
                    this.f50036d.s();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new Cache.CacheException(e10);
                }
            } catch (IOException e11) {
                throw new Cache.CacheException(e11);
            }
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void q(String str, m mVar) throws Cache.CacheException {
        j0.g0(!this.f50043k);
        v();
        this.f50036d.d(str, mVar);
        try {
            this.f50036d.s();
        } catch (IOException e10) {
            throw new Cache.CacheException(e10);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized NavigableSet<g> r(String str) {
        i iVarG;
        try {
            j0.g0(!this.f50043k);
            iVarG = this.f50036d.g(str);
        } catch (Throwable th) {
            throw th;
        }
        return (iVarG == null || iVarG.g()) ? new TreeSet() : new TreeSet((Collection) iVarG.f());
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void release() {
        if (this.f50043k) {
            return;
        }
        this.f50038f.clear();
        K();
        try {
            try {
                this.f50036d.s();
                M(this.f50034b);
            } catch (IOException e10) {
                c0.e("SimpleCache", "Storing index file failed", e10);
                M(this.f50034b);
            }
            this.f50043k = true;
        } catch (Throwable th) {
            M(this.f50034b);
            this.f50043k = true;
            throw th;
        }
    }

    public synchronized void v() throws Cache.CacheException {
        Cache.CacheException cacheException = this.f50044l;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    public s(File file, b bVar, androidx.media3.database.a aVar) {
        this(file, bVar, aVar, null, false, false);
    }

    public s(File file, b bVar, @q0 androidx.media3.database.a aVar, @q0 byte[] bArr, boolean z10, boolean z11) {
        this(file, bVar, new k(aVar, file, bArr, z10, z11), (aVar == null || z11) ? null : new d(aVar));
    }

    s(File file, b bVar, k kVar, @q0 d dVar) {
        if (E(file)) {
            this.f50034b = file;
            this.f50035c = bVar;
            this.f50036d = kVar;
            this.f50037e = dVar;
            this.f50038f = new HashMap<>();
            this.f50039g = new Random();
            this.f50040h = bVar.a();
            this.f50041i = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(androidx.core.content.h.a("Another SimpleCache instance uses the folder: ", file));
    }
}