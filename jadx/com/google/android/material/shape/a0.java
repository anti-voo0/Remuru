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
import androidx.annotation.q0;
import com.google.android.material.shape.r;
import java.io.IOException;
import k5.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f80481e = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f80482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private e f80483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    int[][] f80484c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    e[] f80485d = new e[10];

    private void a(@o0 int[] iArr, @o0 e eVar) {
        int i10 = this.f80482a;
        if (i10 == 0 || iArr.length == 0) {
            this.f80483b = eVar;
        }
        if (i10 >= this.f80484c.length) {
            f(i10, i10 + 10);
        }
        int[][] iArr2 = this.f80484c;
        int i11 = this.f80482a;
        iArr2[i11] = iArr;
        this.f80485d[i11] = eVar;
        this.f80482a = i11 + 1;
    }

    @o0
    public static a0 b(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10, @o0 e eVar) {
        int next;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0) {
            return c(r.v(typedArray, i10, eVar));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return c(r.v(typedArray, i10, eVar));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                a0 a0Var = new a0();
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
                    a0Var.i(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return a0Var;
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
            return c(eVar);
        }
    }

    @o0
    public static a0 c(@o0 e eVar) {
        a0 a0Var = new a0();
        a0Var.a(StateSet.WILD_CARD, eVar);
        return a0Var;
    }

    private void f(int i10, int i11) {
        int[][] iArr = new int[i11][];
        System.arraycopy(this.f80484c, 0, iArr, 0, i10);
        this.f80484c = iArr;
        e[] eVarArr = new e[i11];
        System.arraycopy(this.f80485d, 0, eVarArr, 0, i10);
        this.f80485d = eVarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.f80484c;
        for (int i10 = 0; i10 < this.f80482a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    private void i(@o0 Context context, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, a.o.Gb) : theme.obtainStyledAttributes(attributeSet, a.o.Gb, 0, 0);
                e eVarV = r.v(typedArrayObtainAttributes, a.o.Mb, new a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != a.c.f104650q3) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                a(StateSet.trimStateSet(iArr, i10), eVarV);
            }
        }
    }

    @o0
    public e d(@o0 int[] iArr) {
        int iG = g(iArr);
        if (iG < 0) {
            iG = g(StateSet.WILD_CARD);
        }
        return iG < 0 ? this.f80483b : this.f80485d[iG];
    }

    @o0
    public e e() {
        return this.f80483b;
    }

    public boolean h() {
        return this.f80482a > 1;
    }

    @o0
    public a0 j(@o0 r.c cVar) {
        a0 a0Var = new a0();
        a0Var.f80482a = this.f80482a;
        int[][] iArr = new int[this.f80484c.length][];
        a0Var.f80484c = iArr;
        int[][] iArr2 = this.f80484c;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        a0Var.f80485d = new e[this.f80485d.length];
        for (int i10 = 0; i10 < this.f80482a; i10++) {
            a0Var.f80485d[i10] = cVar.a(this.f80485d[i10]);
        }
        return a0Var;
    }
}