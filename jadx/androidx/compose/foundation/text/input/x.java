package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.k;
import androidx.compose.foundation.text.r9;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextUndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a5\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0014\u001a\u00020\n*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/d;", "next", "b", "(Landroidx/compose/foundation/text/input/internal/undo/d;Landroidx/compose/foundation/text/input/internal/undo/d;)Landroidx/compose/foundation/text/input/internal/undo/d;", "Landroidx/compose/foundation/text/input/w;", "Landroidx/compose/foundation/text/input/m;", "pre", "post", "Landroidx/compose/foundation/text/input/k$a;", "changes", "", "allowMerge", "", "c", "(Landroidx/compose/foundation/text/input/w;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Z)V", "", "a", "I", "TEXT_UNDO_CAPACITY", "(Landroidx/compose/foundation/text/input/internal/undo/d;)Z", "isNewLineInsert", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f14662a = 100;

    private static final boolean a(androidx.compose.foundation.text.input.internal.undo.d dVar) {
        return Intrinsics.g(dVar.f(), "\n") || Intrinsics.g(dVar.f(), "\r\n");
    }

    @qd.m
    public static final androidx.compose.foundation.text.input.internal.undo.d b(@qd.l androidx.compose.foundation.text.input.internal.undo.d dVar, @qd.l androidx.compose.foundation.text.input.internal.undo.d dVar2) {
        if (!dVar.b() || !dVar2.b() || dVar2.j() < dVar.j() || dVar2.j() - dVar.j() >= r9.a() || a(dVar) || a(dVar2) || dVar.i() != dVar2.i()) {
            return null;
        }
        if (dVar.i() == androidx.compose.foundation.text.input.internal.undo.b.Insert) {
            if (dVar.f().length() + dVar.d() == dVar2.d()) {
                return new androidx.compose.foundation.text.input.internal.undo.d(dVar.d(), "", dVar.f() + dVar2.f(), dVar.g(), dVar2.e(), dVar.j(), false, 64, null);
            }
        }
        if (dVar.i() == androidx.compose.foundation.text.input.internal.undo.b.Delete && dVar.c() == dVar2.c() && (dVar.c() == androidx.compose.foundation.text.input.internal.undo.a.Start || dVar.c() == androidx.compose.foundation.text.input.internal.undo.a.End)) {
            if (dVar.d() == dVar2.h().length() + dVar2.d()) {
                return new androidx.compose.foundation.text.input.internal.undo.d(dVar2.d(), dVar2.h() + dVar.h(), "", dVar.g(), dVar2.e(), dVar.j(), false, 64, null);
            }
            if (dVar.d() == dVar2.d()) {
                return new androidx.compose.foundation.text.input.internal.undo.d(dVar.d(), dVar.h() + dVar2.h(), "", dVar.g(), dVar2.e(), dVar.j(), false, 64, null);
            }
        }
        return null;
    }

    public static final void c(@qd.l w wVar, @qd.l m mVar, @qd.l m mVar2, @qd.l k.a aVar, boolean z10) {
        if (aVar.a() > 1) {
            wVar.h(new androidx.compose.foundation.text.input.internal.undo.d(0, mVar.toString(), mVar2.toString(), mVar.h(), mVar2.h(), 0L, false, 32, null));
            return;
        }
        if (aVar.a() == 1) {
            long jB = aVar.b(0);
            long jC = aVar.c(0);
            if (t4.h(jB) && t4.h(jC)) {
                return;
            }
            wVar.h(new androidx.compose.foundation.text.input.internal.undo.d(t4.l(jB), u4.e(mVar, jB), u4.e(mVar2, jC), mVar.h(), mVar2.h(), 0L, z10, 32, null));
        }
    }

    public static /* synthetic */ void d(w wVar, m mVar, m mVar2, k.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        c(wVar, mVar, mVar2, aVar, z10);
    }
}