package androidx.compose.ui.graphics.colorspace;

import androidx.collection.a2;
import androidx.collection.r0;
import androidx.compose.ui.graphics.colorspace.r;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Connector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a(\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"", "src", "dst", "Landroidx/compose/ui/graphics/colorspace/r;", "renderIntent", "a", "(III)I", "Landroidx/collection/a2;", "Landroidx/compose/ui/graphics/colorspace/l;", "Landroidx/collection/a2;", "b", "()Landroidx/collection/a2;", "Connectors", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n*L\n1#1,328:1\n326#1:329\n326#1:330\n326#1:331\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n*L\n315#1:329\n317#1:330\n319#1:331\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a2<l> f32319a;

    static {
        k kVar = k.f32281a;
        int iD = kVar.K().d();
        int iD2 = kVar.K().d();
        r.a aVar = r.f32358b;
        aVar.getClass();
        int i10 = iD | (iD2 << 6) | (r.f32359c << 12);
        l lVarC = l.f32307g.c(kVar.K());
        int iD3 = kVar.K().d();
        int iD4 = kVar.H().d();
        aVar.getClass();
        int i11 = iD3 | (iD4 << 6) | (r.f32359c << 12);
        j0 j0VarK = kVar.K();
        c cVarH = kVar.H();
        aVar.getClass();
        DefaultConstructorMarker defaultConstructorMarker = null;
        l lVar = new l(j0VarK, cVarH, r.f32359c, defaultConstructorMarker);
        int iD5 = kVar.H().d();
        int iD6 = kVar.K().d();
        aVar.getClass();
        int i12 = iD5 | (iD6 << 6) | (r.f32359c << 12);
        c cVarH2 = kVar.H();
        j0 j0VarK2 = kVar.K();
        aVar.getClass();
        f32319a = r0.m(i10, lVarC, i11, lVar, i12, new l(cVarH2, j0VarK2, r.f32359c, defaultConstructorMarker));
    }

    public static final int a(int i10, int i11, int i12) {
        return i10 | (i11 << 6) | (i12 << 12);
    }

    @qd.l
    public static final a2<l> b() {
        return f32319a;
    }
}