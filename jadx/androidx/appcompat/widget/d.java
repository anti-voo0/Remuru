package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: ActivityChooserModel.java */
/* JADX INFO: loaded from: classes.dex */
class d extends DataSetObservable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final boolean f2699n = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f2707v = 50;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f2708w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f2709x = 1.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f2711z = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Context f2715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f2716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f2717f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f2724m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f2701p = "historical-records";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f2702q = "historical-record";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f2703r = "activity";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f2704s = "time";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f2705t = "weight";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f2706u = "activity_choser_model_history.xml";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f2710y = ".xml";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f2700o = "d";
    private static final Object A = new Object();
    private static final Map<String, d> B = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2712a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f2713b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f2714c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f2718g = new C0010d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2719h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2720i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2721j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2722k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2723l = false;

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    public interface a {
        void a(d dVar);
    }

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResolveInfo f2725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2726b;

        public b(ResolveInfo resolveInfo) {
            this.f2725a = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Float.floatToIntBits(bVar.f2726b) - Float.floatToIntBits(this.f2726b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && Float.floatToIntBits(this.f2726b) == Float.floatToIntBits(((b) obj).f2726b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f2726b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f2725a.toString() + "; weight:" + new BigDecimal(this.f2726b) + "]";
        }
    }

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    public interface c {
        void a(Intent intent, List<b> list, List<e> list2);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityChooserModel.java */
    private static final class C0010d implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final float f2727b = 0.95f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<ComponentName, b> f2728a = new HashMap();

        C0010d() {
        }

        @Override // androidx.appcompat.widget.d.c
        public void a(Intent intent, List<b> list, List<e> list2) {
            Map<ComponentName, b> map = this.f2728a;
            map.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = list.get(i10);
                bVar.f2726b = 0.0f;
                ActivityInfo activityInfo = bVar.f2725a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), bVar);
            }
            float f10 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                b bVar2 = map.get(eVar.f2729a);
                if (bVar2 != null) {
                    bVar2.f2726b = (eVar.f2731c * f10) + bVar2.f2726b;
                    f10 *= f2727b;
                }
            }
            Collections.sort(list);
        }
    }

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f2729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f2731c;

        public e(String str, long j10, float f10) {
            this(ComponentName.unflattenFromString(str), j10, f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.f2729a;
            if (componentName == null) {
                if (eVar.f2729a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f2729a)) {
                return false;
            }
            return this.f2730b == eVar.f2730b && Float.floatToIntBits(this.f2731c) == Float.floatToIntBits(eVar.f2731c);
        }

        public int hashCode() {
            ComponentName componentName = this.f2729a;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j10 = this.f2730b;
            return Float.floatToIntBits(this.f2731c) + ((((iHashCode + 31) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31);
        }

        public String toString() {
            return "[; activity:" + this.f2729a + "; time:" + this.f2730b + "; weight:" + new BigDecimal(this.f2731c) + "]";
        }

        public e(ComponentName componentName, long j10, float f10) {
            this.f2729a = componentName;
            this.f2730b = j10;
            this.f2731c = f10;
        }
    }

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    public interface f {
        boolean a(d dVar, Intent intent);
    }

    /* JADX INFO: compiled from: ActivityChooserModel.java */
    private final class g extends AsyncTask<Object, Void, Void> {
        g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void a(Object... objArr) {
            List list = (List) objArr[0];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = d.this.f2715d.openFileOutput((String) objArr[1], 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "historical-records");
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            e eVar = (e) list.remove(0);
                            xmlSerializerNewSerializer.startTag(null, "historical-record");
                            xmlSerializerNewSerializer.attribute(null, "activity", eVar.f2729a.flattenToString());
                            xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(eVar.f2730b));
                            xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(eVar.f2731c));
                            xmlSerializerNewSerializer.endTag(null, "historical-record");
                        }
                        xmlSerializerNewSerializer.endTag(null, "historical-records");
                        xmlSerializerNewSerializer.endDocument();
                        d.this.f2720i = true;
                    } catch (IOException unused) {
                        String str = d.f2700o;
                        String str2 = d.this.f2716e;
                        d.this.f2720i = true;
                        if (fileOutputStreamOpenFileOutput != null) {
                        }
                    } catch (IllegalArgumentException unused2) {
                        String str3 = d.f2700o;
                        String str4 = d.this.f2716e;
                        d.this.f2720i = true;
                        if (fileOutputStreamOpenFileOutput != null) {
                        }
                    } catch (IllegalStateException unused3) {
                        String str5 = d.f2700o;
                        String str6 = d.this.f2716e;
                        d.this.f2720i = true;
                        if (fileOutputStreamOpenFileOutput != null) {
                        }
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    d.this.f2720i = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused6) {
                String str7 = d.f2700o;
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Object[] objArr) {
            a(objArr);
            return null;
        }
    }

    private d(Context context, String str) {
        this.f2715d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f2716e = str;
        } else {
            this.f2716e = str.concat(".xml");
        }
    }

    private boolean a(e eVar) {
        boolean zAdd = this.f2714c.add(eVar);
        if (zAdd) {
            this.f2722k = true;
            n();
            m();
            v();
            notifyChanged();
        }
        return zAdd;
    }

    private void c() {
        boolean zL = l() | o();
        n();
        if (zL) {
            v();
            notifyChanged();
        }
    }

    public static d d(Context context, String str) {
        d dVar;
        synchronized (A) {
            try {
                Map<String, d> map = B;
                dVar = map.get(str);
                if (dVar == null) {
                    dVar = new d(context, str);
                    map.put(str, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    private boolean l() {
        if (!this.f2723l || this.f2717f == null) {
            return false;
        }
        this.f2723l = false;
        this.f2713b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f2715d.getPackageManager().queryIntentActivities(this.f2717f, 0);
        int size = listQueryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f2713b.add(new b(listQueryIntentActivities.get(i10)));
        }
        return true;
    }

    private void m() {
        if (!this.f2721j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f2722k) {
            this.f2722k = false;
            if (TextUtils.isEmpty(this.f2716e)) {
                return;
            }
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f2714c), this.f2716e);
        }
    }

    private void n() {
        int size = this.f2714c.size() - this.f2719h;
        if (size <= 0) {
            return;
        }
        this.f2722k = true;
        for (int i10 = 0; i10 < size; i10++) {
            this.f2714c.remove(0);
        }
    }

    private boolean o() throws IOException {
        if (!this.f2720i || !this.f2722k || TextUtils.isEmpty(this.f2716e)) {
            return false;
        }
        this.f2720i = false;
        this.f2721j = true;
        p();
        return true;
    }

    private void p() throws IOException {
        try {
            FileInputStream fileInputStreamOpenFileInput = this.f2715d.openFileInput(this.f2716e);
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                }
                if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                    throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                }
                List<e> list = this.f2714c;
                list.clear();
                while (true) {
                    int next2 = xmlPullParserNewPullParser.next();
                    if (next2 == 1) {
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                            return;
                        }
                        return;
                    } else if (next2 != 3 && next2 != 4) {
                        if (!"historical-record".equals(xmlPullParserNewPullParser.getName())) {
                            throw new XmlPullParserException("Share records file not well-formed.");
                        }
                        list.add(new e(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                    }
                }
            } catch (IOException unused) {
                if (fileInputStreamOpenFileInput == null) {
                    return;
                }
                fileInputStreamOpenFileInput.close();
            } catch (XmlPullParserException unused2) {
                if (fileInputStreamOpenFileInput == null) {
                    return;
                }
                fileInputStreamOpenFileInput.close();
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException | IOException unused4) {
        }
    }

    private boolean v() {
        if (this.f2718g == null || this.f2717f == null || this.f2713b.isEmpty() || this.f2714c.isEmpty()) {
            return false;
        }
        this.f2718g.a(this.f2717f, this.f2713b, Collections.unmodifiableList(this.f2714c));
        return true;
    }

    public Intent b(int i10) {
        synchronized (this.f2712a) {
            try {
                if (this.f2717f == null) {
                    return null;
                }
                c();
                ActivityInfo activityInfo = this.f2713b.get(i10).f2725a.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f2717f);
                intent.setComponent(componentName);
                if (this.f2724m != null) {
                    this.f2724m.a(this, new Intent(intent));
                }
                a(new e(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo e(int i10) {
        ResolveInfo resolveInfo;
        synchronized (this.f2712a) {
            c();
            resolveInfo = this.f2713b.get(i10).f2725a;
        }
        return resolveInfo;
    }

    public int f() {
        int size;
        synchronized (this.f2712a) {
            c();
            size = this.f2713b.size();
        }
        return size;
    }

    public int g(ResolveInfo resolveInfo) {
        synchronized (this.f2712a) {
            try {
                c();
                List<b> list = this.f2713b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (list.get(i10).f2725a == resolveInfo) {
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo h() {
        synchronized (this.f2712a) {
            try {
                c();
                if (this.f2713b.isEmpty()) {
                    return null;
                }
                return this.f2713b.get(0).f2725a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i() {
        int i10;
        synchronized (this.f2712a) {
            i10 = this.f2719h;
        }
        return i10;
    }

    public int j() {
        int size;
        synchronized (this.f2712a) {
            c();
            size = this.f2714c.size();
        }
        return size;
    }

    public Intent k() {
        Intent intent;
        synchronized (this.f2712a) {
            intent = this.f2717f;
        }
        return intent;
    }

    public void q(c cVar) {
        synchronized (this.f2712a) {
            try {
                if (this.f2718g == cVar) {
                    return;
                }
                this.f2718g = cVar;
                if (v()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i10) {
        synchronized (this.f2712a) {
            try {
                c();
                b bVar = this.f2713b.get(i10);
                b bVar2 = this.f2713b.get(0);
                float f10 = bVar2 != null ? (bVar2.f2726b - bVar.f2726b) + 5.0f : 1.0f;
                ActivityInfo activityInfo = bVar.f2725a.activityInfo;
                a(new e(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(int i10) {
        synchronized (this.f2712a) {
            try {
                if (this.f2719h == i10) {
                    return;
                }
                this.f2719h = i10;
                n();
                if (v()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(Intent intent) {
        synchronized (this.f2712a) {
            try {
                if (this.f2717f == intent) {
                    return;
                }
                this.f2717f = intent;
                this.f2723l = true;
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(f fVar) {
        synchronized (this.f2712a) {
            this.f2724m = fVar;
        }
    }
}