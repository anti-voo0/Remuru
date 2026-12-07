package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a9\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0014\u001a\u00020\u00012\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/f5;", "f", "(Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/f5;", "", "Landroidx/compose/ui/graphics/h2;", "left", "right", "", "t", "b", "(Ljava/util/List;Ljava/util/List;F)Ljava/util/List;", "d", "c", "Lo0/g;", "e", "(JJF)J", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "shader", "a", "(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/BrushKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,872:1\n266#2,2:873\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/BrushKt\n*L\n696#1:873,2\n*E\n"})
public final class y1 {

    /* JADX INFO: compiled from: Brush.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/graphics/y1$a", "Landroidx/compose/ui/graphics/f5;", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends f5 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Shader f33478i;

        a(Shader shader) {
            this.f33478i = shader;
        }

        @Override // androidx.compose.ui.graphics.f5
        public Shader d(long j10) {
            return this.f33478i;
        }
    }

    @qd.l
    public static final f5 a(@qd.l Shader shader) {
        return new a(shader);
    }

    @qd.l
    public static final List<h2> b(@qd.l List<h2> list, @qd.l List<h2> list2, float f10) {
        int iMax = Math.max(list.size(), list2.size());
        ArrayList arrayList = new ArrayList(iMax);
        for (int i10 = 0; i10 < iMax; i10++) {
            arrayList.add(h2.n(j2.q(list.get(Math.min(i10, list.size() - 1)).M(), list2.get(Math.min(i10, list2.size() - 1)).M(), f10)));
        }
        return arrayList;
    }

    @qd.l
    public static final List<Float> c(@qd.l List<Float> list, @qd.l List<Float> list2, float f10) {
        int iMax = Math.max(list.size(), list2.size());
        ArrayList arrayList = new ArrayList(iMax);
        for (int i10 = 0; i10 < iMax; i10++) {
            arrayList.add(Float.valueOf(androidx.compose.ui.util.f.r(list.get(Math.min(i10, list.size() - 1)).floatValue(), list2.get(Math.min(i10, list2.size() - 1)).floatValue(), f10)));
        }
        return arrayList;
    }

    @qd.m
    public static final List<Float> d(@qd.m List<Float> list, @qd.m List<Float> list2, float f10) {
        if (list2 == null || list == null) {
            return null;
        }
        return c(list, list2, f10);
    }

    public static final long e(long j10, long j11, float f10) {
        return (((((j10 & o0.d.f114478c) ^ o0.d.f114478c) - o0.d.f114482g) & (-9223372034707292160L)) == 0 && (((o0.d.f114478c ^ (j11 & o0.d.f114478c)) - o0.d.f114482g) & (-9223372034707292160L)) == 0) ? o0.h.h(j10, j11, f10) : f10 < 0.5f ? j10 : j11;
    }

    @qd.l
    public static final f5 f(@qd.l x1 x1Var) {
        if (x1Var instanceof f5) {
            return (f5) x1Var;
        }
        if (!(x1Var instanceof l5)) {
            throw new NoWhenBranchMatchedException();
        }
        l5 l5Var = (l5) x1Var;
        return (f5) x1.a.t(x1.f33459c, CollectionsKt.Q(h2.n(l5Var.d()), h2.n(l5Var.d())), 0.0f, 0.0f, 0, 14, null);
    }
}