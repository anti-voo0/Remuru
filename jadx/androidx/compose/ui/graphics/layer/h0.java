package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayerSnapshot.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/h0;", "Landroidx/compose/ui/graphics/layer/g0;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "Landroid/graphics/Bitmap;", "a", "(Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLayerSnapshot.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV21\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,220:1\n54#2:221\n59#2:223\n85#3:222\n90#3:224\n*S KotlinDebug\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV21\n*L\n114#1:221\n114#1:223\n114#1:222\n114#1:224\n*E\n"})
public final class h0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h0 f32710a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32711b = 0;

    private h0() {
    }

    @Override // androidx.compose.ui.graphics.layer.g0
    @qd.m
    public Object a(@qd.l c cVar, @qd.l Continuation<? super Bitmap> continuation) {
        long jF = cVar.F();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (jF >> 32), (int) (jF & 4294967295L), Bitmap.Config.ARGB_8888);
        cVar.h(androidx.compose.ui.graphics.h0.b(new Canvas(bitmapCreateBitmap)), null);
        return bitmapCreateBitmap;
    }
}