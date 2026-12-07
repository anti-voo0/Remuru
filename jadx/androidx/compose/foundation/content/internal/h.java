package androidx.compose.foundation.content.internal;

import android.view.DragEvent;
import androidx.compose.ui.draganddrop.j;
import androidx.compose.ui.draganddrop.k;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import qd.l;
import v.h;

/* JADX INFO: compiled from: ReceiveContentDragAndDropNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/content/internal/c;", "receiveContentConfiguration", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "", "dragAndDropRequestPermission", "Landroidx/compose/ui/draganddrop/k;", "b", "(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;", "Lv/h;", "d", "(Landroidx/compose/ui/draganddrop/c;)Lv/h;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: compiled from: ReceiveContentDragAndDropNode.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/foundation/content/internal/h$a", "Landroidx/compose/ui/draganddrop/j;", "Landroidx/compose/ui/draganddrop/c;", "event", "", "F0", "(Landroidx/compose/ui/draganddrop/c;)V", "g6", "Y7", "w1", "", "m3", "(Landroidx/compose/ui/draganddrop/c;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f7864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f7865b;

        /* JADX WARN: Multi-variable type inference failed */
        a(c cVar, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function1) {
            this.f7864a = cVar;
            this.f7865b = function1;
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void F0(androidx.compose.ui.draganddrop.c cVar) {
            this.f7864a.a().b();
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void Y7(androidx.compose.ui.draganddrop.c cVar) {
            this.f7864a.a().a();
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void g6(androidx.compose.ui.draganddrop.c cVar) {
            this.f7864a.a().d();
        }

        @Override // androidx.compose.ui.draganddrop.j
        public boolean m3(androidx.compose.ui.draganddrop.c cVar) {
            this.f7865b.invoke(cVar);
            v.h hVarD = h.d(cVar);
            return !hVarD.equals(this.f7864a.a().c(hVarD));
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void w1(androidx.compose.ui.draganddrop.c cVar) {
            this.f7864a.a().e();
        }
    }

    public static /* synthetic */ boolean a(androidx.compose.ui.draganddrop.c cVar) {
        return true;
    }

    @l
    public static final k b(@l c cVar, @l Function1<? super androidx.compose.ui.draganddrop.c, Unit> function1) {
        return androidx.compose.ui.draganddrop.g.d(new g(), new a(cVar, function1));
    }

    private static final boolean c(androidx.compose.ui.draganddrop.c cVar) {
        return true;
    }

    @l
    public static final v.h d(@l androidx.compose.ui.draganddrop.c cVar) {
        DragEvent dragEventA = cVar.a();
        f1 f1Var = new f1(dragEventA.getClipData());
        g1 g1Var = new g1(dragEventA.getClipDescription());
        h.a.f119190b.getClass();
        return new v.h(f1Var, g1Var, h.a.f119192d, null, 8, null);
    }
}