package androidx.constraintlayout.compose;

import android.R;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.v3;
import androidx.compose.material3.ob;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.v4;
import androidx.constraintlayout.core.state.b;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.e;
import androidx.media3.exoplayer.i5;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J&\u0010&\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'J3\u0010,\u001a\u00020+2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0(j\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"`)H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\"2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\"H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010:J>\u0010D\u001a\u00020C2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?2\u0006\u0010B\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0018H\u0000¢\u0006\u0004\bF\u0010:J\u001a\u0010G\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u0018*\u00020I2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0018H\u0016¢\u0006\u0004\bL\u0010:J\u001b\u0010P\u001a\u00020\u0018*\u00020M2\u0006\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020\u0018*\u00020R2\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0018H\u0007¢\u0006\u0004\bU\u0010VJ\u0015\u0010W\u001a\u00020\u00182\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010YR$\u0010_\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bL\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u00108R\u001a\u0010d\u001a\u00020`8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u0010a\u001a\u0004\bb\u0010cR&\u0010j\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020f0e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b7\u0010g\u001a\u0004\bh\u0010iR&\u0010k\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010gR&\u0010n\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020l0e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b9\u0010g\u001a\u0004\bm\u0010iR\u001a\u0010s\u001a\u00020o8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010p\u001a\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010tR\u0014\u0010v\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010tR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00020}0|j\b\u0012\u0004\u0012\u00020}`~8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u007fR\u0014\u0010\u0083\u0001\u001a\u00020\t8F¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0014\u0010\u0085\u0001\u001a\u00020\t8F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0082\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0086\u0001"}, d2 = {"Landroidx/constraintlayout/compose/r1;", "Landroidx/constraintlayout/core/widgets/analyzer/b$b;", "Landroidx/constraintlayout/compose/l0;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/constraintlayout/core/widgets/e$b;", "dimensionBehaviour", "", "dimension", "matchConstraintDefaultDimension", "measureStrategy", "", "otherDimensionResolved", "currentDimensionResolved", "rootMaxConstraint", "", "outConstraints", "w", "(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z", "", "Landroidx/constraintlayout/core/widgets/analyzer/b$a;", "measure", "", "g", "([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V", "Landroidx/constraintlayout/core/widgets/e;", "constraintWidget", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/collection/k0;", "v", "(Landroidx/constraintlayout/core/widgets/e;J)J", "", "str", "Landroidx/compose/ui/graphics/h2;", "defaultColor", "k", "(Ljava/lang/String;J)J", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Landroidx/compose/ui/text/v4;", "u", "(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;", "startX", "startY", "args", "a", "(IILjava/lang/String;)Ljava/lang/String;", "c", "(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V", "Landroidx/constraintlayout/compose/o1;", "layoutReceiver", "d", "(Landroidx/constraintlayout/compose/o1;)V", "f", "()V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/constraintlayout/compose/a0;", "constraintSet", "", "Landroidx/compose/ui/layout/e1;", "measurables", "optimizationLevel", "Landroidx/compose/ui/unit/v;", "z", "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;I)J", "A", "e", "(J)V", "Landroidx/compose/ui/layout/t2$a;", "y", "(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;)V", "b", "Landroidx/compose/foundation/layout/h0;", "", "forcedScaleFactor", "i", "(Landroidx/compose/foundation/layout/h0;FLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/drawscope/f;", "j", "(Landroidx/compose/ui/graphics/drawscope/f;F)V", "h", "(Landroidx/compose/runtime/h0;I)V", "x", "(Landroidx/constraintlayout/compose/a0;)V", "Ljava/lang/String;", "computedLayoutResult", "Landroidx/constraintlayout/compose/o1;", "q", "()Landroidx/constraintlayout/compose/o1;", "C", "layoutInformationReceiver", "Landroidx/constraintlayout/core/widgets/f;", "Landroidx/constraintlayout/core/widgets/f;", "s", "()Landroidx/constraintlayout/core/widgets/f;", "root", "", "Landroidx/compose/ui/layout/t2;", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "placeables", "lastMeasures", "Landroidx/constraintlayout/core/state/v;", "n", "frameCache", "Landroidx/constraintlayout/compose/x2;", "Landroidx/constraintlayout/compose/x2;", "t", "()Landroidx/constraintlayout/compose/x2;", "state", "[I", "widthConstraintsHolder", "heightConstraintsHolder", "F", "m", "()F", "B", "(F)V", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/core/state/b$a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "designElements", "p", "()I", "layoutCurrentWidth", "o", "layoutCurrentHeight", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@Deprecated(message = "Replace with Measurer2 instead for proper Measure/Layout handling.", replaceWith = @ReplaceWith(expression = "Measurer2", imports = {}))
@PublishedApi
@SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2303:1\n1#2:2304\n361#3,7:2305\n33#4,6:2312\n33#4,4:2318\n38#4:2324\n33#4,4:2331\n38#4:2377\n288#5,2:2322\n1225#6,6:2325\n149#7:2335\n149#7:2372\n71#8:2336\n68#8,6:2337\n74#8:2371\n78#8:2376\n79#9,6:2343\n86#9,4:2358\n90#9,2:2368\n94#9:2375\n368#10,9:2349\n377#10:2370\n378#10,2:2373\n4034#11,6:2362\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n*L\n1752#1:2305,7\n1989#1:2312,6\n1996#1:2318,4\n1996#1:2324\n2129#1:2331,4\n2129#1:2377\n2000#1:2322,2\n2078#1:2325,6\n2145#1:2335\n2156#1:2372\n2154#1:2336\n2154#1:2337,6\n2154#1:2371\n2154#1:2376\n2154#1:2343,6\n2154#1:2358,4\n2154#1:2368,2\n2154#1:2375\n2154#1:2349,9\n2154#1:2370\n2154#1:2373,2\n2154#1:2362,6\n*E\n"})
public class r1 implements b.InterfaceC0316b, l0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f38293l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private String f38294a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private o1 f38295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.widgets.f f38296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f38297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer[]> f38298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<androidx.compose.ui.layout.e1, androidx.constraintlayout.core.state.v> f38299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final x2 f38300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final int[] f38301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final int[] f38302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private ArrayList<b.a> f38304k;

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38305a;

        static {
            int[] iArr = new int[e.b.values().length];
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.b.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38305a = iArr;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f38306b = new b(1);

        b() {
            super(1);
        }

        public final void d(String str) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f38308c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10) {
            super(2);
            this.f38308c = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            r1.this.h(h0Var, n6.a(this.f38308c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f38310c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(float f10) {
            super(1);
            this.f38310c = f10;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            r1.this.j(fVar, this.f38310c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class e extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.h0 f38312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f38313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f38314e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.foundation.layout.h0 h0Var, float f10, int i10) {
            super(2);
            this.f38312c = h0Var;
            this.f38313d = f10;
            this.f38314e = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            r1.this.i(this.f38312c, this.f38313d, h0Var, n6.a(this.f38314e | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    public r1(@qd.l androidx.compose.ui.unit.e eVar) {
        androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f(0, 0);
        fVar.V2(this);
        this.f38296c = fVar;
        this.f38297d = new LinkedHashMap();
        this.f38298e = new LinkedHashMap();
        this.f38299f = new LinkedHashMap();
        this.f38300g = new x2(eVar);
        this.f38301h = new int[2];
        this.f38302i = new int[2];
        this.f38303j = Float.NaN;
        this.f38304k = new ArrayList<>();
    }

    private final void g(Integer[] numArr, b.a aVar) {
        numArr[0] = Integer.valueOf(aVar.f39850e);
        numArr[1] = Integer.valueOf(aVar.f39851f);
        numArr[2] = Integer.valueOf(aVar.f39852g);
    }

    private final long k(String str, long j10) {
        if (str != null && StringsKt.A5(str, MqttTopicFilter.MULTI_LEVEL_WILDCARD, false, 2, null)) {
            String strSubstring = str.substring(1);
            Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (strSubstring.length() == 6) {
                strSubstring = "FF".concat(strSubstring);
            }
            try {
                return androidx.compose.ui.graphics.j2.b((int) Long.parseLong(strSubstring, 16));
            } catch (Exception unused) {
            }
        }
        return j10;
    }

    static long l(r1 r1Var, String str, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getColor-wrIjXm8");
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.a();
        }
        return r1Var.k(str, j10);
    }

    private final v4 u(HashMap<String, String> map) {
        String str = map.get("size");
        androidx.compose.ui.unit.a0.f37194b.getClass();
        long jB = androidx.compose.ui.unit.a0.b();
        if (str != null) {
            jB = androidx.compose.ui.unit.b0.v(4294967296L, Float.parseFloat(str));
        }
        return new v4(l(this, map.get("color"), 0L, 2, null), jB, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777212, (DefaultConstructorMarker) null);
    }

    private final long v(androidx.constraintlayout.core.widgets.e eVar, long j10) {
        Object objW = eVar.w();
        int i10 = 0;
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.n)) {
            if (!(objW instanceof androidx.compose.ui.layout.e1)) {
                return androidx.collection.k0.d(0, 0);
            }
            androidx.compose.ui.layout.t2 t2VarZ0 = ((androidx.compose.ui.layout.e1) objW).Z0(j10);
            this.f38297d.put((androidx.compose.ui.layout.e1) objW, t2VarZ0);
            return androidx.collection.k0.d(t2VarZ0.w1(), t2VarZ0.t1());
        }
        int i11 = androidx.compose.ui.unit.c.n(j10) ? 1073741824 : androidx.compose.ui.unit.c.j(j10) ? Integer.MIN_VALUE : 0;
        if (androidx.compose.ui.unit.c.l(j10)) {
            i10 = 1073741824;
        } else if (androidx.compose.ui.unit.c.i(j10)) {
            i10 = Integer.MIN_VALUE;
        }
        androidx.constraintlayout.core.widgets.n nVar = (androidx.constraintlayout.core.widgets.n) eVar;
        nVar.w2(i11, androidx.compose.ui.unit.c.p(j10), i10, androidx.compose.ui.unit.c.o(j10));
        return androidx.collection.k0.d(nVar.r2(), nVar.q2());
    }

    private final boolean w(e.b bVar, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int[] iArr) {
        int i14 = a.f38305a[bVar.ordinal()];
        if (i14 == 1) {
            iArr[0] = i10;
            iArr[1] = i10;
            return false;
        }
        if (i14 == 2) {
            iArr[0] = 0;
            iArr[1] = i13;
            return true;
        }
        if (i14 == 3) {
            boolean z12 = z11 || ((i12 == b.a.f39844l || i12 == b.a.f39845m) && (i12 == b.a.f39845m || i11 != 1 || z10));
            iArr[0] = z12 ? i10 : 0;
            if (!z12) {
                i10 = i13;
            }
            iArr[1] = i10;
            return !z12;
        }
        if (i14 == 4) {
            iArr[0] = i13;
            iArr[1] = i13;
            return false;
        }
        throw new IllegalStateException((bVar + " is not supported").toString());
    }

    public final void A() {
        this.f38297d.clear();
        this.f38298e.clear();
        this.f38299f.clear();
    }

    public final void B(float f10) {
        this.f38303j = f10;
    }

    protected final void C(@qd.m o1 o1Var) {
        this.f38295b = o1Var;
    }

    @Override // androidx.constraintlayout.compose.l0
    @qd.l
    public String a(int i10, int i11, @qd.l String str) {
        return c3.j(this.f38296c, this.f38300g, i10, i11, str);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
    public void b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(@qd.l androidx.constraintlayout.core.widgets.e eVar, @qd.l b.a aVar) {
        boolean z10;
        String str = eVar.f40023o;
        Integer[] numArr = this.f38298e.get(str);
        w(aVar.f39846a, aVar.f39848c, eVar.f40039w, aVar.f39855j, (numArr != null ? numArr[1].intValue() : 0) == eVar.D(), eVar.G0(), androidx.compose.ui.unit.c.p(this.f38300g.W()), this.f38301h);
        w(aVar.f39847b, aVar.f39849d, eVar.f40041x, aVar.f39855j, (numArr != null ? numArr[0].intValue() : 0) == eVar.m0(), eVar.H0(), androidx.compose.ui.unit.c.o(this.f38300g.W()), this.f38302i);
        int[] iArr = this.f38301h;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = this.f38302i;
        long jA = androidx.compose.ui.unit.d.a(i10, i11, iArr2[0], iArr2[1]);
        int i12 = aVar.f39855j;
        if (i12 == b.a.f39844l || i12 == b.a.f39845m) {
            long jV = v(eVar, jA);
            eVar.O1(false);
            int i13 = (int) (jV >> 32);
            Integer numValueOf = Integer.valueOf(i13);
            int i14 = eVar.f40045z;
            Integer numValueOf2 = Integer.valueOf(i14);
            if (i14 <= 0) {
                numValueOf2 = null;
            }
            int i15 = eVar.A;
            int iIntValue = ((Number) RangesKt.M(numValueOf, numValueOf2, i15 > 0 ? Integer.valueOf(i15) : null)).intValue();
            int i16 = (int) (jV & 4294967295L);
            Integer numValueOf3 = Integer.valueOf(i16);
            int i17 = eVar.C;
            Integer numValueOf4 = Integer.valueOf(i17);
            if (i17 <= 0) {
                numValueOf4 = null;
            }
            int i18 = eVar.D;
            int iIntValue2 = ((Number) RangesKt.M(numValueOf3, numValueOf4, i18 > 0 ? Integer.valueOf(i18) : null)).intValue();
            if (iIntValue != i13) {
                jA = androidx.compose.ui.unit.d.a(iIntValue, iIntValue, androidx.compose.ui.unit.c.q(jA), androidx.compose.ui.unit.c.o(jA));
                z10 = true;
            } else {
                z10 = false;
            }
            if (iIntValue2 != i16) {
                jA = androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.r(jA), androidx.compose.ui.unit.c.p(jA), iIntValue2, iIntValue2);
                z10 = true;
            }
            if (z10) {
                v(eVar, jA);
                eVar.O1(false);
            }
        } else {
            e.b bVar = aVar.f39846a;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar != bVar2 || eVar.f40039w != 0 || aVar.f39847b != bVar2 || eVar.f40041x != 0) {
            }
        }
        androidx.compose.ui.layout.t2 t2Var = this.f38297d.get(eVar.w());
        aVar.f39850e = t2Var != null ? t2Var.w1() : eVar.m0();
        aVar.f39851f = t2Var != null ? t2Var.t1() : eVar.D();
        int iL = (t2Var == null || !this.f38300g.y(eVar)) ? Integer.MIN_VALUE : t2Var.L(androidx.compose.ui.layout.b.a());
        aVar.f39853h = iL != Integer.MIN_VALUE;
        aVar.f39852g = iL;
        Map<String, Integer[]> map = this.f38298e;
        Integer[] numArr2 = map.get(str);
        if (numArr2 == null) {
            numArr2 = new Integer[]{0, 0, Integer.MIN_VALUE};
            map.put(str, numArr2);
        }
        g(numArr2, aVar);
        aVar.f39854i = (aVar.f39850e == aVar.f39848c && aVar.f39851f == aVar.f39849d) ? false : true;
    }

    public final void d(@qd.m o1 o1Var) {
        this.f38295b = o1Var;
        if (o1Var != null) {
            o1Var.e(this.f38294a);
        }
    }

    protected final void e(long j10) {
        this.f38296c.d2(androidx.compose.ui.unit.c.p(j10));
        this.f38296c.z1(androidx.compose.ui.unit.c.o(j10));
        this.f38303j = Float.NaN;
        o1 o1Var = this.f38295b;
        if (o1Var != null && o1Var.z() != Integer.MIN_VALUE) {
            o1 o1Var2 = this.f38295b;
            Intrinsics.m(o1Var2);
            int iZ = o1Var2.z();
            if (iZ > this.f38296c.m0()) {
                this.f38303j = this.f38296c.m0() / iZ;
            } else {
                this.f38303j = 1.0f;
            }
            this.f38296c.d2(iZ);
        }
        o1 o1Var3 = this.f38295b;
        if (o1Var3 == null || o1Var3.q() == Integer.MIN_VALUE) {
            return;
        }
        o1 o1Var4 = this.f38295b;
        Intrinsics.m(o1Var4);
        int iQ = o1Var4.q();
        if (Float.isNaN(this.f38303j)) {
            this.f38303j = 1.0f;
        }
        float fD = iQ > this.f38296c.D() ? this.f38296c.D() / iQ : 1.0f;
        if (fD < this.f38303j) {
            this.f38303j = fD;
        }
        this.f38296c.z1(iQ);
    }

    public void f() {
        androidx.constraintlayout.core.widgets.e eVar;
        StringBuilder sbA = ob.a("{   root: {interpolated: { left:  0,  top:  0,");
        sbA.append("  right:   " + this.f38296c.m0() + " ,");
        sbA.append("  bottom:  " + this.f38296c.D() + " ,");
        sbA.append(" } }");
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = this.f38296c.m2();
        int size = arrayListM2.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar2 = arrayListM2.get(i10);
            i10++;
            androidx.constraintlayout.core.widgets.e eVar3 = eVar2;
            Object objW = eVar3.w();
            if (objW instanceof androidx.compose.ui.layout.e1) {
                androidx.constraintlayout.core.state.v vVar = null;
                if (eVar3.f40023o == null) {
                    androidx.compose.ui.layout.e1 e1Var = (androidx.compose.ui.layout.e1) objW;
                    Object objA = androidx.compose.ui.layout.n0.a(e1Var);
                    if (objA == null) {
                        objA = y.a(e1Var);
                    }
                    eVar3.f40023o = objA != null ? objA.toString() : null;
                }
                androidx.constraintlayout.core.state.v vVar2 = this.f38299f.get(objW);
                if (vVar2 != null && (eVar = vVar2.f39776a) != null) {
                    vVar = eVar.f40021n;
                }
                if (vVar != null) {
                    sbA.append(" " + eVar3.f40023o + ": {");
                    sbA.append(" interpolated : ");
                    vVar.v(sbA, true);
                    sbA.append("}, ");
                }
            } else if (eVar3 instanceof androidx.constraintlayout.core.widgets.h) {
                sbA.append(" " + eVar3.f40023o + ": {");
                androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar3;
                if (hVar.o2() == 0) {
                    sbA.append(" type: 'hGuideline', ");
                } else {
                    sbA.append(" type: 'vGuideline', ");
                }
                sbA.append(" interpolated: ");
                sbA.append(" { left: " + hVar.o0() + ", top: " + hVar.p0() + ", right: " + (hVar.m0() + hVar.o0()) + ", bottom: " + (hVar.D() + hVar.p0()) + " }");
                sbA.append("}, ");
            }
        }
        sbA.append(" }");
        String string = sbA.toString();
        this.f38294a = string;
        o1 o1Var = this.f38295b;
        if (o1Var != null) {
            o1Var.e(string);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        ?? r25;
        int i11;
        int i12;
        ?? r252;
        String str;
        int i13;
        ?? r15;
        ?? r152;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1750959258);
        int i14 = (i10 & 6) == 0 ? (h0VarA0.t0(this) ? 4 : 2) | i10 : i10;
        if ((i14 & 3) == 2 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1750959258, i14, -1, "androidx.constraintlayout.compose.Measurer.createDesignElements (ConstraintLayout.kt:2127)");
            }
            ArrayList<b.a> arrayList = this.f38304k;
            int size = arrayList.size();
            ?? r13 = 0;
            int i15 = 0;
            while (i15 < size) {
                b.a aVar = arrayList.get(i15);
                String strA = aVar.a();
                Function4 function4 = (Function4) k0.f38105a.b().get(aVar.c());
                if (function4 != null) {
                    h0VarA0.N(-208717382);
                    function4.H(strA, aVar.b(), h0VarA0, Integer.valueOf((int) r13));
                    h0VarA0.J();
                    r252 = r13;
                    i11 = i15;
                    i12 = size;
                } else {
                    h0VarA0.N(-208578533);
                    String strC = aVar.c();
                    if (strC != null) {
                        switch (strC.hashCode()) {
                            case -1377687758:
                                ?? r253 = r13;
                                i11 = i15;
                                i12 = size;
                                r25 = r253;
                                if (strC.equals("button")) {
                                    h0VarA0.N(-208561607);
                                    String str2 = aVar.b().get("text");
                                    str = str2 != null ? str2 : "text";
                                    String str3 = aVar.b().get("backgroundColor");
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    androidx.compose.foundation.text.y1.C(str, d8.s(androidx.compose.foundation.y.d(androidx.compose.ui.draw.l.a(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, strA), androidx.compose.foundation.shape.o.c(20)), k(str3, androidx.compose.ui.graphics.h2.g()), null, 2, null), 8), u(aVar.b()), null, 0, false, 0, 0, null, h0VarA0, 0, 504);
                                    h0VarA0.J();
                                    r252 = r253;
                                } else {
                                    h0VarA0.N(-206260074);
                                    h0VarA0.J();
                                    r252 = r25;
                                }
                                h0VarA0.J();
                                break;
                            case -1031434259:
                                i11 = i15;
                                i13 = size;
                                ?? r153 = r13;
                                r15 = r153;
                                if (strC.equals("textfield")) {
                                    h0VarA0.N(-206910206);
                                    String str4 = aVar.b().get("text");
                                    if (str4 == null) {
                                        str4 = "text";
                                    }
                                    androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, strA);
                                    b bVar = b.f38306b;
                                    androidx.compose.runtime.h0 h0Var2 = h0VarA0;
                                    r252 = r153 == true ? 1 : 0;
                                    i12 = i13;
                                    androidx.compose.foundation.text.b1.G(str4, bVar, g0VarB, false, false, null, null, null, false, 0, 0, null, null, null, null, null, h0Var2, 48, 0, 65528);
                                    h0VarA0 = h0Var2;
                                    h0VarA0.J();
                                    h0VarA0.J();
                                }
                                i12 = i13;
                                r25 = r15;
                                h0VarA0.N(-206260074);
                                h0VarA0.J();
                                r252 = r25;
                                h0VarA0.J();
                                break;
                            case 97739:
                                i11 = i15;
                                i13 = size;
                                ?? r154 = r13;
                                r15 = r154;
                                if (strC.equals("box")) {
                                    h0VarA0.N(-207870648);
                                    String str5 = aVar.b().get("text");
                                    if (str5 == null) {
                                        str5 = "";
                                    }
                                    String str6 = aVar.b().get("backgroundColor");
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    long jK = k(str6, androidx.compose.ui.graphics.h2.g());
                                    g0.a aVar2 = androidx.compose.ui.g0.O;
                                    androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.y.d(androidx.compose.ui.layout.n0.b(aVar2, strA), jK, null, 2, null);
                                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), r154);
                                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, r154 == true ? 1 : 0);
                                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
                                    g.a aVar3 = androidx.compose.ui.node.g.S;
                                    Function0 function0B = aVar3.b();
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
                                    Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                                    }
                                    q9.o(h0VarA0, g0VarN, aVar3.g());
                                    androidx.compose.foundation.text.y1.C(str5, d8.s(aVar2, 8), u(aVar.b()), null, 0, false, 0, 0, null, h0VarA0, 48, 504);
                                    h0VarA0.y();
                                    h0VarA0.J();
                                    r152 = r154;
                                    i12 = i13;
                                    r252 = r152;
                                    h0VarA0.J();
                                }
                                i12 = i13;
                                r25 = r15;
                                h0VarA0.N(-206260074);
                                h0VarA0.J();
                                r252 = r25;
                                h0VarA0.J();
                                break;
                            case 3556653:
                                if (strC.equals("text")) {
                                    h0VarA0.N(-207262986);
                                    String str7 = aVar.b().get("text");
                                    str = str7 != null ? str7 : "text";
                                    androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, strA);
                                    v4 v4VarU = u(aVar.b());
                                    i13 = size;
                                    r152 = r13 == true ? 1 : 0;
                                    i11 = i15;
                                    androidx.compose.foundation.text.y1.C(str, g0VarB2, v4VarU, null, 0, false, 0, 0, null, h0VarA0, 0, 504);
                                    h0VarA0.J();
                                    i12 = i13;
                                    r252 = r152;
                                    h0VarA0.J();
                                }
                                r25 = r13;
                                i11 = i15;
                                i12 = size;
                                h0VarA0.N(-206260074);
                                h0VarA0.J();
                                r252 = r25;
                                h0VarA0.J();
                                break;
                            case 100313435:
                                if (strC.equals("image")) {
                                    h0VarA0.N(-206572957);
                                    androidx.compose.runtime.h0 h0Var3 = h0VarA0;
                                    v3.d(w0.e.c(R.drawable.ic_menu_gallery, h0VarA0, 6), "Placeholder Image", androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, strA), null, null, 0.0f, null, h0Var3, 48, 120);
                                    h0VarA0 = h0Var3;
                                    h0VarA0.J();
                                    r252 = r13;
                                    i11 = i15;
                                    i12 = size;
                                    h0VarA0.J();
                                }
                                r25 = r13;
                                i11 = i15;
                                i12 = size;
                                h0VarA0.N(-206260074);
                                h0VarA0.J();
                                r252 = r25;
                                h0VarA0.J();
                                break;
                            default:
                                r25 = r13;
                                i11 = i15;
                                i12 = size;
                                h0VarA0.N(-206260074);
                                h0VarA0.J();
                                r252 = r25;
                                h0VarA0.J();
                                break;
                        }
                    }
                }
                i15 = i11 + 1;
                size = i12;
                r13 = r252;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new c(i10));
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void i(@qd.l androidx.compose.foundation.layout.h0 h0Var, float f10, @qd.m androidx.compose.runtime.h0 h0Var2, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var2.a0(2126574786);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(h0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(this) ? 256 : 128;
        }
        if ((i11 & org.objectweb.asm.w.H2) == 146 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2126574786, i11, -1, "androidx.constraintlayout.compose.Measurer.drawDebugBounds (ConstraintLayout.kt:2076)");
            }
            androidx.compose.ui.g0 g0VarF = h0Var.f(androidx.compose.ui.g0.O);
            boolean zT0 = ((i11 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(this);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new d(f10);
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.q1.e(g0VarF, (Function1) objR0, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new e(h0Var, f10, i10));
        }
    }

    public final void j(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10) {
        float fM0 = this.f38296c.m0() * f10;
        float fD = this.f38296c.D() * f10;
        float fT = (o0.n.t(fVar.e()) - fM0) / 2.0f;
        float fM = (o0.n.m(fVar.e()) - fD) / 2.0f;
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long jL = androidx.compose.ui.graphics.h2.l();
        float f11 = fT + fM0;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jL, o0.h.a(fT, fM), o0.h.a(f11, fM), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        float f12 = fM + fD;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jL, o0.h.a(f11, fM), o0.h.a(f11, f12), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jL, o0.h.a(f11, f12), o0.h.a(fT, f12), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jL, o0.h.a(fT, f12), o0.h.a(fT, fM), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        float f13 = 1;
        float f14 = fT + f13;
        float f15 = fM + f13;
        long jA = androidx.compose.ui.graphics.h2.a();
        float f16 = fM0 + f14;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jA, o0.h.a(f14, f15), o0.h.a(f16, f15), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        float f17 = fD + f15;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jA, o0.h.a(f16, f15), o0.h.a(f16, f17), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jA, o0.h.a(f16, f17), o0.h.a(f14, f17), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jA, o0.h.a(f14, f17), o0.h.a(f14, f15), 0.0f, 0, null, 0.0f, null, 0, 504, null);
    }

    public final float m() {
        return this.f38303j;
    }

    @qd.l
    protected final Map<androidx.compose.ui.layout.e1, androidx.constraintlayout.core.state.v> n() {
        return this.f38299f;
    }

    public final int o() {
        return this.f38296c.D();
    }

    public final int p() {
        return this.f38296c.m0();
    }

    @qd.m
    protected final o1 q() {
        return this.f38295b;
    }

    @qd.l
    protected final Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> r() {
        return this.f38297d;
    }

    @qd.l
    protected final androidx.constraintlayout.core.widgets.f s() {
        return this.f38296c;
    }

    @qd.l
    protected final x2 t() {
        return this.f38300g;
    }

    public final void x(@qd.l a0 a0Var) {
        if (a0Var instanceof e1) {
            ((e1) a0Var).S(this.f38304k);
        }
    }

    public final void y(@qd.l t2.a aVar, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.t2 t2Var;
        t2.a aVar2;
        int i10 = 0;
        if (this.f38299f.isEmpty()) {
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = this.f38296c.m2();
            int size = arrayListM2.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
                Object objW = eVar.w();
                if (objW instanceof androidx.compose.ui.layout.e1) {
                    this.f38299f.put((androidx.compose.ui.layout.e1) objW, new androidx.constraintlayout.core.state.v(eVar.f40021n.E()));
                }
            }
        }
        int size2 = list.size();
        while (true) {
            if (i10 >= size2) {
                o1 o1Var = this.f38295b;
                if ((o1Var != null ? o1Var.t() : null) == n1.BOUNDS) {
                    f();
                    return;
                }
                return;
            }
            androidx.compose.ui.layout.e1 e1Var2 = list.get(i10);
            if (this.f38299f.containsKey(e1Var2)) {
                e1Var = e1Var2;
            } else {
                Iterator<T> it = this.f38299f.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    androidx.compose.ui.layout.e1 e1Var3 = (androidx.compose.ui.layout.e1) next;
                    if (androidx.compose.ui.layout.n0.a(e1Var3) != null && Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), androidx.compose.ui.layout.n0.a(e1Var2))) {
                        obj = next;
                        break;
                    }
                }
                e1Var = (androidx.compose.ui.layout.e1) obj;
                if (e1Var == null) {
                    aVar2 = aVar;
                }
                i10++;
                aVar = aVar2;
            }
            androidx.constraintlayout.core.state.v vVar = this.f38299f.get(e1Var);
            if (vVar == null || (t2Var = this.f38297d.get(e1Var)) == null) {
                return;
            }
            if (this.f38299f.containsKey(e1Var2)) {
                aVar2 = aVar;
                u.D(aVar2, t2Var, vVar, 0L, 4, null);
            } else {
                aVar2 = aVar;
                u.D(aVar2, e1Var2.Z0(androidx.compose.ui.unit.c.f37204b.c(t2Var.w1(), t2Var.t1())), vVar, 0L, 4, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final long z(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l a0 a0Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, int i10) {
        androidx.constraintlayout.core.state.e eVarS;
        androidx.constraintlayout.core.state.e eVarS2;
        if (list.isEmpty()) {
            return androidx.compose.ui.unit.w.a(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10));
        }
        x2 x2Var = this.f38300g;
        if (androidx.compose.ui.unit.c.n(j10)) {
            eVarS = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.p(j10));
        } else {
            eVarS = androidx.constraintlayout.core.state.e.s();
            eVarS.z(androidx.compose.ui.unit.c.r(j10));
        }
        x2Var.L(eVarS);
        x2 x2Var2 = this.f38300g;
        if (androidx.compose.ui.unit.c.l(j10)) {
            eVarS2 = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.o(j10));
        } else {
            eVarS2 = androidx.constraintlayout.core.state.e.s();
            eVarS2.z(androidx.compose.ui.unit.c.q(j10));
        }
        x2Var2.H(eVarS2);
        this.f38300g.f39704f.Y().j(this.f38300g, this.f38296c, 0);
        this.f38300g.f39704f.G().j(this.f38300g, this.f38296c, 1);
        this.f38300g.Y(j10);
        this.f38300g.J(xVar == androidx.compose.ui.unit.x.Rtl);
        A();
        if (a0Var.m(list)) {
            this.f38300g.D();
            a0Var.a(this.f38300g, list);
            u.w(this.f38300g, list);
            this.f38300g.a(this.f38296c);
        } else {
            u.w(this.f38300g, list);
        }
        e(j10);
        this.f38296c.b3();
        this.f38296c.W2(i10);
        androidx.constraintlayout.core.widgets.f fVar = this.f38296c;
        fVar.R2(fVar.I2(), 0, 0, 0, 0, 0, 0, 0, 0);
        return androidx.compose.ui.unit.w.a(this.f38296c.m0(), this.f38296c.D());
    }
}