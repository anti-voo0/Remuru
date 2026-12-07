package androidx.compose.ui.semantics;

import androidx.compose.ui.platform.g5;
import androidx.compose.ui.platform.n2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a4\u0010\u000b\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\b*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\u00060\u0014j\u0002`\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"", "d", "()I", "Landroidx/compose/ui/g0;", "", "mergeDescendants", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/k0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "e", "(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/platform/n2;", "Landroidx/compose/ui/semantics/s;", "semanticsConfiguration", "b", "(Landroidx/compose/ui/platform/n2;Landroidx/compose/ui/semantics/s;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/compose/ui/platform/AtomicInt;", "a", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastIdentifier", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifier.kt\nandroidx/compose/ui/semantics/SemanticsModifierKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1193#2,2:234\n1267#2,4:236\n*S KotlinDebug\n*F\n+ 1 SemanticsModifier.kt\nandroidx/compose/ui/semantics/SemanticsModifierKt\n*L\n231#1:234,2\n231#1:236,4\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static AtomicInteger f36051a = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(n2 n2Var, s sVar) {
        g5 g5VarB = n2Var.b();
        int iJ = MapsKt.j(CollectionsKt.d0(sVar, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        for (Map.Entry<? extends j0<?>, ? extends Object> entry : sVar) {
            Pair pair = new Pair(entry.getKey().c(), entry.getValue());
            linkedHashMap.put(pair.e(), pair.f());
        }
        g5VarB.c("properties", linkedHashMap);
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super k0, Unit> function1) {
        return g0Var.w3(new c(function1));
    }

    public static final int d() {
        return f36051a.addAndGet(1);
    }

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.l Function1<? super k0, Unit> function1) {
        return g0Var.w3(new b(z10, function1));
    }

    public static /* synthetic */ androidx.compose.ui.g0 f(androidx.compose.ui.g0 g0Var, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(g0Var, z10, function1);
    }
}