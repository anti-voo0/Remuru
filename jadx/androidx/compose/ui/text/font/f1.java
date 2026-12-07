package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import androidx.compose.ui.text.font.u0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PlatformFontVariationSettings.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/font/u0$e;", "Landroidx/compose/ui/unit/e;", "density", "", "weightAdjustment", "", "f", "(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)Ljava/lang/String;", "", "Landroid/graphics/fonts/FontVariationAxis;", "d", "(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)[Landroid/graphics/fonts/FontVariationAxis;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)I", "e", "(Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformFontVariationSettings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,130:1\n71#2,5:131\n*S KotlinDebug\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n*L\n41#1:131,5\n*E\n"})
public final class f1 {
    private static final float b(float f10) {
        return RangesKt.H(f10, 1.0f, 1000.0f);
    }

    public static final int c(@qd.m Context context) {
        if (context == null || Build.VERSION.SDK_INT < 31 || androidx.compose.ui.platform.h.a(context.getResources().getConfiguration()) == Integer.MAX_VALUE) {
            return 0;
        }
        return androidx.compose.ui.platform.h.a(context.getResources().getConfiguration());
    }

    @qd.l
    @androidx.annotation.x0(26)
    public static final FontVariationAxis[] d(@qd.l u0.e eVar, @qd.l androidx.compose.ui.unit.e eVar2, int i10) {
        int size;
        int i11 = 0;
        if (i10 == 0) {
            int size2 = eVar.b().size();
            FontVariationAxis[] fontVariationAxisArr = new FontVariationAxis[size2];
            while (i11 < size2) {
                fontVariationAxisArr[i11] = new FontVariationAxis(eVar.b().get(i11).a(), eVar.b().get(i11).c(eVar2));
                i11++;
            }
            return fontVariationAxisArr;
        }
        int size3 = eVar.b().size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                size = eVar.b().size() + 1;
                break;
            }
            if (Intrinsics.g(eVar.b().get(i12).a(), "wght")) {
                size = eVar.b().size();
                break;
            }
            i12++;
        }
        FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[size];
        while (i11 < size) {
            fontVariationAxisArr2[i11] = i11 == eVar.b().size() ? new FontVariationAxis("wght", b(i10 + 400.0f)) : Intrinsics.g(eVar.b().get(i11).a(), "wght") ? new FontVariationAxis("wght", b(eVar.b().get(i11).c(eVar2) + i10)) : new FontVariationAxis(eVar.b().get(i11).a(), eVar.b().get(i11).c(eVar2));
            i11++;
        }
        return fontVariationAxisArr2;
    }

    @qd.l
    public static final String e(@qd.l u0.e eVar, @qd.l Context context) {
        return f(eVar, androidx.compose.ui.unit.a.a(context), c(context));
    }

    @qd.l
    @androidx.annotation.m1
    public static final String f(@qd.l u0.e eVar, @qd.l final androidx.compose.ui.unit.e eVar2, int i10) {
        boolean z10;
        float fC;
        if (i10 == 0) {
            return androidx.compose.ui.util.e.r(eVar.b(), null, null, null, 0, null, new Function1() { // from class: androidx.compose.ui.text.font.e1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f1.g(eVar2, (u0.a) obj);
                }
            }, 31, null);
        }
        List<u0.a> listB = eVar.b();
        int size = listB.size();
        int i11 = 0;
        String str = "";
        boolean z11 = false;
        while (i11 < size) {
            u0.a aVar = listB.get(i11);
            if (Intrinsics.g(aVar.a(), "wght")) {
                fC = b(aVar.c(eVar2) + i10);
                z10 = true;
            } else {
                z10 = z11;
                fC = aVar.c(eVar2);
            }
            if (i11 != 0) {
                str = str + StringUtil.COMMA;
            }
            str = str + '\'' + aVar.a() + "' " + fC;
            i11++;
            z11 = z10;
        }
        if (z11) {
            return str;
        }
        float fB = b(i10 + 400.0f);
        if (!eVar.b().isEmpty()) {
            str = str + StringUtil.COMMA;
        }
        return str + "'wght' " + fB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(androidx.compose.ui.unit.e eVar, u0.a aVar) {
        return "'" + aVar.a() + "' " + aVar.c(eVar);
    }
}