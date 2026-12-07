package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.o3;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class JobIntentService extends Service {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f42065i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f42068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    h f42069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f42070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f42071d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f42072e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f42073f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ArrayList<d> f42074g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f42064h = "JobIntentService";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Object f42066j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final HashMap<ComponentName, h> f42067k = new HashMap<>();

    final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        protected Void a(Void... voidArr) {
            while (true) {
                e eVarA = JobIntentService.this.a();
                if (eVarA == null) {
                    return null;
                }
                JobIntentService.this.h(eVarA.getIntent());
                eVarA.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            JobIntentService.this.j();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            JobIntentService.this.j();
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
            a(voidArr);
            return null;
        }
    }

    interface b {
        IBinder a();

        e b();
    }

    static final class c extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Context f42076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final PowerManager.WakeLock f42077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final PowerManager.WakeLock f42078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f42079g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f42080h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f42076d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f42077e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f42078f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f42093a);
            if (this.f42076d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f42079g) {
                            this.f42079g = true;
                            if (!this.f42080h) {
                                this.f42077e.acquire(60000L);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void c() {
            synchronized (this) {
                try {
                    if (this.f42080h) {
                        if (this.f42079g) {
                            this.f42077e.acquire(60000L);
                        }
                        this.f42080h = false;
                        this.f42078f.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void d() {
            synchronized (this) {
                try {
                    if (!this.f42080h) {
                        this.f42080h = true;
                        this.f42078f.acquire(600000L);
                        this.f42077e.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void e() {
            synchronized (this) {
                this.f42079g = false;
            }
        }
    }

    final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f42081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42082b;

        d(Intent intent, int i10) {
            this.f42081a = intent;
            this.f42082b = i10;
        }

        @Override // androidx.core.app.JobIntentService.e
        public void b() {
            JobIntentService.this.stopSelf(this.f42082b);
        }

        @Override // androidx.core.app.JobIntentService.e
        public Intent getIntent() {
            return this.f42081a;
        }
    }

    interface e {
        void b();

        Intent getIntent();
    }

    @x0(26)
    static final class f extends JobServiceEngine implements b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final String f42084d = "JobServiceEngineImpl";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final boolean f42085e = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final JobIntentService f42086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f42087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        JobParameters f42088c;

        final class a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final JobWorkItem f42089a;

            a(JobWorkItem jobWorkItem) {
                this.f42089a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.e
            public void b() {
                synchronized (f.this.f42087b) {
                    try {
                        JobParameters jobParameters = f.this.f42088c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f42089a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.e
            public Intent getIntent() {
                return this.f42089a.getIntent();
            }
        }

        f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f42087b = new Object();
            this.f42086a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.b
        public e b() {
            synchronized (this.f42087b) {
                try {
                    JobParameters jobParameters = this.f42088c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f42086a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f42088c = jobParameters;
            this.f42086a.e(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zB = this.f42086a.b();
            synchronized (this.f42087b) {
                this.f42088c = null;
            }
            return zB;
        }
    }

    @x0(26)
    static final class g extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final JobInfo f42091d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final JobScheduler f42092e;

        g(Context context, ComponentName componentName, int i10) {
            super(componentName);
            b(i10);
            this.f42091d = new JobInfo.Builder(i10, componentName).setOverrideDeadline(0L).build();
            this.f42092e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.h
        void a(Intent intent) {
            this.f42092e.enqueue(this.f42091d, new JobWorkItem(intent));
        }
    }

    static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f42093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f42094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f42095c;

        h(ComponentName componentName) {
            this.f42093a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i10) {
            if (!this.f42094b) {
                this.f42094b = true;
                this.f42095c = i10;
            } else {
                if (this.f42095c == i10) {
                    return;
                }
                StringBuilder sbA = o3.a("Given job ID ", i10, " is different than previous ");
                sbA.append(this.f42095c);
                throw new IllegalArgumentException(sbA.toString());
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public static void c(Context context, ComponentName componentName, int i10, Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f42066j) {
            h hVarF = f(context, componentName, true, i10);
            hVarF.b(i10);
            hVarF.a(intent);
        }
    }

    public static void d(Context context, Class<?> cls, int i10, Intent intent) {
        c(context, new ComponentName(context, cls), i10, intent);
    }

    static h f(Context context, ComponentName componentName, boolean z10, int i10) {
        HashMap<ComponentName, h> map = f42067k;
        h hVar = map.get(componentName);
        if (hVar != null) {
            return hVar;
        }
        if (!z10) {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        g gVar = new g(context, componentName, i10);
        map.put(componentName, gVar);
        return gVar;
    }

    e a() {
        b bVar = this.f42068a;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f42074g) {
            try {
                if (this.f42074g.size() <= 0) {
                    return null;
                }
                return this.f42074g.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean b() {
        a aVar = this.f42070c;
        if (aVar != null) {
            aVar.cancel(this.f42071d);
        }
        this.f42072e = true;
        return true;
    }

    void e(boolean z10) {
        if (this.f42070c == null) {
            this.f42070c = new a();
            h hVar = this.f42069b;
            if (hVar != null && z10) {
                hVar.d();
            }
            this.f42070c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean g() {
        return this.f42072e;
    }

    protected abstract void h(Intent intent);

    public boolean i() {
        return true;
    }

    void j() {
        ArrayList<d> arrayList = this.f42074g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f42070c = null;
                    ArrayList<d> arrayList2 = this.f42074g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        e(false);
                    } else if (!this.f42073f) {
                        this.f42069b.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void k(boolean z10) {
        this.f42071d = z10;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.f42068a;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f42068a = new f(this);
        this.f42069b = null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> arrayList = this.f42074g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f42073f = true;
                this.f42069b.c();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (this.f42074g == null) {
            return 2;
        }
        this.f42069b.e();
        synchronized (this.f42074g) {
            ArrayList<d> arrayList = this.f42074g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i11));
            e(true);
        }
        return 3;
    }
}