package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.emoji2.text.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
public class g {
    public static final int A = 1;
    public static final int B = 2;

    @c1({c1.a.LIBRARY})
    static final int C = Integer.MAX_VALUE;

    @q0
    @b0("INSTANCE_LOCK")
    private static volatile g F = null;

    @b0("CONFIG_LOCK")
    private static volatile boolean G = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f45582q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f45583r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f45584s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f45585t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f45586u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f45587v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f45588w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f45589x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f45590y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f45591z = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mInitLock")
    @o0
    private final Set<AbstractC0397g> f45593b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final c f45596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    final j f45597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final m f45598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f45599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f45600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    final int[] f45601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f45602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f45603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f45604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f f45605n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f45581p = "android.support.text.emoji.emojiCompat_replaceAll";
    private static final String H = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f45580o = "android.support.text.emoji.emojiCompat_metadataVersion";
    private static final Object D = new Object();
    private static final Object E = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ReadWriteLock f45592a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("mInitLock")
    private volatile int f45594c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Handler f45595d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: EmojiCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    @x0(19)
    private static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.k f45606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile q f45607c;

        /* JADX INFO: compiled from: EmojiCompat.java */
        class a extends k {
            a() {
            }

            @Override // androidx.emoji2.text.g.k
            public void a(@q0 Throwable th) {
                b.this.f45609a.v(th);
            }

            @Override // androidx.emoji2.text.g.k
            public void b(@o0 q qVar) {
                b.this.j(qVar);
            }
        }

        b(g gVar) {
            super(gVar);
        }

        @Override // androidx.emoji2.text.g.c
        String a() {
            String strN = this.f45607c.g().N();
            return strN == null ? "" : strN;
        }

        @Override // androidx.emoji2.text.g.c
        int b(@o0 CharSequence charSequence, int i10) {
            return this.f45606b.b(charSequence, i10);
        }

        @Override // androidx.emoji2.text.g.c
        public int c(CharSequence charSequence, int i10) {
            return this.f45606b.d(charSequence, i10);
        }

        @Override // androidx.emoji2.text.g.c
        int d(@o0 CharSequence charSequence, int i10) {
            return this.f45606b.e(charSequence, i10);
        }

        @Override // androidx.emoji2.text.g.c
        boolean e(@o0 CharSequence charSequence) {
            return this.f45606b.c(charSequence) == 1;
        }

        @Override // androidx.emoji2.text.g.c
        boolean f(@o0 CharSequence charSequence, int i10) {
            return this.f45606b.d(charSequence, i10) == 1;
        }

        @Override // androidx.emoji2.text.g.c
        void g() {
            try {
                this.f45609a.f45597f.a(new a());
            } catch (Throwable th) {
                this.f45609a.v(th);
            }
        }

        @Override // androidx.emoji2.text.g.c
        CharSequence h(@o0 CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f45606b.l(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.g.c
        void i(@o0 EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f45607c.h());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f45609a.f45599h);
        }

