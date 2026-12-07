package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x0;
import androidx.core.content.res.n;
import androidx.core.graphics.r;
import androidx.core.view.y1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends androidx.vectordrawable.graphics.drawable.h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f63815o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f63816p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f63817q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f63818r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f63819s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f63820t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f63821u = 2048;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f63822v = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f63823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuffColorFilter f63824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorFilter f63825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f63826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f63827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f63828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f63829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f63830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f63810j = "VectorDrawableCompat";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f63812l = "clip-path";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f63813m = "group";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f63814n = "path";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f63811k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class b extends f {
        b() {
        }

        private void j(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f63858b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f63857a = r.d(string2);
            }
            this.f63859c = n.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public void i(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (n.r(xmlPullParser, "pathData")) {
                TypedArray typedArrayS = n.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.I);
                j(typedArrayS, xmlPullParser);
                typedArrayS.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f63879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f63880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f63881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f63882e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f63883f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int[] f63884g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ColorStateList f63885h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PorterDuff.Mode f63886i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f63887j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f63888k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f63889l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Paint f63890m;

        h(h hVar) {
            this.f63880c = null;
            this.f63881d = i.f63811k;
            if (hVar != null) {
                this.f63878a = hVar.f63878a;
                g gVar = new g(hVar.f63879b);
                this.f63879b = gVar;
                if (hVar.f63879b.f63866e != null) {
                    gVar.f63866e = new Paint(hVar.f63879b.f63866e);
                }
                if (hVar.f63879b.f63865d != null) {
                    this.f63879b.f63865d = new Paint(hVar.f63879b.f63865d);
                }
                this.f63880c = hVar.f63880c;
                this.f63881d = hVar.f63881d;
                this.f63882e = hVar.f63882e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f63883f.getWidth() && i11 == this.f63883f.getHeight();
        }

        public boolean b() {
            return !this.f63889l && this.f63885h == this.f63880c && this.f63886i == this.f63881d && this.f63888k == this.f63882e && this.f63887j == this.f63879b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f63883f == null || !a(i10, i11)) {
                this.f63883f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f63889l = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f63883f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f63890m == null) {
                Paint paint = new Paint();
                this.f63890m = paint;
                paint.setFilterBitmap(true);
            }
            this.f63890m.setAlpha(this.f63879b.getRootAlpha());
            this.f63890m.setColorFilter(colorFilter);
            return this.f63890m;
        }

        public boolean f() {
            return this.f63879b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f63879b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f63878a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f63879b.g(iArr);
            this.f63889l |= zG;
            return zG;
        }

        public void i() {
            this.f63885h = this.f63880c;
            this.f63886i = this.f63881d;
            this.f63887j = this.f63879b.getRootAlpha();
            this.f63888k = this.f63882e;
            this.f63889l = false;
        }

        public void j(int i10, int i11) {
            this.f63883f.eraseColor(0);
            this.f63879b.b(new Canvas(this.f63883f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }

        h() {
            this.f63880c = null;
            this.f63881d = i.f63811k;
            this.f63879b = new g();
        }
    }

    i() {
        this.f63827f = true;
        this.f63828g = new float[9];
        this.f63829h = new Matrix();
        this.f63830i = new Rect();
        this.f63823b = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & y1.f44346x) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    @q0
    public static i e(@o0 Resources resources, @v int i10, @q0 Resources.Theme theme) {
        i iVar = new i();
        iVar.f63809a = androidx.core.content.res.i.g(resources, i10, theme);
        return iVar;
    }

    @o0
    public static i f(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    static i g(@o0 Resources resources, @v int i10, @q0 Resources.Theme theme) {
        int next;
        try {
            XmlResourceParser xml = resources.getXml(i10);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return f(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    private void j(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f63823b;
        g gVar = hVar.f63879b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f63869h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (dVar != null) {
                    if ("path".equals(name)) {
                        c cVar = new c();
                        cVar.k(resources, attributeSet, theme, xmlPullParser);
                        dVar.f63844b.add(cVar);
                        if (cVar.getPathName() != null) {
                            gVar.f63877p.put(cVar.getPathName(), cVar);
                        }
                        hVar.f63878a = cVar.f63860d | hVar.f63878a;
                        z10 = false;
                    } else if ("clip-path".equals(name)) {
                        b bVar = new b();
                        bVar.i(resources, attributeSet, theme, xmlPullParser);
                        dVar.f63844b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f63877p.put(bVar.getPathName(), bVar);
                        }
                        hVar.f63878a = bVar.f63860d | hVar.f63878a;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        dVar2.c(resources, attributeSet, theme, xmlPullParser);
                        dVar.f63844b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.f63877p.put(dVar2.getGroupName(), dVar2);
                        }
                        hVar.f63878a = dVar2.f63853k | hVar.f63878a;
                    }
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean k() {
        return isAutoMirrored() && getLayoutDirection() == 1;
    }

    private static PorterDuff.Mode l(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void m(d dVar, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("    ");
        }
        dVar.getGroupName();
        dVar.getLocalMatrix().toString();
        for (int i12 = 0; i12 < dVar.f63844b.size(); i12++) {
            e eVar = dVar.f63844b.get(i12);
            if (eVar instanceof d) {
                m((d) eVar, i10 + 1);
            } else {
                ((f) eVar).g(i10 + 1);
            }
        }
    }

    private void o(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f63823b;
        g gVar = hVar.f63879b;
        hVar.f63881d = l(n.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListG = n.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListG != null) {
            hVar.f63880c = colorStateListG;
        }
        boolean z10 = hVar.f63882e;
        if (n.r(xmlPullParser, "autoMirrored")) {
            z10 = typedArray.getBoolean(5, z10);
        }
        hVar.f63882e = z10;
        float f10 = gVar.f63872k;
        if (n.r(xmlPullParser, "viewportWidth")) {
            f10 = typedArray.getFloat(7, f10);
        }
        gVar.f63872k = f10;
        float f11 = gVar.f63873l;
        if (n.r(xmlPullParser, "viewportHeight")) {
            f11 = typedArray.getFloat(8, f11);
        }
        gVar.f63873l = f11;
        if (gVar.f63872k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f63870i = typedArray.getDimension(3, gVar.f63870i);
        float dimension = typedArray.getDimension(2, gVar.f63871j);
        gVar.f63871j = dimension;
        if (gVar.f63870i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = gVar.getAlpha();
        if (n.r(xmlPullParser, "alpha")) {
            alpha = typedArray.getFloat(4, alpha);
        }
        gVar.setAlpha(alpha);
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f63875n = string;
            gVar.f63877p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(@o0 Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f63809a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f63830i);
        if (this.f63830i.width() <= 0 || this.f63830i.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f63825d;
        if (colorFilter == null) {
            colorFilter = this.f63824c;
        }
        canvas.getMatrix(this.f63829h);
        this.f63829h.getValues(this.f63828g);
        float fAbs = Math.abs(this.f63828g[0]);
        float fAbs2 = Math.abs(this.f63828g[4]);
        float fAbs3 = Math.abs(this.f63828g[1]);
        float fAbs4 = Math.abs(this.f63828g[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f63830i.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f63830i.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f63830i;
        canvas.translate(rect.left, rect.top);
        if (k()) {
            canvas.translate(this.f63830i.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f63830i.offsetTo(0, 0);
        this.f63823b.c(iMin, iMin2);
        if (!this.f63827f) {
            this.f63823b.j(iMin, iMin2);
        } else if (!this.f63823b.b()) {
            this.f63823b.j(iMin, iMin2);
            this.f63823b.i();
        }
        this.f63823b.d(canvas, colorFilter, this.f63830i);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getAlpha() : this.f63823b.f63879b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f63823b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getColorFilter() : this.f63825d;
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable.ConstantState getConstantState() {
        if (this.f63809a != null) {
            return new C0619i(this.f63809a.getConstantState());
        }
        this.f63823b.f63878a = getChangingConfigurations();
        return this.f63823b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f63823b.f63879b.f63871j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f63823b.f63879b.f63870i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public float h() {
        g gVar;
        h hVar = this.f63823b;
        if (hVar == null || (gVar = hVar.f63879b) == null) {
            return 1.0f;
        }
        float f10 = gVar.f63870i;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        float f11 = gVar.f63871j;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        float f12 = gVar.f63873l;
        if (f12 == 0.0f) {
            return 1.0f;
        }
        float f13 = gVar.f63872k;
        if (f13 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f13 / f10, f12 / f11);
    }

    Object i(String str) {
        return this.f63823b.f63879b.f63877p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.isAutoMirrored() : this.f63823b.f63882e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f63823b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f63823b.f63880c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f63826e && super.mutate() == this) {
            this.f63823b = new h(this.f63823b);
            this.f63826e = true;
        }
        return this;
    }

    void n(boolean z10) {
        this.f63827f = z10;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f63823b;
        ColorStateList colorStateList = hVar.f63880c;
        if (colorStateList == null || (mode = hVar.f63881d) == null) {
            z10 = false;
        } else {
            this.f63824c = p(this.f63824c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    PorterDuffColorFilter p(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(@o0 Runnable runnable, long j10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f63823b.f63879b.getRootAlpha() != i10) {
            this.f63823b.f63879b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f63823b.f63882e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTint(int i10) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            androidx.core.graphics.drawable.c.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(@q0 ColorStateList colorStateList) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        h hVar = this.f63823b;
        if (hVar.f63880c != colorStateList) {
            hVar.f63880c = colorStateList;
            this.f63824c = p(this.f63824c, colorStateList, hVar.f63881d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(@q0 PorterDuff.Mode mode) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        h hVar = this.f63823b;
        if (hVar.f63881d != mode) {
            hVar.f63881d = mode;
            this.f63824c = p(this.f63824c, hVar.f63880c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f63809a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(@o0 Runnable runnable) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    @x0(24)
    private static class C0619i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f63891a;

        C0619i(Drawable.ConstantState constantState) {
            this.f63891a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f63891a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f63891a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i();
            iVar.f63809a = (VectorDrawable) this.f63891a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.f63809a = (VectorDrawable) this.f63891a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.f63809a = (VectorDrawable) this.f63891a.newDrawable(resources, theme);
            return iVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f63825d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final int f63856e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected r.b[] f63857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f63858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f63859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63860d;

        f() {
            super();
            this.f63857a = null;
            this.f63859c = 0;
        }

        public void c(Resources.Theme theme) {
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return this instanceof b;
        }

        public String f(r.b[] bVarArr) {
            StringBuilder sb2 = new StringBuilder(" ");
            for (r.b bVar : bVarArr) {
                sb2.append(bVar.i());
                sb2.append(":");
                for (float f10 : bVar.h()) {
                    sb2.append(f10);
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        public void g(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
            }
            f(this.f63857a);
        }

        public r.b[] getPathData() {
            return this.f63857a;
        }

        public String getPathName() {
            return this.f63858b;
        }

        public void h(Path path) {
            path.reset();
            r.b[] bVarArr = this.f63857a;
            if (bVarArr != null) {
                r.l(bVarArr, path);
            }
        }

        public void setPathData(r.b[] bVarArr) {
            if (r.b(this.f63857a, bVarArr)) {
                r.m(this.f63857a, bVarArr);
            } else {
                this.f63857a = r.f(bVarArr);
            }
        }

        f(f fVar) {
            super();
            this.f63857a = null;
            this.f63859c = 0;
            this.f63858b = fVar.f63858b;
            this.f63860d = fVar.f63860d;
            this.f63857a = r.f(fVar.f63857a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f63809a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f63823b;
        hVar.f63879b = new g();
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f63721a);
        o(typedArrayS, xmlPullParser, theme);
        typedArrayS.recycle();
        hVar.f63878a = getChangingConfigurations();
        hVar.f63889l = true;
        j(resources, xmlPullParser, attributeSet, theme);
        this.f63824c = p(this.f63824c, hVar.f63880c, hVar.f63881d);
    }

    i(@o0 h hVar) {
        this.f63827f = true;
        this.f63828g = new float[9];
        this.f63829h = new Matrix();
        this.f63830i = new Rect();
        this.f63823b = hVar;
        this.f63824c = p(this.f63824c, hVar.f63880c, hVar.f63881d);
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class c extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int[] f63831f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.core.content.res.d f63832g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f63833h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.core.content.res.d f63834i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f63835j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f63836k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f63837l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f63838m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f63839n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Cap f63840o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Paint.Join f63841p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f63842q;

        c() {
            this.f63833h = 0.0f;
            this.f63835j = 1.0f;
            this.f63836k = 1.0f;
            this.f63837l = 0.0f;
            this.f63838m = 1.0f;
            this.f63839n = 0.0f;
            this.f63840o = Paint.Cap.BUTT;
            this.f63841p = Paint.Join.MITER;
            this.f63842q = 4.0f;
        }

        private Paint.Cap i(int i10, Paint.Cap cap) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join j(int i10, Paint.Join join) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void l(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f63831f = null;
            if (n.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f63858b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f63857a = r.d(string2);
                }
                this.f63834i = n.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                float f10 = this.f63836k;
                if (n.r(xmlPullParser, "fillAlpha")) {
                    f10 = typedArray.getFloat(12, f10);
                }
                this.f63836k = f10;
                this.f63840o = i(!n.r(xmlPullParser, "strokeLineCap") ? -1 : typedArray.getInt(8, -1), this.f63840o);
                this.f63841p = j(n.r(xmlPullParser, "strokeLineJoin") ? typedArray.getInt(9, -1) : -1, this.f63841p);
                float f11 = this.f63842q;
                if (n.r(xmlPullParser, "strokeMiterLimit")) {
                    f11 = typedArray.getFloat(10, f11);
                }
                this.f63842q = f11;
                this.f63832g = n.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                float f12 = this.f63835j;
                if (n.r(xmlPullParser, "strokeAlpha")) {
                    f12 = typedArray.getFloat(11, f12);
                }
                this.f63835j = f12;
                float f13 = this.f63833h;
                if (n.r(xmlPullParser, "strokeWidth")) {
                    f13 = typedArray.getFloat(4, f13);
                }
                this.f63833h = f13;
                float f14 = this.f63838m;
                if (n.r(xmlPullParser, "trimPathEnd")) {
                    f14 = typedArray.getFloat(6, f14);
                }
                this.f63838m = f14;
                float f15 = this.f63839n;
                if (n.r(xmlPullParser, "trimPathOffset")) {
                    f15 = typedArray.getFloat(7, f15);
                }
                this.f63839n = f15;
                float f16 = this.f63837l;
                if (n.r(xmlPullParser, "trimPathStart")) {
                    f16 = typedArray.getFloat(5, f16);
                }
                this.f63837l = f16;
                int i10 = this.f63859c;
                if (n.r(xmlPullParser, "fillType")) {
                    i10 = typedArray.getInt(13, i10);
                }
                this.f63859c = i10;
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean a() {
            return this.f63834i.i() || this.f63832g.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean b(int[] iArr) {
            return this.f63832g.j(iArr) | this.f63834i.j(iArr);
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.f
        public void c(Resources.Theme theme) {
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.f
        public boolean d() {
            return this.f63831f != null;
        }

        float getFillAlpha() {
            return this.f63836k;
        }

        @l
        int getFillColor() {
            return this.f63834i.e();
        }

        float getStrokeAlpha() {
            return this.f63835j;
        }

        @l
        int getStrokeColor() {
            return this.f63832g.e();
        }

        float getStrokeWidth() {
            return this.f63833h;
        }

        float getTrimPathEnd() {
            return this.f63838m;
        }

        float getTrimPathOffset() {
            return this.f63839n;
        }

        float getTrimPathStart() {
            return this.f63837l;
        }

        public void k(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = n.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f63759t);
            l(typedArrayS, xmlPullParser, theme);
            typedArrayS.recycle();
        }

        void setFillAlpha(float f10) {
            this.f63836k = f10;
        }

        void setFillColor(int i10) {
            this.f63834i.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f63835j = f10;
        }

        void setStrokeColor(int i10) {
            this.f63832g.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f63833h = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f63838m = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f63839n = f10;
        }

        void setTrimPathStart(float f10) {
            this.f63837l = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f63833h = 0.0f;
            this.f63835j = 1.0f;
            this.f63836k = 1.0f;
            this.f63837l = 0.0f;
            this.f63838m = 1.0f;
            this.f63839n = 0.0f;
            this.f63840o = Paint.Cap.BUTT;
            this.f63841p = Paint.Join.MITER;
            this.f63842q = 4.0f;
            this.f63831f = cVar.f63831f;
            this.f63832g = cVar.f63832g;
            this.f63833h = cVar.f63833h;
            this.f63835j = cVar.f63835j;
            this.f63834i = cVar.f63834i;
            this.f63859c = cVar.f63859c;
            this.f63836k = cVar.f63836k;
            this.f63837l = cVar.f63837l;
            this.f63838m = cVar.f63838m;
            this.f63839n = cVar.f63839n;
            this.f63840o = cVar.f63840o;
            this.f63841p = cVar.f63841p;
            this.f63842q = cVar.f63842q;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f63861q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f63862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f63863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f63864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f63865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f63866e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f63867f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f63868g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f63869h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f63870i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f63871j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f63872k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f63873l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f63874m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f63875n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f63876o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final androidx.collection.a<String, Object> f63877p;

        g() {
            this.f63864c = new Matrix();
            this.f63870i = 0.0f;
            this.f63871j = 0.0f;
            this.f63872k = 0.0f;
            this.f63873l = 0.0f;
            this.f63874m = 255;
            this.f63875n = null;
            this.f63876o = null;
            this.f63877p = new androidx.collection.a<>();
            this.f63869h = new d();
            this.f63862a = new Path();
            this.f63863b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f63843a.set(matrix);
            dVar2.f63843a.preConcat(dVar2.f63852j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f63844b.size()) {
                e eVar = dVar2.f63844b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f63843a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f63872k;
            float f11 = i11 / this.f63873l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f63843a;
            this.f63864c.set(matrix);
            this.f63864c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.h(this.f63862a);
            Path path = this.f63862a;
            this.f63863b.reset();
            if (fVar.e()) {
                this.f63863b.setFillType(fVar.f63859c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f63863b.addPath(path, this.f63864c);
                canvas.clipPath(this.f63863b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f63837l;
            if (f12 != 0.0f || cVar.f63838m != 1.0f) {
                float f13 = cVar.f63839n;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f63838m + f13) % 1.0f;
                if (this.f63867f == null) {
                    this.f63867f = new PathMeasure();
                }
                this.f63867f.setPath(this.f63862a, false);
                float length = this.f63867f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f63867f.getSegment(f16, length, path, true);
                    this.f63867f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f63867f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f63863b.addPath(path, this.f63864c);
            if (cVar.f63834i.l()) {
                androidx.core.content.res.d dVar2 = cVar.f63834i;
                if (this.f63866e == null) {
                    Paint paint = new Paint(1);
                    this.f63866e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f63866e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f63864c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f63836k * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(i.a(dVar2.e(), cVar.f63836k));
                }
                paint2.setColorFilter(colorFilter);
                this.f63863b.setFillType(cVar.f63859c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f63863b, paint2);
            }
            if (cVar.f63832g.l()) {
                androidx.core.content.res.d dVar3 = cVar.f63832g;
                if (this.f63865d == null) {
                    Paint paint3 = new Paint(1);
                    this.f63865d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f63865d;
                Paint.Join join = cVar.f63841p;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f63840o;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f63842q);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f63864c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f63835j * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(i.a(dVar3.e(), cVar.f63835j));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f63833h * fMin * fE);
                canvas.drawPath(this.f63863b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f63869h, f63861q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f63876o == null) {
                this.f63876o = Boolean.valueOf(this.f63869h.a());
            }
            return this.f63876o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f63869h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f63874m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f63874m = i10;
        }

        g(g gVar) {
            this.f63864c = new Matrix();
            this.f63870i = 0.0f;
            this.f63871j = 0.0f;
            this.f63872k = 0.0f;
            this.f63873l = 0.0f;
            this.f63874m = 255;
            this.f63875n = null;
            this.f63876o = null;
            androidx.collection.a<String, Object> aVar = new androidx.collection.a<>();
            this.f63877p = aVar;
            this.f63869h = new d(gVar.f63869h, aVar);
            this.f63862a = new Path(gVar.f63862a);
            this.f63863b = new Path(gVar.f63863b);
            this.f63870i = gVar.f63870i;
            this.f63871j = gVar.f63871j;
            this.f63872k = gVar.f63872k;
            this.f63873l = gVar.f63873l;
            this.f63868g = gVar.f63868g;
            this.f63874m = gVar.f63874m;
            this.f63875n = gVar.f63875n;
            String str = gVar.f63875n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f63876o = gVar.f63876o;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f63843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<e> f63844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f63845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f63846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f63847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f63848f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f63849g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f63850h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f63851i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f63852j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f63853k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f63854l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f63855m;

        d(d dVar, androidx.collection.a<String, Object> aVar) {
            f bVar;
            super();
            this.f63843a = new Matrix();
            this.f63844b = new ArrayList<>();
            this.f63845c = 0.0f;
            this.f63846d = 0.0f;
            this.f63847e = 0.0f;
            this.f63848f = 1.0f;
            this.f63849g = 1.0f;
            this.f63850h = 0.0f;
            this.f63851i = 0.0f;
            Matrix matrix = new Matrix();
            this.f63852j = matrix;
            this.f63855m = null;
            this.f63845c = dVar.f63845c;
            this.f63846d = dVar.f63846d;
            this.f63847e = dVar.f63847e;
            this.f63848f = dVar.f63848f;
            this.f63849g = dVar.f63849g;
            this.f63850h = dVar.f63850h;
            this.f63851i = dVar.f63851i;
            this.f63854l = dVar.f63854l;
            String str = dVar.f63855m;
            this.f63855m = str;
            this.f63853k = dVar.f63853k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f63852j);
            ArrayList<e> arrayList = dVar.f63844b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f63844b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((f) eVar);
                    }
                    this.f63844b.add(bVar);
                    String str2 = bVar.f63858b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f63852j.reset();
            this.f63852j.postTranslate(-this.f63846d, -this.f63847e);
            this.f63852j.postScale(this.f63848f, this.f63849g);
            this.f63852j.postRotate(this.f63845c, 0.0f, 0.0f);
            this.f63852j.postTranslate(this.f63850h + this.f63846d, this.f63851i + this.f63847e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f63854l = null;
            this.f63845c = n.j(typedArray, xmlPullParser, "rotation", 5, this.f63845c);
            this.f63846d = typedArray.getFloat(1, this.f63846d);
            this.f63847e = typedArray.getFloat(2, this.f63847e);
            float f10 = this.f63848f;
            if (n.r(xmlPullParser, "scaleX")) {
                f10 = typedArray.getFloat(3, f10);
            }
            this.f63848f = f10;
            float f11 = this.f63849g;
            if (n.r(xmlPullParser, "scaleY")) {
                f11 = typedArray.getFloat(4, f11);
            }
            this.f63849g = f11;
            float f12 = this.f63850h;
            if (n.r(xmlPullParser, "translateX")) {
                f12 = typedArray.getFloat(6, f12);
            }
            this.f63850h = f12;
            float f13 = this.f63851i;
            if (n.r(xmlPullParser, "translateY")) {
                f13 = typedArray.getFloat(7, f13);
            }
            this.f63851i = f13;
            String string = typedArray.getString(0);
            if (string != null) {
                this.f63855m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f63844b.size(); i10++) {
                if (this.f63844b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f63844b.size(); i10++) {
                zB |= this.f63844b.get(i10).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = n.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f63741k);
            e(typedArrayS, xmlPullParser);
            typedArrayS.recycle();
        }

        public String getGroupName() {
            return this.f63855m;
        }

        public Matrix getLocalMatrix() {
            return this.f63852j;
        }

        public float getPivotX() {
            return this.f63846d;
        }

        public float getPivotY() {
            return this.f63847e;
        }

        public float getRotation() {
            return this.f63845c;
        }

        public float getScaleX() {
            return this.f63848f;
        }

        public float getScaleY() {
            return this.f63849g;
        }

        public float getTranslateX() {
            return this.f63850h;
        }

        public float getTranslateY() {
            return this.f63851i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f63846d) {
                this.f63846d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f63847e) {
                this.f63847e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f63845c) {
                this.f63845c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f63848f) {
                this.f63848f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f63849g) {
                this.f63849g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f63850h) {
                this.f63850h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f63851i) {
                this.f63851i = f10;
                d();
            }
        }

        d() {
            super();
            this.f63843a = new Matrix();
            this.f63844b = new ArrayList<>();
            this.f63845c = 0.0f;
            this.f63846d = 0.0f;
            this.f63847e = 0.0f;
            this.f63848f = 1.0f;
            this.f63849g = 1.0f;
            this.f63850h = 0.0f;
            this.f63851i = 0.0f;
            this.f63852j = new Matrix();
            this.f63855m = null;
        }
    }
}