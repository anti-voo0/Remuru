package androidx.navigation.compose;

import androidx.compose.animation.l2;
import androidx.navigation.c2;
import androidx.navigation.compose.e;
import androidx.navigation.d2;
import androidx.navigation.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ComposeNavigatorDestinationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fB^\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0010\u0012\u001b\u0010\u0015\u001a\u0017\u0012\u0004\u0012\u00020\u0012\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0013¢\u0006\u0002\b\u00140\u0011\u0012\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eRB\u0010(\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0 \u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u001f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'RB\u0010-\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0 \u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\u001f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'RB\u00101\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0 \u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u001f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'RB\u00105\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0 \u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\u001f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'RB\u0010:\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0 \u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u001f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010#\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'¨\u0006;"}, d2 = {"Landroidx/navigation/compose/f;", "Landroidx/navigation/c2;", "Landroidx/navigation/compose/e$b;", "Landroidx/navigation/compose/e;", "navigator", "", "route", "Lkotlin/Function2;", "Landroidx/compose/animation/k;", "Landroidx/navigation/p0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Landroidx/navigation/compose/e;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Landroidx/navigation/compose/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)V", "w", "()Landroidx/navigation/compose/e$b;", "q", "i", "Landroidx/navigation/compose/e;", "composeNavigator", "j", "Lkotlin/jvm/functions/Function4;", "Lkotlin/Function1;", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/n0;", "k", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "x", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/p0;", "l", "s", "y", "exitTransition", "m", "t", "z", "popEnterTransition", "n", "u", "A", "popExitTransition", "Landroidx/compose/animation/l2;", "o", "v", "B", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f extends c2<e.b> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f58789p = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e f58790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> f58794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> f58795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> f58796o;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.l e eVar, @qd.l String str, @qd.l Function4<? super androidx.compose.animation.k, ? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        super(eVar, str);
        this.f58790i = eVar;
        this.f58791j = function4;
    }

    public final void A(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
        this.f58795n = function1;
    }

    public final void B(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> function1) {
        this.f58796o = function1;
    }

    @Override // androidx.navigation.c2
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e.b d() {
        e.b bVar = (e.b) super.d();
        bVar.B0(this.f58792k);
        bVar.C0(this.f58793l);
        bVar.D0(this.f58794m);
        bVar.E0(this.f58795n);
        bVar.F0(this.f58796o);
        return bVar;
    }

    @qd.m
    public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> r() {
        return this.f58792k;
    }

    @qd.m
    public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> s() {
        return this.f58793l;
    }

    @qd.m
    public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> t() {
        return this.f58794m;
    }

    @qd.m
    public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> u() {
        return this.f58795n;
    }

    @qd.m
    public final Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> v() {
        return this.f58796o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.navigation.c2
    @qd.l
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public e.b o() {
        return new e.b(this.f58790i, this.f58791j);
    }

    public final void x(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
        this.f58792k = function1;
    }

    public final void y(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1) {
        this.f58793l = function1;
    }

    public final void z(@qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1) {
        this.f58794m = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.l e eVar, @qd.l KClass<?> kClass, @qd.l Map<KType, g3<?>> map, @qd.l Function4<? super androidx.compose.animation.k, ? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        super(eVar, kClass, map);
        this.f58790i = eVar;
        this.f58791j = function4;
    }
}