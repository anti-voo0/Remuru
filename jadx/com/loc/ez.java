package com.loc;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AgeEstimator.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ez<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f92216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f92217b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f92220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f92221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f92222g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92218c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, a> f92219d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f92223h = new Runnable() { // from class: com.loc.ez.2
        @Override // java.lang.Runnable
        public final void run() {
            if (ez.this.f92218c) {
                if (ez.this.f92222g) {
                    ez.this.e();
                    ez.e(ez.this);
                }
                if (ez.this.f92220e != null) {
                    ez.this.f92220e.postDelayed(ez.this.f92223h, 60000L);
                }
            }
        }
    };

    /* JADX INFO: compiled from: AgeEstimator.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f92227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f92228c;

        public a(int i10, long j10, long j11) {
            this.f92226a = i10;
            this.f92227b = j10;
            this.f92228c = j11;
        }
    }

    public ez(Context context, String str, Handler handler) {
        this.f92221f = null;
        if (context == null) {
            return;
        }
        this.f92220e = handler;
        this.f92216a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f92221f = gd.l(context);
        try {
            this.f92217b = new File(context.getFilesDir().getPath(), this.f92216a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d();
    }

    public static int a(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    private void b(T t10, long j10) {
        if (t10 == null || d(t10) < 0) {
            return;
        }
        String strB = b(t10);
        a aVar = this.f92219d.get(strB);
        if (aVar == null) {
            a(t10, j10);
            this.f92219d.put(strB, new a(c(t10), d(t10), j10));
            this.f92222g = true;
            return;
        }
        aVar.f92228c = j10;
        if (aVar.f92226a == c(t10)) {
            a(t10, aVar.f92227b);
            return;
        }
        a(t10, j10);
        aVar.f92226a = c(t10);
        aVar.f92227b = d(t10);
        this.f92222g = true;
    }

    private void d() {
        try {
            Iterator<String> it = gd.a(this.f92217b).iterator();
            while (it.hasNext()) {
                try {
                    String[] strArrSplit = new String(fk.b(q.b(it.next()), this.f92221f), "UTF-8").split(",");
                    this.f92219d.put(strArrSplit[0], new a(Integer.parseInt(strArrSplit[1]), Long.parseLong(strArrSplit[2]), strArrSplit.length >= 4 ? Long.parseLong(strArrSplit[3]) : gd.b()));
                } catch (Throwable th) {
                    if (this.f92217b.exists()) {
                        this.f92217b.delete();
                    }
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    abstract void a(T t10, long j10);

    abstract long b();

    public abstract String b(T t10);

    abstract int c(T t10);

    abstract long c();

    abstract long d(T t10);

    public final long e(T t10) {
        return (gd.b() - d(t10)) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (c() > 0) {
            this.f92219d.size();
            if (b() > 0) {
                long jB = gd.b();
                Iterator<Map.Entry<String, a>> it = this.f92219d.entrySet().iterator();
                while (it.hasNext()) {
                    if (jB - this.f92219d.get(it.next().getKey()).f92228c > b()) {
                        it.remove();
                    }
                }
            }
            if (this.f92219d.size() > c()) {
                ArrayList arrayList = new ArrayList(this.f92219d.keySet());
                Collections.sort(arrayList, new Comparator<String>() { // from class: com.loc.ez.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(String str, String str2) {
                        return ez.a(((a) ez.this.f92219d.get(str2)).f92228c, ((a) ez.this.f92219d.get(str)).f92228c);
                    }
                });
                for (int iC = (int) c(); iC < arrayList.size(); iC++) {
                    this.f92219d.remove(arrayList.get(iC));
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, a> entry : this.f92219d.entrySet()) {
            try {
                sb2.append(q.b(fk.a((entry.getKey() + "," + entry.getValue().f92226a + "," + entry.getValue().f92227b + "," + entry.getValue().f92228c).getBytes("UTF-8"), this.f92221f)) + "\n");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gd.a(this.f92217b, string);
    }

    static /* synthetic */ boolean e(ez ezVar) {
        ezVar.f92222g = false;
        return false;
    }

    public final void a() {
        Handler handler;
        if (!this.f92218c && (handler = this.f92220e) != null) {
            handler.removeCallbacks(this.f92223h);
            this.f92220e.postDelayed(this.f92223h, 60000L);
        }
        this.f92218c = true;
    }

    public final void a(T t10) {
        b(t10, gd.b());
    }

    public final void a(List<T> list) {
        long jB = gd.b();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            b(it.next(), jB);
        }
        if (this.f92219d.size() >= list.size()) {
            this.f92222g = true;
        }
        if (this.f92219d.size() > 16384 || c() <= 0) {
            this.f92219d.clear();
            for (T t10 : list) {
                this.f92219d.put(b(t10), new a(c(t10), d(t10), jB));
            }
        }
    }

    public final void a(boolean z10) {
        Handler handler = this.f92220e;
        if (handler != null) {
            handler.removeCallbacks(this.f92223h);
        }
        if (!z10) {
            this.f92223h.run();
        }
        this.f92218c = false;
    }
}