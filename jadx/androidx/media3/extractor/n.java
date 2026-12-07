package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.q;
import com.google.common.collect.k6;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DefaultExtractorsFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n implements x {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f56310t = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f56311u = new a(new l());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final a f56312v = new a(new m());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56321j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private k6<androidx.media3.common.m0> f56324m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f56329r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f56330s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56322k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f56325n = androidx.media3.extractor.ts.l0.E;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private q.a f56327p = new androidx.media3.extractor.text.g();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f56326o = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56328q = 3;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0467a f56331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f56332b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.annotation.b0("extensionLoaded")
        private Constructor<? extends s> f56333c;

        /* JADX INFO: renamed from: androidx.media3.extractor.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultExtractorsFactory.java */
        public interface InterfaceC0467a {
            @androidx.annotation.q0
            Constructor<? extends s> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0467a interfaceC0467a) {
            this.f56331a = interfaceC0467a;
        }

        @androidx.annotation.q0
        private Constructor<? extends s> b() {
            synchronized (this.f56332b) {
                if (this.f56332b.get()) {
                    return this.f56333c;
                }
                try {
                    return this.f56331a.a();
                } catch (ClassNotFoundException unused) {
                    this.f56332b.set(true);
                    return this.f56333c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        @androidx.annotation.q0
        public s a(Object... objArr) {
            Constructor<? extends s> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void i(int i10, List<s> list) {
        switch (i10) {
            case 0:
                list.add(new androidx.media3.extractor.ts.b());
                break;
            case 1:
                list.add(new androidx.media3.extractor.ts.e());
                break;
            case 2:
                list.add(new androidx.media3.extractor.ts.h((this.f56314c ? 2 : 0) | this.f56315d | (this.f56313b ? 1 : 0)));
                break;
            case 3:
                list.add(new androidx.media3.extractor.amr.b((this.f56314c ? 2 : 0) | this.f56316e | (this.f56313b ? 1 : 0)));
                break;
            case 4:
                s sVarA = f56311u.a(Integer.valueOf(this.f56317f));
                if (sVarA == null) {
                    list.add(new androidx.media3.extractor.flac.e(this.f56317f));
                } else {
                    list.add(sVarA);
                }
                break;
            case 5:
                list.add(new androidx.media3.extractor.flv.c());
                break;
            case 6:
                list.add(new androidx.media3.extractor.mkv.f(this.f56327p, (this.f56326o ? 0 : 2) | this.f56318g));
                break;
            case 7:
                list.add(new androidx.media3.extractor.mp3.g((this.f56314c ? 2 : 0) | this.f56321j | (this.f56313b ? 1 : 0)));
                break;
            case 8:
                list.add(new androidx.media3.extractor.mp4.i(this.f56327p, this.f56320i | androidx.media3.extractor.mp4.i.l(this.f56328q) | (this.f56326o ? 0 : 32)));
                list.add(new androidx.media3.extractor.mp4.s(this.f56327p, (this.f56326o ? 0 : 16) | this.f56319h | androidx.media3.extractor.mp4.s.r(this.f56328q)));
                break;
            case 9:
                list.add(new androidx.media3.extractor.ogg.d());
                break;
            case 10:
                list.add(new androidx.media3.extractor.ts.c0());
                break;
            case 11:
                if (this.f56324m == null) {
                    this.f56324m = k6.I();
                }
                list.add(new androidx.media3.extractor.ts.l0(this.f56322k, !this.f56326o ? 1 : 0, this.f56327p, new androidx.media3.common.util.c1(0L), new androidx.media3.extractor.ts.j(this.f56323l, this.f56324m), this.f56325n));
                break;
            case 12:
                list.add(new androidx.media3.extractor.wav.b());
                break;
            case 14:
                list.add(new androidx.media3.extractor.jpeg.a(this.f56329r));
                break;
            case 15:
                s sVarA2 = f56312v.a(new Object[0]);
                if (sVarA2 != null) {
                    list.add(sVarA2);
                }
                break;
            case 16:
                list.add(new androidx.media3.extractor.avi.b(!this.f56326o ? 1 : 0, this.f56327p));
                break;
            case 17:
                list.add(new androidx.media3.extractor.png.a());
                break;
            case 18:
                list.add(new androidx.media3.extractor.webp.a());
                break;
            case 19:
                list.add(new androidx.media3.extractor.bmp.a());
                break;
            case 20:
                list.add(new androidx.media3.extractor.heif.b(this.f56330s));
                break;
            case 21:
                list.add(new androidx.media3.extractor.avif.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.q0
    public static Constructor<? extends s> l() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(s.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends s> m() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(s.class).getConstructor(null);
    }

    @y5.a
    public synchronized n A(int i10) {
        this.f56323l = i10;
        return this;
    }

    @y5.a
    public synchronized n B(int i10) {
        this.f56322k = i10;
        return this;
    }

    @y5.a
    public synchronized n C(int i10) {
        this.f56325n = i10;
        return this;
    }

    @y5.a
    public synchronized n D(List<androidx.media3.common.m0> list) {
        this.f56324m = k6.z(list);
        return this;
    }

    @Override // androidx.media3.extractor.x
    @y5.a
    public /* bridge */ /* synthetic */ x a(q.a aVar) {
        y(aVar);
        return this;
    }

    @Override // androidx.media3.extractor.x
    @y5.a
    public /* bridge */ /* synthetic */ x b(int i10) {
        j(i10);
        return this;
    }

    @Override // androidx.media3.extractor.x
    @Deprecated
    public /* bridge */ /* synthetic */ x c(boolean z10) {
        k(z10);
        return this;
    }

    @Override // androidx.media3.extractor.x
    public synchronized s[] d(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f56310t;
            arrayList = new ArrayList(iArr.length);
            int iB = androidx.media3.common.h0.b(map);
            if (iB != -1) {
                i(iB, arrayList);
            }
            int iC = androidx.media3.common.h0.c(uri);
            if (iC != -1 && iC != iB) {
                i(iC, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iB && i10 != iC) {
                    i(i10, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (s[]) arrayList.toArray(new s[0]);
    }

    @Override // androidx.media3.extractor.x
    public synchronized s[] e() {
        return d(Uri.EMPTY, new HashMap());
    }

    @y5.a
    public synchronized n j(int i10) {
        this.f56328q = i10;
        return this;
    }

    @Deprecated
    public synchronized n k(boolean z10) {
        this.f56326o = z10;
        return this;
    }

    @y5.a
    public synchronized n n(int i10) {
        this.f56315d = i10;
        return this;
    }

    @y5.a
    public synchronized n o(int i10) {
        this.f56316e = i10;
        return this;
    }

    @y5.a
    public synchronized n p(boolean z10) {
        this.f56314c = z10;
        return this;
    }

    @y5.a
    public synchronized n q(boolean z10) {
        this.f56313b = z10;
        return this;
    }

    @y5.a
    public synchronized n r(int i10) {
        this.f56317f = i10;
        return this;
    }

    @y5.a
    public synchronized n s(int i10) {
        this.f56320i = i10;
        return this;
    }

    @y5.a
    public synchronized n t(int i10) {
        this.f56330s = i10;
        return this;
    }

    @y5.a
    public synchronized n u(int i10) {
        this.f56329r = i10;
        return this;
    }

    @y5.a
    public synchronized n v(int i10) {
        this.f56318g = i10;
        return this;
    }

    @y5.a
    public synchronized n w(int i10) {
        this.f56321j = i10;
        return this;
    }

    @y5.a
    public synchronized n x(int i10) {
        this.f56319h = i10;
        return this;
    }

    @y5.a
    public synchronized n y(q.a aVar) {
        this.f56327p = aVar;
        return this;
    }

    @Deprecated
    @y5.a
    public synchronized n z(boolean z10) {
        k(z10);
        return this;
    }
}