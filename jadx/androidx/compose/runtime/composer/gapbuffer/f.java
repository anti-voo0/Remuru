package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.o0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GapAnchor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/g;", "Landroidx/compose/runtime/composer/gapbuffer/e;", "a", "(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f {
    @qd.l
    public static final e a(@qd.l androidx.compose.runtime.g gVar) {
        e eVar = gVar instanceof e ? (e) gVar : null;
        if (eVar != null) {
            return eVar;
        }
        throw o0.a("Inconsistent composition");
    }
}