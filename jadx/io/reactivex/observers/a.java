package io.reactivex.observers;

import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.u;
import io.reactivex.a0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.y;
import io.reactivex.observers.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import qb.r;

/* JADX INFO: compiled from: BaseTestConsumer.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T, U extends a<T, U>> implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f103396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Thread f103397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f103398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f103399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f103400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected CharSequence f103401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f103402j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List<T> f103394b = new y();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List<Throwable> f103395c = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CountDownLatch f103393a = new CountDownLatch(1);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BaseTestConsumer.java */
    public static abstract class b implements Runnable {
        private static final /* synthetic */ b[] $VALUES;
        public static final b SLEEP_1000MS;
        public static final b SLEEP_100MS;
        public static final b SLEEP_10MS;
        public static final b SLEEP_1MS;
        public static final b SPIN;
        public static final b YIELD;

        /* JADX INFO: renamed from: io.reactivex.observers.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum C1140a extends b {
            C1140a(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
            }
        }

        /* JADX INFO: renamed from: io.reactivex.observers.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum C1141b extends b {
            C1141b(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        }

        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum c extends b {
            c(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
                b.a(1);
            }
        }

        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum d extends b {
            d(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
                b.a(10);
            }
        }

        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum e extends b {
            e(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
                b.a(100);
            }
        }

        /* JADX INFO: compiled from: BaseTestConsumer.java */
        enum f extends b {
            f(String str, int i10) {
                super(str, i10);
            }

            @Override // io.reactivex.observers.a.b, java.lang.Runnable
            public void run() {
                b.a(1000);
            }
        }

        static {
            C1140a c1140a = new C1140a("SPIN", 0);
            SPIN = c1140a;
            C1141b c1141b = new C1141b("YIELD", 1);
            YIELD = c1141b;
            c cVar = new c("SLEEP_1MS", 2);
            SLEEP_1MS = cVar;
            d dVar = new d("SLEEP_10MS", 3);
            SLEEP_10MS = dVar;
            e eVar = new e("SLEEP_100MS", 4);
            SLEEP_100MS = eVar;
            f fVar = new f("SLEEP_1000MS", 5);
            SLEEP_1000MS = fVar;
            $VALUES = new b[]{c1140a, c1141b, cVar, dVar, eVar, fVar};
        }

        private b(String str, int i10) {
        }

        static void a(int i10) {
            try {
                Thread.sleep(i10);
            } catch (InterruptedException e10) {
                throw new RuntimeException(e10);
            }
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @Override // java.lang.Runnable
        public abstract void run();

        b(String str, int i10, C1139a c1139a) {
        }
    }

    public static String X(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004f, code lost:
    
        if (r3 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r2 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        throw S(androidx.camera.camera2.internal.y4.a("Fewer values received than expected (", r1, ")"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        throw S(androidx.camera.camera2.internal.y4.a("More values received than expected (", r1, ")"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final U A(Iterable<? extends T> iterable) {
        Iterator<T> it = this.f103394b.iterator();
        Iterator<? extends T> it2 = iterable.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            boolean zHasNext2 = it.hasNext();
            if (!zHasNext2 || !zHasNext) {
                break;
            }
            T next = it2.next();
            T next2 = it.next();
            if (!io.reactivex.internal.functions.b.c(next, next2)) {
                StringBuilder sbA = o3.a("Values at position ", i10, " differ; expected: ");
                sbA.append(X(next));
                sbA.append(" but was: ");
                sbA.append(X(next2));
                throw S(sbA.toString());
            }
            i10++;
        }
    }

    public final U B(Iterable<? extends T> iterable) {
        U u10 = (U) s();
        u10.A(iterable);
        u10.l();
        u10.o();
        return u10;
    }

    public final U C(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            z(0);
            return this;
        }
        for (T t10 : this.f103394b) {
            if (!collection.contains(t10)) {
                throw S("Value not in the expected collection: " + X(t10));
            }
        }
        return this;
    }

    public final U D(Collection<? extends T> collection) {
        U u10 = (U) s();
        u10.C(collection);
        u10.l();
        u10.o();
        return u10;
    }

    public final U E(T... tArr) {
        int size = this.f103394b.size();
        if (size != tArr.length) {
            throw S("Value count differs; expected: " + tArr.length + " " + Arrays.toString(tArr) + " but was: " + size + " " + this.f103394b);
        }
        for (int i10 = 0; i10 < size; i10++) {
            T t10 = this.f103394b.get(i10);
            T t11 = tArr[i10];
            if (!io.reactivex.internal.functions.b.c(t11, t10)) {
                StringBuilder sbA = o3.a("Values at position ", i10, " differ; expected: ");
                sbA.append(X(t11));
                sbA.append(" but was: ");
                sbA.append(X(t10));
                throw S(sbA.toString());
            }
        }
        return this;
    }

    public final U F(T... tArr) {
        U u10 = (U) s();
        u10.E(tArr);
        u10.l();
        u10.o();
        return u10;
    }

    public final U G() throws InterruptedException {
        if (this.f103393a.getCount() == 0) {
            return this;
        }
        this.f103393a.await();
        return this;
    }

    public final boolean H(long j10, TimeUnit timeUnit) throws InterruptedException {
        boolean z10 = this.f103393a.getCount() == 0 || this.f103393a.await(j10, timeUnit);
        this.f103402j = !z10;
        return z10;
    }

    public final U I(int i10) {
        K(i10, b.SLEEP_10MS, 5000L);
        return this;
    }

    public final U J(int i10, Runnable runnable) {
        K(i10, runnable, 5000L);
        return this;
    }

    public final U K(int i10, Runnable runnable, long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j10 > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j10) {
                this.f103402j = true;
                return this;
            }
            if (this.f103393a.getCount() == 0 || this.f103394b.size() >= i10) {
                break;
            }
            runnable.run();
        }
        return this;
    }

    public final U L(long j10, TimeUnit timeUnit) {
        try {
            if (this.f103393a.await(j10, timeUnit)) {
                return this;
            }
            this.f103402j = true;
            dispose();
            return this;
        } catch (InterruptedException e10) {
            dispose();
            throw io.reactivex.internal.util.k.f(e10);
        }
    }

    public final boolean M() {
        try {
            G();
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final boolean N(long j10, TimeUnit timeUnit) {
        try {
            return H(j10, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final U O() {
        this.f103402j = false;
        return this;
    }

    public final long P() {
        return this.f103396d;
    }

    public final int Q() {
        return this.f103395c.size();
    }

    public final List<Throwable> R() {
        return this.f103395c;
    }

    protected final AssertionError S(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 64);
        sb2.append(str);
        sb2.append(" (latch = ");
        sb2.append(this.f103393a.getCount());
        sb2.append(", values = ");
        sb2.append(this.f103394b.size());
        sb2.append(", errors = ");
        sb2.append(this.f103395c.size());
        sb2.append(", completions = ");
        sb2.append(this.f103396d);
        if (this.f103402j) {
            sb2.append(", timeout!");
        }
        if (isDisposed()) {
            sb2.append(", disposed!");
        }
        CharSequence charSequence = this.f103401i;
        if (charSequence != null) {
            sb2.append(", tag = ");
            sb2.append(charSequence);
        }
        sb2.append(')');
        AssertionError assertionError = new AssertionError(sb2.toString());
        if (!this.f103395c.isEmpty()) {
            if (this.f103395c.size() == 1) {
                assertionError.initCause(this.f103395c.get(0));
                return assertionError;
            }
            assertionError.initCause(new CompositeException(this.f103395c));
        }
        return assertionError;
    }

    public final List<List<Object>> T() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f103394b);
        arrayList.add(this.f103395c);
        ArrayList arrayList2 = new ArrayList();
        for (long j10 = 0; j10 < this.f103396d; j10++) {
            arrayList2.add(a0.a());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final boolean U() {
        return this.f103393a.getCount() == 0;
    }

    public final boolean V() {
        return this.f103402j;
    }

    public final Thread W() {
        return this.f103397e;
    }

    public final int Y() {
        return this.f103394b.size();
    }

    public final List<T> Z() {
        return this.f103394b;
    }

    public final U a() {
        long j10 = this.f103396d;
        if (j10 == 0) {
            throw S("Not completed");
        }
        if (j10 <= 1) {
            return this;
        }
        throw S(u.a("Multiple completions: ", j10));
    }

    public final U a0(CharSequence charSequence) {
        this.f103401i = charSequence;
        return this;
    }

    public final U b() {
        U u10 = (U) s();
        u10.z(0);
        u10.l();
        u10.o();
        return u10;
    }

    public final U c(Class<? extends Throwable> cls) {
        e(io.reactivex.internal.functions.a.l(cls));
        return this;
    }

    public final U d(Throwable th) {
        e(io.reactivex.internal.functions.a.i(th));
        return this;
    }

    public final U e(r<Throwable> rVar) {
        int size = this.f103395c.size();
        if (size == 0) {
            throw S("No errors");
        }
        Iterator<Throwable> it = this.f103395c.iterator();
        while (it.hasNext()) {
            try {
                if (rVar.test(it.next())) {
                    if (size == 1) {
                        return this;
                    }
                    throw S("Error present but other errors as well");
                }
            } catch (Exception e10) {
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        throw S("Error not present");
    }

    public final U f(String str) {
        int size = this.f103395c.size();
        if (size == 0) {
            throw S("No errors");
        }
        if (size != 1) {
            throw S("Multiple errors");
        }
        String message = this.f103395c.get(0).getMessage();
        if (io.reactivex.internal.functions.b.c(str, message)) {
            return this;
        }
        throw S(androidx.camera.core.impl.utils.m.a("Error message differs; exptected: ", str, " but was: ", message));
    }

    public final U g(Class<? extends Throwable> cls, T... tArr) {
        U u10 = (U) s();
        u10.E(tArr);
        u10.c(cls);
        u10.o();
        return u10;
    }

    public final U h(r<Throwable> rVar, T... tArr) {
        U u10 = (U) s();
        u10.E(tArr);
        u10.e(rVar);
        u10.o();
        return u10;
    }

    public final U i(Class<? extends Throwable> cls, String str, T... tArr) {
        U u10 = (U) s();
        u10.E(tArr);
        u10.c(cls);
        u10.f(str);
        u10.o();
        return u10;
    }

    public final U j(T t10) {
        int size = this.f103394b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (io.reactivex.internal.functions.b.c(this.f103394b.get(i10), t10)) {
                StringBuilder sbA = o3.a("Value at position ", i10, " is equal to ");
                sbA.append(X(t10));
                sbA.append("; Expected them to be different");
                throw S(sbA.toString());
            }
        }
        return this;
    }

    public final U k(r<? super T> rVar) {
        int size = this.f103394b.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                if (rVar.test(this.f103394b.get(i10))) {
                    throw S("Value at position " + i10 + " matches predicate " + rVar.toString() + ", which was not expected.");
                }
            } catch (Exception e10) {
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        return this;
    }

    public final U l() {
        if (this.f103395c.size() == 0) {
            return this;
        }
        throw S("Error(s) present: " + this.f103395c);
    }

    public final U m() {
        if (this.f103402j) {
            throw S("Timeout?!");
        }
        return this;
    }

    public final U n() {
        z(0);
        return this;
    }

    public final U o() {
        long j10 = this.f103396d;
        if (j10 == 1) {
            throw S("Completed!");
        }
        if (j10 <= 1) {
            return this;
        }
        throw S(u.a("Multiple completions: ", j10));
    }

    public abstract U p();

    public final U q() {
        if (this.f103393a.getCount() != 0) {
            return this;
        }
        throw S("Subscriber terminated!");
    }

    public final U r(T... tArr) {
        U u10 = (U) s();
        u10.E(tArr);
        u10.l();
        u10.a();
        return u10;
    }

    public abstract U s();

    public final U t() {
        if (this.f103393a.getCount() != 0) {
            throw S("Subscriber still running!");
        }
        long j10 = this.f103396d;
        if (j10 > 1) {
            throw S(u.a("Terminated with multiple completions: ", j10));
        }
        int size = this.f103395c.size();
        if (size > 1) {
            throw S(android.support.v4.media.a.a("Terminated with multiple errors: ", size));
        }
        if (j10 == 0 || size == 0) {
            return this;
        }
        throw S(u.a("Terminated with multiple completions and errors: ", j10));
    }

    public final U u() {
        if (this.f103402j) {
            return this;
        }
        throw S("No timeout?!");
    }

    public final U v(T t10) {
        if (this.f103394b.size() != 1) {
            throw S("expected: " + X(t10) + " but was: " + this.f103394b);
        }
        T t11 = this.f103394b.get(0);
        if (io.reactivex.internal.functions.b.c(t10, t11)) {
            return this;
        }
        throw S("expected: " + X(t10) + " but was: " + X(t11));
    }

    public final U w(r<T> rVar) {
        y(0, rVar);
        if (this.f103394b.size() <= 1) {
            return this;
        }
        throw S("Value present but other values as well");
    }

    public final U x(int i10, T t10) {
        int size = this.f103394b.size();
        if (size == 0) {
            throw S("No values");
        }
        if (i10 >= size) {
            throw S(android.support.v4.media.a.a("Invalid index: ", i10));
        }
        T t11 = this.f103394b.get(i10);
        if (io.reactivex.internal.functions.b.c(t10, t11)) {
            return this;
        }
        throw S("expected: " + X(t10) + " but was: " + X(t11));
    }

    public final U y(int i10, r<T> rVar) {
        if (this.f103394b.size() == 0) {
            throw S("No values");
        }
        if (i10 >= this.f103394b.size()) {
            throw S(android.support.v4.media.a.a("Invalid index: ", i10));
        }
        try {
            if (rVar.test(this.f103394b.get(i10))) {
                return this;
            }
            throw S("Value not present");
        } catch (Exception e10) {
            throw io.reactivex.internal.util.k.f(e10);
        }
    }

    public final U z(int i10) {
        int size = this.f103394b.size();
        if (size == i10) {
            return this;
        }
        throw S(androidx.compose.foundation.text.input.j.a("Value counts differ; expected: ", i10, " but was: ", size));
    }
}