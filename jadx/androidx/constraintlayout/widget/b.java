package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.h;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayoutStates.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f41046h = "ConstraintLayoutStates";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f41047i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f41048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f41049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f41050c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f41051d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f41052e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<e> f41053f = new SparseArray<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f41054g = null;

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0323b> f41056b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f41057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e f41058d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f41057c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.xe);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.ye) {
                    this.f41055a = typedArrayObtainStyledAttributes.getResourceId(index, this.f41055a);
                } else if (index == h.c.ze) {
                    this.f41057c = typedArrayObtainStyledAttributes.getResourceId(index, this.f41057c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f41057c);
                    context.getResources().getResourceName(this.f41057c);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f41058d = eVar;
                        eVar.G(context, this.f41057c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(C0323b c0323b) {
            this.f41056b.add(c0323b);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f41056b.size(); i10++) {
                if (this.f41056b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class C0323b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f41060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f41061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f41062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f41063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f41064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        e f41065g;

        C0323b(Context context, XmlPullParser xmlPullParser) {
            this.f41060b = Float.NaN;
            this.f41061c = Float.NaN;
            this.f41062d = Float.NaN;
            this.f41063e = Float.NaN;
            this.f41064f = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.qf);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.rf) {
                    this.f41064f = typedArrayObtainStyledAttributes.getResourceId(index, this.f41064f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f41064f);
                    context.getResources().getResourceName(this.f41064f);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f41065g = eVar;
                        eVar.G(context, this.f41064f);
                    }
                } else if (index == h.c.sf) {
                    this.f41063e = typedArrayObtainStyledAttributes.getDimension(index, this.f41063e);
                } else if (index == h.c.tf) {
                    this.f41061c = typedArrayObtainStyledAttributes.getDimension(index, this.f41061c);
                } else if (index == h.c.uf) {
                    this.f41062d = typedArrayObtainStyledAttributes.getDimension(index, this.f41062d);
                } else if (index == h.c.vf) {
                    this.f41060b = typedArrayObtainStyledAttributes.getDimension(index, this.f41060b);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f41060b) && f10 < this.f41060b) {
                return false;
            }
            if (!Float.isNaN(this.f41061c) && f11 < this.f41061c) {
                return false;
            }
            if (Float.isNaN(this.f41062d) || f10 <= this.f41062d) {
                return Float.isNaN(this.f41063e) || f11 <= this.f41063e;
            }
            return false;
        }
    }

    b(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f41048a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            b10 = !name.equals("ConstraintSet") ? (byte) -1 : (byte) 4;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b10 = 0;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b10 == 2) {
                        a aVar2 = new a(context, xml);
                        this.f41052e.put(aVar2.f41055a, aVar2);
                        aVar = aVar2;
                    } else if (b10 == 3) {
                        C0323b c0323b = new C0323b(context, xml);
                        if (aVar != null) {
                            aVar.a(c0323b);
                        }
                    } else if (b10 == 4) {
                        c(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    private void c(Context context, XmlPullParser xmlPullParser) {
        e eVar = new e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                eVar.z0(context, xmlPullParser);
                this.f41053f.put(identifier, eVar);
                return;
            }
        }
    }

    public boolean b(int i10, float f10, float f11) {
        int i11 = this.f41050c;
        if (i11 != i10) {
            return true;
        }
        a aVarValueAt = i10 == -1 ? this.f41052e.valueAt(0) : this.f41052e.get(i11);
        int i12 = this.f41051d;
        return (i12 == -1 || !aVarValueAt.f41056b.get(i12).a(f10, f11)) && this.f41051d != aVarValueAt.b(f10, f11);
    }

    public void d(g gVar) {
        this.f41054g = gVar;
    }

    public void e(int i10, float f10, float f11) {
        int iB;
        int i11 = this.f41050c;
        if (i11 != i10) {
            this.f41050c = i10;
            a aVar = this.f41052e.get(i10);
            int iB2 = aVar.b(f10, f11);
            e eVar = iB2 == -1 ? aVar.f41058d : aVar.f41056b.get(iB2).f41065g;
            if (iB2 != -1) {
                int i12 = aVar.f41056b.get(iB2).f41064f;
            }
            if (eVar == null) {
                return;
            }
            this.f41051d = iB2;
            eVar.r(this.f41048a);
            return;
        }
        a aVarValueAt = i10 == -1 ? this.f41052e.valueAt(0) : this.f41052e.get(i11);
        int i13 = this.f41051d;
        if ((i13 == -1 || !aVarValueAt.f41056b.get(i13).a(f10, f11)) && this.f41051d != (iB = aVarValueAt.b(f10, f11))) {
            e eVar2 = iB == -1 ? this.f41049b : aVarValueAt.f41056b.get(iB).f41065g;
            if (iB != -1) {
                int i14 = aVarValueAt.f41056b.get(iB).f41064f;
            }
            if (eVar2 == null) {
                return;
            }
            this.f41051d = iB;
            eVar2.r(this.f41048a);
        }
    }
}