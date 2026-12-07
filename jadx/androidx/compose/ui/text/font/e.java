package androidx.compose.ui.text.font;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;
import androidx.compose.runtime.a9;
import androidx.compose.ui.text.font.u0;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: AndroidFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "path", "Landroid/content/res/AssetManager;", "assetManager", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "Landroidx/compose/ui/text/font/x;", "e", "(Ljava/lang/String;Landroid/content/res/AssetManager;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)Landroidx/compose/ui/text/font/x;", "Ljava/io/File;", "file", "b", "(Ljava/io/File;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)Landroidx/compose/ui/text/font/x;", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "a", "(Landroid/os/ParcelFileDescriptor;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)Landroidx/compose/ui/text/font/x;", "", "g", "()V", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "AndroidFontKt")
public final class e {
    @a9
    @qd.l
    @androidx.annotation.x0(26)
    public static final x a(@qd.l ParcelFileDescriptor parcelFileDescriptor, @qd.l v0 v0Var, int i10, @qd.l u0.e eVar) {
        return new b(parcelFileDescriptor, v0Var, i10, eVar, null);
    }

    @a9
    @qd.l
    public static final x b(@qd.l File file, @qd.l v0 v0Var, int i10, @qd.l u0.e eVar) {
        return new c(file, v0Var, i10, eVar, null);
    }

    public static x c(ParcelFileDescriptor parcelFileDescriptor, v0 v0Var, int i10, u0.e eVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        if ((i11 & 8) != 0) {
            eVar = u0.f36539a.b(v0Var, i10, new u0.a[0]);
        }
        return a(parcelFileDescriptor, v0Var, i10, eVar);
    }

    public static x d(File file, v0 v0Var, int i10, u0.e eVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        if ((i11 & 8) != 0) {
            eVar = u0.f36539a.b(v0Var, i10, new u0.a[0]);
        }
        return b(file, v0Var, i10, eVar);
    }

    @a9
    @qd.l
    public static final x e(@qd.l String str, @qd.l AssetManager assetManager, @qd.l v0 v0Var, int i10, @qd.l u0.e eVar) {
        return new a(assetManager, str, v0Var, i10, eVar, null);
    }

    public static x f(String str, AssetManager assetManager, v0 v0Var, int i10, u0.e eVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 8) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        if ((i11 & 16) != 0) {
            eVar = u0.f36539a.b(v0Var, i10, new u0.a[0]);
        }
        return e(str, assetManager, v0Var, i10, eVar);
    }

    private static final void g() {
    }
}