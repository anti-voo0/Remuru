package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.q0;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.semantics.k0;
import androidx.media3.exoplayer.i5;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001aR\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aF\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0013\b\b\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0083\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\u0011*\u00020!H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0016*\u00020\u00072\u0006\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001a#\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020!2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b-\u0010.\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010/\" \u00106\u001a\b\u0012\u0004\u0012\u00020\u0019018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\" \u00108\u001a\b\u0012\u0004\u0012\u00020\u0011018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b7\u00105¨\u0006:²\u0006\u0017\u00109\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\t8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/unit/r;", "offset", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/w;", "properties", "Landroidx/compose/runtime/q;", "content", "c", "(Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/window/v;", "popupPositionProvider", "a", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "focusable", "Landroidx/compose/ui/window/x;", "securePolicy", "clippingEnabled", "", "j", "(ZLandroidx/compose/ui/window/x;Z)I", "", "tag", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "modifier", "e", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroid/view/View;", "n", "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "k", "(Landroidx/compose/ui/window/w;Z)I", "Landroid/graphics/Rect;", "Landroidx/compose/ui/unit/t;", "q", "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;", "view", "testTag", "o", "(Landroid/view/View;Ljava/lang/String;)Z", "I", "PopupPropertiesBaseFlags", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "m", "()Landroidx/compose/runtime/g6;", "LocalPopupTestTag", "l", "LocalIsInPopupLayout", "currentContent", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1140:1\n32#2:1141\n80#3:1142\n1047#4,6:1143\n1047#4,6:1153\n1047#4,6:1160\n1047#4,6:1166\n1047#4,6:1172\n1047#4,6:1178\n1047#4,6:1184\n1047#4,6:1190\n1047#4,6:1196\n1047#4,6:1227\n75#5:1149\n75#5:1150\n75#5:1151\n75#5:1152\n75#5:1159\n81#6,6:1202\n88#6,6:1217\n96#6:1226\n81#6,6:1233\n88#6,6:1248\n96#6:1257\n402#7,9:1208\n411#7,3:1223\n402#7,9:1239\n411#7,3:1254\n85#8:1258\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n123#1:1141\n123#1:1142\n389#1:1143,6\n425#1:1153,6\n428#1:1160,6\n458#1:1166,6\n473#1:1172,6\n482#1:1178,6\n494#1:1184,6\n507#1:1190,6\n515#1:1196,6\n569#1:1227,6\n419#1:1149\n420#1:1150\n421#1:1151\n422#1:1152\n427#1:1159\n504#1:1202,6\n504#1:1217,6\n504#1:1226\n569#1:1233,6\n569#1:1248,6\n569#1:1257\n504#1:1208,9\n504#1:1223,3\n569#1:1239,9\n569#1:1254,3\n424#1:1258\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f37464a = 262144;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<String> f37465b = y0.l(null, b.f37468b, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final g6<Boolean> f37466c = y0.l(null, a.f37467b, 1, null);

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f37467b = new a(0);

        a() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f37468b = new b(0);

        b() {
            super(0);
        }

        public final String d() {
            return "DEFAULT_TEST_TAG";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C0292c extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f37469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f37470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ w f37472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f37473f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37474g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f37475h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0292c(androidx.compose.ui.e eVar, long j10, Function0<Unit> function0, w wVar, Function2<? super h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f37469b = eVar;
            this.f37470c = j10;
            this.f37471d = function0;
            this.f37472e = wVar;
            this.f37473f = function2;
            this.f37474g = i10;
            this.f37475h = i11;
        }

        public final void d(h0 h0Var, int i10) {
            c.c(this.f37469b, this.f37470c, this.f37471d, this.f37472e, this.f37473f, h0Var, n6.a(this.f37474g | 1), this.f37475h);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n466#1:1141,5\n*E\n"})
    static final class d extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w f37478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f37479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f37480f;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n1#1,629:1\n467#2,4:630\n*E\n"})
        public static final class a implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ PopupLayout f37481a;

            public a(PopupLayout popupLayout) {
                this.f37481a = popupLayout;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f37481a.l();
                this.f37481a.L();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PopupLayout popupLayout, Function0<Unit> function0, w wVar, String str, androidx.compose.ui.unit.x xVar) {
            super(1);
            this.f37476b = popupLayout;
            this.f37477c = function0;
            this.f37478d = wVar;
            this.f37479e = str;
            this.f37480f = xVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            this.f37476b.g0();
            this.f37476b.i0(this.f37477c, this.f37478d, this.f37479e, this.f37480f);
            return new a(this.f37476b);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w f37484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f37485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f37486f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PopupLayout popupLayout, Function0<Unit> function0, w wVar, String str, androidx.compose.ui.unit.x xVar) {
            super(0);
            this.f37482b = popupLayout;
            this.f37483c = function0;
            this.f37484d = wVar;
            this.f37485e = str;
            this.f37486f = xVar;
        }

        public final void d() {
            this.f37482b.i0(this.f37483c, this.f37484d, this.f37485e, this.f37486f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n485#1:1141,5\n*E\n"})
    static final class f extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v f37488c;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n1#1,629:1\n485#2:630\n*E\n"})
        public static final class a implements r1 {
            @Override // androidx.compose.runtime.r1
            public void dispose() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(PopupLayout popupLayout, v vVar) {
            super(1);
            this.f37487b = popupLayout;
            this.f37488c = vVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            this.f37487b.e0(this.f37488c);
            this.f37487b.m0();
            return new a();
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", i = {0}, l = {496}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37491c;

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(J)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<Long, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37492b = new a(1);

            a() {
                super(1);
            }

            public final void d(long j10) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
                l10.longValue();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(PopupLayout popupLayout, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f37491c = popupLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f37491c, continuation);
            gVar.f37490b = obj;
            return gVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37489a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0Var = (r0) this.f37490b;
                if (s0.k(r0Var)) {
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.f37490b;
                ResultKt.n(obj);
                this.f37491c.Y();
                if (s0.k(r0Var)) {
                    a aVar = a.f37492b;
                    this.f37490b = r0Var;
                    this.f37489a = 1;
                    if (h2.a(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    this.f37491c.Y();
                    if (s0.k(r0Var)) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/j0;", "childCoordinates", "", "d", "(Landroidx/compose/ui/layout/j0;)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37493b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(PopupLayout popupLayout) {
            super(1);
            this.f37493b = popupLayout;
        }

        public final void d(j0 j0Var) {
            j0 j0VarH0 = j0Var.h0();
            Intrinsics.m(j0VarH0);
            this.f37493b.k0(j0VarH0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j0 j0Var) {
            d(j0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "<unused var>", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class i implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f37495b;

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37496b = new a(1);

            a() {
                super(1);
            }

            public final void d(t2.a aVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                return Unit.f107790a;
            }
        }

        i(PopupLayout popupLayout, androidx.compose.ui.unit.x xVar) {
            this.f37494a = popupLayout;
            this.f37495b = xVar;
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            this.f37494a.c0(this.f37495b);
            return h1.h8(h1Var, 0, 0, null, a.f37496b, 4, null);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class j extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f37497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w f37499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f37500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37502g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(v vVar, Function0<Unit> function0, w wVar, Function2<? super h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f37497b = vVar;
            this.f37498c = function0;
            this.f37499d = wVar;
            this.f37500e = function2;
            this.f37501f = i10;
            this.f37502g = i11;
        }

        public final void d(h0 h0Var, int i10) {
            c.a(this.f37497b, this.f37498c, this.f37499d, this.f37500e, h0Var, n6.a(this.f37501f | 1), this.f37502g);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "d", "()Ljava/util/UUID;"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f37503b = new k(0);

        k() {
            super(0);
        }

        public final UUID d() {
            return UUID.randomUUID();
        }

        @Override // kotlin.jvm.functions.Function0
        public UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<Function2<h0, Integer, Unit>> f37505c;

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1140:1\n1047#2,6:1141\n1047#2,6:1147\n1047#2,6:1155\n568#3,2:1153\n595#3:1186\n81#4,6:1161\n88#4,6:1176\n96#4:1185\n402#5,9:1167\n411#5,3:1182\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n*L\n443#1:1141,6\n445#1:1147,6\n442#1:1155,6\n442#1:1153,2\n442#1:1186\n442#1:1161,6\n442#1:1176,6\n442#1:1185\n442#1:1167,9\n442#1:1182,3\n*E\n"})
        static final class a extends Lambda implements Function2<h0, Integer, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ PopupLayout f37506b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d9<Function2<h0, Integer, Unit>> f37507c;

            /* JADX INFO: renamed from: androidx.compose.ui.window.c$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidPopup.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
            static final class C0293a extends Lambda implements Function1<k0, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0293a f37508b = new C0293a(1);

                C0293a() {
                    super(1);
                }

                public final void d(k0 k0Var) {
                    androidx.compose.ui.semantics.h0.q1(k0Var);
                }

                @Override // kotlin.jvm.functions.Function1
                public Unit invoke(k0 k0Var) {
                    androidx.compose.ui.semantics.h0.q1(k0Var);
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: compiled from: AndroidPopup.android.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "", "d", "(J)V"}, k = 3, mv = {2, 1, 0})
            static final class b extends Lambda implements Function1<androidx.compose.ui.unit.v, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ PopupLayout f37509b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(PopupLayout popupLayout) {
                    super(1);
                    this.f37509b = popupLayout;
                }

                public final void d(long j10) {
                    this.f37509b.d0(androidx.compose.ui.unit.v.b(j10));
                    this.f37509b.m0();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.unit.v vVar) {
                    d(vVar.q());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(PopupLayout popupLayout, d9<? extends Function2<? super h0, ? super Integer, Unit>> d9Var) {
                super(2);
                this.f37506b = popupLayout;
                this.f37507c = d9Var;
            }

            @androidx.compose.runtime.internal.k0(endOffset = 21774, key = 1022273628, startOffset = 21158)
            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1022273628, i10, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:441)");
                }
                g0.a aVar = g0.O;
                Object objR0 = h0Var.r0();
                h0.a aVar2 = h0.f30440a;
                if (objR0 == aVar2.a()) {
                    objR0 = C0293a.f37508b;
                    h0Var.h0(objR0);
                }
                g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
                boolean zT0 = h0Var.t0(this.f37506b);
                PopupLayout popupLayout = this.f37506b;
                Object objR02 = h0Var.r0();
                if (zT0 || objR02 == aVar2.a()) {
                    objR02 = new b(popupLayout);
                    h0Var.h0(objR02);
                }
                g0 g0VarA = androidx.compose.ui.draw.a.a(androidx.compose.ui.layout.h2.a(g0VarF, (Function1) objR02), this.f37506b.M() ? 1.0f : 0.0f);
                Function2 function2F = c.f(this.f37507c);
                Object objR03 = h0Var.r0();
                if (objR03 == aVar2.a()) {
                    objR03 = n.f37513a;
                    h0Var.h0(objR03);
                }
                f1 f1Var = (f1) objR03;
                int iHashCode = Long.hashCode(a0.l(h0Var, 0));
                z0 z0VarU = h0Var.u();
                g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
                g.a aVar3 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                if (h0Var.b0() == null) {
                    a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                androidx.compose.animation.h0.a(aVar3, h0Var, f1Var, h0Var, z0VarU);
                q9.o(h0Var, g0VarN, q0.a(aVar3, h0Var, Integer.valueOf(iHashCode), h0Var));
                if (androidx.compose.foundation.r0.a(0, function2F, h0Var)) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(PopupLayout popupLayout, d9<? extends Function2<? super h0, ? super Integer, Unit>> d9Var) {
            super(2);
            this.f37504b = popupLayout;
            this.f37505c = d9Var;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 21792, key = -297523940, startOffset = 21075)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-297523940, i10, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:440)");
            }
            y0.f(c.l().e(Boolean.TRUE), androidx.compose.runtime.internal.a0.e(1022273628, true, new a(this.f37504b, this.f37505c), h0Var, 54), h0Var, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class m extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f37511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37512d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(String str, Function2<? super h0, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.f37510b = str;
            this.f37511c = function2;
            this.f37512d = i10;
        }

        public final void d(h0 h0Var, int i10) {
            c.d(this.f37510b, this.f37511c, h0Var, n6.a(this.f37512d | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1140:1\n151#2,2:1141\n35#2,5:1143\n153#2:1148\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$1\n*L\n580#1:1141,2\n580#1:1143,5\n580#1:1148\n*E\n"})
    public static final class n implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f37513a = new n();

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        public static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37514b = new a(1);

            public a() {
                super(1);
            }

            public final void d(t2.a aVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        public static final class b extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t2 f37515b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(t2 t2Var) {
                super(1);
                this.f37515b = t2Var;
            }

            public final void d(t2.a aVar) {
                t2.a.e0(aVar, this.f37515b, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.window.c$n$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        public static final class C0294c extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<t2> f37516b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0294c(List<? extends t2> list) {
                super(1);
                this.f37516b = list;
            }

            public final void d(t2.a aVar) {
                int iL = CollectionsKt.L(this.f37516b);
                if (iL < 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    t2.a aVar2 = aVar;
                    t2.a.e0(aVar2, this.f37516b.get(i10), 0, 0, 0.0f, 4, null);
                    if (i10 == iL) {
                        return;
                    }
                    i10++;
                    aVar = aVar2;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            int size = list.size();
            if (size == 0) {
                return h1.h8(h1Var, 0, 0, null, a.f37514b, 4, null);
            }
            if (size == 1) {
                t2 t2VarZ0 = list.get(0).Z0(j10);
                return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new b(t2VarZ0), 4, null);
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size2 = list.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i10 = 0; i10 < size2; i10++) {
                t2 t2VarZ02 = list.get(i10).Z0(j10);
                iMax = Math.max(iMax, t2VarZ02.w1());
                iMax2 = Math.max(iMax2, t2VarZ02.t1());
                arrayList.add(t2VarZ02);
            }
            return h1.h8(h1Var, iMax, iMax2, null, new C0294c(arrayList), 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    @androidx.compose.runtime.internal.k0(endOffset = 24333, key = -1772091631, startOffset = 19937)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@qd.l v vVar, @qd.m Function0<Unit> function0, @qd.m w wVar, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        Function0<Unit> function02;
        int i13;
        w wVar2;
        Function0<Unit> function03;
        w wVar3;
        o7 o7VarC0;
        int i14;
        boolean z10;
        String str;
        androidx.compose.ui.unit.x xVar;
        Throwable th;
        v vVar2 = vVar;
        h0 h0VarA0 = h0Var.a0(-1772091631);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function02 = function0;
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & i5.R0) == 0) {
                    wVar2 = wVar;
                    i12 |= h0VarA0.M(wVar2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    Function0<Unit> function04 = i15 != 0 ? null : function02;
                    w wVar4 = i13 != 0 ? new w(false, false, false, false, false, 31, (DefaultConstructorMarker) null) : wVar2;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1772091631, i12, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:417)");
                    }
                    View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
                    androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                    String str2 = (String) h0VarA0.f0(f37465b);
                    androidx.compose.ui.unit.x xVar2 = (androidx.compose.ui.unit.x) h0VarA0.f0(o1.u());
                    m0 m0VarY = a0.y(h0VarA0, 0);
                    d9 d9VarW = t8.w(function2, h0VarA0, (i12 >> 9) & 14);
                    Object[] objArr = new Object[0];
                    Object objR0 = h0VarA0.r0();
                    h0.a aVar = h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = k.f37503b;
                        h0VarA0.h0(objR0);
                    }
                    UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0VarA0, 48);
                    boolean zBooleanValue = ((Boolean) h0VarA0.f0(f37466c)).booleanValue();
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                        i14 = i12;
                        str = str2;
                        PopupLayout popupLayout = new PopupLayout(function04, wVar4, str, view, eVar, vVar2, uuid, zBooleanValue, null, 256, null);
                        vVar2 = vVar2;
                        l lVar = new l(popupLayout, d9VarW);
                        z10 = true;
                        popupLayout.Z(m0VarY, new z(-297523940, true, lVar));
                        h0VarA0.h0(popupLayout);
                        objR02 = popupLayout;
                    } else {
                        i14 = i12;
                        z10 = true;
                        str = str2;
                    }
                    PopupLayout popupLayout2 = (PopupLayout) objR02;
                    boolean zT0 = h0VarA0.t0(popupLayout2);
                    int i16 = i14;
                    int i17 = i16 & org.objectweb.asm.w.Y1;
                    int i18 = i16 & 896;
                    boolean zM = zT0 | (i17 == 32 ? z10 : false) | (i18 == 256 ? z10 : false) | h0VarA0.M(str) | h0VarA0.T(xVar2.ordinal());
                    Object objR03 = h0VarA0.r0();
                    if (zM || objR03 == aVar.a()) {
                        objR03 = new d(popupLayout2, function04, wVar4, str, xVar2);
                        h0VarA0.h0(objR03);
                    }
                    y1.d(popupLayout2, (Function1) objR03, h0VarA0, 0);
                    boolean zT02 = h0VarA0.t0(popupLayout2) | (i17 == 32 ? z10 : false) | (i18 == 256 ? z10 : false) | h0VarA0.M(str) | h0VarA0.T(xVar2.ordinal());
                    Object objR04 = h0VarA0.r0();
                    if (zT02 || objR04 == aVar.a()) {
                        objR04 = new e(popupLayout2, function04, wVar4, str, xVar2);
                        xVar = xVar2;
                        h0VarA0.h0(objR04);
                    } else {
                        xVar = xVar2;
                    }
                    y1.m((Function0) objR04, h0VarA0, 0);
                    int i19 = i16 & 14;
                    boolean zT03 = h0VarA0.t0(popupLayout2) | (i19 == 4 ? z10 : false);
                    Object objR05 = h0VarA0.r0();
                    if (zT03 || objR05 == aVar.a()) {
                        objR05 = new f(popupLayout2, vVar2);
                        h0VarA0.h0(objR05);
                    }
                    y1.d(vVar2, (Function1) objR05, h0VarA0, i19);
                    boolean zT04 = h0VarA0.t0(popupLayout2);
                    Object objR06 = h0VarA0.r0();
                    if (zT04 || objR06 == aVar.a()) {
                        th = null;
                        objR06 = new g(popupLayout2, null);
                        h0VarA0.h0(objR06);
                    } else {
                        th = null;
                    }
                    y1.i(popupLayout2, (Function2) objR06, h0VarA0, 0);
                    g0.a aVar2 = g0.O;
                    boolean zT05 = h0VarA0.t0(popupLayout2);
                    Object objR07 = h0VarA0.r0();
                    if (zT05 || objR07 == aVar.a()) {
                        objR07 = new h(popupLayout2);
                        h0VarA0.h0(objR07);
                    }
                    g0 g0VarA = x1.a(aVar2, (Function1) objR07);
                    boolean zT06 = h0VarA0.t0(popupLayout2) | h0VarA0.T(xVar.ordinal());
                    Object objR08 = h0VarA0.r0();
                    if (zT06 || objR08 == aVar.a()) {
                        objR08 = new i(popupLayout2, xVar);
                        h0VarA0.h0(objR08);
                    }
                    f1 f1Var = (f1) objR08;
                    int iHashCode = Long.hashCode(a0.l(h0VarA0, 0));
                    z0 z0VarU = h0VarA0.u();
                    g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA);
                    g.a aVar3 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                    if (h0VarA0.b0() == null) {
                        a0.r();
                        throw th;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    androidx.compose.animation.h0.a(aVar3, h0VarA0, f1Var, h0VarA0, z0VarU);
                    q9.o(h0VarA0, g0VarN, q0.a(aVar3, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                    h0VarA0.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    function03 = function04;
                    wVar3 = wVar4;
                } else {
                    h0VarA0.E();
                    function03 = function02;
                    wVar3 = wVar2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new j(vVar2, function03, wVar3, function2, i10, i11));
                    return;
                }
                return;
            }
            i12 |= i5.R0;
            wVar2 = wVar;
            if ((i10 & 3072) == 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function02 = function0;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        wVar2 = wVar;
        if ((i10 & 3072) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Function2<h0, Integer, Unit> b(d9<? extends Function2<? super h0, ? super Integer, Unit>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 19414, key = 71005054, startOffset = 18886)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.m androidx.compose.ui.e eVar, long j10, @qd.m Function0<Unit> function0, @qd.m w wVar, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10, int i11) {
        androidx.compose.ui.e eVar2;
        int i12;
        long j11;
        int i13;
        Function0<Unit> function02;
        int i14;
        w wVar2;
        Function2<? super h0, ? super Integer, Unit> function22;
        androidx.compose.ui.e eVarC;
        long j12;
        Function0<Unit> function03;
        w wVar3;
        o7 o7VarC0;
        h0 h0VarA0 = h0Var.a0(71005054);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            eVar2 = eVar;
        } else if ((i10 & 6) == 0) {
            eVar2 = eVar;
            i12 = (h0VarA0.M(eVar2) ? 4 : 2) | i10;
        } else {
            eVar2 = eVar;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                j11 = j10;
                i12 |= h0VarA0.U(j11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    function02 = function0;
                    i12 |= h0VarA0.t0(function02) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        wVar2 = wVar;
                        i12 |= h0VarA0.M(wVar2) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        function22 = function2;
                        i12 |= h0VarA0.t0(function22) ? 16384 : 8192;
                    } else {
                        function22 = function2;
                    }
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        eVarC = eVar2;
                        j12 = j11;
                        function03 = function02;
                        wVar3 = wVar2;
                    } else {
                        eVarC = i15 != 0 ? androidx.compose.ui.e.f31990a.C() : eVar2;
                        if (i16 != 0) {
                            long j13 = 0;
                            j12 = (j13 & 4294967295L) | (j13 << 32);
                        } else {
                            j12 = j11;
                        }
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        Function0<Unit> function04 = i13 != 0 ? null : function02;
                        w wVar4 = i14 != 0 ? new w(false, false, false, false, false, 31, (DefaultConstructorMarker) null) : wVar2;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(71005054, i12, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:386)");
                        }
                        boolean zT = ((i12 & 14) == 4) | ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.T(wVar4.k()) | h0VarA0.M(wVar4.j());
                        Object objR0 = h0VarA0.r0();
                        if (zT || objR0 == h0.f30440a.a()) {
                            objR0 = new androidx.compose.ui.window.a(eVarC, j12, defaultConstructorMarker);
                            h0VarA0.h0(objR0);
                        }
                        a((androidx.compose.ui.window.a) objR0, function04, wVar4, function22, h0VarA0, (i12 >> 3) & 8176, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        function03 = function04;
                        wVar3 = wVar4;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new C0292c(eVarC, j12, function03, wVar3, function2, i10, i11));
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                wVar2 = wVar;
                if ((i10 & 24576) != 0) {
                }
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            function02 = function0;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            wVar2 = wVar;
            if ((i10 & 24576) != 0) {
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        j11 = j10;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function02 = function0;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        wVar2 = wVar;
        if ((i10 & 24576) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25405, key = 1357513789, startOffset = 25259)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l String str, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(1357513789);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1357513789, i11, -1, "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:547)");
            }
            y0.f(f37465b.e(str), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new m(str, function2, i10));
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 27254, key = 26279861, startOffset = 26222)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void e(g0 g0Var, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10) {
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = n.f37513a;
            h0Var.h0(objR0);
        }
        f1 f1Var = (f1) objR0;
        int i11 = ((i10 << 3) & org.objectweb.asm.w.Y1) | ((i10 >> 3) & 14) | i5.R0;
        int iHashCode = Long.hashCode(a0.l(h0Var, 0));
        z0 z0VarU = h0Var.u();
        g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        int i12 = ((i11 << 6) & 896) | 6;
        if (h0Var.b0() == null) {
            a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.animation.h0.a(aVar, h0Var, f1Var, h0Var, z0VarU);
        q9.o(h0Var, g0VarN, q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function2.invoke(h0Var, Integer.valueOf((i12 >> 6) & 14));
        h0Var.y();
    }

    public static final Function2 f(d9 d9Var) {
        return (Function2) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(boolean z10, x xVar, boolean z11) {
        int i10 = !z10 ? 262152 : 262144;
        if (xVar == x.SecureOn) {
            i10 |= 8192;
        }
        return !z11 ? i10 | 512 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(w wVar, boolean z10) {
        return (wVar.g() && z10) ? wVar.e() | 8192 : (!wVar.g() || z10) ? wVar.e() : wVar.e() & (-8193);
    }

    @qd.l
    public static final g6<Boolean> l() {
        return f37466c;
    }

    @qd.l
    public static final g6<String> m() {
        return f37465b;
    }

    public static final boolean n(@qd.l View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    @qd.p
    public static final boolean o(@qd.l View view, @qd.m String str) {
        if (view instanceof PopupLayout) {
            return str == null || str.equals(((PopupLayout) view).V());
        }
        return false;
    }

    public static /* synthetic */ boolean p(View view, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return o(view, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.t q(Rect rect) {
        return new androidx.compose.ui.unit.t(rect.left, rect.top, rect.right, rect.bottom);
    }
}