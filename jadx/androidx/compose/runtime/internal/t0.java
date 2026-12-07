package androidx.compose.runtime.internal;

import androidx.compose.runtime.internal.s0;
import androidx.compose.runtime.r9;
import androidx.compose.runtime.y5;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a[\u0010\n\u001a\u00020\t2J\u0010\b\u001a&\u0012\"\b\u0001\u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00070\u00040\u0003\"\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00070\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/internal/s0;", "b", "()Landroidx/compose/runtime/internal/s0;", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "pairs", "Landroidx/compose/runtime/y5;", "a", "([Lkotlin/Pair;)Landroidx/compose/runtime/y5;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersistentCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentCompositionLocalMap.kt\nandroidx/compose/runtime/internal/PersistentCompositionLocalMapKt\n+ 2 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n*L\n1#1,84:1\n80#2:85\n*S KotlinDebug\n*F\n+ 1 PersistentCompositionLocalMap.kt\nandroidx/compose/runtime/internal/PersistentCompositionLocalMapKt\n*L\n83#1:85\n*E\n"})
public final class t0 {
    @qd.l
    public static final y5 a(@qd.l Pair<? extends androidx.compose.runtime.r0<Object>, ? extends r9<Object>>... pairArr) {
        s0.f30699i.getClass();
        s0 s0Var = s0.f30701k;
        s0Var.getClass();
        s0.a aVar = new s0.a(s0Var);
        MapsKt.y0(aVar, pairArr);
        return aVar.build();
    }

    @qd.l
    public static final s0 b() {
        s0.f30699i.getClass();
        return s0.f30701k;
    }
}