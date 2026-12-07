package androidx.compose.ui.graphics.layer;

import android.view.View;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/layer/m0;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)Z", "Ljava/lang/reflect/Method;", "b", "Ljava/lang/reflect/Method;", "rebuildOutlineMethod", "c", "Z", "hasRetrievedMethod", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m0 f32726a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static Method f32727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f32728c;

    private m0() {
    }

    public final boolean a(@qd.l View view) {
        view.invalidateOutline();
        return true;
    }
}