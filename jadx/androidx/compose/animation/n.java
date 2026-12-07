package androidx.compose.animation;

import androidx.collection.i3;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.v4;
import androidx.compose.animation.core.y3;
import androidx.compose.animation.m;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003+/%B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u0011*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0004¢\u0006\u0004\b\u0014\u0010\u0015JH\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00182!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b!\u0010\"JH\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00182!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u0011H\u0001¢\u0006\u0004\b)\u0010*R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R+\u0010A\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R,\u0010H\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0C0B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR*\u0010O\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010S\u001a\u00020P*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0018\u0010U\u001a\u00020P*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010RR\u0014\u0010\r\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010>R\u0014\u0010Y\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006]²\u0006\u000e\u0010\\\u001a\u00020P8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/n;", "S", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/core/n3;", "transition", "Landroidx/compose/ui/e;", "contentAlignment", "Landroidx/compose/ui/unit/x;", "layoutDirection", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/ui/e;Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/unit/v;", "fullSize", "currentSize", "Landroidx/compose/ui/unit/r;", "o", "(JJ)J", "Landroidx/compose/animation/f0;", "Landroidx/compose/animation/l2;", "sizeTransform", "k", "(Landroidx/compose/animation/f0;Landroidx/compose/animation/l2;)Landroidx/compose/animation/f0;", "Landroidx/compose/animation/m$a;", "towards", "Landroidx/compose/animation/core/z0;", "animationSpec", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "offsetForFullSlide", "initialOffset", "Landroidx/compose/animation/n0;", "h", "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "targetOffset", "Landroidx/compose/animation/p0;", "c", "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "contentTransform", "Landroidx/compose/ui/g0;", "p", "(Landroidx/compose/animation/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;", "a", "Landroidx/compose/animation/core/n3;", "x", "()Landroidx/compose/animation/core/n3;", "b", "Landroidx/compose/ui/e;", "g", "()Landroidx/compose/ui/e;", "B", "(Landroidx/compose/ui/e;)V", "Landroidx/compose/ui/unit/x;", "u", "()Landroidx/compose/ui/unit/x;", "C", "(Landroidx/compose/ui/unit/x;)V", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "v", "()J", "D", "(J)V", "measuredSize", "Landroidx/collection/r2;", "Landroidx/compose/runtime/d9;", "e", "Landroidx/collection/r2;", "w", "()Landroidx/collection/r2;", "targetSizeMap", "f", "Landroidx/compose/runtime/d9;", "s", "()Landroidx/compose/runtime/d9;", "A", "(Landroidx/compose/runtime/d9;)V", "animatedSize", "", "y", "(I)Z", "isLeft", "z", "isRight", "t", "l", "()Ljava/lang/Object;", "initialState", "j", "targetState", "shouldAnimateSize", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,959:1\n1#2:960\n85#3:961\n117#3,2:962\n85#3:976\n117#3,2:977\n1047#4,6:964\n1047#4,6:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n547#1:961\n547#1:962,2\n559#1:976\n559#1:977,2\n559#1:964,6\n572#1:970,6\n*E\n"})
public final class n<S> implements m<S> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f7380g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n3<S> f7381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.e f7382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f7383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f7384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<S, d9<androidx.compose.ui.unit.v>> f7385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private d9<androidx.compose.ui.unit.v> f7386f;

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/n$a;", "Landroidx/compose/ui/layout/p2;", "", "isTarget", "<init>", "(Z)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "()Z", "b", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,959:1\n85#2:960\n117#2,2:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n*L\n593#1:960\n593#1:961,2\n*E\n"})
    public static final class a implements androidx.compose.ui.layout.p2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f7387b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e5 f7388a;

        public a(boolean z10) {
            this.f7388a = y8.g(Boolean.valueOf(z10), null, 2, null);
        }

        @Override // androidx.compose.ui.layout.p2
        @qd.l
        public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean a() {
            return ((Boolean) this.f7388a.getValue()).booleanValue();
        }

        public final void b(boolean z10) {
            this.f7388a.setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002BE\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R/\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/animation/n$b;", "S", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/n$c;", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/animation/core/s;", "Landroidx/compose/animation/core/n3;", "sizeAnimation", "Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/l2;", "sizeTransform", "Landroidx/compose/animation/n;", "scope", "<init>", "(Landroidx/compose/animation/core/n3$a;Landroidx/compose/runtime/d9;Landroidx/compose/animation/n;)V", "e", "()Landroidx/compose/animation/n$c;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "", "j", "(Landroidx/compose/animation/n$c;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/animation/core/n3$a;", "g", "()Landroidx/compose/animation/core/n3$a;", "d", "Landroidx/compose/runtime/d9;", "h", "()Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/n;", "f", "()Landroidx/compose/animation/n;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b<S> extends androidx.compose.ui.node.g1<c<S>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> f7389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final d9<l2> f7390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final n<S> f7391e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.m n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar, @qd.l d9<? extends l2> d9Var, @qd.l n<S> nVar) {
            this.f7389c = aVar;
            this.f7390d = d9Var;
            this.f7391e = nVar;
        }

        @Override // androidx.compose.ui.node.g1
        public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("sizeTransform");
            n2Var.b().c("sizeAnimation", this.f7389c);
            n2Var.b().c("sizeTransform", this.f7390d);
            n2Var.b().c("scope", this.f7391e);
        }

        @Override // androidx.compose.ui.node.g1
        @qd.l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c<S> a() {
            return new c<>(this.f7389c, this.f7390d, this.f7391e);
        }

        @Override // androidx.compose.ui.node.g1
        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(bVar.f7389c, this.f7389c) && Intrinsics.g(bVar.f7390d, this.f7390d);
        }

        @qd.l
        public final n<S> f() {
            return this.f7391e;
        }

        @qd.m
        public final n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> g() {
            return this.f7389c;
        }

        @qd.l
        public final d9<l2> h() {
            return this.f7390d;
        }

        @Override // androidx.compose.ui.node.g1
        public int hashCode() {
            int iHashCode = this.f7391e.hashCode() * 31;
            n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar = this.f7389c;
            return this.f7390d.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31);
        }

        @Override // androidx.compose.ui.node.g1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(@qd.l c<S> cVar) {
            cVar.mc(this.f7389c);
            cVar.nc(this.f7390d);
            cVar.lc(this.f7391e);
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002BE\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR:\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/animation/n$c;", "S", "Landroidx/compose/animation/b1;", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/animation/core/s;", "Landroidx/compose/animation/core/n3;", "sizeAnimation", "Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/l2;", "sizeTransform", "Landroidx/compose/animation/n;", "scope", "<init>", "(Landroidx/compose/animation/core/n3$a;Landroidx/compose/runtime/d9;Landroidx/compose/animation/n;)V", "default", "kc", "(J)J", "", "Rb", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "q", "Landroidx/compose/animation/core/n3$a;", "ic", "()Landroidx/compose/animation/core/n3$a;", "mc", "(Landroidx/compose/animation/core/n3$a;)V", "r", "Landroidx/compose/runtime/d9;", "jc", "()Landroidx/compose/runtime/d9;", "nc", "(Landroidx/compose/runtime/d9;)V", "s", "Landroidx/compose/animation/n;", "hc", "()Landroidx/compose/animation/n;", "lc", "(Landroidx/compose/animation/n;)V", "t", "J", "lastSize", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,959:1\n30#2:960\n30#2:962\n30#2:964\n30#2:966\n80#3:961\n80#3:963\n80#3:965\n80#3:967\n85#3:969\n90#3:971\n54#4:968\n59#4:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode\n*L\n658#1:960\n661#1:962\n662#1:964\n664#1:966\n658#1:961\n661#1:963\n662#1:965\n664#1:967\n690#1:969\n690#1:971\n690#1:968\n690#1:970\n*E\n"})
    private static final class c<S> extends b1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.m
        private n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> f7392q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.l
        private d9<? extends l2> f7393r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.l
        private n<S> f7394s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f7395t = androidx.compose.animation.i.e();

        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n*L\n693#1:960\n693#1:961\n*E\n"})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f7396b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.layout.t2 f7397c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f7398d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c<S> cVar, androidx.compose.ui.layout.t2 t2Var, long j10) {
                super(1);
                this.f7396b = cVar;
                this.f7397c = t2Var;
                this.f7398d = j10;
            }

            public final void d(t2.a aVar) {
                t2.a.T(aVar, this.f7397c, this.f7396b.hc().g().a((((long) this.f7397c.w1()) << 32) | (((long) this.f7397c.t1()) & 4294967295L), this.f7398d, androidx.compose.ui.unit.x.Ltr), 0.0f, 2, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/v;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function1<n3.b<S>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f7399b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f7400c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c<S> cVar, long j10) {
                super(1);
                this.f7399b = cVar;
                this.f7400c = j10;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> invoke(n3.b<S> bVar) {
                long jQ;
                long jQ2;
                androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0VarE;
                if (Intrinsics.g(bVar.l(), this.f7399b.hc().l())) {
                    jQ = this.f7399b.kc(this.f7400c);
                } else {
                    d9 d9Var = (d9) this.f7399b.hc().w().p(bVar.l());
                    if (d9Var != null) {
                        jQ = ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
                    } else {
                        androidx.compose.ui.unit.v.f37266b.getClass();
                        jQ = androidx.compose.ui.unit.v.f37267c;
                    }
                }
                d9 d9Var2 = (d9) this.f7399b.hc().w().p(bVar.j());
                if (d9Var2 != null) {
                    jQ2 = ((androidx.compose.ui.unit.v) d9Var2.getValue()).q();
                } else {
                    androidx.compose.ui.unit.v.f37266b.getClass();
                    jQ2 = androidx.compose.ui.unit.v.f37267c;
                }
                l2 value = this.f7399b.jc().getValue();
                return (value == null || (z0VarE = value.e(jQ, jQ2)) == null) ? androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null) : z0VarE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.animation.n$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "Landroidx/compose/ui/unit/v;", "d", "(Ljava/lang/Object;)J"}, k = 3, mv = {2, 1, 0})
        static final class C0043c extends Lambda implements Function1<S, androidx.compose.ui.unit.v> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f7401b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f7402c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0043c(c<S> cVar, long j10) {
                super(1);
                this.f7401b = cVar;
                this.f7402c = j10;
            }

            public final long d(S s10) {
                if (Intrinsics.g(s10, this.f7401b.hc().l())) {
                    return this.f7401b.kc(this.f7402c);
                }
                d9 d9Var = (d9) this.f7401b.hc().w().p(s10);
                if (d9Var != null) {
                    return ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
                }
                androidx.compose.ui.unit.v.f37266b.getClass();
                return androidx.compose.ui.unit.v.f37267c;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(Object obj) {
                return androidx.compose.ui.unit.v.b(d(obj));
            }
        }

        public c(@qd.m n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar, @qd.l d9<? extends l2> d9Var, @qd.l n<S> nVar) {
            this.f7392q = aVar;
            this.f7393r = d9Var;
            this.f7394s = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long kc(long j10) {
            return androidx.compose.ui.unit.v.h(this.f7395t, androidx.compose.animation.i.e()) ? j10 : this.f7395t;
        }

        @Override // androidx.compose.ui.g0.d
        public void Rb() {
            this.f7395t = androidx.compose.animation.i.e();
        }

        @qd.l
        public final n<S> hc() {
            return this.f7394s;
        }

        @Override // androidx.compose.ui.node.g0
        @qd.l
        public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
            long jQ;
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
            if (h1Var.M7()) {
                jQ = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
            } else if (this.f7392q == null) {
                jQ = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
                this.f7395t = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
            } else {
                long jW1 = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
                n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar = this.f7392q;
                Intrinsics.m(aVar);
                d9<androidx.compose.ui.unit.v> d9VarA = aVar.a(new b(this, jW1), new C0043c(this, jW1));
                this.f7394s.A(d9VarA);
                n3.a.C0038a c0038a = (n3.a.C0038a) d9VarA;
                jQ = ((androidx.compose.ui.unit.v) c0038a.getValue()).q();
                this.f7395t = ((androidx.compose.ui.unit.v) c0038a.getValue()).q();
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jQ >> 32), (int) (jQ & 4294967295L), null, new a(this, t2VarZ0, jQ), 4, null);
        }

        @qd.m
        public final n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> ic() {
            return this.f7392q;
        }

        @qd.l
        public final d9<l2> jc() {
            return this.f7393r;
        }

        public final void lc(@qd.l n<S> nVar) {
            this.f7394s = nVar;
        }

        public final void mc(@qd.m n3<S>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar) {
            this.f7392q = aVar;
        }

        public final void nc(@qd.l d9<? extends l2> d9Var) {
            this.f7393r = d9Var;
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,959:1\n54#2:960\n85#3:961\n80#3:963\n30#4:962\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$1\n*L\n451#1:960\n451#1:961\n451#1:963\n451#1:962\n*E\n"})
    static final class d extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<S> f7404c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Integer, Integer> function1, n<S> nVar) {
            super(1);
            this.f7403b = function1;
            this.f7404c = nVar;
        }

        public final Integer d(int i10) {
            Function1<Integer, Integer> function1 = this.f7403b;
            int iT = (int) (this.f7404c.t() >> 32);
            n<S> nVar = this.f7404c;
            long j10 = i10;
            return function1.invoke(Integer.valueOf(iT - ((int) (nVar.o((j10 & 4294967295L) | (j10 << 32), nVar.t()) >> 32))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$2\n*L\n456#1:960\n456#1:961\n*E\n"})
    static final class e extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<S> f7406c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Integer, Integer> function1, n<S> nVar) {
            super(1);
            this.f7405b = function1;
            this.f7406c = nVar;
        }

        public final Integer d(int i10) {
            Function1<Integer, Integer> function1 = this.f7405b;
            n<S> nVar = this.f7406c;
            long j10 = i10;
            return function1.invoke(Integer.valueOf((-((int) (nVar.o((j10 & 4294967295L) | (j10 << 32), nVar.t()) >> 32))) - i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$3\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,959:1\n59#2:960\n90#3:961\n80#3:963\n30#4:962\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$3\n*L\n461#1:960\n461#1:961\n461#1:963\n461#1:962\n*E\n"})
    static final class f extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<S> f7408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super Integer, Integer> function1, n<S> nVar) {
            super(1);
            this.f7407b = function1;
            this.f7408c = nVar;
        }

        public final Integer d(int i10) {
            Function1<Integer, Integer> function1 = this.f7407b;
            int iT = (int) (this.f7408c.t() & 4294967295L);
            n<S> nVar = this.f7408c;
            long j10 = i10;
            return function1.invoke(Integer.valueOf(iT - ((int) (nVar.o((j10 & 4294967295L) | (j10 << 32), nVar.t()) & 4294967295L))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$4\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideIntoContainer$4\n*L\n466#1:960\n466#1:961\n*E\n"})
    static final class g extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<S> f7410c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Integer, Integer> function1, n<S> nVar) {
            super(1);
            this.f7409b = function1;
            this.f7410c = nVar;
        }

        public final Integer d(int i10) {
            Function1<Integer, Integer> function1 = this.f7409b;
            n<S> nVar = this.f7410c;
            long j10 = i10;
            return function1.invoke(Integer.valueOf((-((int) (nVar.o((j10 & 4294967295L) | (j10 << 32), nVar.t()) & 4294967295L))) - i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$1\n*L\n522#1:960\n522#1:961\n*E\n"})
    static final class h extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<S> f7411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7412c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(n<S> nVar, Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7411b = nVar;
            this.f7412c = function1;
        }

        public final Integer d(int i10) {
            long jQ;
            d9 d9Var = (d9) this.f7411b.w().p(this.f7411b.x().y());
            if (d9Var != null) {
                jQ = ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
            } else {
                androidx.compose.ui.unit.v.f37266b.getClass();
                jQ = androidx.compose.ui.unit.v.f37267c;
            }
            long j10 = i10;
            return this.f7412c.invoke(Integer.valueOf((-((int) (this.f7411b.o((j10 & 4294967295L) | (j10 << 32), jQ) >> 32))) - i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,959:1\n30#2:960\n80#3:961\n85#3:963\n54#4:962\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$2\n*L\n528#1:960\n528#1:961\n528#1:963\n528#1:962\n*E\n"})
    static final class i extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<S> f7413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7414c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(n<S> nVar, Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7413b = nVar;
            this.f7414c = function1;
        }

        public final Integer d(int i10) {
            long jQ;
            d9 d9Var = (d9) this.f7413b.w().p(this.f7413b.x().y());
            if (d9Var != null) {
                jQ = ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
            } else {
                androidx.compose.ui.unit.v.f37266b.getClass();
                jQ = androidx.compose.ui.unit.v.f37267c;
            }
            long j10 = i10;
            return this.f7414c.invoke(Integer.valueOf((-((int) (this.f7413b.o((j10 & 4294967295L) | (j10 << 32), jQ) >> 32))) + ((int) (jQ >> 32))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$3\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$3\n*L\n534#1:960\n534#1:961\n*E\n"})
    static final class j extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<S> f7415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7416c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(n<S> nVar, Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7415b = nVar;
            this.f7416c = function1;
        }

        public final Integer d(int i10) {
            long jQ;
            d9 d9Var = (d9) this.f7415b.w().p(this.f7415b.x().y());
            if (d9Var != null) {
                jQ = ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
            } else {
                androidx.compose.ui.unit.v.f37266b.getClass();
                jQ = androidx.compose.ui.unit.v.f37267c;
            }
            long j10 = i10;
            return this.f7416c.invoke(Integer.valueOf((-((int) (this.f7415b.o((j10 & 4294967295L) | (j10 << 32), jQ) & 4294967295L))) - i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$4\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,959:1\n30#2:960\n80#3:961\n90#3:963\n59#4:962\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$slideOutOfContainer$4\n*L\n540#1:960\n540#1:961\n540#1:963\n540#1:962\n*E\n"})
    static final class k extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<S> f7417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7418c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(n<S> nVar, Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7417b = nVar;
            this.f7418c = function1;
        }

        public final Integer d(int i10) {
            long jQ;
            d9 d9Var = (d9) this.f7417b.w().p(this.f7417b.x().y());
            if (d9Var != null) {
                jQ = ((androidx.compose.ui.unit.v) d9Var.getValue()).q();
            } else {
                androidx.compose.ui.unit.v.f37266b.getClass();
                jQ = androidx.compose.ui.unit.v.f37267c;
            }
            long j10 = i10;
            return this.f7418c.invoke(Integer.valueOf((-((int) (this.f7417b.o((j10 & 4294967295L) | (j10 << 32), jQ) & 4294967295L))) + ((int) (jQ & 4294967295L))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    public n(@qd.l n3<S> n3Var, @qd.l androidx.compose.ui.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f7381a = n3Var;
        this.f7382b = eVar;
        this.f7383c = xVar;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f7384d = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
        this.f7385e = i3.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long o(long j10, long j11) {
        return this.f7382b.a(j10, j11, androidx.compose.ui.unit.x.Ltr);
    }

    private static final boolean q(e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    private static final void r(e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long t() {
        d9<androidx.compose.ui.unit.v> d9Var = this.f7386f;
        return d9Var != null ? d9Var.getValue().q() : v();
    }

    private final boolean y(int i10) {
        m.a.C0042a c0042a = m.a.f7341b;
        c0042a.getClass();
        if (i10 == m.a.f7342c) {
            return true;
        }
        c0042a.getClass();
        if (i10 == m.a.f7346g && this.f7383c == androidx.compose.ui.unit.x.Ltr) {
            return true;
        }
        c0042a.getClass();
        return i10 == m.a.f7347h && this.f7383c == androidx.compose.ui.unit.x.Rtl;
    }

    private final boolean z(int i10) {
        m.a.C0042a c0042a = m.a.f7341b;
        c0042a.getClass();
        if (i10 == m.a.f7343d) {
            return true;
        }
        c0042a.getClass();
        if (i10 == m.a.f7346g && this.f7383c == androidx.compose.ui.unit.x.Rtl) {
            return true;
        }
        c0042a.getClass();
        return i10 == m.a.f7347h && this.f7383c == androidx.compose.ui.unit.x.Ltr;
    }

    public final void A(@qd.m d9<androidx.compose.ui.unit.v> d9Var) {
        this.f7386f = d9Var;
    }

    public void B(@qd.l androidx.compose.ui.e eVar) {
        this.f7382b = eVar;
    }

    public final void C(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f7383c = xVar;
    }

    public final void D(long j10) {
        this.f7384d.setValue(androidx.compose.ui.unit.v.b(j10));
    }

    @Override // androidx.compose.animation.m
    @qd.l
    public p0 c(int i10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        if (y(i10)) {
            return l0.M(z0Var, new h(this, function1));
        }
        if (z(i10)) {
            return l0.M(z0Var, new i(this, function1));
        }
        m.a.C0042a c0042a = m.a.f7341b;
        c0042a.getClass();
        if (i10 == m.a.f7344e) {
            return l0.O(z0Var, new j(this, function1));
        }
        c0042a.getClass();
        if (i10 == m.a.f7345f) {
            return l0.O(z0Var, new k(this, function1));
        }
        p0.f7554a.getClass();
        return p0.f7556c;
    }

    @Override // androidx.compose.animation.m
    @qd.l
    public androidx.compose.ui.e g() {
        return this.f7382b;
    }

    @Override // androidx.compose.animation.m
    @qd.l
    public n0 h(int i10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        if (y(i10)) {
            return l0.G(z0Var, new d(function1, this));
        }
        if (z(i10)) {
            return l0.G(z0Var, new e(function1, this));
        }
        m.a.C0042a c0042a = m.a.f7341b;
        c0042a.getClass();
        if (i10 == m.a.f7344e) {
            return l0.I(z0Var, new f(function1, this));
        }
        c0042a.getClass();
        if (i10 == m.a.f7345f) {
            return l0.I(z0Var, new g(function1, this));
        }
        n0.f7419a.getClass();
        return n0.f7421c;
    }

    @Override // androidx.compose.animation.core.n3.b
    public S j() {
        return (S) this.f7381a.w().j();
    }

    @Override // androidx.compose.animation.m
    @qd.l
    public f0 k(@qd.l f0 f0Var, @qd.m l2 l2Var) {
        f0Var.e(l2Var);
        return f0Var;
    }

    @Override // androidx.compose.animation.core.n3.b
    public S l() {
        return (S) this.f7381a.w().l();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 29179, key = 93755870, startOffset = 27807)
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.g0 p(@qd.l f0 f0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.g0 g0Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(93755870, i10, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)");
        }
        boolean zM = h0Var.M(this);
        Object objR0 = h0Var.r0();
        n3.a aVarZ = null;
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = y8.g(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        d9 d9VarW = t8.w(f0Var.b(), h0Var, 0);
        if (Intrinsics.g(this.f7381a.p(), this.f7381a.y())) {
            r(e5Var, false);
        } else if (d9VarW.getValue() != null) {
            r(e5Var, true);
        }
        if (q(e5Var)) {
            h0Var.N(1353077497);
            aVarZ = y3.z(this.f7381a, v4.O(androidx.compose.ui.unit.v.f37266b), null, h0Var, 0, 2);
            boolean zM2 = h0Var.M(aVarZ);
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                l2 l2Var = (l2) d9VarW.getValue();
                objR02 = (l2Var == null || l2Var.d()) ? androidx.compose.ui.draw.l.b(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O;
                h0Var.h0(objR02);
            }
            g0Var = (androidx.compose.ui.g0) objR02;
            h0Var.J();
        } else {
            h0Var.N(1353343539);
            h0Var.J();
            this.f7386f = null;
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0VarW3 = g0Var.w3(new b(aVarZ, d9VarW, this));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g0VarW3;
    }

    @qd.m
    public final d9<androidx.compose.ui.unit.v> s() {
        return this.f7386f;
    }

    @qd.l
    public final androidx.compose.ui.unit.x u() {
        return this.f7383c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long v() {
        return ((androidx.compose.ui.unit.v) this.f7384d.getValue()).q();
    }

    @qd.l
    public final androidx.collection.r2<S, d9<androidx.compose.ui.unit.v>> w() {
        return this.f7385e;
    }

    @qd.l
    public final n3<S> x() {
        return this.f7381a;
    }
}