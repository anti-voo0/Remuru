package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: FrameMetricsAggregator.java */
/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f42308b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f42309c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f42310d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f42311e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f42312f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f42313g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f42314h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f42315i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f42316j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f42317k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f42318l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f42319m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f42320n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f42321o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f42322p = 16;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f42323q = 32;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f42324r = 64;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f42325s = 128;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f42326t = 256;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f42327u = 511;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f42328a;

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    @x0(24)
    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f42329e = 1000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f42330f = 500000;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static HandlerThread f42331g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static Handler f42332h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f42334b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<WeakReference<Activity>> f42335c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f42336d = new WindowOnFrameMetricsAvailableListenerC0328a();

        /* JADX INFO: renamed from: androidx.core.app.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameMetricsAggregator.java */
        class WindowOnFrameMetricsAvailableListenerC0328a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0328a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f42333a & 1) != 0) {
                    aVar.f(aVar.f42334b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f42333a & 2) != 0) {
                    aVar2.f(aVar2.f42334b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f42333a & 4) != 0) {
                    aVar3.f(aVar3.f42334b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f42333a & 8) != 0) {
                    aVar4.f(aVar4.f42334b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f42333a & 16) != 0) {
                    aVar5.f(aVar5.f42334b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f42333a & 64) != 0) {
                    aVar6.f(aVar6.f42334b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f42333a & 32) != 0) {
                    aVar7.f(aVar7.f42334b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f42333a & 128) != 0) {
                    aVar8.f(aVar8.f42334b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f42333a & 256) != 0) {
                    aVar9.f(aVar9.f42334b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f42333a = i10;
        }

        @Override // androidx.core.app.p.b
        public void a(Activity activity) {
            if (f42331g == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f42331g = handlerThread;
                handlerThread.start();
                f42332h = new Handler(f42331g.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f42334b;
                if (sparseIntArrayArr[i10] == null && (this.f42333a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f42336d, f42332h);
            this.f42335c.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.p.b
        public SparseIntArray[] b() {
            return this.f42334b;
        }

        @Override // androidx.core.app.p.b
        public SparseIntArray[] c(Activity activity) {
            ArrayList<WeakReference<Activity>> arrayList = this.f42335c;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                WeakReference<Activity> weakReference = arrayList.get(i10);
                i10++;
                WeakReference<Activity> weakReference2 = weakReference;
                if (weakReference2.get() == activity) {
                    this.f42335c.remove(weakReference2);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f42336d);
            return this.f42334b;
        }

        @Override // androidx.core.app.p.b
        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f42334b;
            this.f42334b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        @Override // androidx.core.app.p.b
        public SparseIntArray[] e() {
            for (int size = this.f42335c.size() - 1; size >= 0; size--) {
                WeakReference<Activity> weakReference = this.f42335c.get(size);
                Activity activity = weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f42336d);
                    this.f42335c.remove(size);
                }
            }
            return this.f42334b;
        }

        void f(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    private static class b {
        b() {
        }

        public void a(Activity activity) {
        }

        public SparseIntArray[] b() {
            return null;
        }

        public SparseIntArray[] c(Activity activity) {
            return null;
        }

        public SparseIntArray[] d() {
            return null;
        }

        public SparseIntArray[] e() {
            return null;
        }
    }

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public p() {
        this(1);
    }

    public void a(Activity activity) {
        this.f42328a.a(activity);
    }

    public SparseIntArray[] b() {
        return this.f42328a.b();
    }

    public SparseIntArray[] c(Activity activity) {
        return this.f42328a.c(activity);
    }

    public SparseIntArray[] d() {
        return this.f42328a.d();
    }

    public SparseIntArray[] e() {
        return this.f42328a.e();
    }

    public p(int i10) {
        this.f42328a = new a(i10);
    }
}