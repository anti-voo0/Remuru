package w0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.v;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParserException;
import qd.l;
import qd.m;
import w0.d;

/* JADX INFO: compiled from: VectorResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u000e\b\u0002\u0010\b\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\b\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/vector/d$b;", "", "id", "Landroidx/compose/ui/graphics/vector/d;", "c", "(Landroidx/compose/ui/graphics/vector/d$b;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/d;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "resId", "d", "(Landroidx/compose/ui/graphics/vector/d$b;Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/vector/d;", "Landroid/content/res/XmlResourceParser;", "parser", "changingConfigurations", "Lw0/d$a;", "a", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lw0/d$a;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n75#2:143\n75#2:144\n1047#3,6:145\n1#4:151\n*S KotlinDebug\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n*L\n50#1:143\n51#1:144\n54#1:145,6\n*E\n"})
public final class i {
    @l
    public static final d.a a(@m Resources.Theme theme, @l Resources resources, @l XmlResourceParser xmlResourceParser, int i10) throws XmlPullParserException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        androidx.compose.ui.graphics.vector.compat.a aVar = new androidx.compose.ui.graphics.vector.compat.a(xmlResourceParser, 0, 2, null);
        d.a aVarA = androidx.compose.ui.graphics.vector.compat.c.a(aVar, resources, theme, attributeSetAsAttributeSet);
        int i11 = 0;
        while (!androidx.compose.ui.graphics.vector.compat.c.f(xmlResourceParser)) {
            i11 = androidx.compose.ui.graphics.vector.compat.c.i(aVar, resources, attributeSetAsAttributeSet, theme, aVarA, i11);
            xmlResourceParser.next();
        }
        return new d.a(aVarA.f(), aVar.e() | i10);
    }

    public static /* synthetic */ d.a b(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i10, int i11, Object obj) throws XmlPullParserException {
        if ((i11 & 1) != 0) {
            theme = null;
        }
        return a(theme, resources, xmlResourceParser, i10);
    }

    @k0(endOffset = 2184, key = 44534090, startOffset = 1908)
    @l
    @q
    public static final androidx.compose.ui.graphics.vector.d c(@l d.b bVar, @v int i10, @m h0 h0Var, int i11) throws XmlPullParserException {
        if (j0.G()) {
            j0.Q(44534090, i11, -1, "androidx.compose.ui.res.vectorResource (VectorResources.android.kt:48)");
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        Resources resources = (Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g());
        Resources.Theme theme = context.getTheme();
        boolean zM = ((((i11 & 112) ^ 48) > 32 && h0Var.T(i10)) || (i11 & 48) == 32) | h0Var.M(resources) | h0Var.M(theme) | h0Var.M(resources.getConfiguration());
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = d(bVar, theme, resources, i10);
            h0Var.h0(objR0);
        }
        androidx.compose.ui.graphics.vector.d dVar = (androidx.compose.ui.graphics.vector.d) objR0;
        if (j0.G()) {
            j0.P();
        }
        return dVar;
    }

    @l
    public static final androidx.compose.ui.graphics.vector.d d(@l d.b bVar, @m Resources.Theme theme, @l Resources resources, int i10) throws XmlPullParserException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i10, typedValue, true);
        XmlResourceParser xml = resources.getXml(i10);
        androidx.compose.ui.graphics.vector.compat.c.m(xml);
        Unit unit = Unit.f107790a;
        return a(theme, resources, xml, typedValue.changingConfigurations).f();
    }

    public static /* synthetic */ androidx.compose.ui.graphics.vector.d e(d.b bVar, Resources.Theme theme, Resources resources, int i10, int i11, Object obj) throws XmlPullParserException {
        if ((i11 & 1) != 0) {
            theme = null;
        }
        return d(bVar, theme, resources, i10);
    }
}