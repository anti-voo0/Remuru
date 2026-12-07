package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import java.io.IOException;
import k5.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListSizeChange.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f80506e = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f80507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private a f80508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    int[][] f80509c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    a[] f80510d = new a[10];

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f80512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f80513b;

        b(c cVar, float f10) {
            this.f80512a = cVar;
            this.f80513b = f10;
        }

        public int a(@u0 int i10) {
            c cVar = this.f80512a;
            if (cVar == c.PERCENT) {
                return (int) (this.f80513b * i10);
            }
            if (cVar == c.PIXELS) {
                return (int) this.f80513b;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public enum c {
        PERCENT,
        PIXELS
    }

    private void a(@o0 int[] iArr, @o0 a aVar) {
        int i10 = this.f80507a;
        if (i10 == 0 || iArr.length == 0) {
            this.f80508b = aVar;
        }
        if (i10 >= this.f80509c.length) {
            g(i10, i10 + 10);
        }
        int[][] iArr2 = this.f80509c;
        int i11 = this.f80507a;
        iArr2[i11] = iArr;
        this.f80510d[i11] = aVar;
        this.f80507a = i11 + 1;
    }

    @q0
    public static c0 b(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int next;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                c0 c0Var = new c0();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    c0Var.j(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c0Var;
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
            return null;
        }
    }

    @q0
    private b e(@o0 TypedArray typedArray, int i10, @q0 b bVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new b(c.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new b(c.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bVar;
    }

    private void g(int i10, int i11) {
        int[][] iArr = new int[i11][];
        System.arraycopy(this.f80509c, 0, iArr, 0, i10);
        this.f80509c = iArr;
        a[] aVarArr = new a[i11];
        System.arraycopy(this.f80510d, 0, aVarArr, 0, i10);
        this.f80510d = aVarArr;
    }

    private int h(int[] iArr) {
        int[][] iArr2 = this.f80509c;
        for (int i10 = 0; i10 < this.f80507a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    private void j(@o0 Context context, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, a.o.f106631td) : theme.obtainStyledAttributes(attributeSet, a.o.f106631td, 0, 0);
                b bVarE = e(typedArrayObtainAttributes, a.o.f106646ud, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != a.c.Cf) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                a(StateSet.trimStateSet(iArr, i10), new a(bVarE));
            }
        }
    }

    @o0
    public a c() {
        return this.f80508b;
    }

    public int d(@u0 int i10) {
        float fMax;
        int i11 = -i10;
        for (int i12 = 0; i12 < this.f80507a; i12++) {
            b bVar = this.f80510d[i12].f80511a;
            c cVar = bVar.f80512a;
            if (cVar == c.PIXELS) {
                fMax = Math.max(i11, bVar.f80513b);
            } else if (cVar == c.PERCENT) {
                fMax = Math.max(i11, i10 * bVar.f80513b);
            }
            i11 = (int) fMax;
        }
        return i11;
    }

    @o0
    public a f(@o0 int[] iArr) {
        int iH = h(iArr);
        if (iH < 0) {
            iH = h(StateSet.WILD_CARD);
        }
        return iH < 0 ? this.f80508b : this.f80510d[iH];
    }

    public boolean i() {
        return this.f80507a > 1;
    }

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public b f80511a;

        a(@q0 b bVar) {
            this.f80511a = bVar;
        }

        a(@o0 a aVar) {
            b bVar = aVar.f80511a;
            this.f80511a = new b(bVar.f80512a, bVar.f80513b);
        }
    }
}