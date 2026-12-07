package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: DeviceFontFamilyNameFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/font/t;", "familyName", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "Landroidx/compose/ui/text/font/x;", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)Landroidx/compose/ui/text/font/x;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "DeviceFontFamilyNameFontKt")
public final class v {
    @qd.l
    public static final x a(@qd.l String str, @qd.l v0 v0Var, int i10, @qd.l u0.e eVar) {
        return new u(str, v0Var, i10, eVar, null);
    }

    public static x b(String str, v0 v0Var, int i10, u0.e eVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.b();
        }
        if ((i11 & 8) != 0) {
            eVar = new u0.e(new u0.a[0]);
        }
        return a(str, v0Var, i10, eVar);
    }
}