package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.n0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BringIntoViewRequestPriorityQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ@\u0010\u0012\u001a\u00020\u00102#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0003J@\u0010\u0015\u001a\u00020\u00102#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/gestures/j0;", "", "<init>", "()V", "", "h", "()Z", "Landroidx/compose/foundation/gestures/n0$a;", "request", "d", "(Landroidx/compose/foundation/gestures/n0$a;)Z", "Lkotlin/Function1;", "Lo0/j;", "Lkotlin/ParameterName;", "name", "bounds", "", "block", "f", "(Lkotlin/jvm/functions/Function1;)V", "i", "j", "", "cause", "c", "(Ljava/lang/Throwable;)V", "Landroidx/compose/runtime/collection/d;", "a", "Landroidx/compose/runtime/collection/d;", "requests", "", "g", "()I", "size", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBringIntoViewRequestPriorityQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,137:1\n1107#2:138\n1085#2,2:139\n516#3:141\n48#3:142\n472#3:143\n472#3:144\n448#3,8:145\n48#3:153\n472#3:154\n519#3:155\n44#3:156\n588#3:157\n472#3:158\n516#3:161\n13472#4,2:159\n51#5,4:162\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n*L\n43#1:138\n43#1:139,2\n48#1:141\n72#1:142\n73#1:143\n92#1:144\n108#1:145,8\n112#1:153\n113#1:154\n120#1:155\n122#1:156\n133#1:157\n133#1:158\n134#1:161\n133#1:159,2\n134#1:162,4\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8600b = androidx.compose.runtime.collection.d.f29586d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<n0.a> f8601a = new androidx.compose.runtime.collection.d<>(new n0.a[16], 0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(j0 j0Var, n0.a aVar, Throwable th) {
        j0Var.f8601a.remove(aVar);
        return Unit.f107790a;
    }

    public final void c(@qd.m Throwable th) {
        androidx.compose.runtime.collection.d<n0.a> dVar = this.f8601a;
        int iJ = dVar.J();
        kotlinx.coroutines.n[] nVarArr = new kotlinx.coroutines.n[iJ];
        for (int i10 = 0; i10 < iJ; i10++) {
            nVarArr[i10] = dVar.f29587a[i10].a();
        }
        for (int i11 = 0; i11 < iJ; i11++) {
            nVarArr[i11].i(th);
        }
        if (this.f8601a.J() == 0) {
            return;
        }
        androidx.compose.foundation.internal.g.i("uncancelled requests present");
    }

    public final boolean d(@qd.l final n0.a aVar) {
        o0.j jVarInvoke = aVar.b().invoke();
        if (jVarInvoke == null) {
            kotlinx.coroutines.n<Unit> nVarA = aVar.a();
            Result.Companion companion = Result.f107742b;
            nVarA.resumeWith(Unit.f107790a);
            return false;
        }
        aVar.a().Y(new Function1() { // from class: androidx.compose.foundation.gestures.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j0.e(this.f8541a, aVar, (Throwable) obj);
            }
        });
        IntRange intRangeW1 = RangesKt.W1(0, this.f8601a.J());
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ <= iL) {
            while (true) {
                o0.j jVarInvoke2 = this.f8601a.f29587a[iL].b().invoke();
                if (jVarInvoke2 != null) {
                    o0.j jVarK = jVarInvoke.K(jVarInvoke2);
                    if (jVarK.equals(jVarInvoke)) {
                        this.f8601a.add(iL + 1, aVar);
                        return true;
                    }
                    if (!jVarK.equals(jVarInvoke2)) {
                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int iJ2 = this.f8601a.J() - 1;
                        if (iJ2 <= iL) {
                            while (true) {
                                this.f8601a.f29587a[iL].a().i(cancellationException);
                                if (iJ2 == iL) {
                                    break;
                                }
                                iJ2++;
                            }
                        }
                    }
                }
                if (iL == iJ) {
                    break;
                }
                iL--;
            }
        }
        this.f8601a.add(0, aVar);
        return true;
    }

    public final void f(@qd.l Function1<? super o0.j, Unit> function1) {
        androidx.compose.runtime.collection.d<n0.a> dVar = this.f8601a;
        int iJ = dVar.J() - 1;
        n0.a[] aVarArr = dVar.f29587a;
        if (iJ < aVarArr.length) {
            while (iJ >= 0) {
                function1.invoke(aVarArr[iJ].b().invoke());
                iJ--;
            }
        }
    }

    public final int g() {
        return this.f8601a.J();
    }

    public final boolean h() {
        return this.f8601a.J() == 0;
    }

    public final void i() {
        IntRange intRangeW1 = RangesKt.W1(0, this.f8601a.J());
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ <= iL) {
            while (true) {
                kotlinx.coroutines.n<Unit> nVarA = this.f8601a.f29587a[iJ].a();
                Unit unit = Unit.f107790a;
                Result.Companion companion = Result.f107742b;
                nVarA.resumeWith(unit);
                if (iJ == iL) {
                    break;
                } else {
                    iJ++;
                }
            }
        }
        this.f8601a.clear();
    }

    public final void j(@qd.l Function1<? super o0.j, Boolean> function1) {
        while (this.f8601a.J() != 0 && function1.invoke(this.f8601a.Q().b().invoke()).booleanValue()) {
            kotlinx.coroutines.n<Unit> nVarA = ((n0.a) i0.a(this.f8601a, 1)).a();
            Unit unit = Unit.f107790a;
            Result.Companion companion = Result.f107742b;
            nVarA.resumeWith(unit);
        }
    }
}