package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@m2
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0006J\u0019\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u0014J\u0019\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010\"\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0014\u0010$\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001d\u0082\u0001\u0001%ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/l3;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/foundation/layout/y2;", "value", "", "O2", "(I)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "T0", "(Landroidx/compose/ui/layout/a;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "z8", "(Lkotlin/jvm/functions/Function1;)V", "n5", "", "Ea", "(F)V", "U9", "Landroidx/compose/foundation/layout/z2;", "o3", "(J)V", "Landroidx/compose/ui/unit/i;", "V8", "D4", "Q6", "()I", "flexBoxMainAxisMax", "W6", "flexBoxMainAxisMin", "x2", "flexBoxCrossAxisMax", "b2", "flexBoxCrossAxisMin", "Landroidx/compose/foundation/layout/w8;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface l3 extends androidx.compose.ui.unit.e {
    void D4(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    void Ea(@androidx.annotation.x(from = 0.0d) float f10);

    void O2(int i10);

    int Q6();

    void T0(@qd.l androidx.compose.ui.layout.a aVar);

    void U9(@androidx.annotation.x(from = 0.0d) float f10);

    void V8(float f10);

    int W6();

    int b2();

    void n5(int i10);

    void o3(long j10);

    int x2();

    void z8(@qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1);
}