package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.f1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.a0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.vector.r;
import androidx.compose.ui.graphics.vector.x;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.o1;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0093\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2@\u0010\u0011\u001a<\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u0007\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u0007\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u009d\u0001\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152@\u0010\u0011\u001a<\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u0007\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u0007\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010!\u001a\u00020\u000e*\u00020\u001d2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0\u001e¢\u0006\u0002\b\u001fH\u0082\b¢\u0006\u0004\b!\u0010\"\u001a#\u0010%\u001a\u00020$*\u00020#2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u001a'\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,\u001aA\u0010/\u001a\u00020\u0012*\u00020\u00122\u0006\u0010'\u001a\u00020$2\u0006\u0010-\u001a\u00020$2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b/\u00100\u001a'\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u00192\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106\u001a\u001b\u00109\u001a\u000203*\u0002032\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:\u001a-\u0010?\u001a\u00020\u000e2\u0006\u0010;\u001a\u0002072\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=0<H\u0007¢\u0006\u0004\b?\u0010@\"\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010A¨\u0006C"}, d2 = {"Landroidx/compose/ui/unit/i;", "defaultWidth", "defaultHeight", "", "viewportWidth", "viewportHeight", "", "name", "Landroidx/compose/ui/graphics/h2;", "tintColor", "Landroidx/compose/ui/graphics/n1;", "tintBlendMode", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/graphics/vector/o;", "content", "Landroidx/compose/ui/graphics/vector/u;", "k", "(FFFFLjava/lang/String;JILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;", "", "autoMirror", "l", "(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/graphics/vector/u;", "Landroidx/compose/ui/graphics/vector/d;", "image", "j", "(Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/u;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "Lo0/n;", "h", "(Landroidx/compose/ui/unit/e;FF)J", "defaultSize", "i", "(JFF)J", "Landroidx/compose/ui/graphics/i2;", "d", "(JI)Landroidx/compose/ui/graphics/i2;", "viewportSize", "intrinsicColorFilter", "b", "(Landroidx/compose/ui/graphics/vector/u;JJLjava/lang/String;Landroidx/compose/ui/graphics/i2;Z)Landroidx/compose/ui/graphics/vector/u;", "density", "imageVector", "Landroidx/compose/ui/graphics/vector/c;", "root", "f", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/ui/graphics/vector/c;)Landroidx/compose/ui/graphics/vector/u;", "Landroidx/compose/ui/graphics/vector/r;", "currentGroup", "e", "(Landroidx/compose/ui/graphics/vector/c;Landroidx/compose/ui/graphics/vector/r;)Landroidx/compose/ui/graphics/vector/c;", "group", "", "Landroidx/compose/ui/graphics/vector/q;", "configs", "a", "(Landroidx/compose/ui/graphics/vector/r;Ljava/util/Map;Landroidx/compose/runtime/h0;II)V", "Ljava/lang/String;", "RootGroupName", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,469:1\n75#2:470\n75#2:495\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,3:499\n1050#3,3:503\n53#4,3:496\n53#4,3:527\n60#4:531\n70#4:534\n53#4,3:537\n1#5:502\n167#6,6:506\n249#6,14:512\n33#7:526\n33#7:536\n57#8:530\n61#8:533\n23#9:532\n23#9:535\n635#10:540\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n*L\n131#1:470\n171#1:495\n135#1:471,6\n136#1:477,6\n147#1:483,6\n159#1:489,6\n173#1:499,3\n173#1:503,3\n172#1:496,3\n312#1:527,3\n320#1:531\n321#1:534\n319#1:537,3\n257#1:506,6\n257#1:512,14\n312#1:526\n319#1:536\n320#1:530\n321#1:533\n320#1:532\n321#1:535\n329#1:540\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f33385a = "VectorRootGroup";

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f33386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<String, q> f33387c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(t tVar, Map<String, ? extends q> map) {
            super(2);
            this.f33386b = tVar;
            this.f33387c = map;
        }

        @k0(endOffset = 18538, key = 1450046638, startOffset = 18450)
        @androidx.compose.runtime.q
        @y(applier = "androidx.compose.ui.graphics.vector.VectorComposable")
        public final void d(h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(1450046638, i10, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup.<anonymous> (VectorPainter.kt:463)");
            }
            v.a((r) this.f33386b, this.f33387c, h0Var, 0, 0);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f33388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<String, q> f33389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f33390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f33391e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(r rVar, Map<String, ? extends q> map, int i10, int i11) {
            super(2);
            this.f33388b = rVar;
            this.f33389c = map;
            this.f33390d = i10;
            this.f33391e = i11;
        }

        public final void d(h0 h0Var, int i10) {
            v.a(this.f33388b, this.f33389c, h0Var, n6.a(this.f33390d | 1), this.f33391e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/graphics/vector/v$c", "Landroidx/compose/ui/graphics/vector/q;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements q {
        c() {
        }
    }

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/graphics/vector/v$d", "Landroidx/compose/ui/graphics/vector/q;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements q {
        d() {
        }
    }

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt$rememberVectorPainter$2$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,469:1\n68#2,5:470\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt$rememberVectorPainter$2$1$1\n*L\n159#1:470,5\n*E\n"})
    static final class e extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l0 f33392b;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt$rememberVectorPainter$2$1$1\n*L\n1#1,629:1\n159#2:630\n*E\n"})
        public static final class a implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l0 f33393a;

            public a(l0 l0Var) {
                this.f33393a = l0Var;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f33393a.dispose();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(l0 l0Var) {
            super(1);
            this.f33392b = l0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            return new a(this.f33392b);
        }
    }

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt$rememberVectorPainter$2$composition$1$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,469:1\n57#2:470\n61#2:473\n60#3:471\n70#3:474\n23#4:472\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt$rememberVectorPainter$2$composition$1$1\n*L\n155#1:470\n155#1:473\n155#1:471\n155#1:474\n155#1:472\n*E\n"})
    static final class f extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function4<Float, Float, h0, Integer, Unit> f33394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33395c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function4<? super Float, ? super Float, ? super h0, ? super Integer, Unit> function4, long j10) {
            super(2);
            this.f33394b = function4;
            this.f33395c = j10;
        }

        @k0(endOffset = 6902, key = 1749374910, startOffset = 6858)
        @androidx.compose.runtime.q
        public final void d(h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(1749374910, i10, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter.<anonymous>.<anonymous>.<anonymous> (VectorPainter.kt:154)");
            }
            this.f33394b.H(Float.valueOf(Float.intBitsToFloat((int) (this.f33395c >> 32))), Float.valueOf(Float.intBitsToFloat((int) (this.f33395c & 4294967295L))), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @k0(endOffset = 18556, key = -446179233, startOffset = 15901)
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.graphics.vector.VectorComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@qd.l r rVar, @qd.m Map<String, ? extends q> map, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        Map<String, ? extends q> map2;
        o7 o7VarC0;
        Map<String, ? extends q> map3;
        h0 h0VarA0 = h0Var.a0(-446179233);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(rVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                map2 = map;
                i12 |= h0VarA0.t0(map2) ? 32 : 16;
            }
            if (h0VarA0.r((i12 & 19) == 18, i12 & 1)) {
                h0VarA0.E();
            } else {
                Map<String, ? extends q> mapZ = i13 != 0 ? MapsKt.z() : map2;
                if (j0.G()) {
                    j0.Q(-446179233, i12, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:423)");
                }
                rVar.getClass();
                r.a aVar = new r.a(rVar);
                while (aVar.hasNext()) {
                    t tVarB = aVar.next();
                    if (tVarB instanceof w) {
                        h0VarA0.N(798455915);
                        w wVar = (w) tVarB;
                        q cVar = mapZ.get(wVar.e());
                        if (cVar == null) {
                            cVar = new c();
                        }
                        h0 h0Var2 = h0VarA0;
                        p.b((List) cVar.b(x.c.f33416b, wVar.i()), wVar.j(), wVar.e(), (x1) cVar.b(x.a.f33412b, wVar.b()), ((Number) cVar.b(x.b.f33414b, Float.valueOf(wVar.c()))).floatValue(), (x1) cVar.b(x.i.f33428b, wVar.l()), ((Number) cVar.b(x.j.f33430b, Float.valueOf(wVar.m()))).floatValue(), ((Number) cVar.b(x.k.f33432b, Float.valueOf(wVar.s()))).floatValue(), wVar.n(), wVar.o(), wVar.q(), ((Number) cVar.b(x.p.f33442b, Float.valueOf(wVar.x()))).floatValue(), ((Number) cVar.b(x.n.f33438b, Float.valueOf(wVar.t()))).floatValue(), ((Number) cVar.b(x.o.f33440b, Float.valueOf(wVar.w()))).floatValue(), h0Var2, 0, 0, 0);
                        h0VarA0 = h0Var2;
                        h0VarA0.J();
                        mapZ = mapZ;
                        aVar = aVar;
                    } else {
                        r.a aVar2 = aVar;
                        Map<String, ? extends q> map4 = mapZ;
                        if (tVarB instanceof r) {
                            h0VarA0.N(799870476);
                            r rVar2 = (r) tVarB;
                            q dVar = map4.get(rVar2.i());
                            if (dVar == null) {
                                dVar = new d();
                            }
                            map3 = map4;
                            p.a(rVar2.i(), ((Number) dVar.b(x.f.f33422b, Float.valueOf(rVar2.m()))).floatValue(), ((Number) dVar.b(x.d.f33418b, Float.valueOf(rVar2.j()))).floatValue(), ((Number) dVar.b(x.e.f33420b, Float.valueOf(rVar2.l()))).floatValue(), ((Number) dVar.b(x.g.f33424b, Float.valueOf(rVar2.n()))).floatValue(), ((Number) dVar.b(x.h.f33426b, Float.valueOf(rVar2.o()))).floatValue(), ((Number) dVar.b(x.l.f33434b, Float.valueOf(rVar2.s()))).floatValue(), ((Number) dVar.b(x.m.f33436b, Float.valueOf(rVar2.t()))).floatValue(), (List) dVar.b(x.c.f33416b, rVar2.e()), a0.e(1450046638, true, new a(tVarB, map4), h0VarA0, 54), h0VarA0, 805306368, 0);
                            h0VarA0.J();
                        } else {
                            map3 = map4;
                            h0VarA0.N(800876643);
                            h0VarA0.J();
                        }
                        aVar = aVar2;
                        mapZ = map3;
                    }
                }
                Map<String, ? extends q> map5 = mapZ;
                if (j0.G()) {
                    j0.P();
                }
                map2 = map5;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new b(rVar, map2, i10, i11));
                return;
            }
            return;
        }
        i12 |= 48;
        map2 = map;
        if (h0VarA0.r((i12 & 19) == 18, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    public static final u b(@qd.l u uVar, long j10, long j11, @qd.l String str, @qd.m i2 i2Var, boolean z10) {
        uVar.D(j10);
        uVar.y(z10);
        uVar.B(i2Var);
        uVar.E(j11);
        uVar.C(str);
        return uVar;
    }

    public static /* synthetic */ u c(u uVar, long j10, long j11, String str, i2 i2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "VectorRootGroup";
        }
        b(uVar, j10, j11, str, i2Var, (i10 & 16) != 0 ? false : z10);
        return uVar;
    }

    private static final i2 d(long j10, int i10) {
        if (j10 != 16) {
            return i2.f32542b.c(j10, i10);
        }
        return null;
    }

    @qd.l
    public static final androidx.compose.ui.graphics.vector.c e(@qd.l androidx.compose.ui.graphics.vector.c cVar, @qd.l r rVar) {
        int iQ = rVar.q();
        for (int i10 = 0; i10 < iQ; i10++) {
            t tVarC = rVar.c(i10);
            if (tVarC instanceof w) {
                g gVar = new g();
                w wVar = (w) tVarC;
                gVar.x(wVar.i());
                gVar.y(wVar.j());
                gVar.w(wVar.e());
                gVar.u(wVar.b());
                gVar.v(wVar.c());
                gVar.z(wVar.l());
                gVar.A(wVar.m());
                gVar.E(wVar.s());
                gVar.B(wVar.n());
                gVar.C(wVar.o());
                gVar.D(wVar.q());
                gVar.H(wVar.x());
                gVar.F(wVar.t());
                gVar.G(wVar.w());
                cVar.r(i10, gVar);
            } else if (tVarC instanceof r) {
                androidx.compose.ui.graphics.vector.c cVar2 = new androidx.compose.ui.graphics.vector.c();
                r rVar2 = (r) tVarC;
                cVar2.A(rVar2.i());
                cVar2.D(rVar2.m());
                cVar2.E(rVar2.n());
                cVar2.F(rVar2.o());
                cVar2.G(rVar2.s());
                cVar2.H(rVar2.t());
                cVar2.B(rVar2.j());
                cVar2.C(rVar2.l());
                cVar2.z(rVar2.e());
                e(cVar2, rVar2);
                cVar.r(i10, cVar2);
            }
        }
        return cVar;
    }

    @qd.l
    public static final u f(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.graphics.vector.d dVar, @qd.l androidx.compose.ui.graphics.vector.c cVar) {
        long jH = h(eVar, dVar.f(), dVar.e());
        long jI = i(jH, dVar.m(), dVar.l());
        u uVar = new u(cVar);
        b(uVar, jH, jI, dVar.h(), d(dVar.k(), dVar.j()), dVar.d());
        return uVar;
    }

    private static final void g(androidx.compose.ui.graphics.drawscope.f fVar, Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(-1.0f, 1.0f, jD0);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    private static final long h(androidx.compose.ui.unit.e eVar, float f10, float f11) {
        float fVa = eVar.va(f10);
        float fVa2 = eVar.va(f11);
        return (((long) Float.floatToRawIntBits(fVa)) << 32) | (((long) Float.floatToRawIntBits(fVa2)) & 4294967295L);
    }

    private static final long i(long j10, float f10, float f11) {
        if (Float.isNaN(f10)) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if (Float.isNaN(f11)) {
            f11 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    @k0(endOffset = 7708, key = 1413834416, startOffset = 7340)
    @qd.l
    @androidx.compose.runtime.q
    public static final u j(@qd.l androidx.compose.ui.graphics.vector.d dVar, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1413834416, i10, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:169)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(o1.m());
        float fG = dVar.g();
        boolean zU = h0Var.U((((long) Float.floatToRawIntBits(eVar.a())) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
        Object objR0 = h0Var.r0();
        if (zU || objR0 == h0.f30440a.a()) {
            androidx.compose.ui.graphics.vector.c cVar = new androidx.compose.ui.graphics.vector.c();
            e(cVar, dVar.i());
            Unit unit = Unit.f107790a;
            objR0 = f(eVar, dVar, cVar);
            h0Var.h0(objR0);
        }
        u uVar = (u) objR0;
        if (j0.G()) {
            j0.P();
        }
        return uVar;
    }

    @androidx.compose.runtime.s(index = -1)
    @k0(endOffset = 4014, key = 411310745, startOffset = 3412)
    @qd.l
    @Deprecated(message = "Replace rememberVectorPainter graphicsLayer that consumes the auto mirror flag", replaceWith = @ReplaceWith(expression = "rememberVectorPainter(defaultWidth, defaultHeight, viewportWidth, viewportHeight, name, tintColor, tintBlendMode, false, content)", imports = {"androidx.compose.ui.graphics.vector"}))
    @androidx.compose.runtime.q
    public static final u k(float f10, float f11, float f12, float f13, @qd.m String str, long j10, int i10, @qd.l Function4<? super Float, ? super Float, ? super h0, ? super Integer, Unit> function4, @qd.m h0 h0Var, int i11, int i12) {
        long j11;
        int i13;
        float f14 = (i12 & 4) != 0 ? Float.NaN : f12;
        float f15 = (i12 & 8) != 0 ? Float.NaN : f13;
        String str2 = (i12 & 16) != 0 ? "VectorRootGroup" : str;
        if ((i12 & 32) != 0) {
            h2.f32494b.getClass();
            j11 = h2.f32507o;
        } else {
            j11 = j10;
        }
        if ((i12 & 64) != 0) {
            n1.f32781b.getClass();
            i13 = n1.f32787h;
        } else {
            i13 = i10;
        }
        if (j0.G()) {
            j0.Q(411310745, i11, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:85)");
        }
        u uVarL = l(f10, f11, f14, f15, str2, j11, i13, false, function4, h0Var, (i11 & 14) | 12582912 | (i11 & org.objectweb.asm.w.Y1) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | ((i11 << 3) & 234881024), 0);
        if (j0.G()) {
            j0.P();
        }
        return uVarL;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    @androidx.compose.runtime.s(index = -1)
    @k0(endOffset = 7075, key = 1685735925, startOffset = 5260)
    @qd.l
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final u l(float f10, float f11, float f12, float f13, @qd.m String str, long j10, int i10, boolean z10, @qd.l Function4<? super Float, ? super Float, ? super h0, ? super Integer, Unit> function4, @qd.m h0 h0Var, int i11, int i12) {
        long j11;
        int i13;
        Object obj;
        float f14 = (i12 & 4) != 0 ? Float.NaN : f12;
        float f15 = (i12 & 8) == 0 ? f13 : Float.NaN;
        String str2 = (i12 & 16) != 0 ? "VectorRootGroup" : str;
        if ((i12 & 32) != 0) {
            h2.f32494b.getClass();
            j11 = h2.f32507o;
        } else {
            j11 = j10;
        }
        if ((i12 & 64) != 0) {
            n1.f32781b.getClass();
            i13 = n1.f32787h;
        } else {
            i13 = i10;
        }
        boolean z11 = (i12 & 128) != 0 ? false : z10;
        if (j0.G()) {
            j0.Q(1685735925, i11, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:129)");
        }
        long jH = h((androidx.compose.ui.unit.e) h0Var.f0(o1.m()), f10, f11);
        long jI = i(jH, f14, f15);
        boolean z12 = z11;
        boolean z13 = ((((3670016 & i11) ^ 1572864) > 1048576 && h0Var.T(i13)) || (i11 & 1572864) == 1048576) | ((((458752 & i11) ^ n.c.f61245m) > 131072 && h0Var.U(j11)) || (i11 & n.c.f61245m) == 131072);
        Object objR0 = h0Var.r0();
        if (z13 || objR0 == h0.f30440a.a()) {
            objR0 = d(j11, i13);
            h0Var.h0(objR0);
        }
        i2 i2Var = (i2) objR0;
        h0Var.N(789579543);
        Object objR02 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR02 == aVar.a()) {
            objR02 = new u(null, 1, false ? 1 : 0);
            h0Var.h0(objR02);
        }
        u uVar = (u) objR02;
        b(uVar, jH, jI, str2, i2Var, z12);
        m0 m0VarY = androidx.compose.runtime.a0.y(h0Var, 0);
        boolean z14 = ((((234881024 & i11) ^ 100663296) > 67108864 && h0Var.M(function4)) || (i11 & 100663296) == 67108864) | ((((i11 & 896) ^ i5.R0) > 256 && h0Var.R(f14)) || (i11 & i5.R0) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && h0Var.R(f15)) || (i11 & 3072) == 2048);
        Object objR03 = h0Var.r0();
        if (!z14) {
            obj = objR03;
            if (objR03 == aVar.a()) {
                l0 l0VarP = uVar.p();
                l0 p0Var = (l0VarP == null || l0VarP.isDisposed()) ? new p0(m0VarY, new m(uVar.v().n())) : l0VarP;
                p0Var.c(new z(1749374910, true, new f(function4, jI)));
                h0Var.h0(p0Var);
                obj = p0Var;
            }
        }
        l0 l0Var = (l0) obj;
        uVar.z(l0Var);
        boolean zT0 = h0Var.t0(l0Var);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == aVar.a()) {
            objR04 = new e(l0Var);
            h0Var.h0(objR04);
        }
        y1.d(uVar, (Function1) objR04, h0Var, 0);
        h0Var.J();
        if (j0.G()) {
            j0.P();
        }
        return uVar;
    }
}