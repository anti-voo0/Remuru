package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.q5;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTileMode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/q5;", "", "a", "(I)Z", "Landroid/graphics/Shader$TileMode;", "b", "(I)Landroid/graphics/Shader$TileMode;", "c", "(Landroid/graphics/Shader$TileMode;)I", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: compiled from: AndroidTileMode.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32547a;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32547a = iArr;
        }
    }

    public static final boolean a(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        q5.f32866b.getClass();
        return i10 != q5.f32870f;
    }

    @qd.l
    public static final Shader.TileMode b(int i10) {
        q5.a aVar = q5.f32866b;
        aVar.getClass();
        if (i10 == q5.f32867c) {
            return Shader.TileMode.CLAMP;
        }
        aVar.getClass();
        if (i10 == q5.f32868d) {
            return Shader.TileMode.REPEAT;
        }
        aVar.getClass();
        if (i10 == q5.f32869e) {
            return Shader.TileMode.MIRROR;
        }
        aVar.getClass();
        if (i10 != q5.f32870f) {
            return Shader.TileMode.CLAMP;
        }
        if (Build.VERSION.SDK_INT < 31) {
            return Shader.TileMode.CLAMP;
        }
        r5.f32892a.getClass();
        return Shader.TileMode.DECAL;
    }

    public static final int c(@qd.l Shader.TileMode tileMode) {
        int i10 = a.f32547a[tileMode.ordinal()];
        if (i10 == 1) {
            q5.f32866b.getClass();
            return q5.f32867c;
        }
        if (i10 == 2) {
            q5.f32866b.getClass();
            return q5.f32869e;
        }
        if (i10 == 3) {
            q5.f32866b.getClass();
            return q5.f32868d;
        }
        if (Build.VERSION.SDK_INT >= 31 && tileMode == Shader.TileMode.DECAL) {
            return r5.f32892a.a();
        }
        q5.f32866b.getClass();
        return q5.f32867c;
    }
}