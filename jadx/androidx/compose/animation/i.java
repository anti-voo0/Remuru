package androidx.compose.animation;

import androidx.collection.i3;
import androidx.compose.animation.core.l5;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.y3;
import androidx.compose.animation.n;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t8;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¶\u0001\u0010\u0016\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000421\u0010\u0015\u001a-\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aW\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182>\b\u0002\u0010\u001e\u001a8\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001d0\u0011¢\u0006\u0004\b \u0010!\u001a\u001c\u0010%\u001a\u00020\u0006*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0086\u0004¢\u0006\u0004\b%\u0010&\u001a\u001c\u0010'\u001a\u00020\u0006*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0087\u0004¢\u0006\u0004\b'\u0010&\u001a®\u0001\u0010)\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000(2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000421\u0010\u0015\u001a-\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b)\u0010*\"\u0014\u0010,\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+¨\u0006-"}, d2 = {"S", "targetState", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/f0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Landroidx/compose/ui/e;", "contentAlignment", "", "label", "Lkotlin/ParameterName;", "name", "", "contentKey", "Lkotlin/Function2;", "Landroidx/compose/animation/k;", "", "Landroidx/compose/runtime/q;", "content", "b", "(Ljava/lang/Object;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "", "clip", "Landroidx/compose/ui/unit/v;", "initialSize", "targetSize", "Landroidx/compose/animation/core/z0;", "sizeAnimationSpec", "Landroidx/compose/animation/l2;", "c", "(ZLkotlin/jvm/functions/Function2;)Landroidx/compose/animation/l2;", "Landroidx/compose/animation/n0;", "Landroidx/compose/animation/p0;", "exit", "f", "(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)Landroidx/compose/animation/f0;", "g", "Landroidx/compose/animation/core/n3;", "a", "(Landroidx/compose/animation/core/n3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "J", "UnspecifiedSize", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n1047#2,6:960\n1047#2,6:966\n1047#2,6:972\n1047#2,6:978\n1047#2,6:985\n1047#2,6:991\n1047#2,6:997\n1047#2,6:1015\n1047#2,6:1021\n75#3:984\n360#4,7:1003\n35#5,5:1010\n35#5,5:1049\n81#6,6:1027\n88#6,6:1042\n96#6:1056\n391#7,9:1033\n400#7:1048\n401#7,2:1054\n30#8:1057\n80#9:1058\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n*L\n132#1:960,6\n139#1:966,6\n766#1:972,6\n772#1:978,6\n777#1:985,6\n781#1:991,6\n782#1:997,6\n868#1:1015,6\n875#1:1021,6\n775#1:984\n808#1:1003,7\n817#1:1010,5\n873#1:1049,5\n870#1:1027,6\n870#1:1042,6\n870#1:1056\n870#1:1033,9\n870#1:1048\n870#1:1054,2\n703#1:1057\n703#1:1058\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f7204a;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/f0;", "d", "(Landroidx/compose/animation/m;)Landroidx/compose/animation/f0;"}, k = 3, mv = {2, 1, 0})
    static final class a<S> extends Lambda implements Function1<m<S>, f0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7205b = new a(1);

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final f0 invoke(m<S> mVar) {
            return i.f(l0.p(androidx.compose.animation.core.o.t(220, 90, null, 4, null), 0.0f, 2, null).c(l0.v(androidx.compose.animation.core.o.t(220, 90, null, 4, null), 0.92f, 0L, 4, null)), l0.r(androidx.compose.animation.core.o.t(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7206b = new b(1);

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final S invoke(S s10) {
            return s10;
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f7207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<m<S>, f0> f7209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f7210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7211f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f7212g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function4<k, S, androidx.compose.runtime.h0, Integer, Unit> f7213h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7214i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7215j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(S s10, androidx.compose.ui.g0 g0Var, Function1<? super m<S>, f0> function1, androidx.compose.ui.e eVar, String str, Function1<? super S, ? extends Object> function12, Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, int i10, int i11) {
            super(2);
            this.f7207b = s10;
            this.f7208c = g0Var;
            this.f7209d = function1;
            this.f7210e = eVar;
            this.f7211f = str;
            this.f7212g = function12;
            this.f7213h = function4;
            this.f7214i = i10;
            this.f7215j = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            i.b(this.f7207b, this.f7208c, this.f7209d, this.f7210e, this.f7211f, this.f7212g, this.f7213h, h0Var, n6.a(this.f7214i | 1), this.f7215j);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/f0;", "d", "(Landroidx/compose/animation/m;)Landroidx/compose/animation/f0;"}, k = 3, mv = {2, 1, 0})
    static final class d<S> extends Lambda implements Function1<m<S>, f0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f7216b = new d(1);

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final f0 invoke(m<S> mVar) {
            return i.f(l0.p(androidx.compose.animation.core.o.t(220, 90, null, 4, null), 0.0f, 2, null).c(l0.v(androidx.compose.animation.core.o.t(220, 90, null, 4, null), 0.92f, 0L, 4, null)), l0.r(androidx.compose.animation.core.o.t(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f7217b = new e(1);

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final S invoke(S s10) {
            return s10;
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1047#2,6:960\n1047#2,6:966\n1047#2,6:972\n1047#2,6:978\n1047#2,6:985\n1047#2,6:991\n1#3:984\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n*L\n819#1:960,6\n823#1:966,6\n830#1:972,6\n841#1:978,6\n837#1:985,6\n848#1:991,6\n*E\n"})
    static final class f extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<S> f7218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f7219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<m<S>, f0> f7220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n<S> f7221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<S> f7222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function4<k, S, androidx.compose.runtime.h0, Integer, Unit> f7223g;

        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function3<androidx.compose.ui.layout.h1, androidx.compose.ui.layout.e1, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f7224b;

            /* JADX INFO: renamed from: androidx.compose.animation.i$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnimatedContent.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
            static final class C0040a extends Lambda implements Function1<t2.a, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.layout.t2 f7225b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ f0 f7226c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0040a(androidx.compose.ui.layout.t2 t2Var, f0 f0Var) {
                    super(1);
                    this.f7225b = t2Var;
                    this.f7226c = f0Var;
                }

                public final void d(t2.a aVar) {
                    aVar.O(this.f7225b, 0, 0, this.f7226c.d());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                    d(aVar);
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var) {
                super(3);
                this.f7224b = f0Var;
            }

            public final androidx.compose.ui.layout.g1 d(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, long j10) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
                return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new C0040a(t2VarZ0, this.f7224b), 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.g1 r(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
                return d(h1Var, e1Var, cVar.x());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [S] */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
        static final class b<S> extends Lambda implements Function1<S, Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S f7227b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(S s10) {
                super(1);
                this.f7227b = s10;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(S s10) {
                return Boolean.valueOf(Intrinsics.g(s10, this.f7227b));
            }
        }

        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/i0;", "currentState", "targetState", "", "d", "(Landroidx/compose/animation/i0;Landroidx/compose/animation/i0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
        static final class c extends Lambda implements Function2<i0, i0, Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f7228b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(p0 p0Var) {
                super(2);
                this.f7228b = p0Var;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(i0 i0Var, i0 i0Var2) {
                i0 i0Var3 = i0.PostExit;
                return Boolean.valueOf(i0Var == i0Var3 && i0Var2 == i0Var3 && !this.f7228b.c().m());
            }
        }

        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/animation/q;", "", "d", "(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1047#2,6:960\n1047#2,6:966\n1#3:972\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n*L\n855#1:960,6\n863#1:966,6\n*E\n"})
        static final class d extends Lambda implements Function3<q, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<S> f7229b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ S f7230c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n<S> f7231d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function4<k, S, androidx.compose.runtime.h0, Integer, Unit> f7232e;

            /* JADX INFO: compiled from: AnimatedContent.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
            @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,959:1\n68#2,5:960\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n856#1:960,5\n*E\n"})
            static final class a extends Lambda implements Function1<androidx.compose.runtime.s1, androidx.compose.runtime.r1> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ SnapshotStateList<S> f7233b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ S f7234c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ n<S> f7235d;

                /* JADX INFO: renamed from: androidx.compose.animation.i$f$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Effects.kt */
                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n1#1,629:1\n857#2,3:630\n*E\n"})
                public static final class C0041a implements androidx.compose.runtime.r1 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ SnapshotStateList f7236a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Object f7237b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ n f7238c;

                    public C0041a(SnapshotStateList snapshotStateList, Object obj, n nVar) {
                        this.f7236a = snapshotStateList;
                        this.f7237b = obj;
                        this.f7238c = nVar;
                    }

                    @Override // androidx.compose.runtime.r1
                    public void dispose() {
                        this.f7236a.remove(this.f7237b);
                        this.f7238c.w().l0(this.f7237b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(SnapshotStateList<S> snapshotStateList, S s10, n<S> nVar) {
                    super(1);
                    this.f7233b = snapshotStateList;
                    this.f7234c = s10;
                    this.f7235d = nVar;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final androidx.compose.runtime.r1 invoke(androidx.compose.runtime.s1 s1Var) {
                    return new C0041a(this.f7233b, this.f7234c, this.f7235d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            d(SnapshotStateList<S> snapshotStateList, S s10, n<S> nVar, Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
                super(3);
                this.f7229b = snapshotStateList;
                this.f7230c = s10;
                this.f7231d = nVar;
                this.f7232e = function4;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v10 boolean
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
                */
            @androidx.compose.runtime.internal.k0(endOffset = 43380, key = -143346359, startOffset = 42764)
            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.animation.q r7, androidx.compose.runtime.h0 r8, int r9) {
                /*
                    r6 = this;
                    r0 = r9 & 6
                    if (r0 != 0) goto L17
                    r0 = r9 & 8
                    if (r0 != 0) goto Ld
                    boolean r0 = r8.M(r7)
                    goto L11
                Ld:
                    boolean r0 = r8.t0(r7)
                L11:
                    if (r0 == 0) goto L15
                    r0 = 4
                    goto L16
                L15:
                    r0 = 2
                L16:
                    r9 = r9 | r0
                L17:
                    r0 = r9 & 19
                    r1 = 18
                    r2 = 0
                    if (r0 == r1) goto L20
                    r0 = 1
                    goto L21
                L20:
                    r0 = r2
                L21:
                    r1 = r9 & 1
                    boolean r0 = r8.r(r0, r1)
                    if (r0 == 0) goto Lb1
                    boolean r0 = androidx.compose.runtime.j0.G()
                    if (r0 == 0) goto L38
                    java.lang.String r0 = "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous>.<anonymous> (AnimatedContent.kt:854)"
                    r1 = -143346359(0xfffffffff774b549, float:-4.9632708E33)
                    r3 = -1
                    androidx.compose.runtime.j0.Q(r1, r9, r3, r0)
                L38:
                    androidx.compose.runtime.snapshots.SnapshotStateList<S> r0 = r6.f7229b
                    boolean r0 = r8.M(r0)
                    S r1 = r6.f7230c
                    boolean r1 = r8.t0(r1)
                    r0 = r0 | r1
                    androidx.compose.animation.n<S> r1 = r6.f7231d
                    boolean r1 = r8.t0(r1)
                    r0 = r0 | r1
                    androidx.compose.runtime.snapshots.SnapshotStateList<S> r1 = r6.f7229b
                    S r3 = r6.f7230c
                    androidx.compose.animation.n<S> r4 = r6.f7231d
                    java.lang.Object r5 = r8.r0()
                    if (r0 != 0) goto L60
                    androidx.compose.runtime.h0$a r0 = androidx.compose.runtime.h0.f30440a
                    java.lang.Object r0 = r0.a()
                    if (r5 != r0) goto L68
                L60:
                    androidx.compose.animation.i$f$d$a r5 = new androidx.compose.animation.i$f$d$a
                    r5.<init>(r1, r3, r4)
                    r8.h0(r5)
                L68:
                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                    r9 = r9 & 14
                    androidx.compose.runtime.y1.d(r7, r5, r8, r9)
                    androidx.compose.animation.n<S> r9 = r6.f7231d
                    androidx.collection.r2 r9 = r9.w()
                    S r0 = r6.f7230c
                    java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"
                    kotlin.jvm.internal.Intrinsics.n(r7, r1)
                    r1 = r7
                    androidx.compose.animation.r r1 = (androidx.compose.animation.r) r1
                    androidx.compose.runtime.e5 r1 = r1.a()
                    r9.q0(r0, r1)
                    java.lang.Object r9 = r8.r0()
                    androidx.compose.runtime.h0$a r0 = androidx.compose.runtime.h0.f30440a
                    java.lang.Object r0 = r0.a()
                    if (r9 != r0) goto L9a
                    androidx.compose.animation.l r9 = new androidx.compose.animation.l
                    r9.<init>(r7)
                    r8.h0(r9)
                L9a:
                    androidx.compose.animation.l r9 = (androidx.compose.animation.l) r9
                    kotlin.jvm.functions.Function4<androidx.compose.animation.k, S, androidx.compose.runtime.h0, java.lang.Integer, kotlin.Unit> r7 = r6.f7232e
                    S r0 = r6.f7230c
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                    r7.H(r9, r0, r8, r1)
                    boolean r7 = androidx.compose.runtime.j0.G()
                    if (r7 == 0) goto Lb0
                    androidx.compose.runtime.j0.P()
                Lb0:
                    return
                Lb1:
                    r8.E()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.i.f.d.d(androidx.compose.animation.q, androidx.compose.runtime.h0, int):void");
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(qVar, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(n3<S> n3Var, S s10, Function1<? super m<S>, f0> function1, n<S> nVar, SnapshotStateList<S> snapshotStateList, Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            super(2);
            this.f7218b = n3Var;
            this.f7219c = s10;
            this.f7220d = function1;
            this.f7221e = nVar;
            this.f7222f = snapshotStateList;
            this.f7223g = function4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.internal.k0(endOffset = 43394, key = -23915175, startOffset = 40849)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            Object objA;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-23915175, i10, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous> (AnimatedContent.kt:818)");
            }
            Function1<m<S>, f0> function1 = this.f7220d;
            m mVar = this.f7221e;
            f0 f0VarR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (f0VarR0 == aVar.a()) {
                f0VarR0 = function1.invoke(mVar);
                h0Var.h0(f0VarR0);
            }
            f0 f0Var = (f0) f0VarR0;
            boolean zP = h0Var.P(Intrinsics.g(this.f7218b.w().j(), this.f7219c));
            n3<S> n3Var = this.f7218b;
            S s10 = this.f7219c;
            Function1<m<S>, f0> function12 = this.f7220d;
            m mVar2 = this.f7221e;
            Object objR0 = h0Var.r0();
            if (zP || objR0 == aVar.a()) {
                if (Intrinsics.g(n3Var.w().j(), s10)) {
                    p0.f7554a.getClass();
                    objA = p0.f7556c;
                } else {
                    objA = function12.invoke(mVar2).a();
                }
                objR0 = objA;
                h0Var.h0(objR0);
            }
            p0 p0Var = (p0) objR0;
            S s11 = this.f7219c;
            n3<S> n3Var2 = this.f7218b;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new n.a(Intrinsics.g(s11, n3Var2.y()));
                h0Var.h0(objR02);
            }
            n.a aVar2 = (n.a) objR02;
            n0 n0VarC = f0Var.c();
            g0.a aVar3 = androidx.compose.ui.g0.O;
            boolean zT0 = h0Var.t0(f0Var);
            Object objR03 = h0Var.r0();
            if (zT0 || objR03 == aVar.a()) {
                objR03 = new a(f0Var);
                h0Var.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(aVar3, (Function3) objR03);
            aVar2.b(Intrinsics.g(this.f7219c, this.f7218b.y()));
            androidx.compose.ui.g0 g0VarW3 = g0VarA.w3(aVar2);
            n3<S> n3Var3 = this.f7218b;
            boolean zT02 = h0Var.t0(this.f7219c);
            S s12 = this.f7219c;
            Object objR04 = h0Var.r0();
            if (zT02 || objR04 == aVar.a()) {
                objR04 = new b(s12);
                h0Var.h0(objR04);
            }
            Function1 function13 = (Function1) objR04;
            boolean zM = h0Var.M(p0Var);
            Object objR05 = h0Var.r0();
            if (zM || objR05 == aVar.a()) {
                objR05 = new c(p0Var);
                h0Var.h0(objR05);
            }
            p.a(n3Var3, function13, g0VarW3, n0VarC, p0Var, (Function2) objR05, null, androidx.compose.runtime.internal.a0.e(-143346359, true, new d(this.f7222f, this.f7219c, this.f7221e, this.f7223g), h0Var, 54), h0Var, 12582912, 64);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<S> f7239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<m<S>, f0> f7241d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f7242e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f7243f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function4<k, S, androidx.compose.runtime.h0, Integer, Unit> f7244g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7245h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7246i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(n3<S> n3Var, androidx.compose.ui.g0 g0Var, Function1<? super m<S>, f0> function1, androidx.compose.ui.e eVar, Function1<? super S, ? extends Object> function12, Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, int i10, int i11) {
            super(2);
            this.f7239b = n3Var;
            this.f7240c = g0Var;
            this.f7241d = function1;
            this.f7242e = eVar;
            this.f7243f = function12;
            this.f7244g = function4;
            this.f7245h = i10;
            this.f7246i = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            i.a(this.f7239b, this.f7240c, this.f7241d, this.f7242e, this.f7243f, this.f7244g, h0Var, n6.a(this.f7245h | 1), this.f7246i);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "<unused var>", "Landroidx/compose/animation/core/s2;", "d", "(JJ)Landroidx/compose/animation/core/s2;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, androidx.compose.animation.core.s2<androidx.compose.ui.unit.v>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f7247b = new h(2);

        h() {
            super(2);
        }

        public final androidx.compose.animation.core.s2<androidx.compose.ui.unit.v> d(long j10, long j11) {
            return androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.s2<androidx.compose.ui.unit.v> invoke(androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.v vVar2) {
            return d(vVar.q(), vVar2.q());
        }
    }

    static {
        long j10 = Integer.MIN_VALUE;
        f7204a = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    @androidx.compose.runtime.internal.k0(endOffset = 43846, key = 511725103, startOffset = 37981)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S> void a(@qd.l n3<S> n3Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super m<S>, f0> function1, @qd.m androidx.compose.ui.e eVar, @qd.m Function1<? super S, ? extends Object> function12, @qd.l Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        Function1<? super m<S>, f0> function13;
        int i13;
        androidx.compose.ui.e eVarC;
        int i14;
        Function1<? super S, ? extends Object> function14;
        Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42;
        androidx.compose.ui.g0 g0Var3;
        Function1<? super m<S>, f0> function15;
        o7 o7VarC0;
        n nVar;
        SnapshotStateList snapshotStateList;
        int i15;
        n3<S> n3Var2 = n3Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(511725103);
        int i16 = (i10 & 6) == 0 ? (h0VarA0.M(n3Var2) ? 4 : 2) | i10 : i10;
        int i17 = i11 & 1;
        if (i17 != 0) {
            i16 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i12 = i11 & 2;
            if (i12 == 0) {
                i16 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    function13 = function1;
                    i16 |= h0VarA0.t0(function13) ? 256 : 128;
                }
                i13 = i11 & 4;
                if (i13 != 0) {
                    i16 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        eVarC = eVar;
                        i16 |= h0VarA0.M(eVarC) ? 2048 : 1024;
                    }
                    i14 = i11 & 8;
                    if (i14 != 0) {
                        if ((i10 & 24576) == 0) {
                            function14 = function12;
                            i16 |= h0VarA0.t0(function14) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            function42 = function4;
                            i16 |= h0VarA0.t0(function42) ? 131072 : 65536;
                        } else {
                            function42 = function4;
                        }
                        if (h0VarA0.r((74899 & i16) != 74898, i16 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i12 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = d.f7216b;
                                    h0VarA0.h0(objR0);
                                }
                                function15 = (Function1) objR0;
                            } else {
                                function15 = function13;
                            }
                            if (i13 != 0) {
                                eVarC = androidx.compose.ui.e.f31990a.C();
                            }
                            if (i14 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = e.f7217b;
                                    h0VarA0.h0(objR02);
                                }
                                function14 = (Function1) objR02;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(511725103, i16, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
                            int i18 = i16 & 14;
                            boolean z10 = i18 == 4;
                            Object objR03 = h0VarA0.r0();
                            if (z10 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR03 = new n(n3Var2, eVarC, xVar);
                                h0VarA0.h0(objR03);
                            }
                            n nVar2 = (n) objR03;
                            boolean z11 = i18 == 4;
                            Object objR04 = h0VarA0.r0();
                            if (z11 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR04 = t8.h(n3Var2.p());
                                h0VarA0.h0(objR04);
                            }
                            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objR04;
                            boolean z12 = i18 == 4;
                            Object objR05 = h0VarA0.r0();
                            if (z12 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR05 = i3.u();
                                h0VarA0.h0(objR05);
                            }
                            androidx.collection.r2 r2Var = (androidx.collection.r2) objR05;
                            if (!snapshotStateList2.contains(n3Var2.p())) {
                                snapshotStateList2.clear();
                                snapshotStateList2.add(n3Var2.p());
                            }
                            if (Intrinsics.g(n3Var2.p(), n3Var2.y())) {
                                if (snapshotStateList2.m() != 1 || !Intrinsics.g(snapshotStateList2.get(0), n3Var2.p())) {
                                    snapshotStateList2.clear();
                                    snapshotStateList2.add(n3Var2.p());
                                }
                                if (r2Var.f6004e != 1 || r2Var.g(n3Var2.p())) {
                                    r2Var.K();
                                }
                                nVar2.B(eVarC);
                                nVar2.C(xVar);
                            }
                            if (!Intrinsics.g(n3Var2.p(), n3Var2.y()) && !snapshotStateList2.contains(n3Var2.y())) {
                                ListIterator listIterator = snapshotStateList2.listIterator();
                                int i19 = 0;
                                while (true) {
                                    androidx.compose.runtime.snapshots.w0 w0Var = (androidx.compose.runtime.snapshots.w0) listIterator;
                                    if (!w0Var.hasNext()) {
                                        i19 = -1;
                                        break;
                                    } else if (Intrinsics.g(function14.invoke((Object) w0Var.next()), function14.invoke((Object) n3Var2.y()))) {
                                        break;
                                    } else {
                                        i19++;
                                    }
                                }
                                if (i19 == -1) {
                                    snapshotStateList2.add(n3Var2.y());
                                } else {
                                    snapshotStateList2.set(i19, n3Var2.y());
                                }
                            }
                            if (r2Var.g(n3Var2.y()) && r2Var.g(n3Var2.p())) {
                                h0VarA0.N(1968995539);
                                h0VarA0.J();
                                nVar = nVar2;
                                snapshotStateList = snapshotStateList2;
                                i15 = 0;
                            } else {
                                h0VarA0.N(1966410449);
                                r2Var.K();
                                int iM = snapshotStateList2.m();
                                int i20 = 0;
                                while (i20 < iM) {
                                    int i21 = i20;
                                    Object obj = snapshotStateList2.get(i21);
                                    n nVar3 = nVar2;
                                    SnapshotStateList snapshotStateList3 = snapshotStateList2;
                                    r2Var.q0(obj, androidx.compose.runtime.internal.a0.e(-23915175, true, new f(n3Var2, obj, function15, nVar3, snapshotStateList3, function42), h0VarA0, 54));
                                    i20 = i21 + 1;
                                    n3Var2 = n3Var;
                                    nVar2 = nVar3;
                                    snapshotStateList2 = snapshotStateList3;
                                    iM = iM;
                                    function42 = function4;
                                }
                                nVar = nVar2;
                                snapshotStateList = snapshotStateList2;
                                i15 = 0;
                                h0VarA0.J();
                            }
                            boolean zM = h0VarA0.M(n3Var.w()) | h0VarA0.M(nVar);
                            f0 f0VarR0 = h0VarA0.r0();
                            if (zM || f0VarR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                f0VarR0 = function15.invoke(nVar);
                                h0VarA0.h0(f0VarR0);
                            }
                            androidx.compose.ui.g0 g0VarW3 = g0Var4.w3(nVar.p((f0) f0VarR0, h0VarA0, i15));
                            Object objR06 = h0VarA0.r0();
                            if (objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR06 = new j(nVar);
                                h0VarA0.h0(objR06);
                            }
                            j jVar = (j) objR06;
                            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, i15));
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
                            g.a aVar = androidx.compose.ui.node.g.S;
                            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                            if (h0VarA0.b0() == null) {
                                androidx.compose.runtime.a0.r();
                                throw null;
                            }
                            h0VarA0.A();
                            if (h0VarA0.Y()) {
                                h0VarA0.z0(function0B);
                            } else {
                                h0VarA0.v();
                            }
                            q9.o(h0VarA0, jVar, aVar.f());
                            q9.o(h0VarA0, z0VarU, aVar.h());
                            q9.i(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
                            q9.l(h0VarA0, aVar.a());
                            q9.o(h0VarA0, g0VarN, aVar.g());
                            h0VarA0.N(-860173498);
                            int iM2 = snapshotStateList.m();
                            for (int i22 = i15; i22 < iM2; i22++) {
                                Object obj2 = snapshotStateList.get(i22);
                                h0VarA0.v0(-2026002954, function14.invoke(obj2));
                                Function2 function2 = (Function2) r2Var.p(obj2);
                                if (function2 == null) {
                                    h0VarA0.N(1618454323);
                                } else {
                                    h0VarA0.N(-2026001778);
                                    function2.invoke(h0VarA0, Integer.valueOf(i15));
                                }
                                h0VarA0.J();
                                h0VarA0.E0();
                            }
                            h0VarA0.J();
                            h0VarA0.y();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            function15 = function13;
                        }
                        androidx.compose.ui.e eVar2 = eVarC;
                        Function1<? super S, ? extends Object> function16 = function14;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new g(n3Var, g0Var3, function15, eVar2, function16, function4, i10, i11));
                            return;
                        }
                        return;
                    }
                    i16 |= 24576;
                    function14 = function12;
                    if ((196608 & i10) == 0) {
                    }
                    if (h0VarA0.r((74899 & i16) != 74898, i16 & 1)) {
                    }
                    androidx.compose.ui.e eVar22 = eVarC;
                    Function1<? super S, ? extends Object> function162 = function14;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                eVarC = eVar;
                i14 = i11 & 8;
                if (i14 != 0) {
                }
                function14 = function12;
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i16) != 74898, i16 & 1)) {
                }
                androidx.compose.ui.e eVar222 = eVarC;
                Function1<? super S, ? extends Object> function1622 = function14;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            function13 = function1;
            i13 = i11 & 4;
            if (i13 != 0) {
            }
            eVarC = eVar;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function14 = function12;
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i16) != 74898, i16 & 1)) {
            }
            androidx.compose.ui.e eVar2222 = eVarC;
            Function1<? super S, ? extends Object> function16222 = function14;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i12 = i11 & 2;
        if (i12 == 0) {
        }
        function13 = function1;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        eVarC = eVar;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function14 = function12;
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i16) != 74898, i16 & 1)) {
        }
        androidx.compose.ui.e eVar22222 = eVarC;
        Function1<? super S, ? extends Object> function162222 = function14;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    @androidx.compose.runtime.internal.k0(endOffset = 7823, key = 1501828832, startOffset = 6980)
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S> void b(S s10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super m<S>, f0> function1, @qd.m androidx.compose.ui.e eVar, @qd.m String str, @qd.m Function1<? super S, ? extends Object> function12, @qd.l Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        int i13;
        Function1<? super m<S>, f0> function13;
        int i14;
        androidx.compose.ui.e eVar2;
        int i15;
        int i16;
        Function1<? super S, ? extends Object> function14;
        Function4<? super k, ? super S, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42;
        androidx.compose.ui.g0 g0Var2;
        String str2;
        Function1<? super m<S>, f0> function15;
        androidx.compose.ui.e eVar3;
        o7 o7VarC0;
        int i17;
        androidx.compose.ui.g0 g0Var3;
        Function1<? super m<S>, f0> function16;
        int i18;
        androidx.compose.ui.e eVarC;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1501828832);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(s10) : h0VarA0.t0(s10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    function13 = function1;
                    i12 |= h0VarA0.t0(function13) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        eVar2 = eVar;
                        i12 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.M(str) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 == 0) {
                            if ((196608 & i10) == 0) {
                                function14 = function12;
                                i12 |= h0VarA0.t0(function14) ? 131072 : 65536;
                            }
                            if ((1572864 & i10) != 0) {
                                function42 = function4;
                                i12 |= h0VarA0.t0(function42) ? 1048576 : 524288;
                            } else {
                                function42 = function4;
                            }
                            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                                h0VarA0.E();
                                g0Var2 = g0Var;
                                str2 = str;
                                function15 = function13;
                                eVar3 = eVar2;
                            } else {
                                if (i19 != 0) {
                                    g0Var3 = androidx.compose.ui.g0.O;
                                    i17 = i15;
                                } else {
                                    i17 = i15;
                                    g0Var3 = g0Var;
                                }
                                if (i13 != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = a.f7205b;
                                        h0VarA0.h0(objR0);
                                    }
                                    function16 = (Function1) objR0;
                                } else {
                                    function16 = function13;
                                }
                                if (i14 != 0) {
                                    eVarC = androidx.compose.ui.e.f31990a.C();
                                    i18 = i16;
                                } else {
                                    i18 = i16;
                                    eVarC = eVar2;
                                }
                                String str3 = i17 != 0 ? "AnimatedContent" : str;
                                if (i18 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = b.f7206b;
                                        h0VarA0.h0(objR02);
                                    }
                                    function14 = (Function1) objR02;
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1501828832, i12, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                n3 n3VarI = y3.I(s10, str3, h0VarA0, (i12 & 14) | ((i12 >> 9) & org.objectweb.asm.w.Y1), 0);
                                int i20 = i12 & 8176;
                                int i21 = i12 >> 3;
                                a(n3VarI, g0Var3, function16, eVarC, function14, function42, h0VarA0, i20 | (57344 & i21) | (i21 & org.objectweb.asm.w.f117652d), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                str2 = str3;
                                g0Var2 = g0Var3;
                                function15 = function16;
                                eVar3 = eVarC;
                            }
                            Function1<? super S, ? extends Object> function17 = function14;
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new c(s10, g0Var2, function15, eVar3, str2, function17, function4, i10, i11));
                                return;
                            }
                            return;
                        }
                        i12 |= n.c.f61245m;
                        function14 = function12;
                        if ((1572864 & i10) != 0) {
                        }
                        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        }
                        Function1<? super S, ? extends Object> function172 = function14;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i16 = i11 & 32;
                    if (i16 == 0) {
                    }
                    function14 = function12;
                    if ((1572864 & i10) != 0) {
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                    }
                    Function1<? super S, ? extends Object> function1722 = function14;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                eVar2 = eVar;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                i16 = i11 & 32;
                if (i16 == 0) {
                }
                function14 = function12;
                if ((1572864 & i10) != 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                Function1<? super S, ? extends Object> function17222 = function14;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            function13 = function1;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            eVar2 = eVar;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            i16 = i11 & 32;
            if (i16 == 0) {
            }
            function14 = function12;
            if ((1572864 & i10) != 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            Function1<? super S, ? extends Object> function172222 = function14;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function13 = function1;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        eVar2 = eVar;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        i16 = i11 & 32;
        if (i16 == 0) {
        }
        function14 = function12;
        if ((1572864 & i10) != 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        Function1<? super S, ? extends Object> function1722222 = function14;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    public static final l2 c(boolean z10, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, ? extends androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> function2) {
        return new m2(z10, function2);
    }

    public static l2 d(boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            function2 = h.f7247b;
        }
        return new m2(z10, function2);
    }

    @qd.l
    public static final f0 f(@qd.l n0 n0Var, @qd.l p0 p0Var) {
        return new f0(n0Var, p0Var, 0.0f, null, 12, null);
    }

    @Deprecated(message = "Infix fun EnterTransition.with(ExitTransition) has been renamed to togetherWith", replaceWith = @ReplaceWith(expression = "togetherWith(exit)", imports = {}))
    @qd.l
    @r0
    public static final f0 g(@qd.l n0 n0Var, @qd.l p0 p0Var) {
        return new f0(n0Var, p0Var, 0.0f, null, 12, null);
    }
}