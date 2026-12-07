package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LocalBroadcastManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f47115g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f47116h = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static a f47118j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f47119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<c>> f47120b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<c>> f47121c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<b> f47122d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f47123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47114f = "LocalBroadcastManager";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f47117i = new Object();

    /* JADX INFO: renamed from: androidx.localbroadcastmanager.content.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalBroadcastManager.java */
    class HandlerC0423a extends Handler {
        HandlerC0423a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    /* JADX INFO: compiled from: LocalBroadcastManager.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f47125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<c> f47126b;

        b(Intent intent, ArrayList<c> arrayList) {
            this.f47125a = intent;
            this.f47126b = arrayList;
        }
    }

    /* JADX INFO: compiled from: LocalBroadcastManager.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f47127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f47128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f47129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f47130d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f47127a = intentFilter;
            this.f47128b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Receiver{");
            sbA.append(this.f47128b);
            sbA.append(" filter=");
            sbA.append(this.f47127a);
            if (this.f47130d) {
                sbA.append(" DEAD");
            }
            sbA.append("}");
            return sbA.toString();
        }
    }

    private a(Context context) {
        this.f47119a = context;
        this.f47123e = new HandlerC0423a(context.getMainLooper());
    }

    @o0
    public static a b(@o0 Context context) {
        a aVar;
        synchronized (f47117i) {
            try {
                if (f47118j == null) {
                    f47118j = new a(context.getApplicationContext());
                }
                aVar = f47118j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f47120b) {
                try {
                    size = this.f47122d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f47122d.toArray(bVarArr);
                    this.f47122d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f47126b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = bVar.f47126b.get(i11);
                    if (!cVar.f47130d) {
                        cVar.f47128b.onReceive(this.f47119a, bVar.f47125a);
                    }
                }
            }
        }
    }

    public void c(@o0 BroadcastReceiver broadcastReceiver, @o0 IntentFilter intentFilter) {
        synchronized (this.f47120b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f47120b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f47120b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList<c> arrayList2 = this.f47121c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f47121c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(@o0 Intent intent) {
        int iMatch;
        synchronized (this.f47120b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f47119a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList<c> arrayList = this.f47121c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        c cVar = arrayList.get(i10);
                        if (z10) {
                            Objects.toString(cVar.f47127a);
                        }
                        if (!cVar.f47129c && (iMatch = cVar.f47127a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f47129c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f47129c = false;
                        }
                        this.f47122d.add(new b(intent, arrayList2));
                        if (!this.f47123e.hasMessages(1)) {
                            this.f47123e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(@o0 Intent intent) {
        if (d(intent)) {
            a();
        }
    }

    public void f(@o0 BroadcastReceiver broadcastReceiver) {
        synchronized (this.f47120b) {
            try {
                ArrayList<c> arrayListRemove = this.f47120b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    c cVar = arrayListRemove.get(size);
                    cVar.f47130d = true;
                    for (int i10 = 0; i10 < cVar.f47127a.countActions(); i10++) {
                        String action = cVar.f47127a.getAction(i10);
                        ArrayList<c> arrayList = this.f47121c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f47128b == broadcastReceiver) {
                                    cVar2.f47130d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f47121c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}