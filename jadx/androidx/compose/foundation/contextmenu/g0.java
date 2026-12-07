package androidx.compose.foundation.contextmenu;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.annotation.h1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuUi.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a#\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\r\u001a\u00020\u000b*\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u000b*\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u000b*\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/contextmenu/j;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/contextmenu/j;", "", "backgroundStyleId", "foregroundStyleId", "a", "(IILandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/contextmenu/j;", "Landroid/content/Context;", "resId", "attrId", "Landroidx/compose/ui/graphics/h2;", "defaultColor", "e", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "f", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "d", "(Landroid/content/res/ColorStateList;J)J", "c", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,101:1\n75#2:102\n75#2:103\n1047#3,6:104\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n*L\n43#1:102\n44#1:103\n44#1:104,6\n*E\n"})
public final class g0 {
    @k0(endOffset = 2400, key = 1689505294, startOffset = 1368)
    @qd.l
    @androidx.compose.runtime.q
    public static final j a(@h1 int i10, @h1 int i11, @qd.m h0 h0Var, int i12) {
        if (j0.G()) {
            j0.Q(1689505294, i12, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:41)");
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        Object obj = (Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b());
        boolean zM = h0Var.M(obj) | h0Var.M(context);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            long jE = e(context, i10, R.attr.colorBackground, f0.v().a());
            ColorStateList colorStateListF = f(context, i11, R.attr.textColorPrimary);
            long jD = d(colorStateListF, f0.v().e());
            long jC = c(colorStateListF, f0.v().c());
            Object jVar = new j(jE, jD, jD, jC, jC, null);
            h0Var.h0(jVar);
            objR0 = jVar;
        }
        j jVar2 = (j) objR0;
        if (j0.G()) {
            j0.P();
        }
        return jVar2;
    }

    @k0(endOffset = 1345, key = 1428061410, startOffset = 1129)
    @qd.l
    @androidx.compose.runtime.q
    public static final j b(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1428061410, i10, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:32)");
        }
        j jVarA = a(R.style.Widget.PopupMenu, R.style.TextAppearance.Widget.PopupMenu.Large, h0Var, 54);
        if (j0.G()) {
            j0.P();
        }
        return jVarA;
    }

    private static final long c(ColorStateList colorStateList, long j10) {
        int iT = j2.t(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iT)) : null;
        return (numValueOf == null || numValueOf.intValue() == iT) ? j10 : j2.b(numValueOf.intValue());
    }

    private static final long d(ColorStateList colorStateList, long j10) {
        int iT = j2.t(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iT)) : null;
        return (numValueOf == null || numValueOf.intValue() == iT) ? j10 : j2.b(numValueOf.intValue());
    }

    private static final long e(Context context, @h1 int i10, @androidx.annotation.f int i11, long j10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        int iT = j2.t(j10);
        int color = typedArrayObtainStyledAttributes.getColor(0, iT);
        typedArrayObtainStyledAttributes.recycle();
        return color == iT ? j10 : j2.b(color);
    }

    private static final ColorStateList f(Context context, @h1 int i10, @androidx.annotation.f int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}