package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.core.app.y;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: NotificationCompatJellybean.java */
/* JADX INFO: loaded from: classes2.dex */
class c0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Field f42142r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f42143s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Field f42145u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Field f42146v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Field f42147w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Field f42148x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f42149y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f42125a = "NotificationCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f42126b = "android.support.dataRemoteInputs";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f42127c = "android.support.allowGeneratedReplies";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42128d = "icon";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42129e = "title";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f42130f = "actionIntent";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f42131g = "extras";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f42132h = "remoteInputs";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f42133i = "dataOnlyRemoteInputs";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f42134j = "resultKey";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f42135k = "label";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f42136l = "choices";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f42137m = "allowFreeFormInput";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f42138n = "allowedDataTypes";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f42139o = "semanticAction";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f42140p = "showsUserInterface";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f42141q = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f42144t = new Object();

    private c0() {
    }

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            Bundle bundle = list.get(i10);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i10, bundle);
            }
        }
        return sparseArray;
    }

    private static boolean b() {
        if (f42149y) {
            return false;
        }
        try {
            if (f42145u == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                f42146v = cls.getDeclaredField("icon");
                f42147w = cls.getDeclaredField("title");
                f42148x = cls.getDeclaredField("actionIntent");
                Field declaredField = Notification.class.getDeclaredField("actions");
                f42145u = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (ClassNotFoundException unused) {
            f42149y = true;
        } catch (NoSuchFieldException unused2) {
            f42149y = true;
        }
        return true ^ f42149y;
    }

    private static m0 c(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("allowedDataTypes");
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            int size = stringArrayList.size();
            int i10 = 0;
            while (i10 < size) {
                String str = stringArrayList.get(i10);
                i10++;
                hashSet.add(str);
            }
        }
        return new m0(bundle.getString("resultKey"), bundle.getCharSequence("label"), bundle.getCharSequenceArray("choices"), bundle.getBoolean("allowFreeFormInput"), 0, bundle.getBundle("extras"), hashSet);
    }

    private static m0[] d(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        m0[] m0VarArr = new m0[bundleArr.length];
        for (int i10 = 0; i10 < bundleArr.length; i10++) {
            m0VarArr[i10] = c(bundleArr[i10]);
        }
        return m0VarArr;
    }

    public static y.b e(Notification notification, int i10) {
        SparseArray sparseParcelableArray;
        synchronized (f42144t) {
            try {
                try {
                    Object[] objArrH = h(notification);
                    if (objArrH != null) {
                        Object obj = objArrH[i10];
                        Bundle bundleK = k(notification);
                        return l(f42146v.getInt(obj), (CharSequence) f42147w.get(obj), (PendingIntent) f42148x.get(obj), (bundleK == null || (sparseParcelableArray = bundleK.getSparseParcelableArray("android.support.actionExtras")) == null) ? null : (Bundle) sparseParcelableArray.get(i10));
                    }
                } catch (IllegalAccessException unused) {
                    f42149y = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int f(Notification notification) {
        int length;
        synchronized (f42144t) {
            try {
                Object[] objArrH = h(notification);
                length = objArrH != null ? objArrH.length : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    static y.b g(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("extras");
        return new y.b(bundle.getInt("icon"), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable("actionIntent"), bundle.getBundle("extras"), d(i(bundle, "remoteInputs")), d(i(bundle, "dataOnlyRemoteInputs")), bundle2 != null ? bundle2.getBoolean("android.support.allowGeneratedReplies", false) : false, bundle.getInt("semanticAction"), bundle.getBoolean("showsUserInterface"), false, false);
    }

    private static Object[] h(Notification notification) {
        synchronized (f42144t) {
            if (!b()) {
                return null;
            }
            try {
                return (Object[]) f42145u.get(notification);
            } catch (IllegalAccessException unused) {
                f42149y = true;
                return null;
            }
        }
    }

    private static Bundle[] i(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    static Bundle j(y.b bVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatF = bVar.f();
        bundle.putInt("icon", iconCompatF != null ? iconCompatF.y() : 0);
        bundle.putCharSequence("title", bVar.j());
        bundle.putParcelable("actionIntent", bVar.a());
        Bundle bundle2 = bVar.d() != null ? new Bundle(bVar.d()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", bVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", n(bVar.g()));
        bundle.putBoolean("showsUserInterface", bVar.i());
        bundle.putInt("semanticAction", bVar.h());
        return bundle;
    }

    public static Bundle k(Notification notification) {
        synchronized (f42141q) {
            if (f42143s) {
                return null;
            }
            try {
                if (f42142r == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        f42143s = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f42142r = declaredField;
                }
                Bundle bundle = (Bundle) f42142r.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f42142r.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException | NoSuchFieldException unused) {
                f42143s = true;
                return null;
            }
        }
    }

    public static y.b l(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z10;
        m0[] m0VarArr;
        m0[] m0VarArr2;
        if (bundle != null) {
            m0[] m0VarArrD = d(i(bundle, "android.support.remoteInputs"));
            m0[] m0VarArrD2 = d(i(bundle, "android.support.dataRemoteInputs"));
            z10 = bundle.getBoolean("android.support.allowGeneratedReplies");
            m0VarArr = m0VarArrD;
            m0VarArr2 = m0VarArrD2;
        } else {
            z10 = false;
            m0VarArr = null;
            m0VarArr2 = null;
        }
        return new y.b(i10, charSequence, pendingIntent, bundle, m0VarArr, m0VarArr2, z10, 0, true, false, false);
    }

    private static Bundle m(m0 m0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", m0Var.o());
        bundle.putCharSequence("label", m0Var.n());
        bundle.putCharSequenceArray("choices", m0Var.h());
        bundle.putBoolean("allowFreeFormInput", m0Var.f());
        bundle.putBundle("extras", m0Var.m());
        Set<String> setG = m0Var.g();
        if (setG != null && !setG.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setG.size());
            Iterator<String> it = setG.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] n(m0[] m0VarArr) {
        if (m0VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[m0VarArr.length];
        for (int i10 = 0; i10 < m0VarArr.length; i10++) {
            bundleArr[i10] = m(m0VarArr[i10]);
        }
        return bundleArr;
    }

    public static Bundle o(Notification.Builder builder, y.b bVar) {
        IconCompat iconCompatF = bVar.f();
        builder.addAction(iconCompatF != null ? iconCompatF.y() : 0, bVar.j(), bVar.a());
        Bundle bundle = new Bundle(bVar.d());
        if (bVar.g() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", n(bVar.g()));
        }
        if (bVar.c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", n(bVar.c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", bVar.b());
        return bundle;
    }
}