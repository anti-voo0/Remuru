package androidx.compose.foundation.draganddrop;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/draganddrop/e;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "drawScope", "", "f", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "Landroidx/compose/ui/draw/k;", "scope", "Landroidx/compose/ui/draw/r;", "c", "(Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;", "Landroidx/compose/ui/graphics/layer/c;", "a", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidDragAndDropSource.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8091b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f8092a;

    public static Unit a(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    private static final Unit d(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.layer.c cVar2 = eVar.f8092a;
        Intrinsics.m(cVar2);
        androidx.compose.ui.graphics.layer.e.a(cVar, cVar2);
        return Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.ui.draw.r c(@qd.l androidx.compose.ui.draw.k kVar) {
        androidx.compose.ui.graphics.layer.c cVarG = kVar.G();
        androidx.compose.ui.draw.k.S(kVar, cVarG, null, null, 0L, new c(), 7, null);
        this.f8092a = cVarG;
        return kVar.O(new Function1() { // from class: androidx.compose.foundation.draganddrop.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.e(this.f8089a, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    public final void f(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.layer.c cVar = this.f8092a;
        if (cVar == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if the drag source node was rendered first");
        }
        androidx.compose.ui.graphics.layer.e.a(fVar, cVar);
    }
}