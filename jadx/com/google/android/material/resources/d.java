package com.google.android.material.resources;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.annotation.y;
import androidx.core.content.res.i;
import d.a;
import k1.a;
import k5.a;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f80251t = "TextAppearance";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f80252u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f80253v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f80254w = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final ColorStateList f80255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final ColorStateList f80256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final ColorStateList f80257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final String f80258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public String f80259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f80260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f80261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f80262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f80263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f80264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f80265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f80266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f80267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private ColorStateList f80268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f80269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @y
    private final int f80270p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f80271q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f80272r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Typeface f80273s;

    /* JADX INFO: compiled from: TextAppearance.java */
    class a extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f80274a;

        a(f fVar) {
            this.f80274a = fVar;
        }

        @Override // androidx.core.content.res.i.f
        public void f(int i10) {
            d.this.f80271q = true;
            this.f80274a.a(i10);
        }

        @Override // androidx.core.content.res.i.f
        public void g(@o0 Typeface typeface) {
            d dVar = d.this;
            dVar.f80273s = Typeface.create(typeface, dVar.f80260f);
            d.this.f80271q = true;
            this.f80274a.b(d.this.f80273s, false);
        }
    }

    /* JADX INFO: compiled from: TextAppearance.java */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f80276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f80277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f80278c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f80276a = context;
            this.f80277b = textPaint;
            this.f80278c = fVar;
        }

        @Override // com.google.android.material.resources.f
        public void a(int i10) {
            this.f80278c.a(i10);
        }

        @Override // com.google.android.material.resources.f
        public void b(@o0 Typeface typeface, boolean z10) {
            d.this.t(this.f80276a, this.f80277b, typeface);
            this.f80278c.b(typeface, z10);
        }
    }

    public d(@o0 Context context, @h1 int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a.m.f96128c6);
        q(typedArrayObtainStyledAttributes.getDimension(a.m.f96137d6, 0.0f));
        p(c.a(context, typedArrayObtainStyledAttributes, a.m.f96164g6));
        this.f80255a = c.a(context, typedArrayObtainStyledAttributes, a.m.f96173h6);
        this.f80256b = c.a(context, typedArrayObtainStyledAttributes, a.m.f96182i6);
        this.f80260f = typedArrayObtainStyledAttributes.getInt(a.m.f96155f6, 0);
        this.f80261g = typedArrayObtainStyledAttributes.getInt(a.m.f96146e6, 1);
        int i11 = a.m.f96242p6;
        i11 = typedArrayObtainStyledAttributes.hasValue(i11) ? i11 : a.m.f96226n6;
        this.f80270p = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.f80258d = typedArrayObtainStyledAttributes.getString(i11);
        this.f80262h = typedArrayObtainStyledAttributes.getBoolean(a.m.f96258r6, false);
        this.f80257c = c.a(context, typedArrayObtainStyledAttributes, a.m.f96191j6);
        this.f80263i = typedArrayObtainStyledAttributes.getFloat(a.m.f96200k6, 0.0f);
        this.f80264j = typedArrayObtainStyledAttributes.getFloat(a.m.f96209l6, 0.0f);
        this.f80265k = typedArrayObtainStyledAttributes.getFloat(a.m.f96218m6, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, a.o.f106385d8);
        this.f80266l = typedArrayObtainStyledAttributes2.hasValue(a.o.f106401e8);
        this.f80267m = typedArrayObtainStyledAttributes2.getFloat(a.o.f106401e8, 0.0f);
        int i12 = a.o.f106446h8;
        this.f80259e = typedArrayObtainStyledAttributes2.getString(typedArrayObtainStyledAttributes2.hasValue(i12) ? i12 : a.o.f106416f8);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f80273s == null && (str = this.f80258d) != null) {
            this.f80273s = Typeface.create(str, this.f80260f);
        }
        if (this.f80273s == null) {
            int i10 = this.f80261g;
            if (i10 == 1) {
                this.f80273s = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f80273s = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f80273s = Typeface.DEFAULT;
            } else {
                this.f80273s = Typeface.MONOSPACE;
            }
            this.f80273s = Typeface.create(this.f80273s, this.f80260f);
        }
    }

    @q0
    private Typeface j(Context context) {
        Typeface typefaceCreate;
        if (this.f80272r) {
            return null;
        }
        this.f80272r = true;
        String strN = n(context, this.f80270p);
        if (strN == null || (typefaceCreate = Typeface.create(strN, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f80260f);
    }

    private boolean m(Context context) {
        if (e.b()) {
            f(context);
            return true;
        }
        if (this.f80271q) {
            return true;
        }
        int i10 = this.f80270p;
        if (i10 == 0) {
            return false;
        }
        Typeface typefaceD = i.d(context, i10);
        if (typefaceD != null) {
            this.f80273s = typefaceD;
            this.f80271q = true;
            return true;
        }
        Typeface typefaceJ = j(context);
        if (typefaceJ == null) {
            return false;
        }
        this.f80273s = typefaceJ;
        this.f80271q = true;
        return true;
    }

    @q0
    @SuppressLint({"ResourceType"})
    private static String n(Context context, @y int i10) {
        Resources resources = context.getResources();
        if (i10 != 0 && resources.getResourceTypeName(i10).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), a.j.f104339j);
                        String string = typedArrayObtainAttributes.getString(a.j.f104347r);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Typeface e() {
        d();
        return this.f80273s;
    }

    @o0
    @m1
    public Typeface f(@o0 Context context) {
        if (this.f80271q) {
            return this.f80273s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = i.j(context, this.f80270p);
                this.f80273s = typefaceJ;
                if (typefaceJ != null) {
                    this.f80273s = Typeface.create(typefaceJ, this.f80260f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.f80271q = true;
        return this.f80273s;
    }

    public void g(@o0 Context context, @o0 TextPaint textPaint, @o0 f fVar) {
        t(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(@o0 Context context, @o0 f fVar) {
        if (!m(context)) {
            d();
        }
        int i10 = this.f80270p;
        if (i10 == 0) {
            this.f80271q = true;
        }
        if (this.f80271q) {
            fVar.b(this.f80273s, true);
            return;
        }
        try {
            i.l(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f80271q = true;
            fVar.a(1);
        } catch (Exception unused2) {
            this.f80271q = true;
            fVar.a(-3);
        }
    }

    @q0
    @x0(26)
    public String i() {
        return this.f80259e;
    }

    @q0
    public ColorStateList k() {
        return this.f80268n;
    }

    public float l() {
        return this.f80269o;
    }

    @x0(26)
    public void o(@q0 String str) {
        this.f80259e = str;
    }

    public void p(@q0 ColorStateList colorStateList) {
        this.f80268n = colorStateList;
    }

    public void q(float f10) {
        this.f80269o = f10;
    }

    public void r(@o0 Context context, @o0 TextPaint textPaint, @o0 f fVar) {
        s(context, textPaint, fVar);
        ColorStateList colorStateList = this.f80268n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f80265k;
        float f11 = this.f80263i;
        float f12 = this.f80264j;
        ColorStateList colorStateList2 = this.f80257c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void s(@o0 Context context, @o0 TextPaint textPaint, @o0 f fVar) {
        Typeface typeface;
        if (m(context) && this.f80271q && (typeface = this.f80273s) != null) {
            t(context, textPaint, typeface);
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void t(@o0 Context context, @o0 TextPaint textPaint, @o0 Typeface typeface) {
        Typeface typefaceA = h.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f80260f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f80269o);
        textPaint.setFontVariationSettings(null);
        textPaint.setFontVariationSettings(this.f80259e);
        if (this.f80266l) {
            textPaint.setLetterSpacing(this.f80267m);
        }
    }
}