package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.foundation.text.input.k;
import androidx.compose.foundation.text.input.q;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: TextUndoOperation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "Landroidx/compose/foundation/text/input/internal/undo/d;", "op", "", "b", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/internal/undo/d;)V", "a", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextUndoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,171:1\n308#2,11:172\n308#2,11:183\n*S KotlinDebug\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n*L\n114#1:172,11\n122#1:183,11\n*E\n"})
public final class e {
    public static final void a(@l q qVar, @l d dVar) {
        qVar.n().l().e();
        k kVarN = qVar.n();
        kVarN.C(dVar.d(), dVar.h().length() + dVar.d(), dVar.f());
        androidx.compose.foundation.text.input.l.i(kVarN, (int) (dVar.e() >> 32), (int) (dVar.e() & 4294967295L));
        qVar.F(qVar.v(), k.R(qVar.n(), 0L, null, null, null, 15, null), true);
    }

    public static final void b(@l q qVar, @l d dVar) {
        qVar.n().l().e();
        k kVarN = qVar.n();
        kVarN.C(dVar.d(), dVar.f().length() + dVar.d(), dVar.h());
        androidx.compose.foundation.text.input.l.i(kVarN, (int) (dVar.g() >> 32), (int) (dVar.g() & 4294967295L));
        qVar.F(qVar.v(), k.R(qVar.n(), 0L, null, null, null, 15, null), true);
    }
}