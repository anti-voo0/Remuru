package androidx.compose.foundation.text.input;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: InputTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001aK\u0010\u000b\u001a\u00020\u0000*\u00020\u000026\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/c;", "next", "d", "(Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/c;)Landroidx/compose/foundation/text/input/c;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "current", "proposed", "transformation", "b", "(Landroidx/compose/foundation/text/input/c;Lkotlin/jvm/functions/Function2;)Landroidx/compose/foundation/text/input/c;", "La1/d;", "locale", "a", "(Landroidx/compose/foundation/text/input/c;La1/d;)Landroidx/compose/foundation/text/input/c;", "", "maxLength", "c", "(Landroidx/compose/foundation/text/input/c;I)Landroidx/compose/foundation/text/input/c;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {
    @a9
    @qd.l
    public static final c a(@qd.l c cVar, @qd.l a1.d dVar) {
        return new b(cVar, new a(dVar));
    }

    @a9
    @qd.l
    public static final c b(@qd.l c cVar, @qd.l Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
        return new b(cVar, new d(function2));
    }

    @a9
    @qd.l
    public static final c c(@qd.l c cVar, int i10) {
        return new b(cVar, new g(i10));
    }

    @a9
    @qd.l
    public static final c d(@qd.l c cVar, @qd.l c cVar2) {
        return new b(cVar, cVar2);
    }
}