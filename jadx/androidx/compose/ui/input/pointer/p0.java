package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerInteropFilter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/input/pointer/p0;", "Landroidx/compose/ui/input/pointer/m0;", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "f", "(Lkotlin/jvm/functions/Function1;)V", "onTouchEvent", "Landroidx/compose/ui/input/pointer/w0;", "value", "Landroidx/compose/ui/input/pointer/w0;", "d", "()Landroidx/compose/ui/input/pointer/w0;", "g", "(Landroidx/compose/ui/input/pointer/w0;)V", "requestDisallowInterceptTouchEvent", "c", "Z", "()Z", "e", "(Z)V", "disallowIntercept", "Landroidx/compose/ui/input/pointer/l0;", "Landroidx/compose/ui/input/pointer/l0;", "ca", "()Landroidx/compose/ui/input/pointer/l0;", "pointerInputFilter", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class p0 implements m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33931e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1<? super MotionEvent, Boolean> f33932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private w0 f33933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final l0 f33935d = new b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/input/pointer/p0$a;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Dispatching", "NotDispatching", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Unknown = new a("Unknown", 0);
        public static final a Dispatching = new a("Dispatching", 1);
        public static final a NotDispatching = new a("NotDispatching", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Unknown, Dispatching, NotDispatching};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/ui/input/pointer/p0$b", "Landroidx/compose/ui/input/pointer/l0;", "", "l", "()V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "", "shouldConsume", "k", "(Landroidx/compose/ui/input/pointer/s;Z)V", "m", "(Landroidx/compose/ui/input/pointer/s;)V", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "g", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "f", "Landroidx/compose/ui/input/pointer/p0$a;", "d", "Landroidx/compose/ui/input/pointer/p0$a;", "state", "e", "Landroidx/compose/ui/input/pointer/s;", "lastEventDispatchedToInitialPass", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPointerInteropFilter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,394:1\n88#2:395\n35#2,5:396\n89#2:401\n88#2:402\n35#2,5:403\n89#2:408\n103#2:409\n35#2,5:410\n104#2:415\n35#2,5:416\n88#2:421\n35#2,5:422\n89#2:427\n103#2:428\n35#2,5:429\n104#2:434\n35#2,5:435\n103#2:440\n35#2,5:441\n104#2:446\n35#2,5:447\n*S KotlinDebug\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n*L\n223#1:395\n223#1:396,5\n223#1:401\n227#1:402\n227#1:403,5\n227#1:408\n235#1:409\n235#1:410,5\n235#1:415\n255#1:416,5\n270#1:421\n270#1:422,5\n270#1:427\n278#1:428\n278#1:429,5\n278#1:434\n281#1:435,5\n319#1:440\n319#1:441,5\n319#1:446\n345#1:447,5\n*E\n"})
    public static final class b extends l0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a f33936d = a.Unknown;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s f33937e;

        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "d", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p0 f33940c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p0 p0Var) {
                super(1);
                this.f33940c = p0Var;
            }

            public final void d(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.f33940c.b().invoke(motionEvent);
                } else {
                    b.this.f33936d = this.f33940c.b().invoke(motionEvent).booleanValue() ? a.Dispatching : a.NotDispatching;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                d(motionEvent);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.p0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "d", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0246b extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f33941b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0246b(p0 p0Var) {
                super(1);
                this.f33941b = p0Var;
            }

            public final void d(MotionEvent motionEvent) {
                this.f33941b.b().invoke(motionEvent);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                d(motionEvent);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", "d", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 1, 0})
        static final class c extends Lambda implements Function1<MotionEvent, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f33942b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(p0 p0Var) {
                super(1);
                this.f33942b = p0Var;
            }

            public final void d(MotionEvent motionEvent) {
                this.f33942b.b().invoke(motionEvent);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                d(motionEvent);
                return Unit.f107790a;
            }
        }

        b() {
        }

        private final void k(s sVar, boolean z10) {
            List<f0> listE = sVar.e();
            List<f0> list = listE;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (listE.get(i10).J()) {
                    m(sVar);
                    return;
                }
            }
            androidx.compose.ui.layout.j0 j0VarB = b();
            if (j0VarB == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            o0.g.f114490b.getClass();
            r0.d(sVar, j0VarB.j0(o0.g.f114491c), new a(p0.this));
            if (this.f33936d == a.Dispatching) {
                if (z10) {
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        listE.get(i11).a();
                    }
                }
                h hVarG = sVar.g();
                if (hVarG != null) {
                    hVarG.f(!p0.this.a());
                }
            }
        }

        private final void l() {
            this.f33936d = a.Unknown;
            p0.this.e(false);
            this.f33937e = null;
        }

        private final void m(s sVar) {
            if (this.f33936d == a.Dispatching) {
                androidx.compose.ui.layout.j0 j0VarB = b();
                if (j0VarB == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                o0.g.f114490b.getClass();
                r0.c(sVar, j0VarB.j0(o0.g.f114491c), new c(p0.this));
            }
            this.f33936d = a.NotDispatching;
        }

        @Override // androidx.compose.ui.input.pointer.l0
        public void f() {
            if (this.f33936d == a.Dispatching) {
                r0.a(SystemClock.uptimeMillis(), new C0246b(p0.this));
                l();
            }
        }

        @Override // androidx.compose.ui.input.pointer.l0
        public void g(s sVar, u uVar, long j10) {
            boolean z10;
            boolean z11;
            boolean z12;
            List<f0> listE = sVar.e();
            List<f0> list = listE;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                f0 f0Var = listE.get(i10);
                if (t.c(f0Var) || t.e(f0Var)) {
                    z10 = false;
                    break;
                }
            }
            z10 = true;
            if (!z10) {
                z11 = false;
                break;
            }
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (listE.get(i11).J()) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
            if (p0.this.a()) {
                z12 = true;
            } else {
                int size3 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size3) {
                        f0 f0Var2 = listE.get(i12);
                        if (t.c(f0Var2) || t.e(f0Var2)) {
                            break;
                        } else {
                            i12++;
                        }
                    } else if (z11) {
                        break;
                    } else {
                        z12 = false;
                    }
                }
                z12 = true;
            }
            if (this.f33936d != a.NotDispatching) {
                if (uVar == u.Initial && z12) {
                    this.f33937e = sVar;
                    k(sVar, !z10 || p0.this.a());
                }
                if (uVar == u.Main && z10 && sVar.equals(this.f33937e) && p0.this.a()) {
                    int size4 = list.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        listE.get(i13).a();
                    }
                }
                if (uVar == u.Final && !z12 && !sVar.equals(this.f33937e)) {
                    k(sVar, true);
                }
            }
            if (uVar == u.Final) {
                int size5 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size5) {
                        l();
                        break;
                    } else if (!t.e(listE.get(i14))) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (sVar.equals(this.f33937e) && z10) {
                    int size6 = list.size();
                    int i15 = 0;
                    while (true) {
                        if (i15 >= size6) {
                            break;
                        }
                        if (!listE.get(i15).J()) {
                            i15++;
                        } else if (!p0.this.a()) {
                            m(sVar);
                            return;
                        }
                    }
                    int size7 = list.size();
                    for (int i16 = 0; i16 < size7; i16++) {
                        listE.get(i16).a();
                    }
                }
            }
        }
    }

    public static /* synthetic */ void c() {
    }

    public final boolean a() {
        return this.f33934c;
    }

    @qd.l
    public final Function1<MotionEvent, Boolean> b() {
        Function1 function1 = this.f33932a;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.S("onTouchEvent");
        throw null;
    }

    @Override // androidx.compose.ui.input.pointer.m0
    @qd.l
    public l0 ca() {
        return this.f33935d;
    }

    @qd.m
    public final w0 d() {
        return this.f33933b;
    }

    public final void e(boolean z10) {
        this.f33934c = z10;
    }

    public final void f(@qd.l Function1<? super MotionEvent, Boolean> function1) {
        this.f33932a = function1;
    }

    public final void g(@qd.m w0 w0Var) {
        w0 w0Var2 = this.f33933b;
        if (w0Var2 != null) {
            w0Var2.h(null);
        }
        this.f33933b = w0Var;
        if (w0Var != null) {
            w0Var.h(this);
        }
    }
}