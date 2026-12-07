package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.h;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateSet.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f41976f = "ConstraintLayoutStates";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f41977g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f41978a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f41979b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f41980c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f41981d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f41982e = null;

    /* JADX INFO: compiled from: StateSet.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f41984b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f41985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f41986d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f41985c = -1;
            this.f41986d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.xe);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.ye) {
                    this.f41983a = typedArrayObtainStyledAttributes.getResourceId(index, this.f41983a);
                } else if (index == h.c.ze) {
                    this.f41985c = typedArrayObtainStyledAttributes.getResourceId(index, this.f41985c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f41985c);
                    context.getResources().getResourceName(this.f41985c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f41986d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f41984b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f41984b.size(); i10++) {
                if (this.f41984b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: StateSet.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f41988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f41989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f41990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f41991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f41992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f41993g;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f41988b = Float.NaN;
            this.f41989c = Float.NaN;
            this.f41990d = Float.NaN;
            this.f41991e = Float.NaN;
            this.f41992f = -1;
            this.f41993g = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.qf);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.rf) {
                    this.f41992f = typedArrayObtainStyledAttributes.getResourceId(index, this.f41992f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f41992f);
                    context.getResources().getResourceName(this.f41992f);
                    if ("layout".equals(resourceTypeName)) {
                        this.f41993g = true;
                    }
                } else if (index == h.c.sf) {
                    this.f41991e = typedArrayObtainStyledAttributes.getDimension(index, this.f41991e);
                } else if (index == h.c.tf) {
                    this.f41989c = typedArrayObtainStyledAttributes.getDimension(index, this.f41989c);
                } else if (index == h.c.uf) {
                    this.f41990d = typedArrayObtainStyledAttributes.getDimension(index, this.f41990d);
                } else if (index == h.c.vf) {
                    this.f41988b = typedArrayObtainStyledAttributes.getDimension(index, this.f41988b);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f41988b) && f10 < this.f41988b) {
                return false;
            }
            if (!Float.isNaN(this.f41989c) && f11 < this.f41989c) {
                return false;
            }
            if (Float.isNaN(this.f41990d) || f10 <= this.f41990d) {
                return Float.isNaN(this.f41991e) || f11 <= this.f41991e;
            }
            return false;
        }
    }

    public j(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.Ae);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.c.Be) {
                this.f41978a = typedArrayObtainStyledAttributes.getResourceId(index, this.f41978a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            b10 = name.equals("State") ? (byte) 2 : (byte) -1;
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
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
                        aVar = new a(context, xmlPullParser);
                        this.f41981d.put(aVar.f41983a, aVar);
                    } else if (b10 == 3) {
                        b bVar = new b(context, xmlPullParser);
                        if (aVar != null) {
                            aVar.a(bVar);
                        }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public int a(int i10, int i11, float f10, float f11) {
        a aVar = this.f41981d.get(i11);
        if (aVar == null) {
            return i11;
        }
        int i12 = 0;
        if (f10 != -1.0f && f11 != -1.0f) {
            ArrayList<b> arrayList = aVar.f41984b;
            int size = arrayList.size();
            b bVar = null;
            while (i12 < size) {
                b bVar2 = arrayList.get(i12);
                i12++;
                b bVar3 = bVar2;
                if (bVar3.a(f10, f11)) {
                    if (i10 != bVar3.f41992f) {
                        bVar = bVar3;
                    }
                }
            }
            return bVar != null ? bVar.f41992f : aVar.f41985c;
        }
        if (aVar.f41985c != i10) {
            ArrayList<b> arrayList2 = aVar.f41984b;
            int size2 = arrayList2.size();
            while (i12 < size2) {
                b bVar4 = arrayList2.get(i12);
                i12++;
                if (i10 == bVar4.f41992f) {
                }
            }
            return aVar.f41985c;
        }
        return i10;
    }

    public boolean c(int i10, float f10, float f11) {
        int i11 = this.f41979b;
        if (i11 != i10) {
            return true;
        }
        a aVarValueAt = i10 == -1 ? this.f41981d.valueAt(0) : this.f41981d.get(i11);
        int i12 = this.f41980c;
        return (i12 == -1 || !aVarValueAt.f41984b.get(i12).a(f10, f11)) && this.f41980c != aVarValueAt.b(f10, f11);
    }

    public void d(g gVar) {
        this.f41982e = gVar;
    }

    public int e(int i10, int i11, int i12) {
        return f(-1, i10, i11, i12);
    }

    public int f(int i10, int i11, float f10, float f11) {
        int iB;
        if (i10 == i11) {
            a aVarValueAt = i11 == -1 ? this.f41981d.valueAt(0) : this.f41981d.get(this.f41979b);
            if (aVarValueAt == null) {
                return -1;
            }
            return ((this.f41980c == -1 || !aVarValueAt.f41984b.get(i10).a(f10, f11)) && i10 != (iB = aVarValueAt.b(f10, f11))) ? iB == -1 ? aVarValueAt.f41985c : aVarValueAt.f41984b.get(iB).f41992f : i10;
        }
        a aVar = this.f41981d.get(i11);
        if (aVar == null) {
            return -1;
        }
        int iB2 = aVar.b(f10, f11);
        return iB2 == -1 ? aVar.f41985c : aVar.f41984b.get(iB2).f41992f;
    }
}