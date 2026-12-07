package v;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.modifier.j;
import androidx.compose.ui.modifier.k;
import androidx.compose.ui.node.m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import qd.l;

/* JADX INFO: compiled from: ReceiveContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lv/g;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/node/h;", "Lv/e;", "receiveContentListener", "<init>", "(Lv/e;)V", "", "vc", "s", "Lv/e;", "tc", "()Lv/e;", "uc", "Landroidx/compose/foundation/content/internal/c;", "t", "Landroidx/compose/foundation/content/internal/c;", "receiveContentConfiguration", "Landroidx/compose/ui/modifier/i;", "u", "Landroidx/compose/ui/modifier/i;", "V1", "()Landroidx/compose/ui/modifier/i;", "providedValues", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class g extends m implements j, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f119181v = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @l
    private e f119182s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    private final androidx.compose.foundation.content.internal.c f119183t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    private final androidx.compose.ui.modifier.i f119184u;

    public g(@l e eVar) {
        this.f119182s = eVar;
        androidx.compose.foundation.content.internal.b bVar = new androidx.compose.foundation.content.internal.b(this);
        this.f119183t = bVar;
        this.f119184u = k.d(new Pair(androidx.compose.foundation.content.internal.f.c(), bVar));
        gc(androidx.compose.foundation.content.internal.h.b(bVar, new Function1() { // from class: v.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.foundation.content.internal.a.b(this.f119180a, (androidx.compose.ui.draganddrop.c) obj);
                return Unit.f107790a;
            }
        }));
    }

    public static Unit rc(g gVar, androidx.compose.ui.draganddrop.c cVar) {
        androidx.compose.foundation.content.internal.a.b(gVar, cVar);
        return Unit.f107790a;
    }

    private static final Unit sc(g gVar, androidx.compose.ui.draganddrop.c cVar) {
        androidx.compose.foundation.content.internal.a.b(gVar, cVar);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.modifier.j
    @l
    public androidx.compose.ui.modifier.i V1() {
        return this.f119184u;
    }

    @l
    public final e tc() {
        return this.f119182s;
    }

    public final void uc(@l e eVar) {
        this.f119182s = eVar;
    }

    public final void vc(@l e eVar) {
        this.f119182s = eVar;
    }
}