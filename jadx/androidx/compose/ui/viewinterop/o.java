package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.n0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.t2;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.o1;
import androidx.lifecycle.compose.d0;
import androidx.lifecycle.o0;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\b%8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroid/view/View;", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Landroidx/compose/ui/g0;", "modifier", "", "update", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "onReset", "onRelease", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/l0;", "d", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/q9;", "", "compositeKeyHash", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Landroidx/savedstate/m;", "savedStateRegistryOwner", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/runtime/z0;", "compositionLocalMap", "g", "(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;ILandroidx/compose/ui/unit/e;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/z0;)V", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "f", "(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "NoOpUpdate", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,392:1\n75#2:393\n75#2:394\n75#2:395\n75#2:396\n75#2:419\n75#2:420\n75#2:421\n327#3,11:397\n293#3,11:408\n1047#4,6:422\n91#5,5:428\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n203#1:393\n204#1:394\n211#1:395\n212#1:396\n255#1:419\n257#1:420\n258#1:421\n215#1:397,11\n233#1:408,11\n260#1:422,6\n300#1:428,5\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<View, Unit> f37358a = h.f37376b;

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f37359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f37360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f37361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37363f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Context, ? extends T> function1, g0 g0Var, Function1<? super T, Unit> function12, int i10, int i11) {
            super(2);
            this.f37359b = function1;
            this.f37360c = g0Var;
            this.f37361d = function12;
            this.f37362e = i10;
            this.f37363f = i11;
        }

        public final void d(h0 h0Var, int i10) {
            o.a(this.f37359b, this.f37360c, this.f37361d, h0Var, n6.a(this.f37362e | 1), this.f37363f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "it", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class b<T> extends Lambda implements Function2<l0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f37364b = new b(2);

        b() {
            super(2);
        }

        public final void d(l0 l0Var, Function1<? super T, Unit> function1) {
            o.f(l0Var).r0(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, Object obj) {
            d(l0Var, (Function1) obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "it", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class c<T> extends Lambda implements Function2<l0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f37365b = new c(2);

        c() {
            super(2);
        }

        public final void d(l0 l0Var, Function1<? super T, Unit> function1) {
            o.f(l0Var).t0(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, Object obj) {
            d(l0Var, (Function1) obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "it", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class d<T> extends Lambda implements Function2<l0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f37366b = new d(2);

        d() {
            super(2);
        }

        public final void d(l0 l0Var, Function1<? super T, Unit> function1) {
            o.f(l0Var).q0(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, Object obj) {
            d(l0Var, (Function1) obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "it", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class e<T> extends Lambda implements Function2<l0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f37367b = new e(2);

        e() {
            super(2);
        }

        public final void d(l0 l0Var, Function1<? super T, Unit> function1) {
            o.f(l0Var).t0(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, Object obj) {
            d(l0Var, (Function1) obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "it", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class f<T> extends Lambda implements Function2<l0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f37368b = new f(2);

        f() {
            super(2);
        }

        public final void d(l0 l0Var, Function1<? super T, Unit> function1) {
            o.f(l0Var).q0(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, Object obj) {
            d(l0Var, (Function1) obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f37369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f37370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f37371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f37372e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f37373f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37374g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f37375h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Context, ? extends T> function1, g0 g0Var, Function1<? super T, Unit> function12, Function1<? super T, Unit> function13, Function1<? super T, Unit> function14, int i10, int i11) {
            super(2);
            this.f37369b = function1;
            this.f37370c = g0Var;
            this.f37371d = function12;
            this.f37372e = function13;
            this.f37373f = function14;
            this.f37374g = i10;
            this.f37375h = i11;
        }

        public final void d(h0 h0Var, int i10) {
            o.b(this.f37369b, this.f37370c, this.f37371d, this.f37372e, this.f37373f, h0Var, n6.a(this.f37374g | 1), this.f37375h);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "", "d", "(Landroid/view/View;)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f37376b = new h(1);

        h() {
            super(1);
        }

        public final void d(View view) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/node/l0;", "d", "()Landroidx/compose/ui/node/l0;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function0<l0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f37377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f37378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m0 f37379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.saveable.w f37380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37381f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f37382g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, Function1<? super Context, ? extends T> function1, m0 m0Var, androidx.compose.runtime.saveable.w wVar, int i10, View view) {
            super(0);
            this.f37377b = context;
            this.f37378c = function1;
            this.f37379d = m0Var;
            this.f37380e = wVar;
            this.f37381f = i10;
            this.f37382g = view;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final l0 invoke() {
            Context context = this.f37377b;
            Function1<Context, T> function1 = this.f37378c;
            m0 m0Var = this.f37379d;
            androidx.compose.runtime.saveable.w wVar = this.f37380e;
            int i10 = this.f37381f;
            KeyEvent.Callback callback = this.f37382g;
            Intrinsics.n(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new ViewFactoryHolder(context, function1, m0Var, wVar, i10, (z1) callback).F();
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/g0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/g0;)V"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function2<l0, g0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f37383b = new j(2);

        j() {
            super(2);
        }

        public final void d(l0 l0Var, g0 g0Var) {
            o.f(l0Var).b0(g0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, g0 g0Var) {
            d(l0Var, g0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/unit/e;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/e;)V"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function2<l0, androidx.compose.ui.unit.e, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f37384b = new k(2);

        k() {
            super(2);
        }

        public final void d(l0 l0Var, androidx.compose.ui.unit.e eVar) {
            o.f(l0Var).Z(eVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, androidx.compose.ui.unit.e eVar) {
            d(l0Var, eVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/lifecycle/o0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/lifecycle/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function2<l0, o0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f37385b = new l(2);

        l() {
            super(2);
        }

        public final void d(l0 l0Var, o0 o0Var) {
            o.f(l0Var).a0(o0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, o0 o0Var) {
            d(l0Var, o0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/savedstate/m;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/savedstate/m;)V"}, k = 3, mv = {2, 1, 0})
    static final class m extends Lambda implements Function2<l0, androidx.savedstate.m, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f37386b = new m(2);

        m() {
            super(2);
        }

        public final void d(l0 l0Var, androidx.savedstate.m mVar) {
            o.f(l0Var).h0(mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, androidx.savedstate.m mVar) {
            d(l0Var, mVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/unit/x;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/x;)V"}, k = 3, mv = {2, 1, 0})
    static final class n extends Lambda implements Function2<l0, androidx.compose.ui.unit.x, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f37387b = new n(2);

        /* JADX INFO: compiled from: AndroidView.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37388a;

            static {
                int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
                try {
                    iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f37388a = iArr;
            }
        }

        n() {
            super(2);
        }

        public final void d(l0 l0Var, androidx.compose.ui.unit.x xVar) {
            ViewFactoryHolder viewFactoryHolderF = o.f(l0Var);
            int i10 = a.f37388a[xVar.ordinal()];
            int i11 = 1;
            if (i10 == 1) {
                i11 = 0;
            } else if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            viewFactoryHolderF.setLayoutDirection(i11);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var, androidx.compose.ui.unit.x xVar) {
            d(l0Var, xVar);
            return Unit.f107790a;
        }
    }

    @k0(endOffset = 5579, key = -1783766393, startOffset = 5347)
    @androidx.compose.runtime.q
    @n0
    public static final <T extends View> void a(@qd.l Function1<? super Context, ? extends T> function1, @qd.m g0 g0Var, @qd.m Function1<? super T, Unit> function12, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        g0 g0Var2;
        Function1<? super T, Unit> function13;
        h0 h0VarA0 = h0Var.a0(-1783766393);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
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
            i12 |= h0VarA0.t0(function12) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = g0.O;
            }
            g0 g0Var3 = g0Var;
            Function1<? super T, Unit> function14 = i14 != 0 ? f37358a : function12;
            if (j0.G()) {
                j0.Q(-1783766393, i12, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)");
            }
            b(function1, g0Var3, null, f37358a, function14, h0VarA0, (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (57344 & (i12 << 6)), 4);
            if (j0.G()) {
                j0.P();
            }
            g0Var2 = g0Var3;
            function13 = function14;
        } else {
            h0VarA0.E();
            g0Var2 = g0Var;
            function13 = function12;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new a(function1, g0Var2, function13, i10, i11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    @k0(endOffset = 14287, key = -180024211, startOffset = 11628)
    @androidx.compose.runtime.q
    @n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends View> void b(@qd.l Function1<? super Context, ? extends T> function1, @qd.m g0 g0Var, @qd.m Function1<? super T, Unit> function12, @qd.m Function1<? super T, Unit> function13, @qd.m Function1<? super T, Unit> function14, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        g0 g0Var2;
        int i13;
        Function1<? super T, Unit> function15;
        int i14;
        Function1<? super T, Unit> function16;
        int i15;
        Function1<? super T, Unit> function17;
        g0 g0Var3;
        Function1<? super T, Unit> function18;
        Function1<? super T, Unit> function19;
        Function1<? super T, Unit> function110;
        o7 o7VarC0;
        Function1<? super T, Unit> function111;
        Function1<? super T, Unit> function112;
        h0 h0VarA0 = h0Var.a0(-180024211);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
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
                    function15 = function12;
                    i12 |= h0VarA0.t0(function15) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function16 = function13;
                        i12 |= h0VarA0.t0(function16) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            function17 = function14;
                            i12 |= h0VarA0.t0(function17) ? 16384 : 8192;
                        }
                        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                            g0 g0Var4 = i16 != 0 ? g0.O : g0Var2;
                            Function1<? super T, Unit> function113 = i13 != 0 ? null : function15;
                            Function1<? super T, Unit> function114 = i14 != 0 ? f37358a : function16;
                            Function1<? super T, Unit> function115 = i15 != 0 ? f37358a : function17;
                            if (j0.G()) {
                                j0.Q(-180024211, i12, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                            }
                            int iHashCode = Long.hashCode(a0.l(h0VarA0, 0));
                            g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, r.e(g0Var4));
                            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                            androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(o1.u());
                            z0 z0VarU = h0VarA0.u();
                            o0 o0Var = (o0) h0VarA0.f0(d0.c());
                            androidx.savedstate.m mVar = (androidx.savedstate.m) h0VarA0.f0(q3.b.c());
                            if (function113 != null) {
                                h0VarA0.N(1313917368);
                                Function0<l0> function0D = d(function1, h0VarA0, i12 & 14);
                                if (!(h0VarA0.b0() instanceof t2)) {
                                    a0.r();
                                    throw null;
                                }
                                h0VarA0.A();
                                if (h0VarA0.Y()) {
                                    h0VarA0.z0(function0D);
                                } else {
                                    h0VarA0.v();
                                }
                                function111 = function115;
                                function112 = function114;
                                g(h0VarA0, g0VarN, iHashCode, eVar, o0Var, mVar, xVar, z0VarU);
                                q9.o(h0VarA0, function113, b.f37364b);
                                q9.o(h0VarA0, function111, c.f37365b);
                                q9.o(h0VarA0, function112, d.f37366b);
                                h0VarA0.y();
                                h0VarA0.J();
                            } else {
                                function111 = function115;
                                function112 = function114;
                                h0VarA0.N(1314774735);
                                Function0<l0> function0D2 = d(function1, h0VarA0, i12 & 14);
                                if (!(h0VarA0.b0() instanceof t2)) {
                                    a0.r();
                                    throw null;
                                }
                                h0VarA0.e0();
                                if (h0VarA0.Y()) {
                                    h0VarA0.z0(function0D2);
                                } else {
                                    h0VarA0.v();
                                }
                                g(h0VarA0, g0VarN, iHashCode, eVar, o0Var, mVar, xVar, z0VarU);
                                q9.o(h0VarA0, function111, e.f37367b);
                                q9.o(h0VarA0, function112, f.f37368b);
                                h0VarA0.y();
                                h0VarA0.J();
                            }
                            if (j0.G()) {
                                j0.P();
                            }
                            g0Var3 = g0Var4;
                            function18 = function113;
                            function110 = function111;
                            function19 = function112;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            function18 = function15;
                            function19 = function16;
                            function110 = function17;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new g(function1, g0Var3, function18, function19, function110, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function17 = function14;
                    if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function16 = function13;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                function17 = function14;
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            function15 = function12;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function16 = function13;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            function17 = function14;
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function15 = function12;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function16 = function13;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        function17 = function14;
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @k0(endOffset = 15008, key = 2030558801, startOffset = 14309)
    @androidx.compose.runtime.q
    private static final <T extends View> Function0<l0> d(Function1<? super Context, ? extends T> function1, h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(2030558801, i10, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)");
        }
        int iHashCode = Long.hashCode(a0.l(h0Var, 0));
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        m0 m0VarY = a0.y(h0Var, 0);
        androidx.compose.runtime.saveable.w wVar = (androidx.compose.runtime.saveable.w) h0Var.f0(androidx.compose.runtime.saveable.z.g());
        View view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
        boolean zT0 = h0Var.t0(context) | ((((i10 & 14) ^ 6) > 4 && h0Var.M(function1)) || (i10 & 6) == 4) | h0Var.t0(m0VarY) | h0Var.t0(wVar) | h0Var.T(iHashCode) | h0Var.t0(view);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            Object iVar = new i(context, function1, m0VarY, wVar, iHashCode, view);
            h0Var.h0(iVar);
            objR0 = iVar;
        }
        Function0<l0> function0 = (Function0) objR0;
        if (j0.G()) {
            j0.P();
        }
        return function0;
    }

    @qd.l
    public static final Function1<View, Unit> e() {
        return f37358a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends View> ViewFactoryHolder<T> f(l0 l0Var) {
        AndroidViewHolder androidViewHolderL0 = l0Var.l0();
        if (androidViewHolderL0 != null) {
            return (ViewFactoryHolder) androidViewHolderL0;
        }
        throw androidx.compose.ui.autofill.a.a("Required value was null.");
    }

    private static final <T extends View> void g(h0 h0Var, g0 g0Var, int i10, androidx.compose.ui.unit.e eVar, o0 o0Var, androidx.savedstate.m mVar, androidx.compose.ui.unit.x xVar, z0 z0Var) {
        g.a aVar = androidx.compose.ui.node.g.S;
        q9.o(h0Var, z0Var, aVar.h());
        q9.o(h0Var, g0Var, j.f37383b);
        q9.o(h0Var, eVar, k.f37384b);
        q9.o(h0Var, o0Var, l.f37385b);
        q9.o(h0Var, mVar, m.f37386b);
        q9.o(h0Var, xVar, n.f37387b);
        q9.o(h0Var, Integer.valueOf(i10), aVar.c());
    }
}