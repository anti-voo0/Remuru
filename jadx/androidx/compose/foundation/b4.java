package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/b4;", "Landroidx/compose/ui/draw/p;", "Landroidx/compose/foundation/x3;", "indicationInstance", "<init>", "(Landroidx/compose/foundation/x3;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "a", "Landroidx/compose/foundation/x3;", "()Landroidx/compose/foundation/x3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationModifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
final class b4 implements androidx.compose.ui.draw.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x3 f7835a;

    public b4(@qd.l x3 x3Var) {
        this.f7835a = x3Var;
    }

    @Override // androidx.compose.ui.draw.p
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f7835a.a(cVar);
    }

    @qd.l
    public final x3 a() {
        return this.f7835a;
    }
}