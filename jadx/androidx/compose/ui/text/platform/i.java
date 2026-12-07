package androidx.compose.ui.text.platform;

import android.text.TextUtils;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.r0;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.y0;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidParagraphIntrinsics.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/style/o;", "textDirection", "La1/e;", "localeList", "", "d", "(ILa1/e;)I", "", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/r0;", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/r0;", "", "c", "(Landroidx/compose/ui/text/v4;)Z", "hasEmojiCompat", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class i {
    @qd.l
    public static final r0 a(@qd.l String str, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l List<f.e<w0>> list2, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
        return new h(str, v4Var, list, list2, bVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(v4 v4Var) {
        y0 y0VarA;
        b1 b1VarM = v4Var.M();
        androidx.compose.ui.text.w wVarD = (b1VarM == null || (y0VarA = b1VarM.a()) == null) ? null : androidx.compose.ui.text.w.d(y0VarA.b());
        androidx.compose.ui.text.w.f37133b.getClass();
        int i10 = androidx.compose.ui.text.w.f37135d;
        boolean z10 = false;
        if (wVarD != null && wVarD.j() == i10) {
            z10 = true;
        }
        return !z10;
    }

    public static final int d(int i10, @qd.m a1.e eVar) {
        Locale localeB;
        o.a aVar = androidx.compose.ui.text.style.o.f37062b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.o.f37066f) {
            return 2;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.o.f37067g) {
            return 3;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.o.f37063c) {
            return 0;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.o.f37064d) {
            return 1;
        }
        aVar.getClass();
        if (i10 != androidx.compose.ui.text.style.o.f37065e) {
            aVar.getClass();
            if (i10 != androidx.compose.ui.text.style.o.f37068h) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
        }
        if (eVar == null || (localeB = eVar.i(0).b()) == null) {
            localeB = Locale.getDefault();
        }
        int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(localeB);
        return (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
    }

    public static /* synthetic */ int e(int i10, a1.e eVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            eVar = null;
        }
        return d(i10, eVar);
    }
}