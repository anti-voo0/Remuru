package androidx.compose.material3;

import androidx.compose.material3.ct;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b5\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001\u001dBG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R+\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00105\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b,\u0010/\"\u0004\b4\u00101R0\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b\u0018\u0001068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010B\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR+\u0010F\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R+\u0010J\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010-\u001a\u0004\bH\u0010/\"\u0004\bI\u00101R+\u0010N\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010-\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R+\u0010P\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010-\u001a\u0004\bK\u0010/\"\u0004\bO\u00101R+\u0010V\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010 \"\u0004\bT\u0010UR+\u0010Z\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010-\u001a\u0004\bX\u0010/\"\u0004\bY\u00101R+\u0010^\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010-\u001a\u0004\b\\\u0010/\"\u0004\b]\u00101R+\u0010c\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010_\u001a\u0004\b`\u0010a\"\u0004\b\u001e\u0010bR+\u0010f\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010_\u001a\u0004\bd\u0010a\"\u0004\be\u0010bR&\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u00107\u001a\u0004\bQ\u00109R+\u0010\u0011\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010-\u001a\u0004\bW\u0010/\"\u0004\bh\u00101R+\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010-\u001a\u0004\b[\u0010/\"\u0004\bj\u00101R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010/\"\u0004\bl\u00101R$\u0010\u0004\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010/\"\u0004\bm\u00101R\u0014\u0010n\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010/R\u0014\u0010o\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010/R\u0014\u0010p\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010 R\u0014\u0010q\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010 ¨\u0006r"}, d2 = {"Landroidx/compose/material3/ct;", "", "", "activeRangeStart", "activeRangeEnd", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "", "isStart", "minPx", "maxPx", "Landroidx/compose/material3/o00;", "offset", "D", "(ZFFJ)J", "userValue", "C", "(FFF)F", "B", "(ZF)V", "V", "()V", "a", "I", "v", "()I", "b", "Lkotlin/jvm/functions/Function0;", "p", "()Lkotlin/jvm/functions/Function0;", "O", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/ranges/ClosedFloatingPointRange;", "y", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "d", "Landroidx/compose/runtime/b5;", "f", "()F", "H", "(F)V", "activeRangeStartState", "e", "F", "activeRangeEndState", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "N", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "g", "[F", "w", "()[F", "tickFractions", "h", "u", "T", "startThumbWidth", "i", "t", "S", "startThumbHeight", "j", "k", "K", "endThumbWidth", "J", "endThumbHeight", "l", "Landroidx/compose/runtime/c5;", "x", "U", "(I)V", "totalWidth", "m", "r", "Q", "rawOffsetStart", "n", "q", "P", "rawOffsetEnd", "Landroidx/compose/runtime/e5;", "z", "()Z", "(Z)V", "isDragging", "A", "R", "isRtl", "gestureEndAction", "L", "s", "M", "newVal", "G", "E", "coercedActiveRangeStartAsFraction", "coercedActiveRangeEndAsFraction", "startSteps", "endSteps", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3227\n114#2,2:3228\n81#2:3230\n114#2,2:3231\n81#2:3233\n114#2,2:3234\n81#2:3236\n114#2,2:3237\n81#2:3239\n114#2,2:3240\n81#2:3245\n114#2,2:3246\n81#2:3248\n114#2,2:3249\n81#2:3257\n114#2,2:3258\n81#2:3260\n114#2,2:3261\n78#3:3242\n111#3,2:3243\n85#4:3251\n117#4,2:3252\n85#4:3254\n117#4,2:3255\n1#5:3263\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n*L\n2948#1:3224\n2948#1:3225,2\n2949#1:3227\n2949#1:3228,2\n2985#1:3230\n2985#1:3231,2\n2986#1:3233\n2986#1:3234,2\n2987#1:3236\n2987#1:3237,2\n2988#1:3239\n2988#1:3240,2\n2990#1:3245\n2990#1:3246,2\n2991#1:3248\n2991#1:3249,2\n2998#1:3257\n2998#1:3258,2\n2999#1:3260\n2999#1:3261,2\n2989#1:3242\n2989#1:3243,2\n2992#1:3251\n2992#1:3252,2\n2994#1:3254\n2994#1:3255,2\n*E\n"})
public final class ct {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final a f21208t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f21209u = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f21211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ClosedFloatingPointRange<Float> f21212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Function1<? super o00, Unit> f21215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final float[] f21216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f21221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f21224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f21225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Function1<Boolean, Unit> f21226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f21228s;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u000b\u0012\u0002\b\u00030\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/ct$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "valueRange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/ct;", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, ct ctVar) {
            return CollectionsKt.Q(Float.valueOf(ctVar.e()), Float.valueOf(ctVar.c()), Integer.valueOf(ctVar.v()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ct e(Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, List list) {
            Object obj = list.get(0);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            Object obj2 = list.get(1);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue2 = ((Float) obj2).floatValue();
            Object obj3 = list.get(2);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Int");
            return new ct(fFloatValue, fFloatValue2, ((Integer) obj3).intValue(), function0, closedFloatingPointRange);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<ct, ?> c(@qd.m final Function0<Unit> function0, @qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange) {
            return androidx.compose.runtime.saveable.b.b(new at(), new Function1() { // from class: androidx.compose.material3.bt
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ct.a.e(function0, closedFloatingPointRange, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public ct() {
        this(0.0f, 0.0f, 0, null, null, 31, null);
    }

    private final float C(float f10, float f11, float f12) {
        return i00.C0(this.f21212c.B().floatValue(), this.f21212c.e().floatValue(), f12, f10, f11);
    }

    private final long D(boolean z10, float f10, float f11, long j10) {
        return i00.D0(z10, f10, f11, j10, this.f21212c.B().floatValue(), this.f21212c.e().floatValue());
    }

    private final void F(float f10) {
        this.f21214e.A(f10);
    }

    private final void H(float f10) {
        this.f21213d.A(f10);
    }

    private final void L(float f10) {
        this.f21227r.A(f10);
    }

    private final void M(float f10) {
        this.f21228s.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(ct ctVar, boolean z10) {
        Function0<Unit> function0 = ctVar.f21211b;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    private final float d() {
        return this.f21214e.d();
    }

    private final float f() {
        return this.f21213d.d();
    }

    private final float m() {
        return this.f21227r.d();
    }

    private final float n() {
        return this.f21228s.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A() {
        return ((Boolean) this.f21225p.getValue()).booleanValue();
    }

    public final void B(boolean z10, float f10) {
        long jU;
        if (z10) {
            Q(this.f21222m.d() + f10);
            P(C(this.f21228s.d(), this.f21227r.d(), this.f21214e.d()));
            float fD = this.f21223n.d();
            float fJ0 = i00.J0(RangesKt.H(this.f21222m.d(), this.f21228s.d(), fD), this.f21216g, this.f21228s.d(), this.f21227r.d());
            if (fJ0 > fD) {
                fJ0 = fD;
            }
            jU = i00.U(fJ0, fD);
        } else {
            P(this.f21223n.d() + f10);
            Q(C(this.f21228s.d(), this.f21227r.d(), this.f21213d.d()));
            float fD2 = this.f21222m.d();
            float fJ02 = i00.J0(RangesKt.H(this.f21223n.d(), fD2, this.f21227r.d()), this.f21216g, this.f21228s.d(), this.f21227r.d());
            if (fJ02 < fD2) {
                fJ02 = fD2;
            }
            jU = i00.U(fD2, fJ02);
        }
        long jD = D(z10, this.f21228s.d(), this.f21227r.d(), jU);
        if (o00.e(jD, i00.U(this.f21213d.d(), this.f21214e.d()))) {
            return;
        }
        Function1<? super o00, Unit> function1 = this.f21215f;
        if (function1 == null) {
            G(o00.j(jD));
            E(o00.g(jD));
        } else if (function1 != null) {
            function1.invoke(o00.b(jD));
        }
    }

    public final void E(float f10) {
        F(i00.J0(RangesKt.H(f10, this.f21213d.d(), this.f21212c.e().floatValue()), this.f21216g, this.f21212c.B().floatValue(), this.f21212c.e().floatValue()));
    }

    public final void G(float f10) {
        H(i00.J0(RangesKt.H(f10, this.f21212c.B().floatValue(), this.f21214e.d()), this.f21216g, this.f21212c.B().floatValue(), this.f21212c.e().floatValue()));
    }

    public final void I(boolean z10) {
        this.f21224o.setValue(Boolean.valueOf(z10));
    }

    public final void J(float f10) {
        this.f21220k.A(f10);
    }

    public final void K(float f10) {
        this.f21219j.A(f10);
    }

    public final void N(@qd.m Function1<? super o00, Unit> function1) {
        this.f21215f = function1;
    }

    public final void O(@qd.m Function0<Unit> function0) {
        this.f21211b = function0;
    }

    public final void P(float f10) {
        this.f21223n.A(f10);
    }

    public final void Q(float f10) {
        this.f21222m.A(f10);
    }

    public final void R(boolean z10) {
        this.f21225p.setValue(Boolean.valueOf(z10));
    }

    public final void S(float f10) {
        this.f21218i.A(f10);
    }

    public final void T(float f10) {
        this.f21217h.A(f10);
    }

    public final void U(int i10) {
        this.f21221l.o(i10);
    }

    public final void V() {
        float f10 = 2;
        float fMax = Math.max(this.f21221l.h() - (this.f21219j.d() / f10), 0.0f);
        float fMin = Math.min(this.f21217h.d() / f10, fMax);
        if (z()) {
            return;
        }
        if (this.f21228s.d() == fMin && this.f21227r.d() == fMax && this.f21213d.d() == this.f21214e.d()) {
            return;
        }
        M(fMin);
        L(fMax);
        Q(C(this.f21228s.d(), this.f21227r.d(), this.f21213d.d()));
        P(C(this.f21228s.d(), this.f21227r.d(), this.f21214e.d()));
    }

    public final float c() {
        return this.f21214e.d();
    }

    public final float e() {
        return this.f21213d.d();
    }

    public final float g() {
        return i00.k0(this.f21212c.B().floatValue(), this.f21212c.e().floatValue(), this.f21214e.d());
    }

    public final float h() {
        return i00.k0(this.f21212c.B().floatValue(), this.f21212c.e().floatValue(), this.f21213d.d());
    }

    public final int i() {
        return (int) Math.floor((1.0f - h()) * this.f21210a);
    }

    public final float j() {
        return this.f21220k.d();
    }

    public final float k() {
        return this.f21219j.d();
    }

    @qd.l
    public final Function1<Boolean, Unit> l() {
        return this.f21226q;
    }

    @qd.m
    public final Function1<o00, Unit> o() {
        return this.f21215f;
    }

    @qd.m
    public final Function0<Unit> p() {
        return this.f21211b;
    }

    public final float q() {
        return this.f21223n.d();
    }

    public final float r() {
        return this.f21222m.d();
    }

    public final int s() {
        return (int) Math.floor(g() * this.f21210a);
    }

    public final float t() {
        return this.f21218i.d();
    }

    public final float u() {
        return this.f21217h.d();
    }

    public final int v() {
        return this.f21210a;
    }

    @qd.l
    public final float[] w() {
        return this.f21216g;
    }

    public final int x() {
        return this.f21221l.h();
    }

    @qd.l
    public final ClosedFloatingPointRange<Float> y() {
        return this.f21212c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z() {
        return ((Boolean) this.f21224o.getValue()).booleanValue();
    }

    public ct(float f10, float f11, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.f21210a = i10;
        this.f21211b = function0;
        this.f21212c = closedFloatingPointRange;
        this.f21213d = androidx.compose.runtime.a6.b(f10);
        this.f21214e = androidx.compose.runtime.a6.b(f11);
        this.f21216g = i00.K0(i10);
        this.f21217h = androidx.compose.runtime.a6.b(0.0f);
        this.f21218i = androidx.compose.runtime.a6.b(0.0f);
        this.f21219j = androidx.compose.runtime.a6.b(0.0f);
        this.f21220k = androidx.compose.runtime.a6.b(0.0f);
        this.f21221l = androidx.compose.runtime.b8.b(0);
        this.f21222m = androidx.compose.runtime.a6.b(0.0f);
        this.f21223n = androidx.compose.runtime.a6.b(0.0f);
        Boolean bool = Boolean.FALSE;
        this.f21224o = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f21225p = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f21226q = new Function1() { // from class: androidx.compose.material3.zs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ct.b(this.f29481a, ((Boolean) obj).booleanValue());
            }
        };
        this.f21227r = androidx.compose.runtime.a6.b(0.0f);
        this.f21228s = androidx.compose.runtime.a6.b(0.0f);
    }

    public /* synthetic */ ct(float f10, float f11, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.0f : f10, (i11 & 2) != 0 ? 1.0f : f11, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : function0, (i11 & 16) != 0 ? RangesKt.e(0.0f, 1.0f) : closedFloatingPointRange);
    }
}