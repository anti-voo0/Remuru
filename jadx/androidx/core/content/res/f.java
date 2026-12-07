package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k1.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FontResourcesParserCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f42825a = 400;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f42826b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f42827c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f42828d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f42829e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f42830f = 500;

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    @x0(21)
    static class a {
        private a() {
        }

        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public interface b {
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e[] f42831a;

        public d(e[] eVarArr) {
            this.f42831a = eVarArr;
        }

        public e[] a() {
            return this.f42831a;
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f42832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f42833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f42834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f42835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f42836e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f42837f;

        public e(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f42832a = str;
            this.f42833b = i10;
            this.f42834c = z10;
            this.f42835d = str2;
            this.f42836e = i11;
            this.f42837f = i12;
        }

        public String a() {
            return this.f42832a;
        }

        public int b() {
            return this.f42837f;
        }

        public int c() {
            return this.f42836e;
        }

        public String d() {
            return this.f42835d;
        }

        public int e() {
            return this.f42833b;
        }

        public boolean f() {
            return this.f42834c;
        }
    }

    private f() {
    }

    private static int a(TypedArray typedArray, int i10) {
        return typedArray.getType(i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, @androidx.annotation.e int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.j.f104339j);
        String string = typedArrayObtainAttributes.getString(a.j.f104340k);
        String string2 = typedArrayObtainAttributes.getString(a.j.f104345p);
        String string3 = typedArrayObtainAttributes.getString(a.j.f104346q);
        String string4 = typedArrayObtainAttributes.getString(a.j.f104342m);
        int resourceId = typedArrayObtainAttributes.getResourceId(a.j.f104341l, 0);
        int integer = typedArrayObtainAttributes.getInteger(a.j.f104343n, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(a.j.f104344o, 500);
        String string5 = typedArrayObtainAttributes.getString(a.j.f104347r);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List<List<byte[]>> listC = c(resources, resourceId);
            return new C0338f(new androidx.core.provider.f(string, string2, string3, listC), string4 != null ? new androidx.core.provider.f(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new d((e[]) arrayList.toArray(new e[0]));
    }

    private static e f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.j.f104348s);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(a.j.B) ? a.j.B : a.j.f104350u, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(a.j.f104355z) ? a.j.f104355z : a.j.f104351v, 0);
        int i11 = typedArrayObtainAttributes.hasValue(a.j.C) ? a.j.C : a.j.f104352w;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(a.j.A) ? a.j.A : a.j.f104353x);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(a.j.f104354y) ? a.j.f104354y : a.j.f104349t;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new e(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: androidx.core.content.res.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class C0338f implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.core.provider.f f42838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.provider.f f42839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f42840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f42841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f42842e;

        @c1({c1.a.LIBRARY})
        public C0338f(androidx.core.provider.f fVar, androidx.core.provider.f fVar2, int i10, int i11, String str) {
            this.f42838a = fVar;
            this.f42839b = fVar2;
            this.f42841d = i10;
            this.f42840c = i11;
            this.f42842e = str;
        }

        public androidx.core.provider.f a() {
            return this.f42839b;
        }

        public int b() {
            return this.f42841d;
        }

        public androidx.core.provider.f c() {
            return this.f42838a;
        }

        @c1({c1.a.LIBRARY})
        public String d() {
            return this.f42842e;
        }

        public int e() {
            return this.f42840c;
        }

        public C0338f(androidx.core.provider.f fVar, int i10, int i11) {
            this(fVar, null, i10, i11, null);
        }
    }
}