package androidx.compose.ui.graphics;

import android.graphics.PathEffect;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidPathEffect.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/w0;", "Landroidx/compose/ui/graphics/e4;", "Landroid/graphics/PathEffect;", "nativePathEffect", "<init>", "(Landroid/graphics/PathEffect;)V", "b", "Landroid/graphics/PathEffect;", "a", "()Landroid/graphics/PathEffect;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class w0 implements e4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33444c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final PathEffect f33445b;

    public w0(@qd.l PathEffect pathEffect) {
        this.f33445b = pathEffect;
    }

    @qd.l
    public final PathEffect a() {
        return this.f33445b;
    }
}