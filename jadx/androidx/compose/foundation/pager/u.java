package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerCacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/foundation/pager/u;", "Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "Landroidx/compose/foundation/lazy/layout/t1;", "state", "Lkotlin/Function0;", "", "itemCount", "<init>", "(Landroidx/compose/foundation/lazy/layout/b0;Landroidx/compose/foundation/lazy/layout/t1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/pager/z0;", "layoutInfo", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/k;", "", "Lkotlin/ExtensionFunctionType;", "block", "J", "(Landroidx/compose/foundation/pager/z0;Lkotlin/jvm/functions/Function1;)V", "", "delta", "N", "(FLandroidx/compose/foundation/pager/z0;)V", "O", "(Landroidx/compose/foundation/pager/z0;)V", "q", "Landroidx/compose/foundation/lazy/layout/b0;", "K", "()Landroidx/compose/foundation/lazy/layout/b0;", "r", "Landroidx/compose/foundation/lazy/layout/t1;", "M", "()Landroidx/compose/foundation/lazy/layout/t1;", "s", "Lkotlin/jvm/functions/Function0;", "L", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/foundation/pager/w;", "t", "Landroidx/compose/foundation/pager/w;", "cacheWindowScope", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPagerCacheWindowLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerCacheWindowLogic.kt\nandroidx/compose/foundation/pager/PagerCacheWindowLogic\n*L\n1#1,194:1\n51#1,4:195\n51#1,4:199\n*S KotlinDebug\n*F\n+ 1 PagerCacheWindowLogic.kt\nandroidx/compose/foundation/pager/PagerCacheWindowLogic\n*L\n40#1:195,4\n44#1:199,4\n*E\n"})
public final class u extends androidx.compose.foundation.lazy.layout.i {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f12611u = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.b0 f12612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.t1 f12613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function0<Integer> f12614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final w f12615t;

    public u(@qd.l androidx.compose.foundation.lazy.layout.b0 b0Var, @qd.l androidx.compose.foundation.lazy.layout.t1 t1Var, @qd.l Function0<Integer> function0) {
        super(b0Var, false);
        this.f12612q = b0Var;
        this.f12613r = t1Var;
        this.f12614s = function0;
        this.f12615t = new w(function0);
    }

    private final void J(z0 z0Var, Function1<? super androidx.compose.foundation.lazy.layout.k, Unit> function1) {
        w wVar = this.f12615t;
        wVar.f12627b = z0Var;
        wVar.f12628c = this.f12613r;
        function1.invoke(wVar);
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.b0 K() {
        return this.f12612q;
    }

    @qd.l
    public final Function0<Integer> L() {
        return this.f12614s;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.t1 M() {
        return this.f12613r;
    }

    public final void N(float f10, @qd.l z0 z0Var) {
        w wVar = this.f12615t;
        wVar.f12627b = z0Var;
        wVar.f12628c = this.f12613r;
        A(wVar, -f10);
    }

    public final void O(@qd.l z0 z0Var) {
        w wVar = this.f12615t;
        wVar.f12627b = z0Var;
        wVar.f12628c = this.f12613r;
        B(wVar);
    }
}