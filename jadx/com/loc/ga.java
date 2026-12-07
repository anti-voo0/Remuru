package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportRecorder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ga {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ga f92506f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f92507i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f92511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f92512e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f92513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f92514h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedHashMap<String, Long> f92510c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f92508a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f92509b = null;

    private ga(Context context) {
        this.f92512e = null;
        Context applicationContext = context.getApplicationContext();
        this.f92513g = applicationContext;
        String path = applicationContext.getFilesDir().getPath();
        if (this.f92512e == null) {
            this.f92512e = gd.l(this.f92513g);
        }
        try {
            this.f92511d = new File(path, "reportRecorder");
        } catch (Throwable th) {
            el.a(th);
        }
        c();
    }

    public static synchronized ga a(Context context) {
        try {
            if (f92506f == null) {
                f92506f = new ga(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f92506f;
    }

    private synchronized void c() {
        LinkedHashMap<String, Long> linkedHashMap = this.f92510c;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            try {
                this.f92508a = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Iterator<String> it = gd.a(this.f92511d).iterator();
                while (it.hasNext()) {
                    try {
                        String[] strArrSplit = new String(fk.b(q.b(it.next()), this.f92512e), "UTF-8").split(",");
                        if (strArrSplit != null && strArrSplit.length > 1) {
                            this.f92510c.put(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
                        }
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void d() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, Long> entry : this.f92510c.entrySet()) {
                try {
                    sb2.append(q.b(fk.a((entry.getKey() + "," + entry.getValue()).getBytes("UTF-8"), this.f92512e)) + "\n");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            }
            String string = sb2.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            gd.a(this.f92511d, string);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final synchronized void b() {
        try {
            if (b(this.f92513g)) {
                for (Map.Entry<String, Long> entry : this.f92510c.entrySet()) {
                    try {
                        if (!this.f92508a.equals(entry.getKey())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("param_long_first", entry.getKey());
                            jSONObject.put("param_long_second", entry.getValue());
                            gb.a(this.f92513g, "O023", jSONObject);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private boolean b(Context context) {
        if (this.f92509b == null) {
            this.f92509b = gc.a(context, "pref", "lastavedate", "0");
        }
        if (this.f92509b.equals(this.f92508a)) {
            return false;
        }
        SharedPreferences.Editor editorA = gc.a(context, "pref");
        gc.a(editorA, "lastavedate", this.f92508a);
        gc.a(editorA);
        this.f92509b = this.f92508a;
        return true;
    }

    public final synchronized void a() {
        if (this.f92514h) {
            d();
            this.f92514h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:26:0x006a, B:27:0x0078, B:31:0x0080, B:33:0x0087, B:36:0x008f, B:38:0x009b, B:40:0x00c5, B:42:0x00cd, B:44:0x00d4, B:45:0x00d7, B:39:0x00b8, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:58:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(AMapLocation aMapLocation) {
        try {
            if (this.f92510c.containsKey(this.f92508a) || this.f92510c.size() < 8) {
                if (this.f92510c.containsKey(this.f92508a) && this.f92510c.size() >= 9) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, Long>> it = this.f92510c.entrySet().iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(it.next().getKey());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (arrayList.size() == this.f92510c.size() - 7) {
                            break;
                        }
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        this.f92510c.remove((String) obj);
                    }
                }
            }
            if (aMapLocation.getErrorCode() != 0) {
                return;
            }
            if (aMapLocation.getLocationType() != 6 && aMapLocation.getLocationType() != 5) {
                if (this.f92510c.containsKey(this.f92508a)) {
                    long jLongValue = this.f92510c.get(this.f92508a).longValue() + 1;
                    f92507i = jLongValue;
                    this.f92510c.put(this.f92508a, Long.valueOf(jLongValue));
                } else {
                    this.f92510c.put(this.f92508a, 1L);
                    f92507i = 1L;
                }
                long j10 = f92507i;
                if (j10 != 0 && j10 % 100 == 0) {
                    a();
                }
                this.f92514h = true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}