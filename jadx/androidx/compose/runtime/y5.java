package androidx.compose.runtime;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: CompositionLocalMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u00052\u00020\u0006:\u0001\u0011J/\u0010\t\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/y5;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "Landroidx/compose/runtime/z0;", "Landroidx/compose/runtime/s0;", "key", "value", "K0", "(Landroidx/compose/runtime/r0;Landroidx/compose/runtime/r9;)Landroidx/compose/runtime/y5;", "Landroidx/compose/runtime/y5$a;", "builder", "()Landroidx/compose/runtime/y5$a;", "T", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "currentValue", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface y5 extends androidx.compose.runtime.external.kotlinx.collections.immutable.h<r0<Object>, r9<Object>>, z0, s0 {

    /* JADX INFO: compiled from: CompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0001J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/y5$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h$a;", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "Landroidx/compose/runtime/y5;", "build", "()Landroidx/compose/runtime/y5;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a extends h.a<r0<Object>, r9<Object>> {
        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.h.a
        @qd.l
        /* JADX INFO: renamed from: build */
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<r0<Object>, r9<Object>> build2();
    }

    @qd.l
    y5 K0(@qd.l r0<Object> r0Var, @qd.l r9<Object> r9Var);

    @Override // androidx.compose.runtime.s0
    default <T> T T(@qd.l r0<T> r0Var) {
        return (T) a1.c(this, r0Var);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.h
    @qd.l
    h.a<r0<Object>, r9<Object>> builder();
}