package androidx.compose.ui.scrollcapture;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.annotation.x0;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.v4;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.scrollcapture.c;
import androidx.compose.ui.semantics.d0;
import androidx.compose.ui.unit.u;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/scrollcapture/k;", "Landroidx/compose/ui/scrollcapture/c$a;", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/ui/semantics/d0;", "semanticsOwner", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "", "d", "(Landroid/view/View;Landroidx/compose/ui/semantics/d0;Lkotlin/coroutines/CoroutineContext;Ljava/util/function/Consumer;)V", "b", "a", "", "<set-?>", "Landroidx/compose/runtime/e5;", "c", "()Z", "e", "(Z)V", "scrollCaptureInProgress", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@x0(31)
@SourceDebugExtension({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n85#2:233\n117#2,2:234\n1107#3:236\n1085#3,2:237\n563#4:239\n516#4:240\n44#4:241\n472#4:242\n1#5:243\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n*L\n50#1:233\n50#1:234,2\n76#1:236\n76#1:237,2\n85#1:239\n85#1:240\n85#1:241\n85#1:242\n*E\n"})
public final class k implements c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35874b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f35875a = t8.l(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends AdaptedFunctionReference implements Function1<l, Unit> {
        a(Object obj) {
            super(1, obj, androidx.compose.runtime.collection.d.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void e(l lVar) {
            ((androidx.compose.runtime.collection.d) this.f108257a).add(lVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l lVar) {
            e(lVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/scrollcapture/l;", "it", "", "d", "(Landroidx/compose/ui/scrollcapture/l;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<l, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35876b = new b(1);

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(l lVar) {
            return Integer.valueOf(lVar.b());
        }
    }

    /* JADX INFO: compiled from: ScrollCapture.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/scrollcapture/l;", "it", "", "d", "(Landroidx/compose/ui/scrollcapture/l;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<l, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f35877b = new c(1);

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(l lVar) {
            return Integer.valueOf(lVar.d().r());
        }
    }

    private final void e(boolean z10) {
        this.f35875a.setValue(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.ui.scrollcapture.c.a
    public void a() {
        e(false);
    }

    @Override // androidx.compose.ui.scrollcapture.c.a
    public void b() {
        e(true);
    }

    public final boolean c() {
        return ((Boolean) this.f35875a.getValue()).booleanValue();
    }

    public final void d(@qd.l View view, @qd.l d0 d0Var, @qd.l CoroutineContext coroutineContext, @qd.l Consumer<ScrollCaptureTarget> consumer) {
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new l[16], 0);
        m.f(d0Var.e(), 0, new a(dVar), 2, null);
        dVar.m0(ComparisonsKt.h(b.f35876b, c.f35877b));
        l lVar = (l) (dVar.J() != 0 ? dVar.f29587a[dVar.J() - 1] : null);
        if (lVar == null) {
            return;
        }
        androidx.compose.ui.scrollcapture.c cVar = new androidx.compose.ui.scrollcapture.c(lVar.c(), lVar.d(), s0.a(coroutineContext), this, view);
        o0.j jVarB = k0.b(lVar.a());
        long jE = lVar.d().E();
        ScrollCaptureTarget scrollCaptureTargetA = j.a(view, v4.a(u.e(jVarB)), new Point((int) (jE >> 32), (int) (jE & 4294967295L)), h.a(cVar));
        scrollCaptureTargetA.setScrollBounds(v4.a(lVar.d()));
        consumer.accept(scrollCaptureTargetA);
    }
}