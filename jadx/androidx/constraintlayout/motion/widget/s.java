package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: MotionScene.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static final int A = -2;
    public static final int B = -1;
    private static final boolean C = false;
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    static final int Q = 0;
    static final int R = 1;
    static final int S = 2;
    static final int T = 3;
    static final int U = 4;
    static final int V = 5;
    static final int W = 6;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f40595v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f40596w = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f40597x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f40598y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f40599z = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f40600a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MotionEvent f40612m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MotionLayout.h f40615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f40616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final z f40617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f40618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f40619t;
    private static final String P = "ViewTransition";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f40594u = "MotionScene";
    private static final String G = "MotionScene";
    private static final String H = "Transition";
    private static final String I = "OnSwipe";
    private static final String J = "OnClick";
    private static final String K = "StateSet";
    private static final String L = "Include";
    private static final String M = "include";
    private static final String N = "KeyFrameSet";
    private static final String O = "ConstraintSet";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.j f40601b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f40602c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40603d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<b> f40604e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f40605f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f40606g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.widget.e> f40607h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, Integer> f40608i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f40609j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40610k = 400;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40611l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f40613n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f40614o = false;

    /* JADX INFO: compiled from: MotionScene.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f40620a;

        a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f40620a = dVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f40620a.a(f10);
        }
    }

    public s(MotionLayout motionLayout) {
        this.f40600a = motionLayout;
        this.f40617r = new z(motionLayout);
    }

    static String A(Context context, int i10, XmlPullParser xmlPullParser) {
        return ".(" + c.i(context, i10) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    private int H(int i10) {
        int iE;
        androidx.constraintlayout.widget.j jVar = this.f40601b;
        return (jVar == null || (iE = jVar.e(i10, -1, -1)) == -1) ? i10 : iE;
    }

    private boolean S(int i10) {
        int i11 = this.f40609j.get(i10);
        int size = this.f40609j.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.f40609j.get(i11);
            size = i12;
        }
        return false;
    }

    private boolean U() {
        return this.f40615p != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void W(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            b bVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            b10 = !name.equals("ConstraintSet") ? (byte) -1 : (byte) 5;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                b10 = 8;
                                break;
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                b10 = 7;
                                break;
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                b10 = 9;
                                break;
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                break;
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                b10 = 3;
                                break;
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                b10 = 2;
                                break;
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                b10 = 0;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b10 = 4;
                                break;
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                b10 = 6;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    switch (b10) {
                        case 0:
                            d0(context, xml);
                            break;
                        case 1:
                            ArrayList<b> arrayList = this.f40604e;
                            bVar = new b(this, context, xml);
                            arrayList.add(bVar);
                            if (this.f40602c == null && !bVar.f40631b) {
                                this.f40602c = bVar;
                                if (bVar.f40641l != null) {
                                    this.f40602c.f40641l.D(this.f40616q);
                                }
                            }
                            if (bVar.f40631b) {
                                if (bVar.f40632c == -1) {
                                    this.f40605f = bVar;
                                } else {
                                    this.f40606g.add(bVar);
                                }
                                this.f40604e.remove(bVar);
                            }
                            break;
                        case 2:
                            if (bVar == null) {
                                context.getResources().getResourceEntryName(i10);
                                xml.getLineNumber();
                            }
                            if (bVar != null) {
                                bVar.f40641l = new u(context, this.f40600a, xml);
                            }
                            break;
                        case 3:
                            if (bVar != null && !this.f40600a.isInEditMode()) {
                                bVar.v(context, xml);
                            }
                            break;
                        case 4:
                            this.f40601b = new androidx.constraintlayout.widget.j(context, xml);
                            break;
                        case 5:
                            a0(context, xml);
                            break;
                        case 6:
                        case 7:
                            c0(context, xml);
                            break;
                        case 8:
                            i iVar = new i(context, xml);
                            if (bVar != null) {
                                bVar.f40640k.add(iVar);
                            }
                            break;
                        case 9:
                            this.f40617r.b(new y(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a0(Context context, XmlPullParser xmlPullParser) {
        String attributeValue;
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.d1(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iV = -1;
        int iV2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iV2 = v(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        eVar.f41169e = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                eVar.f41169e = 4;
                                break;
                            case "left":
                                eVar.f41169e = 2;
                                break;
                            case "none":
                                eVar.f41169e = 0;
                                break;
                            case "right":
                                eVar.f41169e = 1;
                                break;
                            case "x_right":
                                eVar.f41169e = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iV = v(context, attributeValue);
                    this.f40608i.put(r0(attributeValue), Integer.valueOf(iV));
                    eVar.f41166b = c.i(context, iV);
                    break;
                case "stateLabels":
                    eVar.u1(attributeValue);
                    break;
            }
        }
        if (iV != -1) {
            if (this.f40600a.K2 != 0) {
                eVar.E1(true);
            }
            eVar.z0(context, xmlPullParser);
            if (iV2 != -1) {
                this.f40609j.put(iV, iV2);
            }
            this.f40607h.put(iV, eVar);
        }
        return iV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b0(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return a0(context, xml);
                }
            }
            return -1;
        } catch (IOException | XmlPullParserException unused) {
            return -1;
        }
    }

    private void c0(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.Mf);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.c.Nf) {
                b0(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void d0(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.Nd);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.c.Od) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f40610k);
                this.f40610k = i11;
                if (i11 < 8) {
                    this.f40610k = 8;
                }
            } else if (index == h.c.Pd) {
                this.f40611l = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void h0(int i10, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.e eVar = this.f40607h.get(i10);
        eVar.f41167c = eVar.f41166b;
        int i11 = this.f40609j.get(i10);
        if (i11 > 0) {
            h0(i11, motionLayout);
            androidx.constraintlayout.widget.e eVar2 = this.f40607h.get(i11);
            if (eVar2 == null) {
                c.i(this.f40600a.getContext(), i11);
                return;
            }
            eVar.f41167c += "/" + eVar2.f41167c;
            eVar.M0(eVar2);
        } else {
            eVar.f41167c = android.support.v4.media.c.a(new StringBuilder(), eVar.f41167c, "  layout");
            eVar.L0(motionLayout);
        }
        eVar.q(eVar);
    }

    public static String r0(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    private int v(Context context, String str) {
        int identifier = str.contains("/") ? context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName()) : -1;
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    private int w(b bVar) {
        int i10 = bVar.f40630a;
        if (i10 == -1) {
            throw new IllegalArgumentException("The transition must have an id");
        }
        for (int i11 = 0; i11 < this.f40604e.size(); i11++) {
            if (this.f40604e.get(i11).f40630a == i10) {
                return i11;
            }
        }
        return -1;
    }

    public int[] B(String... strArr) {
        int size = this.f40607h.size();
        int[] iArr = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.constraintlayout.widget.e eVarValueAt = this.f40607h.valueAt(i11);
            int iKeyAt = this.f40607h.keyAt(i11);
            if (eVarValueAt.B0(strArr)) {
                eVarValueAt.s0();
                iArr[i10] = iKeyAt;
                i10++;
            }
        }
        return Arrays.copyOf(iArr, i10);
    }

    float C() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.i();
    }

    float D() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.j();
    }

    boolean E() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return false;
        }
        return this.f40602c.f40641l.k();
    }

    public float F(View view, int i10) {
        return 0.0f;
    }

    float G(float f10, float f11) {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.l(f10, f11);
    }

    int I() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0;
        }
        return this.f40602c.f40641l.m();
    }

    float J() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.n();
    }

    float K() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.o();
    }

    float L() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.p();
    }

    float M() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0.0f;
        }
        return this.f40602c.f40641l.q();
    }

    public float N() {
        b bVar = this.f40602c;
        if (bVar != null) {
            return bVar.f40638i;
        }
        return 0.0f;
    }

    int O() {
        b bVar = this.f40602c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f40633d;
    }

    public b P(int i10) {
        ArrayList<b> arrayList = this.f40604e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            i11++;
            b bVar2 = bVar;
            if (bVar2.f40630a == i10) {
                return bVar2;
            }
        }
        return null;
    }

    int Q(int i10) {
        ArrayList<b> arrayList = this.f40604e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            i11++;
            if (bVar.f40633d == i10) {
                return 0;
            }
        }
        return 1;
    }

    public List<b> R(int i10) {
        int iH = H(i10);
        ArrayList arrayList = new ArrayList();
        ArrayList<b> arrayList2 = this.f40604e;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            b bVar = arrayList2.get(i11);
            i11++;
            b bVar2 = bVar;
            if (bVar2.f40633d == iH || bVar2.f40632c == iH) {
                arrayList.add(bVar2);
            }
        }
        return arrayList;
    }

    boolean T(View view, int i10) {
        b bVar = this.f40602c;
        if (bVar == null) {
            return false;
        }
        ArrayList arrayList = bVar.f40640k;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ArrayList<f> arrayListD = ((i) obj).d(view.getId());
            int size2 = arrayListD.size();
            int i12 = 0;
            while (i12 < size2) {
                f fVar = arrayListD.get(i12);
                i12++;
                if (fVar.f40365a == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean V(int i10) {
        return this.f40617r.h(i10);
    }

    public int X(String str) {
        Integer num = this.f40608i.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String Y(int i10) {
        for (Map.Entry<String, Integer> entry : this.f40608i.entrySet()) {
            Integer value = entry.getValue();
            if (value != null && value.intValue() == i10) {
                return entry.getKey();
            }
        }
        return null;
    }

    protected void Z(boolean z10, int i10, int i11, int i12, int i13) {
    }

    void e0(float f10, float f11) {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return;
        }
        this.f40602c.f40641l.w(f10, f11);
    }

    public void f(MotionLayout motionLayout, int i10) {
        ArrayList<b> arrayList = this.f40604e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            i11++;
            b bVar2 = bVar;
            if (bVar2.f40642m.size() > 0) {
                ArrayList arrayList2 = bVar2.f40642m;
                int size2 = arrayList2.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj = arrayList2.get(i12);
                    i12++;
                    ((b.a) obj).c(motionLayout);
                }
            }
        }
        ArrayList<b> arrayList3 = this.f40606g;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            b bVar3 = arrayList3.get(i13);
            i13++;
            b bVar4 = bVar3;
            if (bVar4.f40642m.size() > 0) {
                ArrayList arrayList4 = bVar4.f40642m;
                int size4 = arrayList4.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj2 = arrayList4.get(i14);
                    i14++;
                    ((b.a) obj2).c(motionLayout);
                }
            }
        }
        ArrayList<b> arrayList5 = this.f40604e;
        int size5 = arrayList5.size();
        int i15 = 0;
        while (i15 < size5) {
            b bVar5 = arrayList5.get(i15);
            i15++;
            b bVar6 = bVar5;
            if (bVar6.f40642m.size() > 0) {
                ArrayList arrayList6 = bVar6.f40642m;
                int size6 = arrayList6.size();
                int i16 = 0;
                while (i16 < size6) {
                    Object obj3 = arrayList6.get(i16);
                    i16++;
                    ((b.a) obj3).a(motionLayout, i10, bVar6);
                }
            }
        }
        ArrayList<b> arrayList7 = this.f40606g;
        int size7 = arrayList7.size();
        int i17 = 0;
        while (i17 < size7) {
            b bVar7 = arrayList7.get(i17);
            i17++;
            b bVar8 = bVar7;
            if (bVar8.f40642m.size() > 0) {
                ArrayList arrayList8 = bVar8.f40642m;
                int size8 = arrayList8.size();
                int i18 = 0;
                while (i18 < size8) {
                    Object obj4 = arrayList8.get(i18);
                    i18++;
                    ((b.a) obj4).a(motionLayout, i10, bVar8);
                }
            }
        }
    }

    void f0(float f10, float f11) {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return;
        }
        this.f40602c.f40641l.x(f10, f11);
    }

    public void g(b bVar) {
        int iW = w(bVar);
        if (iW == -1) {
            this.f40604e.add(bVar);
        } else {
            this.f40604e.set(iW, bVar);
        }
    }

    void g0(MotionEvent motionEvent, int i10, MotionLayout motionLayout) {
        MotionLayout.h hVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f40615p == null) {
            this.f40615p = this.f40600a.v1();
        }
        this.f40615p.c(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.f40618s = motionEvent.getRawX();
                this.f40619t = motionEvent.getRawY();
                this.f40612m = motionEvent;
                this.f40613n = false;
                if (this.f40602c.f40641l != null) {
                    RectF rectFG = this.f40602c.f40641l.g(this.f40600a, rectF);
                    if (rectFG != null && !rectFG.contains(this.f40612m.getX(), this.f40612m.getY())) {
                        this.f40612m = null;
                        this.f40613n = true;
                        return;
                    }
                    RectF rectFR = this.f40602c.f40641l.r(this.f40600a, rectF);
                    if (rectFR == null || rectFR.contains(this.f40612m.getX(), this.f40612m.getY())) {
                        this.f40614o = false;
                    } else {
                        this.f40614o = true;
                    }
                    this.f40602c.f40641l.A(this.f40618s, this.f40619t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f40613n) {
                float rawY = motionEvent.getRawY() - this.f40619t;
                float rawX = motionEvent.getRawX() - this.f40618s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f40612m) == null) {
                    return;
                }
                b bVarJ = j(i10, rawX, rawY, motionEvent2);
                if (bVarJ != null) {
                    motionLayout.Q1(bVarJ);
                    RectF rectFR2 = this.f40602c.f40641l.r(this.f40600a, rectF);
                    if (rectFR2 != null && !rectFR2.contains(this.f40612m.getX(), this.f40612m.getY())) {
                        z10 = true;
                    }
                    this.f40614o = z10;
                    this.f40602c.f40641l.G(this.f40618s, this.f40619t);
                }
            }
        }
        if (this.f40613n) {
            return;
        }
        b bVar = this.f40602c;
        if (bVar != null && bVar.f40641l != null && !this.f40614o) {
            this.f40602c.f40641l.u(motionEvent, this.f40615p, i10, this);
        }
        this.f40618s = motionEvent.getRawX();
        this.f40619t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (hVar = this.f40615p) == null) {
            return;
        }
        hVar.a();
        this.f40615p = null;
        int i11 = motionLayout.f40266p0;
        if (i11 != -1) {
            i(motionLayout, i11);
        }
    }

    public boolean h(int i10, o oVar) {
        return this.f40617r.e(i10, oVar);
    }

    boolean i(MotionLayout motionLayout, int i10) {
        b bVar;
        if (!U() && !this.f40603d) {
            ArrayList<b> arrayList = this.f40604e;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                b bVar2 = arrayList.get(i11);
                i11++;
                b bVar3 = bVar2;
                if (bVar3.f40643n != 0 && ((bVar = this.f40602c) != bVar3 || !bVar.L(2))) {
                    if (i10 == bVar3.f40633d && (bVar3.f40643n == 4 || bVar3.f40643n == 2)) {
                        MotionLayout.l lVar = MotionLayout.l.FINISHED;
                        motionLayout.N1(lVar);
                        motionLayout.Q1(bVar3);
                        if (bVar3.f40643n == 4) {
                            motionLayout.Y1();
                            motionLayout.N1(MotionLayout.l.SETUP);
                            motionLayout.N1(MotionLayout.l.MOVING);
                            return true;
                        }
                        motionLayout.J1(1.0f);
                        motionLayout.N0(true);
                        motionLayout.N1(MotionLayout.l.SETUP);
                        motionLayout.N1(MotionLayout.l.MOVING);
                        motionLayout.N1(lVar);
                        motionLayout.w1();
                        return true;
                    }
                    if (i10 == bVar3.f40632c && (bVar3.f40643n == 3 || bVar3.f40643n == 1)) {
                        MotionLayout.l lVar2 = MotionLayout.l.FINISHED;
                        motionLayout.N1(lVar2);
                        motionLayout.Q1(bVar3);
                        if (bVar3.f40643n == 3) {
                            motionLayout.a2();
                            motionLayout.N1(MotionLayout.l.SETUP);
                            motionLayout.N1(MotionLayout.l.MOVING);
                            return true;
                        }
                        motionLayout.J1(0.0f);
                        motionLayout.N0(true);
                        motionLayout.N1(MotionLayout.l.SETUP);
                        motionLayout.N1(MotionLayout.l.MOVING);
                        motionLayout.N1(lVar2);
                        motionLayout.w1();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    void i0(MotionLayout motionLayout) {
        for (int i10 = 0; i10 < this.f40607h.size(); i10++) {
            int iKeyAt = this.f40607h.keyAt(i10);
            if (S(iKeyAt)) {
                return;
            }
            h0(iKeyAt, motionLayout);
        }
    }

    public b j(int i10, float f10, float f11, MotionEvent motionEvent) {
        float f12 = f10;
        float f13 = f11;
        if (i10 == -1) {
            return this.f40602c;
        }
        List<b> listR = R(i10);
        RectF rectF = new RectF();
        ArrayList arrayList = (ArrayList) listR;
        int size = arrayList.size();
        int i11 = 0;
        float f14 = 0.0f;
        b bVar = null;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            b bVar2 = (b) obj;
            if (!bVar2.f40644o) {
                if (bVar2.f40641l != null) {
                    bVar2.f40641l.D(this.f40616q);
                    RectF rectFR = bVar2.f40641l.r(this.f40600a, rectF);
                    if (rectFR == null || motionEvent == null || rectFR.contains(motionEvent.getX(), motionEvent.getY())) {
                        RectF rectFG = bVar2.f40641l.g(this.f40600a, rectF);
                        if (rectFG == null || motionEvent == null || rectFG.contains(motionEvent.getX(), motionEvent.getY())) {
                            float fA = bVar2.f40641l.a(f12, f13);
                            if (bVar2.f40641l.f40697l && motionEvent != null) {
                                fA = ((float) (Math.atan2(f13 + r12, f12 + r11) - Math.atan2(motionEvent.getX() - bVar2.f40641l.f40694i, motionEvent.getY() - bVar2.f40641l.f40695j))) * 10.0f;
                            }
                            float f15 = fA * (bVar2.f40632c == i10 ? -1.0f : 1.1f);
                            if (f15 > f14) {
                                bVar = bVar2;
                                f14 = f15;
                            }
                        }
                    }
                }
                f12 = f10;
                f13 = f11;
            }
        }
        return bVar;
    }

    public void j0(b bVar) {
        int iW = w(bVar);
        if (iW != -1) {
            this.f40604e.remove(iW);
        }
    }

    public void k(boolean z10) {
        this.f40603d = z10;
    }

    public void k0(int i10, androidx.constraintlayout.widget.e eVar) {
        this.f40607h.put(i10, eVar);
    }

    public void l(int i10, boolean z10) {
        this.f40617r.f(i10, z10);
    }

    public void l0(int i10) {
        b bVar = this.f40602c;
        if (bVar != null) {
            bVar.O(i10);
        } else {
            this.f40610k = i10;
        }
    }

    public int m() {
        b bVar = this.f40602c;
        if (bVar != null) {
            return bVar.f40645p;
        }
        return -1;
    }

    public void m0(View view, int i10, String str, Object obj) {
        b bVar = this.f40602c;
        if (bVar == null) {
            return;
        }
        ArrayList arrayList = bVar.f40640k;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            ArrayList<f> arrayListD = ((i) obj2).d(view.getId());
            int size2 = arrayListD.size();
            int i12 = 0;
            while (i12 < size2) {
                f fVar = arrayListD.get(i12);
                i12++;
                if (fVar.f40365a == i10 && obj != null) {
                }
            }
        }
    }

    int n() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return 0;
        }
        return this.f40602c.f40641l.e();
    }

    public void n0(boolean z10) {
        this.f40616q = z10;
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return;
        }
        this.f40602c.f40641l.D(this.f40616q);
    }

    androidx.constraintlayout.widget.e o(int i10) {
        return p(i10, -1, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void o0(int i10, int i11) {
        int iE;
        int iE2;
        b bVar;
        int size;
        int i12;
        int i13;
        int size2;
        androidx.constraintlayout.widget.j jVar = this.f40601b;
        if (jVar != null) {
            iE = jVar.e(i10, -1, -1);
            if (iE == -1) {
                iE = i10;
            }
            iE2 = this.f40601b.e(i11, -1, -1);
            if (iE2 == -1) {
            }
            bVar = this.f40602c;
            if (bVar == null && bVar.f40632c == i11 && this.f40602c.f40633d == i10) {
                return;
            }
            ArrayList<b> arrayList = this.f40604e;
            size = arrayList.size();
            i12 = 0;
            i13 = 0;
            while (i13 < size) {
                b bVar2 = arrayList.get(i13);
                i13++;
                b bVar3 = bVar2;
                if ((bVar3.f40632c == iE2 && bVar3.f40633d == iE) || (bVar3.f40632c == i11 && bVar3.f40633d == i10)) {
                    this.f40602c = bVar3;
                    if (bVar3.f40641l != null) {
                        this.f40602c.f40641l.D(this.f40616q);
                        return;
                    }
                    return;
                }
            }
            b bVar4 = this.f40605f;
            ArrayList<b> arrayList2 = this.f40606g;
            size2 = arrayList2.size();
            while (i12 < size2) {
                b bVar5 = arrayList2.get(i12);
                i12++;
                b bVar6 = bVar5;
                if (bVar6.f40632c == i11) {
                    bVar4 = bVar6;
                }
            }
            b bVar7 = new b(this, bVar4);
            bVar7.f40633d = iE;
            bVar7.f40632c = iE2;
            if (iE != -1) {
                this.f40604e.add(bVar7);
            }
            this.f40602c = bVar7;
        }
        iE = i10;
        iE2 = i11;
        bVar = this.f40602c;
        if (bVar == null) {
        }
        ArrayList<b> arrayList3 = this.f40604e;
        size = arrayList3.size();
        i12 = 0;
        i13 = 0;
        while (i13 < size) {
        }
        b bVar42 = this.f40605f;
        ArrayList<b> arrayList22 = this.f40606g;
        size2 = arrayList22.size();
        while (i12 < size2) {
        }
        b bVar72 = new b(this, bVar42);
        bVar72.f40633d = iE;
        bVar72.f40632c = iE2;
        if (iE != -1) {
        }
        this.f40602c = bVar72;
    }

    androidx.constraintlayout.widget.e p(int i10, int i11, int i12) {
        int iE;
        androidx.constraintlayout.widget.j jVar = this.f40601b;
        if (jVar != null && (iE = jVar.e(i10, i11, i12)) != -1) {
            i10 = iE;
        }
        if (this.f40607h.get(i10) != null) {
            return this.f40607h.get(i10);
        }
        c.i(this.f40600a.getContext(), i10);
        SparseArray<androidx.constraintlayout.widget.e> sparseArray = this.f40607h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public void p0(b bVar) {
        this.f40602c = bVar;
        if (bVar == null || bVar.f40641l == null) {
            return;
        }
        this.f40602c.f40641l.D(this.f40616q);
    }

    public androidx.constraintlayout.widget.e q(Context context, String str) {
        for (int i10 = 0; i10 < this.f40607h.size(); i10++) {
            int iKeyAt = this.f40607h.keyAt(i10);
            if (str.equals(context.getResources().getResourceName(iKeyAt))) {
                return this.f40607h.get(iKeyAt);
            }
        }
        return null;
    }

    void q0() {
        b bVar = this.f40602c;
        if (bVar == null || bVar.f40641l == null) {
            return;
        }
        this.f40602c.f40641l.H();
    }

    public int[] r() {
        int size = this.f40607h.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f40607h.keyAt(i10);
        }
        return iArr;
    }

    public ArrayList<b> s() {
        return this.f40604e;
    }

    boolean s0() {
        ArrayList<b> arrayList = this.f40604e;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            b bVar = arrayList.get(i10);
            i10++;
            if (bVar.f40641l != null) {
                return true;
            }
        }
        b bVar2 = this.f40602c;
        return (bVar2 == null || bVar2.f40641l == null) ? false : true;
    }

    public int t() {
        b bVar = this.f40602c;
        return bVar != null ? bVar.f40637h : this.f40610k;
    }

    public boolean t0(MotionLayout motionLayout) {
        return motionLayout == this.f40600a && motionLayout.H == this;
    }

    int u() {
        b bVar = this.f40602c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f40632c;
    }

    public void u0(int i10, View... viewArr) {
        this.f40617r.m(i10, viewArr);
    }

    public Interpolator x() {
        int i10 = this.f40602c.f40634e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f40600a.getContext(), this.f40602c.f40636g);
        }
        if (i10 == -1) {
            return new a(androidx.constraintlayout.core.motion.utils.d.c(this.f40602c.f40635f));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    f y(Context context, int i10, int i11, int i12) {
        b bVar = this.f40602c;
        if (bVar == null) {
            return null;
        }
        ArrayList arrayList = bVar.f40640k;
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            i iVar = (i) obj;
            for (Integer num : iVar.e()) {
                if (i11 == num.intValue()) {
                    ArrayList<f> arrayListD = iVar.d(num.intValue());
                    int size2 = arrayListD.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        f fVar = arrayListD.get(i14);
                        i14++;
                        f fVar2 = fVar;
                        if (fVar2.f40365a == i12 && fVar2.f40368d == i10) {
                            return fVar2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public void z(o oVar) {
        b bVar = this.f40602c;
        int i10 = 0;
        if (bVar != null) {
            ArrayList arrayList = bVar.f40640k;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((i) obj).b(oVar);
            }
            return;
        }
        b bVar2 = this.f40605f;
        if (bVar2 != null) {
            ArrayList arrayList2 = bVar2.f40640k;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                ((i) obj2).b(oVar);
            }
        }
    }

    /* JADX INFO: compiled from: MotionScene.java */
    public static class b {
        public static final int A = -2;
        public static final int B = -1;
        public static final int C = 0;
        public static final int D = 1;
        public static final int E = 2;
        public static final int F = 3;
        public static final int G = 4;
        public static final int H = 5;
        public static final int I = 6;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f40622s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f40623t = 1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f40624u = 2;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f40625v = 3;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f40626w = 4;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final int f40627x = 1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final int f40628y = 2;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        static final int f40629z = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f40630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f40631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f40632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f40633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f40634e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f40635f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f40636g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f40637h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f40638i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f40639j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<i> f40640k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private u f40641l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList<a> f40642m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40643n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f40644o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f40645p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40646q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f40647r;

        b(s sVar, b bVar) {
            this.f40630a = -1;
            this.f40631b = false;
            this.f40632c = -1;
            this.f40633d = -1;
            this.f40634e = 0;
            this.f40635f = null;
            this.f40636g = -1;
            this.f40637h = 400;
            this.f40638i = 0.0f;
            this.f40640k = new ArrayList<>();
            this.f40641l = null;
            this.f40642m = new ArrayList<>();
            this.f40643n = 0;
            this.f40644o = false;
            this.f40645p = -1;
            this.f40646q = 0;
            this.f40647r = 0;
            this.f40639j = sVar;
            this.f40637h = sVar.f40610k;
            if (bVar != null) {
                this.f40645p = bVar.f40645p;
                this.f40634e = bVar.f40634e;
                this.f40635f = bVar.f40635f;
                this.f40636g = bVar.f40636g;
                this.f40637h = bVar.f40637h;
                this.f40640k = bVar.f40640k;
                this.f40638i = bVar.f40638i;
                this.f40646q = bVar.f40646q;
            }
        }

        private void x(s sVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                if (index == h.c.hf) {
                    this.f40632c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f40632c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                        eVar.y0(context, this.f40632c);
                        sVar.f40607h.append(this.f40632c, eVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f40632c = sVar.b0(context, this.f40632c);
                    }
                } else if (index == h.c.f0if) {
                    this.f40633d = typedArray.getResourceId(index, this.f40633d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f40633d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.e eVar2 = new androidx.constraintlayout.widget.e();
                        eVar2.y0(context, this.f40633d);
                        sVar.f40607h.append(this.f40633d, eVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f40633d = sVar.b0(context, this.f40633d);
                    }
                } else if (index == h.c.lf) {
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f40636g = resourceId;
                        if (resourceId != -1) {
                            this.f40634e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        this.f40635f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f40636g = typedArray.getResourceId(index, -1);
                                this.f40634e = -2;
                            } else {
                                this.f40634e = -1;
                            }
                        }
                    } else {
                        this.f40634e = typedArray.getInteger(index, this.f40634e);
                    }
                } else if (index == h.c.jf) {
                    int i12 = typedArray.getInt(index, this.f40637h);
                    this.f40637h = i12;
                    if (i12 < 8) {
                        this.f40637h = 8;
                    }
                } else if (index == h.c.nf) {
                    this.f40638i = typedArray.getFloat(index, this.f40638i);
                } else if (index == h.c.gf) {
                    this.f40643n = typedArray.getInteger(index, this.f40643n);
                } else if (index == h.c.ff) {
                    this.f40630a = typedArray.getResourceId(index, this.f40630a);
                } else if (index == h.c.of) {
                    this.f40644o = typedArray.getBoolean(index, this.f40644o);
                } else if (index == h.c.mf) {
                    this.f40645p = typedArray.getInteger(index, -1);
                } else if (index == h.c.kf) {
                    this.f40646q = typedArray.getInteger(index, 0);
                } else if (index == h.c.pf) {
                    this.f40647r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f40633d == -1) {
                this.f40631b = true;
            }
        }

        private void y(s sVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.ef);
            x(sVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f40637h;
        }

        public int B() {
            return this.f40632c;
        }

        public int C() {
            return this.f40630a;
        }

        public List<i> D() {
            return this.f40640k;
        }

        public int E() {
            return this.f40646q;
        }

        public List<a> F() {
            return this.f40642m;
        }

        public int G() {
            return this.f40645p;
        }

        public float H() {
            return this.f40638i;
        }

        public int I() {
            return this.f40633d;
        }

        public u J() {
            return this.f40641l;
        }

        public boolean K() {
            return !this.f40644o;
        }

        public boolean L(int i10) {
            return (i10 & this.f40647r) != 0;
        }

        public void M(int i10) {
            a aVar;
            ArrayList<a> arrayList = this.f40642m;
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    aVar = null;
                    break;
                }
                a aVar2 = arrayList.get(i11);
                i11++;
                aVar = aVar2;
                if (aVar.f40654b == i10) {
                    break;
                }
            }
            if (aVar != null) {
                this.f40642m.remove(aVar);
            }
        }

        public void N(int i10) {
            this.f40643n = i10;
        }

        public void O(int i10) {
            this.f40637h = Math.max(i10, 8);
        }

        public void P(boolean z10) {
            this.f40644o = !z10;
        }

        public void Q(int i10, String str, int i11) {
            this.f40634e = i10;
            this.f40635f = str;
            this.f40636g = i11;
        }

        public void R(int i10) {
            this.f40646q = i10;
        }

        public void S(t tVar) {
            this.f40641l = tVar == null ? null : new u(this.f40639j.f40600a, tVar);
        }

        public void T(int i10) {
            u uVarJ = J();
            if (uVarJ != null) {
                uVarJ.F(i10);
            }
        }

        public void U(int i10) {
            this.f40645p = i10;
        }

        public void V(float f10) {
            this.f40638i = f10;
        }

        public void W(int i10) {
            this.f40647r = i10;
        }

        public void t(i iVar) {
            this.f40640k.add(iVar);
        }

        public void u(int i10, int i11) {
            ArrayList<a> arrayList = this.f40642m;
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                a aVar = arrayList.get(i12);
                i12++;
                a aVar2 = aVar;
                if (aVar2.f40654b == i10) {
                    aVar2.f40655c = i11;
                    return;
                }
            }
            this.f40642m.add(new a(this, i10, i11));
        }

        public void v(Context context, XmlPullParser xmlPullParser) {
            this.f40642m.add(new a(context, this, xmlPullParser));
        }

        public String w(Context context) {
            String resourceEntryName = this.f40633d == -1 ? "null" : context.getResources().getResourceEntryName(this.f40633d);
            if (this.f40632c == -1) {
                return androidx.camera.core.k.a(resourceEntryName, " -> null");
            }
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(resourceEntryName, " -> ");
            sbA.append(context.getResources().getResourceEntryName(this.f40632c));
            return sbA.toString();
        }

        public int z() {
            return this.f40643n;
        }

        /* JADX INFO: compiled from: MotionScene.java */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f40648d = 1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f40649e = 17;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final int f40650f = 16;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f40651g = 256;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f40652h = 4096;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f40653a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f40654b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f40655c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f40654b = -1;
                this.f40655c = 17;
                this.f40653a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.Ud);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == h.c.Wd) {
                        this.f40654b = typedArrayObtainStyledAttributes.getResourceId(index, this.f40654b);
                    } else if (index == h.c.Vd) {
                        this.f40655c = typedArrayObtainStyledAttributes.getInt(index, this.f40655c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(MotionLayout motionLayout, int i10, b bVar) {
                int i11 = this.f40654b;
                View viewFindViewById = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i12 = bVar.f40633d;
                int i13 = bVar.f40632c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f40655c;
                boolean z10 = false;
                boolean z11 = ((i14 & 1) != 0 && i10 == i12) | ((i14 & 1) != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13);
                if ((i14 & 4096) != 0 && i10 == i13) {
                    z10 = true;
                }
                if (z11 || z10) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f40653a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i10 = bVar2.f40632c;
                int i11 = this.f40653a.f40633d;
                if (i11 == -1) {
                    return motionLayout.f40266p0 != i10;
                }
                int i12 = motionLayout.f40266p0;
                return i12 == i11 || i12 == i10;
            }

            public void c(MotionLayout motionLayout) {
                View viewFindViewById;
                int i10 = this.f40654b;
                if (i10 == -1 || (viewFindViewById = motionLayout.findViewById(i10)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f40653a.f40639j.f40600a;
                if (motionLayout.r1()) {
                    if (this.f40653a.f40633d == -1) {
                        int iX0 = motionLayout.X0();
                        if (iX0 == -1) {
                            motionLayout.c2(this.f40653a.f40632c);
                            return;
                        }
                        b bVar = new b(this.f40653a.f40639j, this.f40653a);
                        bVar.f40633d = iX0;
                        bVar.f40632c = this.f40653a.f40632c;
                        motionLayout.Q1(bVar);
                        motionLayout.Y1();
                        return;
                    }
                    b bVar2 = this.f40653a.f40639j.f40602c;
                    int i10 = this.f40655c;
                    boolean z10 = false;
                    boolean z11 = ((i10 & 1) == 0 && (i10 & 256) == 0) ? false : true;
                    boolean z12 = ((i10 & 16) == 0 && (i10 & 4096) == 0) ? false : true;
                    if (z11 && z12) {
                        b bVar3 = this.f40653a.f40639j.f40602c;
                        b bVar4 = this.f40653a;
                        if (bVar3 != bVar4) {
                            motionLayout.Q1(bVar4);
                        }
                        if (motionLayout.X0() != motionLayout.a1() && motionLayout.e1() <= 0.5f) {
                            z12 = false;
                            z10 = z11;
                        }
                    } else {
                        z10 = z11;
                    }
                    if (b(bVar2, motionLayout)) {
                        if (z10 && (this.f40655c & 1) != 0) {
                            motionLayout.Q1(this.f40653a);
                            motionLayout.Y1();
                            return;
                        }
                        if (z12 && (this.f40655c & 16) != 0) {
                            motionLayout.Q1(this.f40653a);
                            motionLayout.a2();
                        } else if (z10 && (this.f40655c & 256) != 0) {
                            motionLayout.Q1(this.f40653a);
                            motionLayout.J1(1.0f);
                        } else {
                            if (!z12 || (this.f40655c & 4096) == 0) {
                                return;
                            }
                            motionLayout.Q1(this.f40653a);
                            motionLayout.J1(0.0f);
                        }
                    }
                }
            }

            public a(b bVar, int i10, int i11) {
                this.f40653a = bVar;
                this.f40654b = i10;
                this.f40655c = i11;
            }
        }

        public b(int i10, s sVar, int i11, int i12) {
            this.f40630a = -1;
            this.f40631b = false;
            this.f40632c = -1;
            this.f40633d = -1;
            this.f40634e = 0;
            this.f40635f = null;
            this.f40636g = -1;
            this.f40637h = 400;
            this.f40638i = 0.0f;
            this.f40640k = new ArrayList<>();
            this.f40641l = null;
            this.f40642m = new ArrayList<>();
            this.f40643n = 0;
            this.f40644o = false;
            this.f40645p = -1;
            this.f40646q = 0;
            this.f40647r = 0;
            this.f40630a = i10;
            this.f40639j = sVar;
            this.f40633d = i11;
            this.f40632c = i12;
            this.f40637h = sVar.f40610k;
            this.f40646q = sVar.f40611l;
        }

        b(s sVar, Context context, XmlPullParser xmlPullParser) {
            this.f40630a = -1;
            this.f40631b = false;
            this.f40632c = -1;
            this.f40633d = -1;
            this.f40634e = 0;
            this.f40635f = null;
            this.f40636g = -1;
            this.f40637h = 400;
            this.f40638i = 0.0f;
            this.f40640k = new ArrayList<>();
            this.f40641l = null;
            this.f40642m = new ArrayList<>();
            this.f40643n = 0;
            this.f40644o = false;
            this.f40645p = -1;
            this.f40646q = 0;
            this.f40647r = 0;
            this.f40637h = sVar.f40610k;
            this.f40646q = sVar.f40611l;
            this.f40639j = sVar;
            y(sVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }

    s(Context context, MotionLayout motionLayout, int i10) {
        this.f40600a = motionLayout;
        this.f40617r = new z(motionLayout);
        W(context, i10);
        this.f40607h.put(h.b.f41574u0, new androidx.constraintlayout.widget.e());
        this.f40608i.put("motion_base", Integer.valueOf(h.b.f41574u0));
    }
}