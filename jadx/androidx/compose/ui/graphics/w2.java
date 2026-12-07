package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidColorSpace.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/w2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "Landroid/graphics/ColorSpace;", "a", "(Landroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/ColorSpace;", "", "id", "b", "(I)Landroidx/compose/ui/graphics/colorspace/c;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w2 f33451a = new w2();

    private w2() {
    }

    @JvmStatic
    @qd.m
    public static final ColorSpace a(@qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        androidx.compose.ui.graphics.colorspace.k kVar = androidx.compose.ui.graphics.colorspace.k.f32281a;
        if (Intrinsics.g(cVar, kVar.q())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (Intrinsics.g(cVar, kVar.s())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }

    @JvmStatic
    @qd.l
    public static final androidx.compose.ui.graphics.colorspace.c b(int i10) {
        return i10 == ColorSpace.Named.BT2020_HLG.ordinal() ? androidx.compose.ui.graphics.colorspace.k.f32281a.q() : i10 == ColorSpace.Named.BT2020_PQ.ordinal() ? androidx.compose.ui.graphics.colorspace.k.f32281a.s() : androidx.compose.ui.graphics.colorspace.k.f32281a.N();
    }
}