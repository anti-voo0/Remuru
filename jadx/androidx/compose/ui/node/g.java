package androidx.compose.ui.node;

import androidx.compose.ui.platform.l5;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeUiNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\ba\u0018\u0000 ,2\u00020\u0001:\u0001\u000fR\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010+\u001a\u00020&8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/g;", "", "Landroidx/compose/ui/layout/f1;", "s", "()Landroidx/compose/ui/layout/f1;", "k", "(Landroidx/compose/ui/layout/f1;)V", "measurePolicy", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "d", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "f", "(Landroidx/compose/ui/unit/e;)V", "density", "Landroidx/compose/ui/g0;", "b", "()Landroidx/compose/ui/g0;", "l", "(Landroidx/compose/ui/g0;)V", "modifier", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "p", "(Landroidx/compose/ui/platform/l5;)V", "viewConfiguration", "Landroidx/compose/runtime/z0;", "o", "()Landroidx/compose/runtime/z0;", "n", "(Landroidx/compose/runtime/z0;)V", "compositionLocalMap", "", "h", "()I", "g", "(I)V", "compositeKeyHash", "S", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublishedApi
public interface g {

    @qd.l
    public static final a S = a.f34579a;

    /* JADX INFO: compiled from: ComposeUiNode.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\bR.\u0010\u0015\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R.\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R.\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R.\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R.\u0010 \u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R.\u0010#\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b\"\u0010\u0014R.\u0010%\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\n\u0010\u0014R(\u0010+\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0&¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/ui/node/g$a;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/g;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Constructor", "c", "j", "VirtualConstructor", "Lkotlin/Function2;", "Landroidx/compose/ui/g0;", "", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function2;", "g", "()Lkotlin/jvm/functions/Function2;", "SetModifier", "Landroidx/compose/ui/unit/e;", "e", "SetDensity", "Landroidx/compose/runtime/z0;", "f", "h", "SetResolvedCompositionLocals", "Landroidx/compose/ui/layout/f1;", "SetMeasurePolicy", "Landroidx/compose/ui/unit/x;", "SetLayoutDirection", "Landroidx/compose/ui/platform/l5;", "i", "SetViewConfiguration", "", "SetCompositeKeyHash", "Lkotlin/Function1;", "k", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "ApplyOnDeactivatedNodeAssertion", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34579a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final Function0<g> f34580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final Function0<g> f34581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final Function2<g, androidx.compose.ui.g0, Unit> f34582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final Function2<g, androidx.compose.ui.unit.e, Unit> f34583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final Function2<g, androidx.compose.runtime.z0, Unit> f34584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final Function2<g, androidx.compose.ui.layout.f1, Unit> f34585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final Function2<g, androidx.compose.ui.unit.x, Unit> f34586h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final Function2<g, l5, Unit> f34587i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private static final Function2<g, Integer, Unit> f34588j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final Function1<g, Unit> f34589k;

        /* JADX INFO: renamed from: androidx.compose.ui.node.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/g;", "", "d", "(Landroidx/compose/ui/node/g;)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nComposeUiNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeUiNode.kt\nandroidx/compose/ui/node/ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,62:1\n57#2,4:63\n*S KotlinDebug\n*F\n+ 1 ComposeUiNode.kt\nandroidx/compose/ui/node/ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1\n*L\n56#1:63,4\n*E\n"})
        static final class C0256a extends Lambda implements Function1<g, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0256a f34590b = new C0256a(1);

            C0256a() {
                super(1);
            }

            public final void d(g gVar) {
                l0 l0Var = gVar instanceof l0 ? (l0) gVar : null;
                boolean z10 = false;
                if (l0Var != null && l0Var.c0()) {
                    z10 = true;
                }
                if (z10) {
                    u0.a.i("Apply is called on deactivated node " + gVar);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                d(gVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "", "it", "", "d", "(Landroidx/compose/ui/node/g;I)V"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function2<g, Integer, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f34591b = new b(2);

            b() {
                super(2);
            }

            public final void d(g gVar, int i10) {
                gVar.g(i10);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, Integer num) {
                gVar.g(num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/unit/e;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/unit/e;)V"}, k = 3, mv = {2, 1, 0})
        static final class c extends Lambda implements Function2<g, androidx.compose.ui.unit.e, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final c f34592b = new c(2);

            c() {
                super(2);
            }

            public final void d(g gVar, androidx.compose.ui.unit.e eVar) {
                gVar.f(eVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, androidx.compose.ui.unit.e eVar) {
                gVar.f(eVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/unit/x;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/unit/x;)V"}, k = 3, mv = {2, 1, 0})
        static final class d extends Lambda implements Function2<g, androidx.compose.ui.unit.x, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final d f34593b = new d(2);

            d() {
                super(2);
            }

            public final void d(g gVar, androidx.compose.ui.unit.x xVar) {
                gVar.d(xVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, androidx.compose.ui.unit.x xVar) {
                gVar.d(xVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/layout/f1;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/layout/f1;)V"}, k = 3, mv = {2, 1, 0})
        static final class e extends Lambda implements Function2<g, androidx.compose.ui.layout.f1, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final e f34594b = new e(2);

            e() {
                super(2);
            }

            public final void d(g gVar, androidx.compose.ui.layout.f1 f1Var) {
                gVar.k(f1Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, androidx.compose.ui.layout.f1 f1Var) {
                gVar.k(f1Var);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/g0;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/g0;)V"}, k = 3, mv = {2, 1, 0})
        static final class f extends Lambda implements Function2<g, androidx.compose.ui.g0, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final f f34595b = new f(2);

            f() {
                super(2);
            }

            public final void d(g gVar, androidx.compose.ui.g0 g0Var) {
                gVar.l(g0Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, androidx.compose.ui.g0 g0Var) {
                gVar.l(g0Var);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.node.g$a$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/runtime/z0;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/runtime/z0;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0257g extends Lambda implements Function2<g, androidx.compose.runtime.z0, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0257g f34596b = new C0257g(2);

            C0257g() {
                super(2);
            }

            public final void d(g gVar, androidx.compose.runtime.z0 z0Var) {
                gVar.n(z0Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, androidx.compose.runtime.z0 z0Var) {
                gVar.n(z0Var);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/platform/l5;", "it", "", "d", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/platform/l5;)V"}, k = 3, mv = {2, 1, 0})
        static final class h extends Lambda implements Function2<g, l5, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final h f34597b = new h(2);

            h() {
                super(2);
            }

            public final void d(g gVar, l5 l5Var) {
                gVar.p(l5Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(g gVar, l5 l5Var) {
                gVar.p(l5Var);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/node/l0;", "d", "()Landroidx/compose/ui/node/l0;"}, k = 3, mv = {2, 1, 0})
        static final class i extends Lambda implements Function0<l0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final i f34598b = new i(0);

            i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final l0 invoke() {
                return new l0(true, 0, 2, null);
            }
        }

        static {
            l0.f34638w2.getClass();
            f34580b = l0.A2;
            f34581c = i.f34598b;
            f34582d = f.f34595b;
            f34583e = c.f34592b;
            f34584f = C0257g.f34596b;
            f34585g = e.f34594b;
            f34586h = d.f34593b;
            f34587i = h.f34597b;
            f34588j = b.f34591b;
            f34589k = C0256a.f34590b;
        }

        private a() {
        }

        @qd.l
        public final Function1<g, Unit> a() {
            return f34589k;
        }

        @qd.l
        public final Function0<g> b() {
            return f34580b;
        }

        @qd.l
        public final Function2<g, Integer, Unit> c() {
            return f34588j;
        }

        @qd.l
        public final Function2<g, androidx.compose.ui.unit.e, Unit> d() {
            return f34583e;
        }

        @qd.l
        public final Function2<g, androidx.compose.ui.unit.x, Unit> e() {
            return f34586h;
        }

        @qd.l
        public final Function2<g, androidx.compose.ui.layout.f1, Unit> f() {
            return f34585g;
        }

        @qd.l
        public final Function2<g, androidx.compose.ui.g0, Unit> g() {
            return f34582d;
        }

        @qd.l
        public final Function2<g, androidx.compose.runtime.z0, Unit> h() {
            return f34584f;
        }

        @qd.l
        public final Function2<g, l5, Unit> i() {
            return f34587i;
        }

        @qd.l
        public final Function0<g> j() {
            return f34581c;
        }
    }

    @qd.l
    androidx.compose.ui.unit.e a();

    @qd.l
    androidx.compose.ui.g0 b();

    @qd.l
    l5 c();

    void d(@qd.l androidx.compose.ui.unit.x xVar);

    void f(@qd.l androidx.compose.ui.unit.e eVar);

    void g(int i10);

    @qd.l
    androidx.compose.ui.unit.x getLayoutDirection();

    int h();

    void k(@qd.l androidx.compose.ui.layout.f1 f1Var);

    void l(@qd.l androidx.compose.ui.g0 g0Var);

    void n(@qd.l androidx.compose.runtime.z0 z0Var);

    @qd.l
    androidx.compose.runtime.z0 o();

    void p(@qd.l l5 l5Var);

    @qd.l
    androidx.compose.ui.layout.f1 s();
}