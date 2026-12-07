package androidx.compose.foundation.relocation;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/relocation/h;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/relocation/a;", "requester", "<init>", "(Landroidx/compose/foundation/relocation/a;)V", "", "gc", "()V", "Pb", "hc", "Qb", "p", "Landroidx/compose/foundation/relocation/a;", "", "q", "Z", "Ib", "()Z", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n643#2,2:162\n648#2,2:164\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n*L\n146#1:162,2\n153#1:164,2\n*E\n"})
public final class h extends g0.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12745r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private a f12746p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12747q;

    public h(@qd.l a aVar) {
        this.f12746p = aVar;
    }

    private final void gc() {
        a aVar = this.f12746p;
        if (aVar instanceof d) {
            Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((d) aVar).e().remove(this);
        }
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f12747q;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        hc(this.f12746p);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        gc();
    }

    public final void hc(@qd.l a aVar) {
        gc();
        if (aVar instanceof d) {
            ((d) aVar).e().add(this);
        }
        this.f12746p = aVar;
    }
}