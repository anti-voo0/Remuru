package androidx.compose.ui.draw;

import androidx.collection.a3;
import androidx.collection.n2;
import androidx.compose.ui.graphics.f3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR.\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/draw/d0;", "Landroidx/compose/ui/graphics/f3;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/c;", "b", "()Landroidx/compose/ui/graphics/layer/c;", "layer", "", "c", "(Landroidx/compose/ui/graphics/layer/c;)V", "e", "Landroidx/collection/n2;", "a", "Landroidx/collection/n2;", "allocatedGraphicsLayers", "value", "Landroidx/compose/ui/graphics/f3;", "d", "()Landroidx/compose/ui/graphics/f3;", "f", "(Landroidx/compose/ui/graphics/f3;)V", "graphicsContext", "Landroidx/compose/ui/graphics/shadow/m;", "()Landroidx/compose/ui/graphics/shadow/m;", "shadowContext", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,475:1\n57#2,4:476\n57#2,4:481\n1#3:480\n287#4,6:485\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n*L\n209#1:476,4\n228#1:481,4\n234#1:485,6\n*E\n"})
final class d0 implements f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private n2<androidx.compose.ui.graphics.layer.c> f31909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private f3 f31910b;

    @Override // androidx.compose.ui.graphics.f3
    @qd.l
    public androidx.compose.ui.graphics.shadow.m a() {
        f3 f3Var = this.f31910b;
        if (!(f3Var != null)) {
            u0.a.i("GraphicsContext not provided");
        }
        return f3Var.a();
    }

    @Override // androidx.compose.ui.graphics.f3
    @qd.l
    public androidx.compose.ui.graphics.layer.c b() {
        f3 f3Var = this.f31910b;
        if (!(f3Var != null)) {
            u0.a.i("GraphicsContext not provided");
        }
        androidx.compose.ui.graphics.layer.c cVarB = f3Var.b();
        n2<androidx.compose.ui.graphics.layer.c> n2Var = this.f31909a;
        if (n2Var == null) {
            this.f31909a = a3.h(cVarB);
            return cVarB;
        }
        n2Var.a0(cVarB);
        return cVarB;
    }

    @Override // androidx.compose.ui.graphics.f3
    public void c(@qd.l androidx.compose.ui.graphics.layer.c cVar) {
        f3 f3Var = this.f31910b;
        if (f3Var != null) {
            f3Var.c(cVar);
        }
    }

    @qd.m
    public final f3 d() {
        return this.f31910b;
    }

    public final void e() {
        n2<androidx.compose.ui.graphics.layer.c> n2Var = this.f31909a;
        if (n2Var != null) {
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                c((androidx.compose.ui.graphics.layer.c) objArr[i11]);
            }
            n2Var.l0();
        }
    }

    public final void f(@qd.m f3 f3Var) {
        e();
        this.f31910b = f3Var;
    }
}