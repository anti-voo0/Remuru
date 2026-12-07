package androidx.paging;

import androidx.paging.k5;
import androidx.paging.r0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HintHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0018\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u00060\u0010R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/paging/r0;", "", "<init>", "()V", "Landroidx/paging/r1;", "loadType", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/k5;", "f", "(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;", "viewportHint", "", "c", "(Landroidx/paging/r1;Landroidx/paging/k5;)V", "g", "(Landroidx/paging/k5;)V", "Landroidx/paging/r0$b;", "a", "Landroidx/paging/r0$b;", "state", "Landroidx/paging/k5$a;", "e", "()Landroidx/paging/k5$a;", "lastAccessHint", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b f60640a = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/paging/r0$a;", "", "<init>", "(Landroidx/paging/r0;)V", "Landroidx/paging/k5;", "value", "a", "Landroidx/paging/k5;", "b", "()Landroidx/paging/k5;", "c", "(Landroidx/paging/k5;)V", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/h0;", "_flow", "Lkotlinx/coroutines/flow/i;", "()Lkotlinx/coroutines/flow/i;", "flow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private k5 f60641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.flow.h0<k5> f60642b = kotlinx.coroutines.flow.o0.b(1, 0, kotlinx.coroutines.channels.j.DROP_OLDEST, 2, null);

        public a() {
        }

        @qd.l
        public final kotlinx.coroutines.flow.i<k5> a() {
            return this.f60642b;
        }

        @qd.m
        public final k5 b() {
            return this.f60641a;
        }

        public final void c(@qd.m k5 k5Var) {
            this.f60641a = k5Var;
            if (k5Var != null) {
                this.f60642b.e(k5Var);
            }
        }
    }

    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042>\u0010\u000e\u001a:\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000b\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\f\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R(\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001eR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001e¨\u0006!"}, d2 = {"Landroidx/paging/r0$b;", "", "<init>", "(Landroidx/paging/r0;)V", "Landroidx/paging/k5$a;", "accessHint", "Lkotlin/Function2;", "Landroidx/paging/r0$a;", "Landroidx/paging/r0;", "Lkotlin/ParameterName;", "name", "prepend", "append", "", "block", "d", "(Landroidx/paging/k5$a;Lkotlin/jvm/functions/Function2;)V", "a", "Landroidx/paging/r0$a;", "b", "value", "c", "Landroidx/paging/k5$a;", "()Landroidx/paging/k5$a;", "lastAccessHint", "Lh3/e;", "Lh3/e;", "lock", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/k5;", "()Lkotlinx/coroutines/flow/i;", "prependFlow", "appendFlow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHintHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HintHandler.kt\nandroidx/paging/HintHandler$State\n+ 2 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n+ 3 SynchronizedLock.jvmAndAndroid.kt\nandroidx/paging/internal/SynchronizedLock\n*L\n1#1,154:1\n40#2:155\n22#3:156\n*S KotlinDebug\n*F\n+ 1 HintHandler.kt\nandroidx/paging/HintHandler$State\n*L\n102#1:155\n102#1:156\n*E\n"})
    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a f60644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final a f60645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private k5.a f60646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final h3.e f60647d = new h3.e();

        public b() {
            this.f60644a = r0.this.new a();
            this.f60645b = r0.this.new a();
        }

        @qd.l
        public final kotlinx.coroutines.flow.i<k5> a() {
            return this.f60645b.a();
        }

        @qd.m
        public final k5.a b() {
            return this.f60646c;
        }

        @qd.l
        public final kotlinx.coroutines.flow.i<k5> c() {
            return this.f60644a.a();
        }

        public final void d(@qd.m k5.a aVar, @qd.l Function2<? super a, ? super a, Unit> block) {
            Intrinsics.p(block, "block");
            synchronized (this.f60647d) {
                if (aVar != null) {
                    try {
                        this.f60646c = aVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                block.invoke(this.f60644a, this.f60645b);
                Unit unit = Unit.f107790a;
            }
        }
    }

    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60649a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f60649a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(r1 r1Var, k5 k5Var, a prependHint, a appendHint) {
        Intrinsics.p(prependHint, "prependHint");
        Intrinsics.p(appendHint, "appendHint");
        if (r1Var == r1.PREPEND) {
            prependHint.c(k5Var);
        } else {
            appendHint.c(k5Var);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(k5 k5Var, a prependHint, a appendHint) {
        Intrinsics.p(prependHint, "prependHint");
        Intrinsics.p(appendHint, "appendHint");
        if (s0.a(k5Var, prependHint.b(), r1.PREPEND)) {
            prependHint.c(k5Var);
        }
        if (s0.a(k5Var, appendHint.b(), r1.APPEND)) {
            appendHint.c(k5Var);
        }
        return Unit.f107790a;
    }

    public final void c(@qd.l final r1 loadType, @qd.l final k5 viewportHint) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(viewportHint, "viewportHint");
        if (loadType == r1.PREPEND || loadType == r1.APPEND) {
            this.f60640a.d(null, new Function2() { // from class: androidx.paging.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r0.d(loadType, viewportHint, (r0.a) obj, (r0.a) obj2);
                }
            });
        } else {
            throw new IllegalArgumentException(("invalid load type for reset: " + loadType).toString());
        }
    }

    @qd.m
    public final k5.a e() {
        return this.f60640a.b();
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<k5> f(@qd.l r1 loadType) {
        Intrinsics.p(loadType, "loadType");
        int i10 = c.f60649a[loadType.ordinal()];
        if (i10 == 1) {
            return this.f60640a.c();
        }
        if (i10 == 2) {
            return this.f60640a.a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void g(@qd.l final k5 viewportHint) {
        Intrinsics.p(viewportHint, "viewportHint");
        this.f60640a.d(viewportHint instanceof k5.a ? (k5.a) viewportHint : null, new Function2() { // from class: androidx.paging.p0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return r0.h(viewportHint, (r0.a) obj, (r0.a) obj2);
            }
        });
    }
}