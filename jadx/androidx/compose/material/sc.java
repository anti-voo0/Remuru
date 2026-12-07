package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MaterialTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/material/sc;", "", "<init>", "()V", "Landroidx/compose/material/a6;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;", "colors", "Landroidx/compose/material/rq;", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;", "typography", "Landroidx/compose/material/li;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/li;", "shapes", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,112:1\n75#2:113\n75#2:114\n75#2:115\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n*L\n98#1:113\n106#1:114\n110#1:115\n*E\n"})
public final class sc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final sc f19294a = new sc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f19295b = 0;

    private sc() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4232, key = -1462282791, startOffset = 4173)
    @qd.l
    @JvmName(name = "getColors")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final a6 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1462282791, i10, -1, "androidx.compose.material.MaterialTheme.<get-colors> (MaterialTheme.kt:97)");
        }
        a6 a6Var = (a6) h0Var.f0(c6.g());
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return a6Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4697, key = -1586253541, startOffset = 4638)
    @qd.l
    @JvmName(name = "getShapes")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final li b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1586253541, i10, -1, "androidx.compose.material.MaterialTheme.<get-shapes> (MaterialTheme.kt:109)");
        }
        li liVar = (li) h0Var.f0(ni.c());
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return liVar;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4517, key = -1630198856, startOffset = 4454)
    @qd.l
    @JvmName(name = "getTypography")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final rq c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1630198856, i10, -1, "androidx.compose.material.MaterialTheme.<get-typography> (MaterialTheme.kt:105)");
        }
        rq rqVar = (rq) h0Var.f0(tq.f());
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return rqVar;
    }
}