package androidx.compose.ui.graphics.vector.compat;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.ui.graphics.f4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.graphics.vector.h;
import androidx.compose.ui.graphics.vector.j;
import androidx.compose.ui.graphics.vector.s;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import androidx.core.content.res.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: XmlVectorParser.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0016\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\b*\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a9\u0010$\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a9\u0010%\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010&\"\u0014\u0010(\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010&\"\u0014\u0010*\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010&\"\u0014\u0010+\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010&\"\u0014\u0010-\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010&\"\u0014\u0010.\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010&\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010&\"\u0014\u00102\u001a\u0002008\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u00101\"\u0014\u00103\u001a\u0002008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u00101\"\u0014\u00105\u001a\u0002008\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00101¨\u00066"}, d2 = {"", "id", "Landroidx/compose/ui/graphics/n5;", "defValue", "b", "(II)I", "Landroidx/compose/ui/graphics/o5;", "d", "Lorg/xmlpull/v1/XmlPullParser;", "", "f", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "Landroidx/compose/ui/graphics/vector/compat/a;", "Landroid/content/res/Resources;", "res", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "Landroidx/compose/ui/graphics/vector/d$a;", "builder", "nestedGroups", "i", "(Landroidx/compose/ui/graphics/vector/compat/a;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Landroidx/compose/ui/graphics/vector/d$a;I)I", "m", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", "a", "(Landroidx/compose/ui/graphics/vector/compat/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)Landroidx/compose/ui/graphics/vector/d$a;", "", "l", "(Landroidx/compose/ui/graphics/vector/compat/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroidx/compose/ui/graphics/vector/d$a;)V", "Landroidx/core/content/res/d;", "complexColor", "Landroidx/compose/ui/graphics/x1;", "g", "(Landroidx/core/content/res/d;)Landroidx/compose/ui/graphics/x1;", "h", "k", "I", "LINECAP_BUTT", "LINECAP_ROUND", "c", "LINECAP_SQUARE", "LINEJOIN_MITER", "e", "LINEJOIN_ROUND", "LINEJOIN_BEVEL", "FILL_TYPE_WINDING", "", "Ljava/lang/String;", "SHAPE_CLIP_PATH", "SHAPE_GROUP", "j", "SHAPE_PATH", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nXmlVectorParser.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,693:1\n1#2:694\n128#3:695\n128#3:696\n*S KotlinDebug\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n*L\n234#1:695\n235#1:696\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f33087a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f33088b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f33089c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f33090d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f33091e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f33092f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f33093g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final String f33094h = "clip-path";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private static final String f33095i = "group";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final String f33096j = "path";

    @l
    public static final d.a a(@l a aVar, @l Resources resources, @m Resources.Theme theme, @l AttributeSet attributeSet) throws XmlPullParserException {
        long jK;
        int iZ;
        ColorStateList colorStateListJ;
        b bVar = b.f33061a;
        TypedArray typedArrayP = aVar.p(resources, theme, attributeSet, bVar.H());
        boolean zI = aVar.i(typedArrayP, "autoMirrored", bVar.b(), false);
        float fL = aVar.l(typedArrayP, "viewportWidth", bVar.J(), 0.0f);
        float fL2 = aVar.l(typedArrayP, "viewportHeight", bVar.I(), 0.0f);
        if (fL <= 0.0f) {
            throw new XmlPullParserException(typedArrayP.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fL2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayP.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float f10 = aVar.f(typedArrayP, bVar.K(), 0.0f);
        float f11 = aVar.f(typedArrayP, bVar.o(), 0.0f);
        if (typedArrayP.hasValue(bVar.F())) {
            TypedValue typedValue = new TypedValue();
            typedArrayP.getValue(bVar.F(), typedValue);
            if (typedValue.type == 2 || (colorStateListJ = aVar.j(typedArrayP, theme, "tint", bVar.F())) == null) {
                h2.f32494b.getClass();
                jK = h2.k();
            } else {
                jK = j2.b(colorStateListJ.getDefaultColor());
            }
        } else {
            h2.f32494b.getClass();
            jK = h2.k();
        }
        long j10 = jK;
        int iH = aVar.h(typedArrayP, bVar.G(), -1);
        if (iH == -1) {
            n1.f32781b.getClass();
            iZ = n1.z();
        } else if (iH == 3) {
            n1.f32781b.getClass();
            iZ = n1.B();
        } else if (iH == 5) {
            n1.f32781b.getClass();
            iZ = n1.z();
        } else if (iH != 9) {
            switch (iH) {
                case 14:
                    n1.f32781b.getClass();
                    iZ = n1.q();
                    break;
                case 15:
                    n1.f32781b.getClass();
                    iZ = n1.v();
                    break;
                case 16:
                    n1.f32781b.getClass();
                    iZ = n1.t();
                    break;
                default:
                    n1.f32781b.getClass();
                    iZ = n1.z();
                    break;
            }
        } else {
            n1.f32781b.getClass();
            iZ = n1.y();
        }
        int i10 = iZ;
        float f12 = f10 / resources.getDisplayMetrics().density;
        float f13 = f11 / resources.getDisplayMetrics().density;
        typedArrayP.recycle();
        return new d.a(null, f12, f13, fL, fL2, j10, i10, zI, 1, null);
    }

    private static final int b(int i10, int i11) {
        if (i10 == 0) {
            n5.f32807b.getClass();
            return n5.a();
        }
        if (i10 == 1) {
            n5.f32807b.getClass();
            return n5.b();
        }
        if (i10 != 2) {
            return i11;
        }
        n5.f32807b.getClass();
        return n5.c();
    }

    static int c(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            n5.f32807b.getClass();
            i11 = n5.a();
        }
        return b(i10, i11);
    }

    private static final int d(int i10, int i11) {
        if (i10 == 0) {
            o5.f32819b.getClass();
            return o5.b();
        }
        if (i10 == 1) {
            o5.f32819b.getClass();
            return o5.c();
        }
        if (i10 != 2) {
            return i11;
        }
        o5.f32819b.getClass();
        return o5.a();
    }

    static int e(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            o5.f32819b.getClass();
            i11 = o5.b();
        }
        return d(i10, i11);
    }

    public static final boolean f(@l XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1 || (xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3);
    }

    private static final x1 g(androidx.core.content.res.d dVar) {
        if (!dVar.l()) {
            return null;
        }
        Shader shaderF = dVar.f();
        return shaderF != null ? y1.a(shaderF) : new l5(j2.b(dVar.e()), null);
    }

    public static final void h(@l a aVar, @l Resources resources, @m Resources.Theme theme, @l AttributeSet attributeSet, @l d.a aVar2) {
        b bVar = b.f33061a;
        TypedArray typedArrayP = aVar.p(resources, theme, attributeSet, bVar.c());
        String strN = aVar.n(typedArrayP, bVar.d());
        if (strN == null) {
            strN = "";
        }
        String str = strN;
        String strN2 = aVar.n(typedArrayP, bVar.e());
        List listH = strN2 == null ? s.h() : j.e(aVar.f33060c, strN2, null, 2, null);
        typedArrayP.recycle();
        d.a.b(aVar2, str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, listH, 254, null);
    }

    public static final int i(@l a aVar, @l Resources resources, @l AttributeSet attributeSet, @m Resources.Theme theme, @l d.a aVar2, int i10) throws XmlPullParserException {
        int eventType = aVar.o().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !"group".equals(aVar.o().getName())) {
                return i10;
            }
            int i11 = i10 + 1;
            for (int i12 = 0; i12 < i11; i12++) {
                aVar2.g();
            }
            return 0;
        }
        String name = aVar.o().getName();
        if (name == null) {
            return i10;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i10;
            }
            h(aVar, resources, theme, attributeSet, aVar2);
            return i10 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i10;
            }
            l(aVar, resources, theme, attributeSet, aVar2);
            return i10;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i10;
        }
        k(aVar, resources, theme, attributeSet, aVar2);
        return i10;
    }

    public static /* synthetic */ int j(a aVar, Resources resources, AttributeSet attributeSet, Resources.Theme theme, d.a aVar2, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            theme = null;
        }
        return i(aVar, resources, attributeSet, theme, aVar2, i10);
    }

    public static final void k(@l a aVar, @l Resources resources, @m Resources.Theme theme, @l AttributeSet attributeSet, @l d.a aVar2) {
        b bVar = b.f33061a;
        TypedArray typedArrayP = aVar.p(resources, theme, attributeSet, bVar.f());
        float fL = aVar.l(typedArrayP, "rotation", bVar.j(), 0.0f);
        float fG = aVar.g(typedArrayP, bVar.h(), 0.0f);
        float fG2 = aVar.g(typedArrayP, bVar.i(), 0.0f);
        float fL2 = aVar.l(typedArrayP, "scaleX", bVar.k(), 1.0f);
        float fL3 = aVar.l(typedArrayP, "scaleY", bVar.l(), 1.0f);
        float fL4 = aVar.l(typedArrayP, "translateX", bVar.m(), 0.0f);
        float fL5 = aVar.l(typedArrayP, "translateY", bVar.n(), 0.0f);
        String strN = aVar.n(typedArrayP, bVar.g());
        if (strN == null) {
            strN = "";
        }
        typedArrayP.recycle();
        aVar2.a(strN, fL, fG, fG2, fL2, fL3, fL4, fL5, s.h());
    }

    public static final void l(@l a aVar, @l Resources resources, @m Resources.Theme theme, @l AttributeSet attributeSet, @l d.a aVar2) throws IllegalArgumentException {
        int iA;
        b bVar = b.f33061a;
        TypedArray typedArrayP = aVar.p(resources, theme, attributeSet, bVar.q());
        if (!n.r(aVar.o(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strN = aVar.n(typedArrayP, bVar.t());
        if (strN == null) {
            strN = "";
        }
        String str = strN;
        String strN2 = aVar.n(typedArrayP, bVar.u());
        List<? extends h> listH = strN2 == null ? s.h() : j.e(aVar.f33060c, strN2, null, 2, null);
        androidx.core.content.res.d dVarK = aVar.k(typedArrayP, theme, "fillColor", bVar.s(), 0);
        float fL = aVar.l(typedArrayP, "fillAlpha", bVar.r(), 1.0f);
        int iM = aVar.m(typedArrayP, "strokeLineCap", bVar.x(), -1);
        n5.f32807b.getClass();
        int iB = b(iM, n5.a());
        int iM2 = aVar.m(typedArrayP, "strokeLineJoin", bVar.y(), -1);
        o5.f32819b.getClass();
        int iD = d(iM2, o5.b());
        float fL2 = aVar.l(typedArrayP, "strokeMiterLimit", bVar.z(), 4.0f);
        androidx.core.content.res.d dVarK2 = aVar.k(typedArrayP, theme, "strokeColor", bVar.w(), 0);
        float fL3 = aVar.l(typedArrayP, "strokeAlpha", bVar.v(), 1.0f);
        float fL4 = aVar.l(typedArrayP, "strokeWidth", bVar.A(), 1.0f);
        float fL5 = aVar.l(typedArrayP, "trimPathEnd", bVar.B(), 1.0f);
        float fL6 = aVar.l(typedArrayP, "trimPathOffset", bVar.D(), 0.0f);
        float fL7 = aVar.l(typedArrayP, "trimPathStart", bVar.E(), 0.0f);
        int iM3 = aVar.m(typedArrayP, "fillType", bVar.C(), f33093g);
        typedArrayP.recycle();
        x1 x1VarG = g(dVarK);
        x1 x1VarG2 = g(dVarK2);
        if (iM3 == 0) {
            f4.f32474b.getClass();
            iA = f4.b();
        } else {
            f4.f32474b.getClass();
            iA = f4.a();
        }
        aVar2.c(listH, iA, str, x1VarG, fL, x1VarG2, fL3, fL4, iB, iD, fL2, fL7, fL5, fL6);
    }

    @l
    public static final XmlPullParser m(@l XmlPullParser xmlPullParser) throws XmlPullParserException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}