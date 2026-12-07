package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorCompose.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/vector/m;", "Landroidx/compose/runtime/a;", "Landroidx/compose/ui/graphics/vector/l;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/l;)V", "Landroidx/compose/ui/graphics/vector/c;", "u", "(Landroidx/compose/ui/graphics/vector/l;)Landroidx/compose/ui/graphics/vector/c;", "", "index", "instance", "", "w", "(ILandroidx/compose/ui/graphics/vector/l;)V", "v", "count", "b", "(II)V", "r", "()V", "from", "to", "i", "(III)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVectorCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorApplier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
public final class m extends androidx.compose.runtime.a<l> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33272e = androidx.compose.runtime.a.f29549d;

    public m(@qd.l l lVar) {
        super(lVar);
    }

    private final c u(l lVar) {
        if (lVar instanceof c) {
            return (c) lVar;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group");
    }

    @Override // androidx.compose.runtime.h
    public void b(int i10, int i11) {
        u((l) a()).y(i10, i11);
    }

    @Override // androidx.compose.runtime.h
    public void i(int i10, int i11, int i12) {
        u((l) a()).x(i10, i11, i12);
    }

    @Override // androidx.compose.runtime.h
    public /* bridge */ /* synthetic */ void l(int i10, Object obj) {
    }

    @Override // androidx.compose.runtime.a
    protected void r() {
        c cVarU = u((l) p());
        cVarU.y(0, cVarU.h());
    }

    @Override // androidx.compose.runtime.h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void m(int i10, @qd.l l lVar) {
        u((l) a()).r(i10, lVar);
    }

    public void w(int i10, @qd.l l lVar) {
    }
}