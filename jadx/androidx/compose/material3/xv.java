package androidx.compose.material3;

import androidx.compose.material3.xv;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u0015B9\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\t\u0010\nB-\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\t\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R/\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0011\u0010'\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010-\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010#¨\u0006."}, d2 = {"Landroidx/compose/material3/xv;", "", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "animatable", "Landroidx/compose/animation/core/n;", "animationSpecForExpand", "animationSpecForCollapse", "<init>", "(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/material3/yv;", "initialValue", "(Landroidx/compose/material3/yv;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "fraction", "k", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/n;", "Landroidx/compose/ui/layout/j0;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/compose/ui/layout/j0;", "j", "(Landroidx/compose/ui/layout/j0;)V", "collapsedCoords", "Landroidx/compose/runtime/d9;", "f", "()Landroidx/compose/material3/yv;", "currentValue", "g", "()F", "progress", "", "i", "()Z", "isAnimating", "h", "targetValue", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n85#2:2759\n117#2,2:2760\n85#2:2762\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarState\n*L\n731#1:2759\n731#1:2760,2\n759#1:2762\n*E\n"})
public final class xv {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f28979f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f28980g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f28981h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f28982i = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f28983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f28984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f28985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f28986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9 f28987e;

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/xv$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/n;", "", "animationSpecForExpand", "animationSpecForCollapse", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/xv;", "c", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;", "Collapsed", "F", "Expanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, xv xvVar) {
            return CollectionsKt.l(Float.valueOf(xvVar.g()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final xv e(androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2, List list) {
            return new xv(new androidx.compose.animation.core.c(list.get(0), androidx.compose.animation.core.v4.P(FloatCompanionObject.f108300a), null, null, 12, null), nVar, nVar2, null);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<xv, ?> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final androidx.compose.animation.core.n<Float> nVar2) {
            return androidx.compose.runtime.saveable.b.b(new vv(), new Function1() { // from class: androidx.compose.material3.wv
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xv.a.e(nVar, nVar2, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ xv(androidx.compose.animation.core.c cVar, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this((androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r>) cVar, (androidx.compose.animation.core.n<Float>) nVar, (androidx.compose.animation.core.n<Float>) nVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yv d(xv xvVar) {
        return ((Number) xvVar.f28983a.v()).floatValue() == 0.0f ? yv.Collapsed : yv.Expanded;
    }

    @qd.m
    public final Object b(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f28983a, new Float(0.0f), this.f28985c, null, null, continuation, 12, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @qd.m
    public final Object c(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f28983a, new Float(1.0f), this.f28984b, null, null, continuation, 12, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 e() {
        return (androidx.compose.ui.layout.j0) this.f28986d.getValue();
    }

    @qd.l
    public final yv f() {
        return (yv) this.f28987e.getValue();
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float g() {
        return RangesKt.H(((Number) this.f28983a.v()).floatValue(), 0.0f, 1.0f);
    }

    @qd.l
    public final yv h() {
        return ((Number) this.f28983a.s()).floatValue() == 1.0f ? yv.Expanded : yv.Collapsed;
    }

    public final boolean i() {
        return this.f28983a.y();
    }

    public final void j(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f28986d.setValue(j0Var);
    }

    @qd.m
    public final Object k(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f28983a.C(new Float(f10), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    private xv(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.animation.core.n<Float> nVar, androidx.compose.animation.core.n<Float> nVar2) {
        this.f28983a = cVar;
        this.f28984b = nVar;
        this.f28985c = nVar2;
        this.f28986d = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f28987e = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.uv
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return xv.d(this.f28030a);
            }
        });
    }

    public xv(@qd.l yv yvVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<Float> nVar2) {
        this((androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r>) androidx.compose.animation.core.d.b(yvVar == yv.Expanded ? 1.0f : 0.0f, 0.0f, 2, null), nVar, nVar2);
    }
}