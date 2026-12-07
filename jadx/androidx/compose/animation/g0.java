package androidx.compose.animation;

import androidx.compose.animation.core.b4;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.v4;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.i3;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import com.amap.api.services.core.AMapException;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Crossfade.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aZ\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aP\u0010\u000f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0088\u0001\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\t2&\u0010\f\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\f\u0010\u0018\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"T", "targetState", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "", "label", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/q;", "content", "b", "(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "c", "(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/animation/core/n3;", "Lkotlin/ParameterName;", "name", "", "contentKey", "a", "(Landroidx/compose/animation/core/n3;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "alpha", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,139:1\n1047#2,6:140\n1047#2,3:146\n1050#2,3:150\n1047#2,6:153\n1047#2,6:159\n1#3:149\n360#4,7:165\n35#5,5:172\n35#5,5:209\n70#6:177\n67#6,9:178\n77#6:217\n81#7,6:187\n88#7,6:202\n96#7:216\n391#8,9:193\n400#8:208\n401#8,2:214\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n*L\n101#1:140,6\n104#1:146,3\n104#1:150,3\n105#1:153,6\n110#1:159,6\n117#1:165,7\n124#1:172,5\n136#1:209,5\n135#1:177\n135#1:178,9\n135#1:217\n135#1:187,6\n135#1:202,6\n135#1:216\n135#1:193,9\n135#1:208\n135#1:214,2\n*E\n"})
public final class g0 {

    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f7130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f7132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f7133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<T, androidx.compose.runtime.h0, Integer, Unit> f7134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f7135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7136h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(T t10, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0<Float> z0Var, String str, Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7130b = t10;
            this.f7131c = g0Var;
            this.f7132d = z0Var;
            this.f7133e = str;
            this.f7134f = function3;
            this.f7135g = i10;
            this.f7136h = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g0.b(this.f7130b, this.f7131c, this.f7132d, this.f7133e, this.f7134f, h0Var, n6.a(this.f7135g | 1), this.f7136h);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f7137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f7139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<Object, androidx.compose.runtime.h0, Integer, Unit> f7140e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f7141f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f7142g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Object obj, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0<Float> z0Var, Function3<Object, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7137b = obj;
            this.f7138c = g0Var;
            this.f7139d = z0Var;
            this.f7140e = function3;
            this.f7141f = i10;
            this.f7142g = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g0.c(this.f7137b, this.f7138c, this.f7139d, this.f7140e, h0Var, n6.a(this.f7141f | 1), this.f7142g);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f7143b = new c(1);

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final T invoke(T t10) {
            return t10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7144b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n3<T> n3Var) {
            super(1);
            this.f7144b = n3Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t10) {
            return Boolean.valueOf(!Intrinsics.g(t10, this.f7144b.y()));
        }
    }

    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "e", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,139:1\n1972#2:140\n1970#2:141\n1859#2,7:142\n1866#2,3:162\n1861#2,19:165\n1047#3,3:149\n1050#3,3:159\n1047#3,6:184\n614#4,7:152\n70#5:190\n67#5,9:191\n77#5:225\n81#6,6:200\n88#6,6:215\n96#6:224\n391#7,9:206\n400#7,3:221\n85#8:226\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n*L\n127#1:140\n127#1:141\n127#1:142,7\n127#1:162,3\n127#1:165,19\n127#1:149,3\n127#1:159,3\n130#1:184,6\n127#1:152,7\n130#1:190\n130#1:191,9\n130#1:225\n130#1:200,6\n130#1:215,6\n130#1:224\n130#1:206,9\n130#1:221,3\n127#1:226\n*E\n"})
    static final class e extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f7146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ T f7147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<T, androidx.compose.runtime.h0, Integer, Unit> f7148e;

