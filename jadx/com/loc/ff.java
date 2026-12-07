package com.loc;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HistoryLocationRecorder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ff {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f92308b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f92310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f92311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f92312f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<fe> f92307a = new LinkedList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92309c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f92313g = new Runnable() { // from class: com.loc.ff.1
        @Override // java.lang.Runnable
        public final void run() {
            if (ff.this.f92309c) {
                return;
            }
            if (ff.this.f92312f) {
                ff.this.b();
                ff.d(ff.this);
            }
            if (ff.this.f92310d != null) {
                ff.this.f92310d.postDelayed(ff.this.f92313g, 60000L);
            }
        }
    };

    public ff(Context context, Handler handler) {
        this.f92311e = null;
        this.f92310d = handler;
        String path = context.getFilesDir().getPath();
        if (this.f92311e == null) {
            this.f92311e = gd.l(context);
        }
        try {
            this.f92308b = new File(path, "hisloc");
        } catch (Throwable th) {
            el.a(th);
        }
        a();
        Handler handler2 = this.f92310d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.f92313g);
            this.f92310d.postDelayed(this.f92313g, 60000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<fe> it = this.f92307a.iterator();
        while (it.hasNext()) {
            try {
                sb2.append(q.b(fk.a(it.next().a().getBytes("UTF-8"), this.f92311e)) + "\n");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gd.a(this.f92308b, string);
    }

    static /* synthetic */ boolean d(ff ffVar) {
        ffVar.f92312f = false;
        return false;
    }

    public final List<fe> a(ArrayList<fc> arrayList, ArrayList<ei> arrayList2) {
        if (!b(arrayList, arrayList2)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        int i10 = 0;
        for (fe feVar : this.f92307a) {
            if (jCurrentTimeMillis - feVar.f92302d < 21600000000L) {
                arrayList3.add(feVar);
                i10++;
            }
            if (i10 == 10) {
                break;
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fe feVar) {
        if (this.f92307a.size() > 0) {
            int i10 = feVar.f92299a;
            if (i10 == 6 || i10 == 5) {
                fe last = this.f92307a.getLast();
                if (last.f92301c == feVar.f92301c && last.f92300b == feVar.f92300b && last.f92303e == feVar.f92303e) {
                    return;
                }
                if (this.f92307a.size() >= 10) {
                    this.f92307a.removeFirst();
                }
            } else if (this.f92307a.contains(feVar)) {
                return;
            } else {
                if (this.f92307a.size() >= 10) {
                }
            }
            this.f92307a.add(feVar);
            this.f92312f = true;
        }
    }

    private void a() {
        LinkedList<fe> linkedList = this.f92307a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator<String> it = gd.a(this.f92308b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(fk.b(q.b(it.next()), this.f92311e), "UTF-8");
                    fe feVar = new fe();
                    feVar.a(new JSONObject(str));
                    this.f92307a.add(feVar);
                } catch (UnsupportedEncodingException | JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public final void b(fe feVar) {
        a(feVar, 12);
    }

    public final void a(fe feVar) {
        a(feVar, 1);
    }

    private void a(fe feVar, int i10) {
        if (feVar == null) {
            return;
        }
        fe feVar2 = null;
        int i11 = 0;
        fe feVar3 = null;
        for (fe feVar4 : this.f92307a) {
            if (feVar4.f92299a == i10) {
                if (feVar3 == null) {
                    feVar3 = feVar4;
                }
                i11++;
                feVar2 = feVar4;
            }
        }
        if (feVar2 == null || feVar.f92302d - feVar2.f92302d >= 20000 || gd.a(new double[]{feVar.f92300b, feVar.f92301c, feVar2.f92300b, feVar2.f92301c}) >= 20.0f) {
            if (i11 >= 5) {
                this.f92307a.remove(feVar3);
            }
            if (this.f92307a.size() >= 10) {
                this.f92307a.removeFirst();
            }
            this.f92307a.add(feVar);
            this.f92312f = true;
        }
    }

    private static boolean b(ArrayList<fc> arrayList, ArrayList<ei> arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    public final void a(boolean z10) {
        if (!z10) {
            this.f92313g.run();
        }
        Handler handler = this.f92310d;
        if (handler != null) {
            handler.removeCallbacks(this.f92313g);
        }
        this.f92309c = true;
    }
}