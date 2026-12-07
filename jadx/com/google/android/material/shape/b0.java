package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.o1;
import androidx.annotation.q0;
import com.google.android.material.shape.r;
import java.io.IOException;
import java.util.Objects;
import k5.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b0 implements q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f80488i = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f80489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final r f80490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final int[][] f80491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    final r[] f80492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    final a0 f80493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    final a0 f80494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    final a0 f80495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    final a0 f80496h;

    /* JADX INFO: compiled from: StateListShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f80497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private r f80498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private int[][] f80499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private r[] f80500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private a0 f80501e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private a0 f80502f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private a0 f80503g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        private a0 f80504h;

        private void k(int i10, int i11) {
            int[][] iArr = new int[i11][];
            System.arraycopy(this.f80499c, 0, iArr, 0, i10);
            this.f80499c = iArr;
            r[] rVarArr = new r[i11];
            System.arraycopy(this.f80500d, 0, rVarArr, 0, i10);
            this.f80500d = rVarArr;
        }

        private void l() {
            this.f80498b = new r();
            this.f80499c = new int[10][];
            this.f80500d = new r[10];
        }

        @o0
        @y5.a
        public b i(@o0 int[] iArr, @o0 r rVar) {
            int i10 = this.f80497a;
            if (i10 == 0 || iArr.length == 0) {
                this.f80498b = rVar;
            }
            if (i10 >= this.f80499c.length) {
                k(i10, i10 + 10);
            }
            int[][] iArr2 = this.f80499c;
            int i11 = this.f80497a;
            iArr2[i11] = iArr;
            this.f80500d[i11] = rVar;
            this.f80497a = i11 + 1;
            return this;
        }

        @q0
        public b0 j() {
            if (this.f80497a == 0) {
                return null;
            }
            return new b0(this);
        }

        @o0
        @y5.a
        public b m(@o0 a0 a0Var, int i10) {
            if (r.p(i10, 1)) {
                this.f80501e = a0Var;
            }
            if (r.p(i10, 2)) {
                this.f80502f = a0Var;
            }
            if (r.p(i10, 4)) {
                this.f80503g = a0Var;
            }
            if (r.p(i10, 8)) {
                this.f80504h = a0Var;
            }
            return this;
        }

        @o0
        @y5.a
        public b n(@o0 r.c cVar) {
            r[] rVarArr = new r[this.f80500d.length];
            for (int i10 = 0; i10 < this.f80497a; i10++) {
                rVarArr[i10] = this.f80500d[i10].G(cVar);
            }
            this.f80500d = rVarArr;
            a0 a0Var = this.f80501e;
            if (a0Var != null) {
                this.f80501e = a0Var.j(cVar);
            }
            a0 a0Var2 = this.f80502f;
            if (a0Var2 != null) {
                this.f80502f = a0Var2.j(cVar);
            }
            a0 a0Var3 = this.f80503g;
            if (a0Var3 != null) {
                this.f80503g = a0Var3.j(cVar);
            }
            a0 a0Var4 = this.f80504h;
            if (a0Var4 != null) {
                this.f80504h = a0Var4.j(cVar);
            }
            return this;
        }

        public b(@o0 b0 b0Var) {
            int i10 = b0Var.f80489a;
            this.f80497a = i10;
            this.f80498b = b0Var.f80490b;
            int[][] iArr = b0Var.f80491c;
            int[][] iArr2 = new int[iArr.length][];
            this.f80499c = iArr2;
            this.f80500d = new r[b0Var.f80492d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(b0Var.f80492d, 0, this.f80500d, 0, this.f80497a);
            this.f80501e = b0Var.f80493e;
            this.f80502f = b0Var.f80494f;
            this.f80503g = b0Var.f80495g;
            this.f80504h = b0Var.f80496h;
        }

        public b(@o0 r rVar) {
            l();
            i(StateSet.WILD_CARD, rVar);
        }

        private b(@o0 Context context, @o1 int i10) {
            int next;
            l();
            try {
                XmlResourceParser xml = context.getResources().getXml(i10);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            b0.l(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
                } catch (Throwable th) {
                    if (xml != null) {
                        try {
                            xml.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                l();
            }
        }
    }

    @q0
    public static b0 h(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).j();
        }
        return null;
    }

    private int k(int[] iArr) {
        int[][] iArr2 = this.f80491c;
        for (int i10 = 0; i10 < this.f80489a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(@o0 b bVar, @o0 Context context, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, a.o.P7) : theme.obtainStyledAttributes(attributeSet, a.o.P7, 0, 0);
                r rVarM = r.h(context, typedArrayObtainAttributes.getResourceId(a.o.Q7, 0), typedArrayObtainAttributes.getResourceId(a.o.R7, 0)).m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != a.c.f104523hb && attributeNameResource != a.c.f104688sb) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                bVar.i(StateSet.trimStateSet(iArr, i10), rVarM);
            }
        }
    }

    public static int m(int i10) {
        int i11 = i10 & 5;
        return ((i10 & 10) >> 1) | (i11 << 1);
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r a(float f10) {
        return d().a(f10);
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r b(@o0 int[] iArr) {
        int iK = k(iArr);
        if (iK < 0) {
            iK = k(StateSet.WILD_CARD);
        }
        if (this.f80493e == null && this.f80494f == null && this.f80495g == null && this.f80496h == null) {
            return this.f80492d[iK];
        }
        r.b bVarF = this.f80492d[iK].F();
        a0 a0Var = this.f80493e;
        if (a0Var != null) {
            bVarF.M(a0Var.d(iArr));
        }
        a0 a0Var2 = this.f80494f;
        if (a0Var2 != null) {
            bVarF.R(a0Var2.d(iArr));
        }
        a0 a0Var3 = this.f80495g;
        if (a0Var3 != null) {
            bVarF.y(a0Var3.d(iArr));
        }
        a0 a0Var4 = this.f80496h;
        if (a0Var4 != null) {
            bVarF.D(a0Var4.d(iArr));
        }
        return bVarF.m();
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r c(@o0 e eVar) {
        return d().c(eVar);
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r d() {
        return i(true);
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r[] e() {
        return this.f80492d;
    }

    @Override // com.google.android.material.shape.q
    public boolean f() {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        a0 a0Var4;
        return this.f80489a > 1 || ((a0Var = this.f80493e) != null && a0Var.h()) || (((a0Var2 = this.f80494f) != null && a0Var2.h()) || (((a0Var3 = this.f80495g) != null && a0Var3.h()) || ((a0Var4 = this.f80496h) != null && a0Var4.h())));
    }

    @o0
    public r i(boolean z10) {
        if (!z10 || (this.f80493e == null && this.f80494f == null && this.f80495g == null && this.f80496h == null)) {
            return this.f80490b;
        }
        r.b bVarF = this.f80490b.F();
        a0 a0Var = this.f80493e;
        if (a0Var != null) {
            bVarF.M(a0Var.e());
        }
        a0 a0Var2 = this.f80494f;
        if (a0Var2 != null) {
            bVarF.R(a0Var2.e());
        }
        a0 a0Var3 = this.f80495g;
        if (a0Var3 != null) {
            bVarF.y(a0Var3.e());
        }
        a0 a0Var4 = this.f80496h;
        if (a0Var4 != null) {
            bVarF.D(a0Var4.e());
        }
        return bVarF.m();
    }

    public int j() {
        return this.f80489a;
    }

    @o0
    public b n() {
        return new b(this);
    }

    @o0
    public b0 o(@o0 r.c cVar) {
        b bVarN = n();
        bVarN.n(cVar);
        return bVarN.j();
    }

    private b0(@o0 b bVar) {
        this.f80489a = bVar.f80497a;
        this.f80490b = bVar.f80498b;
        this.f80491c = bVar.f80499c;
        this.f80492d = bVar.f80500d;
        this.f80493e = bVar.f80501e;
        this.f80494f = bVar.f80502f;
        this.f80495g = bVar.f80503g;
        this.f80496h = bVar.f80504h;
    }
}