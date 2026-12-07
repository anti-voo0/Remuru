package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.p3;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a'\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0002\u0010\u0005\u001a+\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0001\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/shadow/l;", "a", "b", "", "t", "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {
    @qd.m
    public static final l a(@qd.m l lVar, @qd.m l lVar2, float f10) {
        if (lVar == null && lVar2 == null) {
            return null;
        }
        if (lVar != null) {
            return lVar2 == null ? b(lVar, lVar.i(), f10) : b(lVar, lVar2, f10);
        }
        Intrinsics.m(lVar2);
        return b(lVar2.i(), lVar2, f10);
    }

    @qd.l
    public static final l b(@qd.l l lVar, @qd.l l lVar2, float f10) {
        float fR = androidx.compose.ui.util.f.r(lVar.g(), lVar2.g(), f10);
        float fR2 = androidx.compose.ui.util.f.r(lVar.h(), lVar2.h(), f10);
        long J = androidx.compose.ui.unit.j.J(lVar.f(), lVar2.f(), f10);
        long jQ = j2.q(lVar.e(), lVar2.e(), f10);
        Object objA = p3.f32825a.a(lVar.d(), lVar2.d(), f10);
        return new l(fR, fR2, J, jQ, objA instanceof x1 ? (x1) objA : null, androidx.compose.ui.util.f.r(lVar.b(), lVar2.b(), f10), f10 < 0.5f ? lVar.c() : lVar2.c(), (DefaultConstructorMarker) null);
    }
}