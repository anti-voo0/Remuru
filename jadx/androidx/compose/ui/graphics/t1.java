package androidx.compose.ui.graphics;

import android.graphics.BlendModeColorFilter;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidColorFilter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/t1;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroid/graphics/BlendModeColorFilter;", "a", "(JI)Landroid/graphics/BlendModeColorFilter;", "androidBlendModeColorFilter", "Landroidx/compose/ui/graphics/o1;", "b", "(Landroid/graphics/BlendModeColorFilter;)Landroidx/compose/ui/graphics/o1;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(29)
final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t1 f32970a = new t1();

    private t1() {
    }

    @qd.l
    public final BlendModeColorFilter a(long j10, int i10) {
        s1.a();
        return r1.a(j2.t(j10), f0.b(i10));
    }

    @qd.l
    public final o1 b(@qd.l BlendModeColorFilter blendModeColorFilter) {
        return new o1(j2.b(blendModeColorFilter.getColor()), f0.c(blendModeColorFilter.getMode()), blendModeColorFilter, null);
    }
}