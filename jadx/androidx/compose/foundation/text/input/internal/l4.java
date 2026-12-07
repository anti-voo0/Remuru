package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MathUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a*\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0005\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u00072\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "right", "Lkotlin/Function0;", "defaultValue", "a", "(IILkotlin/jvm/functions/Function0;)I", "d", "Lo0/g;", "Lo0/j;", "rect1", "rect2", "c", "(JLo0/j;Lo0/j;)I", "rect", "", "b", "(JLo0/j;)F", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class l4 {
    public static final int a(int i10, int i11, @qd.l Function0<Integer> function0) {
        int i12 = i10 + i11;
        return ((i10 ^ i12) & (i11 ^ i12)) < 0 ? function0.invoke().intValue() : i12;
    }

    private static final float b(long j10, o0.j jVar) {
        if (androidx.compose.foundation.text.selection.i3.g(jVar, j10)) {
            return 0.0f;
        }
        float fN = o0.g.n(o0.g.v(jVar.E(), j10));
        if (fN >= Float.MAX_VALUE) {
            fN = Float.MAX_VALUE;
        }
        float fN2 = o0.g.n(o0.g.v(jVar.F(), j10));
        if (fN2 < fN) {
            fN = fN2;
        }
        float fN3 = o0.g.n(o0.g.v(jVar.m(), j10));
        if (fN3 < fN) {
            fN = fN3;
        }
        float fN4 = o0.g.n(o0.g.v(jVar.n(), j10));
        return fN4 < fN ? fN4 : fN;
    }

    public static final int c(long j10, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        float fB = b(j10, jVar);
        float fB2 = b(j10, jVar2);
        if (fB == fB2) {
            return 0;
        }
        return fB < fB2 ? -1 : 1;
    }

    public static final int d(int i10, int i11, @qd.l Function0<Integer> function0) {
        int i12 = i10 - i11;
        return ((i10 ^ i12) & (i11 ^ i10)) < 0 ? function0.invoke().intValue() : i12;
    }
}