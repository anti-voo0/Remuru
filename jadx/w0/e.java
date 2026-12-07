package w0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.annotation.v;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ResourceResolutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;
import qd.l;
import qd.m;
import w0.d;

/* JADX INFO: compiled from: PainterResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"", "id", "Landroidx/compose/ui/graphics/painter/e;", "c", "(ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/painter/e;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "changingConfigurations", "Landroidx/compose/ui/graphics/vector/d;", "b", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/d;", "", "path", "Landroidx/compose/ui/graphics/l3;", "a", "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;", "", "Ljava/lang/String;", "errorMessage", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPainterResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,122:1\n75#2:123\n75#2:124\n75#2:125\n75#2:132\n1047#3,6:126\n*S KotlinDebug\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n*L\n58#1:123\n60#1:124\n61#1:125\n89#1:132\n72#1:126,6\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final String f119298a = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP";

    private static final l3 a(CharSequence charSequence, Resources resources, int i10) {
        try {
            return c.b(l3.f32570a, resources, i10);
        } catch (Exception e10) {
            throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e10);
        }
    }

    @k0(endOffset = 4105, key = 21855625, startOffset = 3406)
    @q
    private static final androidx.compose.ui.graphics.vector.d b(Resources.Theme theme, Resources resources, int i10, int i11, h0 h0Var, int i12) throws XmlPullParserException {
        if (j0.G()) {
            j0.Q(21855625, i12, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)");
        }
        d dVar = (d) h0Var.f0(AndroidCompositionLocals_androidKt.d());
        d.b bVar = new d.b(theme, i10);
        d.a aVarB = dVar.b(bVar);
        if (aVarB == null) {
            XmlResourceParser xml = resources.getXml(i10);
            androidx.compose.ui.graphics.vector.compat.c.m(xml);
            if (!Intrinsics.g(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            aVarB = i.a(theme, resources, xml, i11);
            dVar.d(bVar, aVarB);
        }
        androidx.compose.ui.graphics.vector.d dVarF = aVarB.f();
        if (j0.G()) {
            j0.P();
        }
        return dVarF;
    }

    @k0(endOffset = 3146, key = 473971343, startOffset = 2396)
    @l
    @q
    public static final androidx.compose.ui.graphics.painter.e c(@v int i10, @m h0 h0Var, int i11) {
        androidx.compose.ui.graphics.painter.e eVarJ;
        if (j0.G()) {
            j0.Q(473971343, i11, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)");
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        Resources resources = (Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g());
        TypedValue typedValueB = ((g) h0Var.f0(AndroidCompositionLocals_androidKt.f())).b(resources, i10);
        CharSequence charSequence = typedValueB.string;
        boolean z10 = true;
        if (charSequence == null || !StringsKt.t3(charSequence, ".xml", false, 2, null)) {
            h0Var.N(-1771643000);
            Object theme = context.getTheme();
            boolean zM = h0Var.M(charSequence);
            if ((((i11 & 14) ^ 6) <= 4 || !h0Var.T(i10)) && (i11 & 6) != 4) {
                z10 = false;
            }
            boolean zM2 = h0Var.M(theme) | zM | z10;
            Object objR0 = h0Var.r0();
            if (zM2 || objR0 == h0.f30440a.a()) {
                objR0 = a(charSequence, resources, i10);
                h0Var.h0(objR0);
            }
            androidx.compose.ui.graphics.painter.a aVar = new androidx.compose.ui.graphics.painter.a((l3) objR0, 0L, 0L, 6, null);
            h0Var.J();
            eVarJ = aVar;
        } else {
            h0Var.N(-1771798434);
            eVarJ = androidx.compose.ui.graphics.vector.v.j(b(context.getTheme(), resources, i10, typedValueB.changingConfigurations, h0Var, (i11 << 6) & 896), h0Var, 0);
            h0Var.J();
        }
        if (j0.G()) {
            j0.P();
        }
        return eVarJ;
    }
}