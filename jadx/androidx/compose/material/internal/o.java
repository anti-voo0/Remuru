package androidx.compose.material.internal;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.vector.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Icons.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/material/internal/o;", "", "<init>", "()V", "a", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o f17694a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17695b = 0;

    /* JADX INFO: compiled from: Icons.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/material/internal/o$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/vector/d;", "b", "Landroidx/compose/ui/graphics/vector/d;", "_arrowDropDown", "a", "()Landroidx/compose/ui/graphics/vector/d;", "ArrowDropDown", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Icons.kt\nandroidx/compose/material/internal/Icons$Filled\n+ 2 Icons.kt\nandroidx/compose/material/internal/IconsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 5 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,87:1\n64#2:88\n57#2,3:89\n60#2,3:93\n67#2,16:96\n84#2:131\n65#2:132\n123#3:92\n640#4,2:112\n653#4,2:114\n655#4,11:120\n73#5,4:116\n*S KotlinDebug\n*F\n+ 1 Icons.kt\nandroidx/compose/material/internal/Icons$Filled\n*L\n38#1:88\n38#1:89,3\n38#1:93,3\n39#1:96,16\n39#1:131\n38#1:132\n38#1:92\n39#1:112,2\n39#1:114,2\n39#1:120,11\n39#1:116,4\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f17696a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private static androidx.compose.ui.graphics.vector.d f17697b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f17698c = 8;

        private a() {
        }

        @qd.l
        public final androidx.compose.ui.graphics.vector.d a() {
            androidx.compose.ui.graphics.vector.d dVar = f17697b;
            if (dVar != null) {
                Intrinsics.m(dVar);
                return dVar;
            }
            d.a aVar = new d.a("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224, null);
            int iC = androidx.compose.ui.graphics.vector.s.c();
            h2.f32494b.getClass();
            l5 l5Var = new l5(h2.f32495c, null);
            n5.f32807b.getClass();
            int i10 = n5.f32808c;
            o5.f32819b.getClass();
            int i11 = o5.f32822e;
            androidx.compose.ui.graphics.vector.f fVar = new androidx.compose.ui.graphics.vector.f();
            fVar.k(7.0f, 10.0f);
            fVar.j(5.0f, 5.0f);
            fVar.j(5.0f, -5.0f);
            fVar.c();
            d.a.d(aVar, fVar.f(), iC, "", l5Var, 1.0f, null, 1.0f, 1.0f, i10, i11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
            androidx.compose.ui.graphics.vector.d dVarF = aVar.f();
            f17697b = dVarF;
            return dVarF;
        }
    }

    private o() {
    }
}