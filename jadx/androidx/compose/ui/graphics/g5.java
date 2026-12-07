package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Shader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0010\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0012\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0018\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001e\u001a\u00060\nj\u0002`\u000b2\n\u0010\u001a\u001a\u00060\nj\u0002`\u000b2\n\u0010\u001b\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lo0/g;", "from", "to", "", "Landroidx/compose/ui/graphics/h2;", "colors", "", "colorStops", "Landroidx/compose/ui/graphics/q5;", "tileMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "center", "radius", "f", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "h", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/l3;", "image", "tileModeX", "tileModeY", "b", "(Landroidx/compose/ui/graphics/l3;II)Landroid/graphics/Shader;", "dst", "src", "Landroidx/compose/ui/graphics/n1;", "blendMode", "a", "(Landroid/graphics/Shader;Landroid/graphics/Shader;I)Landroid/graphics/Shader;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g5 {
    @qd.l
    public static final Shader a(@qd.l Shader shader, @qd.l Shader shader2, int i10) {
        return h1.a(shader, shader2, i10);
    }

    @qd.l
    public static final Shader b(@qd.l l3 l3Var, int i10, int i11) {
        return h1.b(l3Var, i10, i11);
    }

    public static Shader c(l3 l3Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
        }
        if ((i12 & 4) != 0) {
            q5.f32866b.getClass();
            i11 = q5.f32867c;
        }
        return h1.b(l3Var, i10, i11);
    }

    @qd.l
    public static final Shader d(long j10, long j11, @qd.l List<h2> list, @qd.m List<Float> list2, int i10) {
        return h1.c(j10, j11, list, list2, i10);
    }

    public static Shader e(long j10, long j11, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
        }
        return h1.c(j10, j11, list, list3, i10);
    }

    @qd.l
    public static final Shader f(long j10, float f10, @qd.l List<h2> list, @qd.m List<Float> list2, int i10) {
        return h1.d(j10, f10, list, list2, i10);
    }

    public static Shader g(long j10, float f10, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
        }
        return h1.d(j10, f10, list, list3, i10);
    }

    @qd.l
    public static final Shader h(long j10, @qd.l List<h2> list, @qd.m List<Float> list2) {
        return h1.e(j10, list, list2);
    }

    public static Shader i(long j10, List list, List list2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        return h1.e(j10, list, list2);
    }
}