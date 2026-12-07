package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.composer.gapbuffer.q;
import androidx.compose.runtime.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a:\u0010\u0016\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0019\u001a\u00020\u0018*\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c*\f\b\u0000\u0010\u001d\"\u00020\u00052\u00020\u0005¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Landroidx/compose/runtime/h;", "", "applier", "", "index", "", "j", "(Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/h;I)V", "h", "(Landroidx/compose/runtime/composer/gapbuffer/q;)I", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "i", "(Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/h;)I", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "writer", "location", "Lkotlin/Function0;", "block", "l", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/composer/gapbuffer/e;Lkotlin/jvm/functions/Function0;)V", "", "f", "(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/composer/gapbuffer/e;)Ljava/lang/Throwable;", "k", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/gapbuffer/q;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "IntParameter", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/OperationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1159:1\n1416#2:1160\n1395#2,4:1161\n1416#2:1165\n1395#2,4:1166\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/OperationKt\n*L\n1082#1:1160\n1082#1:1161,4\n1098#1:1165\n1098#1:1166,4\n*E\n"})
public final class j {

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"androidx/compose/runtime/composer/gapbuffer/changelist/j$a", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "", "currentOffset", "", "Landroidx/compose/runtime/tooling/d;", "l", "(Ljava/lang/Integer;)Ljava/util/List;", "", "c", "()Z", "sourceInformationEnabled", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f29717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f29718b;

        a(h hVar, q qVar) {
            this.f29717a = hVar;
            this.f29718b = qVar;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
        public boolean c() {
            return this.f29717a.c();
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
        public List<androidx.compose.runtime.tooling.d> l(Integer num) {
            List<androidx.compose.runtime.tooling.d> listL = this.f29717a.l(null);
            int iL0 = this.f29718b.l0();
            if (iL0 < 0) {
                return listL;
            }
            q qVar = this.f29718b;
            return CollectionsKt.I4(androidx.compose.runtime.tooling.c.b(qVar, num, iL0, Integer.valueOf(qVar.Z0(iL0))), listL);
        }
    }

    public static final h e(h hVar, q qVar) {
        return new a(hVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final h hVar, final q qVar, final androidx.compose.runtime.composer.gapbuffer.e eVar) {
        if (hVar == null) {
            return th;
        }
        androidx.compose.runtime.tooling.e.f(th, new Function0() { // from class: androidx.compose.runtime.composer.gapbuffer.changelist.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j.g(eVar, qVar, hVar);
            }
        });
        return th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.tooling.a g(androidx.compose.runtime.composer.gapbuffer.e eVar, q qVar, h hVar) {
        if (eVar != null) {
            qVar.q1(eVar);
        }
        List listC = androidx.compose.runtime.tooling.c.c(qVar, null, 0, null, 7, null);
        androidx.compose.runtime.tooling.d dVar = (androidx.compose.runtime.tooling.d) CollectionsKt.A3(listC);
        Integer numG = dVar != null ? dVar.g() : null;
        List<androidx.compose.runtime.tooling.d> listL = hVar.l(numG);
        if (numG != null && !listL.isEmpty()) {
            listL = CollectionsKt.I4(CollectionsKt.l(androidx.compose.runtime.tooling.d.e((androidx.compose.runtime.tooling.d) CollectionsKt.G2(listL), 0, null, numG, 3, null)), CollectionsKt.g2(listL, 1));
        }
        return new androidx.compose.runtime.tooling.a(CollectionsKt.I4(listC, listL), hVar.c());
    }

    private static final int h(q qVar) {
        int iI0 = qVar.i0();
        int iL0 = qVar.l0();
        while (iL0 >= 0 && !qVar.I0(iL0)) {
            iL0 = qVar.Z0(iL0);
        }
        int iU0 = iL0 + 1;
        int iX0 = 0;
        while (iU0 < iI0) {
            if (qVar.B0(iI0, iU0)) {
                if (qVar.I0(iU0)) {
                    iX0 = 0;
                }
                iU0++;
            } else {
                iX0 += qVar.I0(iU0) ? 1 : qVar.X0(iU0);
                iU0 += qVar.u0(iU0);
            }
        }
        return iX0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(q qVar, androidx.compose.runtime.composer.gapbuffer.e eVar, androidx.compose.runtime.h<Object> hVar) {
        int iE = qVar.E(eVar);
        if (!(qVar.i0() < iE)) {
            j0.d("Check failed");
        }
        j(qVar, hVar, iE);
        int iH = h(qVar);
        while (qVar.i0() < iE) {
            if (qVar.A0(iE)) {
                if (qVar.H0()) {
                    hVar.n(qVar.V0(qVar.i0()));
                    iH = 0;
                }
                qVar.H1();
            } else {
                iH += qVar.v1();
            }
        }
        if (!(qVar.i0() == iE)) {
            j0.d("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(q qVar, androidx.compose.runtime.h<Object> hVar, int i10) {
        while (!qVar.C0(i10)) {
            qVar.w1();
            if (qVar.I0(qVar.l0())) {
                hVar.o();
            }
            qVar.W();
        }
    }

    private static final h k(h hVar, q qVar) {
        return new a(hVar, qVar);
    }

    private static final void l(h hVar, q qVar, androidx.compose.runtime.composer.gapbuffer.e eVar, Function0<Unit> function0) throws Throwable {
        try {
            function0.invoke();
        } catch (Throwable th) {
            throw f(th, hVar, qVar, eVar);
        }
    }
}