        /* JADX INFO: compiled from: Crossfade.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<j3, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d9<Float> f7149b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d9<Float> d9Var) {
                super(1);
                this.f7149b = d9Var;
            }

            public final void d(j3 j3Var) {
                j3Var.setAlpha(e.h(this.f7149b));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
                d(j3Var);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Crossfade.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "", "d", "(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
        static final class b<T> extends Lambda implements Function3<n3.b<T>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<Float> f7150b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.animation.core.z0<Float> z0Var) {
                super(3);
                this.f7150b = z0Var;
            }

            @androidx.compose.runtime.internal.k0(endOffset = 5818, key = 955869654, startOffset = 5801)
            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final androidx.compose.animation.core.z0<Float> d(n3.b<T> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
                h0Var.N(955869654);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(955869654, i10, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:126)");
                }
                androidx.compose.animation.core.z0<Float> z0Var = this.f7150b;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return z0Var;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
                return d((n3.b) obj, h0Var, num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$targetValue$1$1\n*L\n1#1,2188:1\n*E\n"})
        public static final class c<T> implements Function0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n3 f7151a;

            public c(n3 n3Var) {
                this.f7151a = n3Var;
            }

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return (T) this.f7151a.y();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$animationSpec$1$1\n*L\n1#1,2188:1\n*E\n"})
        public static final class d<T> implements Function0<n3.b<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n3 f7152a;

            public d(n3 n3Var) {
                this.f7152a = n3Var;
            }

            public final n3.b<T> d() {
                return this.f7152a.w();
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return this.f7152a.w();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(n3<T> n3Var, androidx.compose.animation.core.z0<Float> z0Var, T t10, Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(2);
            this.f7145b = n3Var;
            this.f7146c = z0Var;
            this.f7147d = t10;
            this.f7148e = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float h(d9<Float> d9Var) {
            return d9Var.getValue().floatValue();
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
        @androidx.compose.runtime.internal.k0(endOffset = 6015, key = -934471669, startOffset = 5720)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            Object objP;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-934471669, i10, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:125)");
            }
            n3<T> n3Var = this.f7145b;
            b bVar = new b(this.f7146c);
            T t10 = this.f7147d;
            b4 b4VarP = v4.P(FloatCompanionObject.f108300a);
            if (n3Var.E()) {
                h0Var.N(1666827533);
                h0Var.J();
                objP = n3Var.p();
            } else {
                h0Var.N(1666573488);
                boolean zM = h0Var.M(n3Var);
                objP = h0Var.r0();
                if (zM || objP == androidx.compose.runtime.h0.f30440a.a()) {
                    m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                    androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                    Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                    androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                    try {
                        Object objP2 = n3Var.p();
                        aVar.z(mVarG, mVarM, function1L);
                        h0Var.h0(objP2);
                        objP = objP2;
                    } catch (Throwable th) {
                        aVar.z(mVarG, mVarM, function1L);
                        throw th;
                    }
                }
                h0Var.J();
            }
            h0Var.N(1378811975);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f10 = Intrinsics.g(objP, t10) ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf = Float.valueOf(f10);
            boolean zM2 = h0Var.M(n3Var);
            Object objR0 = h0Var.r0();
            if (zM2 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = t8.e(new c(n3Var));
                h0Var.h0(objR0);
            }
            Object value = ((d9) objR0).getValue();
            h0Var.N(1378811975);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f11 = Intrinsics.g(value, t10) ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf2 = Float.valueOf(f11);
            boolean zM3 = h0Var.M(n3Var);
            Object objR02 = h0Var.r0();
            if (zM3 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = t8.e(new d(n3Var));
                h0Var.h0(objR02);
            }
            d9 d9VarB = y3.B(n3Var, fValueOf, fValueOf2, bVar.r(((d9) objR02).getValue(), h0Var, 0), b4VarP, "FloatAnimation", h0Var, 0);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            boolean zM4 = h0Var.M(d9VarB);
            Object objR03 = h0Var.r0();
            if (zM4 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new a(d9VarB);
                h0Var.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarC = i3.c(aVar2, (Function1) objR03);
            Function3<T, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f7148e;
            T t11 = this.f7147d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            h0.a(aVar3, h0Var, f1VarK, h0Var, z0VarU);
            q9.i(h0Var, Integer.valueOf(iHashCode), aVar3.c());
            q9.l(h0Var, aVar3.a());
            q9.o(h0Var, g0VarN, aVar3.g());
            function3.r(t11, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f7155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f7156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<T, androidx.compose.runtime.h0, Integer, Unit> f7157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f7158g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7159h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(n3<T> n3Var, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0<Float> z0Var, Function1<? super T, ? extends Object> function1, Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7153b = n3Var;
            this.f7154c = g0Var;
            this.f7155d = z0Var;
            this.f7156e = function1;
            this.f7157f = function3;
            this.f7158g = i10;
            this.f7159h = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g0.a(this.f7153b, this.f7154c, this.f7155d, this.f7156e, this.f7157f, h0Var, n6.a(this.f7158g | 1), this.f7159h);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    @androidx.compose.runtime.internal.k0(endOffset = 6150, key = -1877370462, startOffset = 4434)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @r0
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void a(@qd.l n3<T> n3Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m Function1<? super T, ? extends Object> function1, @qd.l Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.animation.core.z0<Float> z0Var2;
        int i13;
        Function1<? super T, ? extends Object> function12;
        androidx.compose.animation.core.z0<Float> z0Var3;
        Function1<? super T, ? extends Object> function13;
        o7 o7VarC0;
        Function1<? super T, ? extends Object> function14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1877370462);
        int i14 = (i10 & 6) == 0 ? (h0VarA0.M(n3Var) ? 4 : 2) | i10 : i10;
        int i15 = i11 & 1;
        if (i15 != 0) {
            i14 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i12 = i11 & 2;
            if (i12 == 0) {
                i14 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    z0Var2 = z0Var;
                    i14 |= h0VarA0.t0(z0Var2) ? 256 : 128;
                }
                i13 = i11 & 4;
                if (i13 == 0) {
                    if ((i10 & 3072) == 0) {
                        function12 = function1;
                        i14 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) == 0) {
                        i14 |= h0VarA0.t0(function3) ? 16384 : 8192;
                    }
                    if (h0VarA0.r((i14 & 9363) == 9362, i14 & 1)) {
                        h0VarA0.E();
                        z0Var3 = z0Var2;
                        function13 = function12;
                    } else {
                        if (i15 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        androidx.compose.animation.core.z0<Float> z0VarT = i12 != 0 ? androidx.compose.animation.core.o.t(0, 0, null, 7, null) : z0Var2;
                        if (i13 != 0) {
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = c.f7143b;
                                h0VarA0.h0(objR0);
                            }
                            function14 = (Function1) objR0;
                        } else {
                            function14 = function12;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1877370462, i14, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                        }
                        Object objR02 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        Object obj = objR02;
                        if (objR02 == aVar.a()) {
                            SnapshotStateList snapshotStateList = new SnapshotStateList();
                            snapshotStateList.add(n3Var.p());
                            h0VarA0.h0(snapshotStateList);
                            obj = snapshotStateList;
                        }
                        SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
                        Object objR03 = h0VarA0.r0();
                        if (objR03 == aVar.a()) {
                            objR03 = androidx.collection.i3.u();
                            h0VarA0.h0(objR03);
                        }
                        androidx.collection.r2 r2Var = (androidx.collection.r2) objR03;
                        if (Intrinsics.g(n3Var.p(), n3Var.y())) {
                            h0VarA0.N(321145192);
                            if (snapshotStateList2.m() == 1 && Intrinsics.g(snapshotStateList2.get(0), n3Var.y())) {
                                h0VarA0.N(321469824);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(321279546);
                                boolean z10 = (i14 & 14) == 4;
                                Object objR04 = h0VarA0.r0();
                                if (z10 || objR04 == aVar.a()) {
                                    objR04 = new d(n3Var);
                                    h0VarA0.h0(objR04);
                                }
                                CollectionsKt.N0(snapshotStateList2, (Function1) objR04);
                                r2Var.K();
                                h0VarA0.J();
                            }
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(321475776);
                            h0VarA0.J();
                        }
                        if (r2Var.f(n3Var.y())) {
                            h0VarA0.N(322279296);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(321536443);
                            ListIterator listIterator = snapshotStateList2.listIterator();
                            int i16 = 0;
                            while (true) {
                                androidx.compose.runtime.snapshots.w0 w0Var = (androidx.compose.runtime.snapshots.w0) listIterator;
                                if (!w0Var.hasNext()) {
                                    i16 = -1;
                                    break;
                                } else if (Intrinsics.g(function14.invoke((Object) w0Var.next()), function14.invoke((Object) n3Var.y()))) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            if (i16 == -1) {
                                snapshotStateList2.add(n3Var.y());
                            } else {
                                snapshotStateList2.set(i16, n3Var.y());
                            }
                            r2Var.K();
                            int iM = snapshotStateList2.m();
                            for (int i17 = 0; i17 < iM; i17++) {
                                Object obj2 = snapshotStateList2.get(i17);
                                r2Var.q0(obj2, androidx.compose.runtime.internal.a0.e(-934471669, true, new e(n3Var, z0VarT, obj2, function3), h0VarA0, 54));
                            }
                            h0VarA0.J();
                        }
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var2);
                        g.a aVar2 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                        h0.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        q9.i(h0VarA0, Integer.valueOf(iHashCode), aVar2.c());
                        q9.l(h0VarA0, aVar2.a());
                        q9.o(h0VarA0, g0VarN, aVar2.g());
                        h0VarA0.N(-1312707512);
                        int iM2 = snapshotStateList2.m();
                        for (int i18 = 0; i18 < iM2; i18++) {
                            Object obj3 = snapshotStateList2.get(i18);
                            h0VarA0.v0(1171574969, function14.invoke(obj3));
                            Function2 function2 = (Function2) r2Var.p(obj3);
                            if (function2 == null) {
                                h0VarA0.N(1959122128);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(1171576145);
                                function2.invoke(h0VarA0, 0);
                                h0VarA0.J();
                            }
                            h0VarA0.E0();
                        }
                        h0VarA0.J();
                        h0VarA0.y();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z0Var3 = z0VarT;
                        function13 = function14;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new f(n3Var, g0Var2, z0Var3, function13, function3, i10, i11));
                        return;
                    }
                    return;
                }
                i14 |= 3072;
                function12 = function1;
                if ((i10 & 24576) == 0) {
                }
                if (h0VarA0.r((i14 & 9363) == 9362, i14 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z0Var2 = z0Var;
            i13 = i11 & 4;
            if (i13 == 0) {
            }
            function12 = function1;
            if ((i10 & 24576) == 0) {
            }
            if (h0VarA0.r((i14 & 9363) == 9362, i14 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i12 = i11 & 2;
        if (i12 == 0) {
        }
        z0Var2 = z0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function12 = function1;
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i14 & 9363) == 9362, i14 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 2534, key = -513216493, startOffset = AMapException.C3)
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void b(T t10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m String str, @qd.l Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.animation.core.z0<Float> z0Var2;
        int i14;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.animation.core.z0<Float> z0Var3;
        String str2;
        o7 o7VarC0;
        int i15;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-513216493);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(t10) : h0VarA0.t0(t10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    z0Var2 = z0Var;
                    i12 |= h0VarA0.t0(z0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        i12 |= h0VarA0.M(str) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 16384 : 8192;
                    }
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z0Var3 = z0Var2;
                        str2 = str;
                    } else {
                        if (i16 != 0) {
                            g0Var4 = androidx.compose.ui.g0.O;
                            i15 = i14;
                        } else {
                            i15 = i14;
                            g0Var4 = g0Var2;
                        }
                        androidx.compose.animation.core.z0<Float> z0VarT = i13 != 0 ? androidx.compose.animation.core.o.t(0, 0, null, 7, null) : z0Var2;
                        String str3 = i15 != 0 ? "Crossfade" : str;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-513216493, i12, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                        }
                        a(y3.I(t10, str3, h0VarA0, (i12 & 14) | ((i12 >> 6) & org.objectweb.asm.w.Y1), 0), g0Var4, z0VarT, null, function3, h0VarA0, i12 & 58352, 4);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        str2 = str3;
                        g0Var3 = g0Var4;
                        z0Var3 = z0VarT;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new a(t10, g0Var3, z0Var3, str2, function3, i10, i11));
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                if ((i10 & 24576) == 0) {
                }
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z0Var2 = z0Var;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z0Var2 = z0Var;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Crossfade API now has a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 2988, key = -160948176, startOffset = 2694)
    @androidx.compose.runtime.q
    public static final /* synthetic */ void c(Object obj, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        Function3 function32;
        androidx.compose.animation.core.z0 z0Var2;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-160948176);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(obj) : h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(z0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var3 = g0Var;
            if (i14 != 0) {
                z0Var = androidx.compose.animation.core.o.t(0, 0, null, 7, null);
            }
            androidx.compose.animation.core.z0 z0Var3 = z0Var;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-160948176, i12, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:68)");
            }
            a(y3.I(obj, null, h0VarA0, i12 & 14, 2), g0Var3, z0Var3, null, function3, h0VarA0, (i12 & 1008) | ((i12 << 3) & 57344), 4);
            function32 = function3;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var2 = g0Var3;
            z0Var2 = z0Var3;
        } else {
            function32 = function3;
            h0VarA0.E();
            z0Var2 = z0Var;
            g0Var2 = g0Var;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(obj, g0Var2, z0Var2, function32, i10, i11));
        }
    }
}