        void j(@o0 q qVar) {
            if (qVar == null) {
                this.f45609a.v(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f45607c = qVar;
            q qVar2 = this.f45607c;
            m mVar = this.f45609a.f45598g;
            f fVar = this.f45609a.f45605n;
            g gVar = this.f45609a;
            this.f45606b = new androidx.emoji2.text.k(qVar2, mVar, fVar, gVar.f45600i, gVar.f45601j, androidx.emoji2.text.j.a());
            this.f45609a.w();
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f45609a;

        c(g gVar) {
            this.f45609a = gVar;
        }

        String a() {
            return "";
        }

        int b(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
            return -1;
        }

        public int c(CharSequence charSequence, int i10) {
            return 0;
        }

        int d(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
            return -1;
        }

        boolean e(@o0 CharSequence charSequence) {
            return false;
        }

        boolean f(@o0 CharSequence charSequence, int i10) {
            return false;
        }

        void g() {
            this.f45609a.w();
        }

        CharSequence h(@o0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12, boolean z10) {
            return charSequence;
        }

        void i(@o0 EditorInfo editorInfo) {
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final j f45610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m f45611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f45612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f45613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        int[] f45614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        Set<AbstractC0397g> f45615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f45616g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f45617h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f45618i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @o0
        f f45619j = new androidx.emoji2.text.f();

        protected d(@o0 j jVar) {
            androidx.core.util.t.m(jVar, "metadataLoader cannot be null.");
            this.f45610a = jVar;
        }

        @o0
        protected final j a() {
            return this.f45610a;
        }

        @o0
        public d b(@o0 AbstractC0397g abstractC0397g) {
            androidx.core.util.t.m(abstractC0397g, "initCallback cannot be null");
            if (this.f45615f == null) {
                this.f45615f = new androidx.collection.d();
            }
            this.f45615f.add(abstractC0397g);
            return this;
        }

        @o0
        public d c(@androidx.annotation.l int i10) {
            this.f45617h = i10;
            return this;
        }

        @o0
        public d d(boolean z10) {
            this.f45616g = z10;
            return this;
        }

        @o0
        public d e(@o0 f fVar) {
            androidx.core.util.t.m(fVar, "GlyphChecker cannot be null");
            this.f45619j = fVar;
            return this;
        }

        @o0
        public d f(int i10) {
            this.f45618i = i10;
            return this;
        }

        @o0
        public d g(boolean z10) {
            this.f45612c = z10;
            return this;
        }

        @o0
        public d h(@o0 m mVar) {
            this.f45611b = mVar;
            return this;
        }

        @o0
        public d i(boolean z10) {
            return j(z10, null);
        }

        @o0
        public d j(boolean z10, @q0 List<Integer> list) {
            this.f45613d = z10;
            if (!z10 || list == null) {
                this.f45614e = null;
                return this;
            }
            this.f45614e = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                this.f45614e[i10] = it.next().intValue();
                i10++;
            }
            Arrays.sort(this.f45614e);
            return this;
        }

        @o0
        public d k(@o0 AbstractC0397g abstractC0397g) {
            androidx.core.util.t.m(abstractC0397g, "initCallback cannot be null");
            Set<AbstractC0397g> set = this.f45615f;
            if (set != null) {
                set.remove(abstractC0397g);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    @c1({c1.a.LIBRARY})
    public static class e implements m {
        @Override // androidx.emoji2.text.g.m
        @o0
        @x0(19)
        public androidx.emoji2.text.l a(@o0 s sVar) {
            return new t(sVar);
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface f {
        boolean a(@o0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class AbstractC0397g {
        public void a(@q0 Throwable th) {
        }

        public void b() {
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC0397g> f45620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f45621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f45622c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        h(@o0 AbstractC0397g abstractC0397g, int i10) {
            this(Arrays.asList(abstractC0397g), i10, null);
            androidx.core.util.t.m(abstractC0397g, "initCallback cannot be null");
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f45620a.size();
            int i10 = 0;
            if (this.f45622c != 1) {
                while (i10 < size) {
                    this.f45620a.get(i10).a(this.f45621b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    this.f45620a.get(i10).b();
                    i10++;
                }
            }
        }

        h(@o0 Collection<AbstractC0397g> collection, int i10) {
            this(collection, i10, null);
        }

        h(@o0 Collection<AbstractC0397g> collection, int i10, @q0 Throwable th) {
            androidx.core.util.t.m(collection, "initCallbacks cannot be null");
            this.f45620a = new ArrayList(collection);
            this.f45622c = i10;
            this.f45621b = th;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface j {
        void a(@o0 k kVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class k {
        public abstract void a(@q0 Throwable th);

        public abstract void b(@o0 q qVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface m {
        @o0
        @x0(19)
        androidx.emoji2.text.l a(@o0 s sVar);
    }

    private g(@o0 d dVar) {
        this.f45599h = dVar.f45612c;
        this.f45600i = dVar.f45613d;
        this.f45601j = dVar.f45614e;
        this.f45602k = dVar.f45616g;
        this.f45603l = dVar.f45617h;
        this.f45597f = dVar.f45610a;
        this.f45604m = dVar.f45618i;
        this.f45605n = dVar.f45619j;
        androidx.collection.d dVar2 = new androidx.collection.d();
        this.f45593b = dVar2;
        m mVar = dVar.f45611b;
        this.f45598g = mVar == null ? new e() : mVar;
        Set<AbstractC0397g> set = dVar.f45615f;
        if (set != null && !set.isEmpty()) {
            dVar2.addAll(dVar.f45615f);
        }
        this.f45596e = new b(this);
        u();
    }

    @c1({c1.a.LIBRARY})
    @o0
    public static g C(@o0 d dVar) {
        g gVar;
        synchronized (D) {
            gVar = new g(dVar);
            F = gVar;
        }
        return gVar;
    }

    @q0
    @c1({c1.a.LIBRARY})
    @m1
    public static g D(@q0 g gVar) {
        g gVar2;
        synchronized (D) {
            F = gVar;
            gVar2 = F;
        }
        return gVar2;
    }

    @c1({c1.a.LIBRARY})
    @m1
    public static void E(boolean z10) {
        synchronized (E) {
            G = z10;
        }
    }

    @o0
    public static g c() {
        g gVar;
        synchronized (D) {
            gVar = F;
            androidx.core.util.t.o(gVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return gVar;
    }

    public static boolean j(@o0 InputConnection inputConnection, @o0 Editable editable, @g0(from = 0) int i10, @g0(from = 0) int i11, boolean z10) {
        return androidx.emoji2.text.k.f(inputConnection, editable, i10, i11, z10);
    }

    public static boolean k(@o0 Editable editable, int i10, @o0 KeyEvent keyEvent) {
        return androidx.emoji2.text.k.g(editable, i10, keyEvent);
    }

    @q0
    public static g n(@o0 Context context) {
        return o(context, null);
    }

    @q0
    @c1({c1.a.LIBRARY})
    public static g o(@o0 Context context, @q0 e.a aVar) {
        g gVar;
        if (G) {
            return F;
        }
        if (aVar == null) {
            aVar = new e.a(null);
        }
        d dVarC = aVar.c(context);
        synchronized (E) {
            try {
                if (!G) {
                    if (dVarC != null) {
                        p(dVarC);
                    }
                    G = true;
                }
                gVar = F;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @o0
    public static g p(@o0 d dVar) {
        g gVar;
        g gVar2 = F;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (D) {
            try {
                gVar = F;
                if (gVar == null) {
                    gVar = new g(dVar);
                    F = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static boolean q() {
        return F != null;
    }

    private boolean s() {
        return i() == 1;
    }

    private void u() {
        this.f45592a.writeLock().lock();
        try {
            if (this.f45604m == 0) {
                this.f45594c = 0;
            }
            this.f45592a.writeLock().unlock();
            if (i() == 0) {
                this.f45596e.g();
            }
        } catch (Throwable th) {
            this.f45592a.writeLock().unlock();
            throw th;
        }
    }

    @q0
    @androidx.annotation.j
    public CharSequence A(@q0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12, int i13) {
        boolean z10;
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.j(i10, "start cannot be negative");
        androidx.core.util.t.j(i11, "end cannot be negative");
        androidx.core.util.t.j(i12, "maxEmojiCount cannot be negative");
        androidx.core.util.t.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        androidx.core.util.t.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        androidx.core.util.t.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f45599h : false;
        } else {
            z10 = true;
        }
        return this.f45596e.h(charSequence, i10, i11, i12, z10);
    }

    public void B(@o0 AbstractC0397g abstractC0397g) {
        androidx.core.util.t.m(abstractC0397g, "initCallback cannot be null");
        this.f45592a.writeLock().lock();
        try {
            if (this.f45594c == 1 || this.f45594c == 2) {
                this.f45595d.post(new h(abstractC0397g, this.f45594c));
            } else {
                this.f45593b.add(abstractC0397g);
            }
            this.f45592a.writeLock().unlock();
        } catch (Throwable th) {
            this.f45592a.writeLock().unlock();
            throw th;
        }
    }

    public void F(@o0 AbstractC0397g abstractC0397g) {
        androidx.core.util.t.m(abstractC0397g, "initCallback cannot be null");
        this.f45592a.writeLock().lock();
        try {
            this.f45593b.remove(abstractC0397g);
        } finally {
            this.f45592a.writeLock().unlock();
        }
    }

    public void G(@o0 EditorInfo editorInfo) {
        if (!s() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f45596e.i(editorInfo);
    }

    @o0
    public String d() {
        androidx.core.util.t.o(s(), "Not initialized yet");
        return this.f45596e.a();
    }

    public int e(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.m(charSequence, "charSequence cannot be null");
        return this.f45596e.b(charSequence, i10);
    }

    public int f(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.m(charSequence, "sequence cannot be null");
        return this.f45596e.c(charSequence, i10);
    }

    @androidx.annotation.l
    @c1({c1.a.LIBRARY_GROUP})
    public int g() {
        return this.f45603l;
    }

    public int h(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.m(charSequence, "charSequence cannot be null");
        return this.f45596e.d(charSequence, i10);
    }

    public int i() {
        this.f45592a.readLock().lock();
        try {
            return this.f45594c;
        } finally {
            this.f45592a.readLock().unlock();
        }
    }

    @Deprecated
    public boolean l(@o0 CharSequence charSequence) {
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.m(charSequence, "sequence cannot be null");
        return this.f45596e.e(charSequence);
    }

    @Deprecated
    public boolean m(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        androidx.core.util.t.o(s(), "Not initialized yet");
        androidx.core.util.t.m(charSequence, "sequence cannot be null");
        return this.f45596e.f(charSequence, i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean r() {
        return this.f45602k;
    }

    public void t() {
        androidx.core.util.t.o(this.f45604m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (s()) {
            return;
        }
        this.f45592a.writeLock().lock();
        try {
            if (this.f45594c == 0) {
                return;
            }
            this.f45594c = 0;
            this.f45592a.writeLock().unlock();
            this.f45596e.g();
        } finally {
            this.f45592a.writeLock().unlock();
        }
    }

    void v(@q0 Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f45592a.writeLock().lock();
        try {
            this.f45594c = 2;
            arrayList.addAll(this.f45593b);
            this.f45593b.clear();
            this.f45592a.writeLock().unlock();
            this.f45595d.post(new h(arrayList, this.f45594c, th));
        } catch (Throwable th2) {
            this.f45592a.writeLock().unlock();
            throw th2;
        }
    }

    void w() {
        ArrayList arrayList = new ArrayList();
        this.f45592a.writeLock().lock();
        try {
            this.f45594c = 1;
            arrayList.addAll(this.f45593b);
            this.f45593b.clear();
            this.f45592a.writeLock().unlock();
            this.f45595d.post(new h(arrayList, this.f45594c, null));
        } catch (Throwable th) {
            this.f45592a.writeLock().unlock();
            throw th;
        }
    }

    @q0
    @androidx.annotation.j
    public CharSequence x(@q0 CharSequence charSequence) {
        return y(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    @q0
    @androidx.annotation.j
    public CharSequence y(@q0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11) {
        return z(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    @q0
    @androidx.annotation.j
    public CharSequence z(@q0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12) {
        return A(charSequence, i10, i11, i12, 0);
    }
}