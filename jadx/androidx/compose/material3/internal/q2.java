package androidx.compose.material3.internal;

import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.vector.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Icons.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0082\b¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0082\b¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u0015\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0002\b\u0004H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"", "name", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/vector/d$a;", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/ui/graphics/vector/d;", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/vector/d;", "", "autoMirror", "b", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/vector/d;", "", "fillAlpha", "strokeAlpha", "Landroidx/compose/ui/graphics/f4;", "pathFillType", "Landroidx/compose/ui/graphics/vector/f;", "", "pathBuilder", "d", "(Landroidx/compose/ui/graphics/vector/d$a;FFILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/vector/d$a;", "F", "MaterialIconDimension", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Icons.kt\nandroidx/compose/material3/internal/IconsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 4 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,420:1\n123#2:421\n123#2:422\n123#2:423\n123#2:424\n123#2:425\n123#2:426\n640#3,2:427\n653#3,2:429\n655#3,11:435\n653#3,13:446\n73#4,4:431\n*S KotlinDebug\n*F\n+ 1 Icons.kt\nandroidx/compose/material3/internal/IconsKt\n*L\n375#1:421\n376#1:422\n390#1:423\n391#1:424\n390#1:425\n391#1:426\n405#1:427,2\n405#1:429,2\n405#1:435,11\n405#1:446,13\n405#1:431,4\n*E\n"})
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f23409a = 24.0f;

    private static final androidx.compose.ui.graphics.vector.d a(String str, Function1<? super d.a, d.a> function1) {
        return function1.invoke(new d.a(str, f23409a, f23409a, f23409a, f23409a, 0L, 0, false, 224, null)).f();
    }

    private static final androidx.compose.ui.graphics.vector.d b(String str, boolean z10, Function1<? super d.a, d.a> function1) {
        return function1.invoke(new d.a(str, f23409a, f23409a, f23409a, f23409a, 0L, 0, z10, 96, null)).f();
    }

    static androidx.compose.ui.graphics.vector.d c(String str, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return ((d.a) function1.invoke(new d.a(str, f23409a, f23409a, f23409a, f23409a, 0L, 0, z10, 96, null))).f();
    }

    private static final d.a d(d.a aVar, float f10, float f11, int i10, Function1<? super androidx.compose.ui.graphics.vector.f, Unit> function1) {
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        l5 l5Var = new l5(androidx.compose.ui.graphics.h2.f32495c, null);
        n5.f32807b.getClass();
        int i11 = n5.f32808c;
        o5.f32819b.getClass();
        int i12 = o5.f32822e;
        androidx.compose.ui.graphics.vector.f fVar = new androidx.compose.ui.graphics.vector.f();
        function1.invoke(fVar);
        d.a.d(aVar, fVar.f(), i10, "", l5Var, f10, null, f11, 1.0f, i11, i12, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        return aVar;
    }

    static d.a e(d.a aVar, float f10, float f11, int i10, Function1 function1, int i11, Object obj) {
        float f12 = (i11 & 1) != 0 ? 1.0f : f10;
        float f13 = (i11 & 2) != 0 ? 1.0f : f11;
        int iC = (i11 & 4) != 0 ? androidx.compose.ui.graphics.vector.s.c() : i10;
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        l5 l5Var = new l5(androidx.compose.ui.graphics.h2.f32495c, null);
        n5.f32807b.getClass();
        int i12 = n5.f32808c;
        o5.f32819b.getClass();
        int i13 = o5.f32822e;
        androidx.compose.ui.graphics.vector.f fVar = new androidx.compose.ui.graphics.vector.f();
        function1.invoke(fVar);
        d.a.d(aVar, fVar.f(), iC, "", l5Var, f12, null, f13, 1.0f, i12, i13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        return aVar;
    }
}