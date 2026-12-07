package androidx.constraintlayout.compose;

import androidx.compose.runtime.d9;
import androidx.constraintlayout.compose.e2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MotionCarousel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\nR\u00020\u000b0\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/constraintlayout/compose/a2;", "", "", "index", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "d", "(I)Lkotlin/jvm/functions/Function2;", "Landroidx/compose/runtime/d9;", "Landroidx/constraintlayout/compose/e2$b;", "Landroidx/constraintlayout/compose/e2;", "properties", "c", "(ILandroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;", "count", "()I", "", "b", "()Z", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a2 {
    boolean b();

    @qd.l
    Function2<androidx.compose.runtime.h0, Integer, Unit> c(int i10, @qd.l d9<e2.b> d9Var);

    int count();

    @qd.l
    Function2<androidx.compose.runtime.h0, Integer, Unit> d(int i10);
}