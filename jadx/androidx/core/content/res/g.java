package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.c1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import k1.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: GradientColorInflaterCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f42843a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f42844b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f42845c = 2;

    private g() {
    }

    private static a a(a aVar, @androidx.annotation.l int i10, @androidx.annotation.l int i11, boolean z10, @androidx.annotation.l int i12) {
        return aVar != null ? aVar : z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return c(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    static Shader c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, a.j.D);
        float f10 = !n.r(xmlPullParser, "startX") ? 0.0f : typedArrayS.getFloat(a.j.M, 0.0f);
        float f11 = !n.r(xmlPullParser, "startY") ? 0.0f : typedArrayS.getFloat(a.j.N, 0.0f);
        float f12 = !n.r(xmlPullParser, "endX") ? 0.0f : typedArrayS.getFloat(a.j.O, 0.0f);
        float f13 = !n.r(xmlPullParser, "endY") ? 0.0f : typedArrayS.getFloat(a.j.P, 0.0f);
        float f14 = !n.r(xmlPullParser, "centerX") ? 0.0f : typedArrayS.getFloat(a.j.H, 0.0f);
        float f15 = !n.r(xmlPullParser, "centerY") ? 0.0f : typedArrayS.getFloat(a.j.I, 0.0f);
        int i10 = !n.r(xmlPullParser, "type") ? 0 : typedArrayS.getInt(a.j.G, 0);
        int color = !n.r(xmlPullParser, "startColor") ? 0 : typedArrayS.getColor(a.j.E, 0);
        boolean z10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = !n.r(xmlPullParser, "centerColor") ? 0 : typedArrayS.getColor(a.j.L, 0);
        int color3 = !n.r(xmlPullParser, "endColor") ? 0 : typedArrayS.getColor(a.j.F, 0);
        int i11 = !n.r(xmlPullParser, "tileMode") ? 0 : typedArrayS.getInt(a.j.K, 0);
        float f16 = !n.r(xmlPullParser, "gradientRadius") ? 0.0f : typedArrayS.getFloat(a.j.J, 0.0f);
        typedArrayS.recycle();
        a aVarA = a(d(resources, xmlPullParser, attributeSet, theme), color, color3, z10, color2);
        if (i10 != 1) {
            return i10 != 2 ? new LinearGradient(f10, f11, f12, f13, aVarA.f42846a, aVarA.f42847b, e(i11)) : new SweepGradient(f14, f15, aVarA.f42846a, aVarA.f42847b);
        }
        if (f16 > 0.0f) {
            return new RadialGradient(f14, f15, f16, aVarA.f42846a, aVarA.f42847b, e(i11));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        return new androidx.core.content.res.g.a(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static a d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayS = n.s(resources, theme, attributeSet, a.j.Q);
                boolean zHasValue = typedArrayS.hasValue(a.j.R);
                boolean zHasValue2 = typedArrayS.hasValue(a.j.S);
                if (!zHasValue || !zHasValue2) {
                    break;
                }
                int color = typedArrayS.getColor(a.j.R, 0);
                float f10 = typedArrayS.getFloat(a.j.S, 0.0f);
                typedArrayS.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }

    private static Shader.TileMode e(int i10) {
        return i10 != 1 ? i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    /* JADX INFO: compiled from: GradientColorInflaterCompat.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f42846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f42847b;

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f42846a = new int[size];
            this.f42847b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f42846a[i10] = list.get(i10).intValue();
                this.f42847b[i10] = list2.get(i10).floatValue();
            }
        }

        a(@androidx.annotation.l int i10, @androidx.annotation.l int i11) {
            this.f42846a = new int[]{i10, i11};
            this.f42847b = new float[]{0.0f, 1.0f};
        }

        a(@androidx.annotation.l int i10, @androidx.annotation.l int i11, @androidx.annotation.l int i12) {
            this.f42846a = new int[]{i10, i11, i12};
            this.f42847b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}