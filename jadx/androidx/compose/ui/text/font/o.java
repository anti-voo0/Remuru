package androidx.compose.ui.text.font;

import androidx.collection.i3;
import androidx.collection.r2;
import androidx.compose.foundation.lazy.layout.l3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0019\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u0013\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J2\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/text/font/o;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/x;", "font", "Landroidx/compose/ui/text/font/d1;", "platformFontLoader", "result", "", "forever", "", "e", "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V", "Landroidx/compose/ui/text/font/o$a;", "d", "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;)Landroidx/compose/ui/text/font/o$a;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "h", "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "PermanentFailure", "Landroidx/collection/k1;", "Landroidx/compose/ui/text/font/o$b;", "b", "Landroidx/collection/k1;", "resultCache", "Landroidx/collection/r2;", "c", "Landroidx/collection/r2;", "permanentCache", "Landroidx/compose/ui/text/platform/c0;", "Landroidx/compose/ui/text/platform/c0;", "cacheLock", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n28#2:445\n35#2:446\n35#2:447\n35#2:448\n35#2:449\n35#2:450\n1#3:451\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n*L\n370#1:445\n379#1:446\n396#1:447\n406#1:448\n413#1:449\n434#1:450\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36481e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f36482a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.k1<b, a> f36483b = new androidx.collection.k1<>(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final r2<b, a> f36484c = i3.u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.platform.c0 f36485d = new androidx.compose.ui.text.platform.c0();

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0001¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/font/o$a;", "", "result", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "g", "isPermanentFailure", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final Object f36486a;

        private /* synthetic */ a(Object obj) {
            this.f36486a = obj;
        }

        public static final /* synthetic */ a a(Object obj) {
            return new a(obj);
        }

        @qd.l
        public static Object b(@qd.m Object obj) {
            return obj;
        }

        public static boolean c(Object obj, Object obj2) {
            return (obj2 instanceof a) && Intrinsics.g(obj, ((a) obj2).f36486a);
        }

        public static final boolean d(Object obj, Object obj2) {
            return Intrinsics.g(obj, obj2);
        }

        public static int f(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public static final boolean g(Object obj) {
            return obj == null;
        }

        public static String h(Object obj) {
            return l3.a("AsyncTypefaceResult(result=", obj, ')');
        }

        @qd.m
        public final Object e() {
            return this.f36486a;
        }

        public boolean equals(Object obj) {
            return c(this.f36486a, obj);
        }

        public int hashCode() {
            return f(this.f36486a);
        }

        public final /* synthetic */ Object i() {
            return this.f36486a;
        }

        public String toString() {
            return h(this.f36486a);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/text/font/o$b;", "", "Landroidx/compose/ui/text/font/x;", "font", "loaderKey", "<init>", "(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V", "a", "()Landroidx/compose/ui/text/font/x;", "b", "()Ljava/lang/Object;", "c", "(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/font/x;", "e", "Ljava/lang/Object;", "f", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f36487c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final x f36488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Object f36489b;

        public b(@qd.l x xVar, @qd.m Object obj) {
            this.f36488a = xVar;
            this.f36489b = obj;
        }

        public static b d(b bVar, x xVar, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                xVar = bVar.f36488a;
            }
            if ((i10 & 2) != 0) {
                obj = bVar.f36489b;
            }
            bVar.getClass();
            return new b(xVar, obj);
        }

        @qd.l
        public final x a() {
            return this.f36488a;
        }

        @qd.m
        public final Object b() {
            return this.f36489b;
        }

        @qd.l
        public final b c(@qd.l x xVar, @qd.m Object obj) {
            return new b(xVar, obj);
        }

        @qd.l
        public final x e() {
            return this.f36488a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f36488a, bVar.f36488a) && Intrinsics.g(this.f36489b, bVar.f36489b);
        }

        @qd.m
        public final Object f() {
            return this.f36489b;
        }

        public int hashCode() {
            int iHashCode = this.f36488a.hashCode() * 31;
            Object obj = this.f36489b;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Key(font=");
            sb2.append(this.f36488a);
            sb2.append(", loaderKey=");
            return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f36489b, ')');
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0}, l = {HttpStatus.SC_PRECONDITION_FAILED}, m = "runCached", n = {"key", "forever"}, s = {"L$0", "Z$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f36490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f36492c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f36494e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f36492c = obj;
            this.f36494e |= Integer.MIN_VALUE;
            return o.this.g(null, null, false, null, this);
        }
    }

    public static /* synthetic */ void f(o oVar, x xVar, d1 d1Var, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        oVar.e(xVar, d1Var, obj, z10);
    }

    @qd.m
    public final a d(@qd.l x xVar, @qd.l d1 d1Var) {
        a aVar;
        b bVar = new b(xVar, d1Var.a());
        synchronized (this.f36485d) {
            aVar = (a) this.f36483b.get(bVar);
            if (aVar == null) {
                aVar = (a) this.f36484c.p(bVar);
            }
        }
        return aVar;
    }

    public final void e(@qd.l x xVar, @qd.l d1 d1Var, @qd.m Object obj, boolean z10) {
        b bVar = new b(xVar, d1Var.a());
        synchronized (this.f36485d) {
            try {
                if (obj == null) {
                    this.f36484c.q0(bVar, a.a(this.f36482a));
                    Unit unit = Unit.f107790a;
                } else if (z10) {
                    this.f36484c.q0(bVar, a.a(obj));
                    Unit unit2 = Unit.f107790a;
                } else {
                    this.f36483b.put(bVar, a.a(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@qd.l x xVar, @qd.l d1 d1Var, boolean z10, @qd.l Function1<? super Continuation<Object>, ? extends Object> function1, @qd.l Continuation<Object> continuation) {
        c cVar;
        b bVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f36494e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f36494e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f36492c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f36494e;
        if (i11 == 0) {
            ResultKt.n(obj);
            b bVar2 = new b(xVar, d1Var.a());
            synchronized (this.f36485d) {
                try {
                    a aVar = (a) this.f36483b.get(bVar2);
                    if (aVar == null) {
                        aVar = (a) this.f36484c.p(bVar2);
                    }
                    if (aVar != null) {
                        return aVar.i();
                    }
                    Unit unit = Unit.f107790a;
                    cVar.f36491b = bVar2;
                    cVar.f36490a = z10;
                    cVar.f36494e = 1;
                    Object objInvoke = function1.invoke(cVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objInvoke;
                    bVar = bVar2;
                } finally {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = cVar.f36490a;
            bVar = (b) cVar.f36491b;
            ResultKt.n(obj);
        }
        synchronized (this.f36485d) {
            try {
                if (obj == null) {
                    this.f36484c.q0(bVar, a.a(this.f36482a));
                } else if (z10) {
                    this.f36484c.q0(bVar, a.a(obj));
                } else {
                    this.f36483b.put(bVar, a.a(obj));
                }
                Unit unit2 = Unit.f107790a;
            } finally {
            }
        }
        return obj;
    }

    @qd.m
    public final Object h(@qd.l x xVar, @qd.l d1 d1Var, @qd.l Function0<? extends Object> function0) {
        synchronized (this.f36485d) {
            try {
                b bVar = new b(xVar, d1Var.a());
                a aVar = (a) this.f36483b.get(bVar);
                if (aVar == null) {
                    aVar = (a) this.f36484c.p(bVar);
                }
                if (aVar != null) {
                    return aVar.i();
                }
                Unit unit = Unit.f107790a;
                Object objInvoke = function0.invoke();
                e(xVar, d1Var, objInvoke, false);
                return objInvoke;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}