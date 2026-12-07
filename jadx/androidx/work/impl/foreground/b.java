package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.d0;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.f;
import androidx.work.impl.constraints.i;
import androidx.work.impl.constraints.j;
import androidx.work.impl.model.p;
import androidx.work.impl.model.x;
import androidx.work.q;
import androidx.work.z0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b implements f, androidx.work.impl.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f65341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.impl.c1 f65342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.impl.utils.taskexecutor.b f65343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f65344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p f65345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map<p, q> f65346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map<p, x> f65347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<p, m2> f65348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final i f65349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private InterfaceC0653b f65350j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f65336p = "KEY_GENERATION";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f65337q = "ACTION_START_FOREGROUND";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f65338r = "ACTION_NOTIFY";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f65339s = "ACTION_CANCEL_WORK";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f65340t = "ACTION_STOP_FOREGROUND";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f65332l = "KEY_NOTIFICATION";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f65333m = "KEY_NOTIFICATION_ID";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f65334n = "KEY_FOREGROUND_SERVICE_TYPE";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f65335o = "KEY_WORKSPEC_ID";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f65331k = d0.i("SystemFgDispatcher");

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65351a;

        a(final String val$workSpecId) {
            this.f65351a = val$workSpecId;
        }

        @Override // java.lang.Runnable
        public void run() {
            x xVarG = b.this.f65342b.Q().g(this.f65351a);
            if (xVarG == null || !xVarG.J()) {
                return;
            }
            synchronized (b.this.f65344d) {
                b.this.f65347g.put(androidx.work.impl.model.d0.a(xVarG), xVarG);
                b bVar = b.this;
                b.this.f65348h.put(androidx.work.impl.model.d0.a(xVarG), j.c(bVar.f65349i, xVarG, bVar.f65343c.a(), b.this));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface InterfaceC0653b {
        @l0
        void a(int notificationId, @o0 Notification notification);

        @l0
        void c(int notificationId, int notificationType, @o0 Notification notification);

        @l0
        void d(int notificationId);

        @l0
        void stop();
    }

    b(@o0 Context context) {
        this.f65341a = context;
        this.f65344d = new Object();
        androidx.work.impl.c1 c1VarO = androidx.work.impl.c1.O(context);
        this.f65342b = c1VarO;
        this.f65343c = c1VarO.X();
        this.f65345e = null;
        this.f65346f = new LinkedHashMap();
        this.f65348h = new HashMap();
        this.f65347g = new HashMap();
        this.f65349i = new i(this.f65342b.T());
        this.f65342b.Q().e(this);
    }

    @o0
    public static Intent c(@o0 Context context, @o0 String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_CANCEL_WORK");
        intent.setData(Uri.parse("workspec://" + workSpecId));
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    @o0
    public static Intent f(@o0 Context context, @o0 p id2, @o0 q info) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", info.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", info.a());
        intent.putExtra("KEY_NOTIFICATION", info.b());
        intent.putExtra("KEY_WORKSPEC_ID", id2.f());
        intent.putExtra("KEY_GENERATION", id2.e());
        return intent;
    }

    @o0
    public static Intent g(@o0 Context context, @o0 p id2, @o0 q info) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", id2.f());
        intent.putExtra("KEY_GENERATION", id2.e());
        intent.putExtra("KEY_NOTIFICATION_ID", info.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", info.a());
        intent.putExtra("KEY_NOTIFICATION", info.b());
        return intent;
    }

    @o0
    public static Intent h(@o0 Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @l0
    private void i(@o0 Intent intent) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f65342b.h(UUID.fromString(stringExtra));
    }

    @l0
    private void j(@o0 Intent intent) {
        if (this.f65350j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        p pVar = new p(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        d0.e().getClass();
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        q qVar = new q(intExtra, notification, intExtra2);
        this.f65346f.put(pVar, qVar);
        q qVar2 = this.f65346f.get(this.f65345e);
        if (qVar2 == null) {
            this.f65345e = pVar;
        } else {
            this.f65350j.a(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator<Map.Entry<p, q>> it = this.f65346f.entrySet().iterator();
                while (it.hasNext()) {
                    iA |= it.next().getValue().a();
                }
                qVar = new q(qVar2.c(), qVar2.b(), iA);
            } else {
                qVar = qVar2;
            }
        }
        this.f65350j.c(qVar.c(), qVar.a(), qVar.b());
    }

    @l0
    private void k(@o0 Intent intent) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        this.f65343c.b(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.f
    @l0
    public void d(@o0 p id2, boolean needsReschedule) {
        Map.Entry<p, q> entry;
        synchronized (this.f65344d) {
            try {
                m2 m2VarRemove = this.f65347g.remove(id2) != null ? this.f65348h.remove(id2) : null;
                if (m2VarRemove != null) {
                    m2VarRemove.d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        q qVarRemove = this.f65346f.remove(id2);
        if (id2.equals(this.f65345e)) {
            if (this.f65346f.size() > 0) {
                Iterator<Map.Entry<p, q>> it = this.f65346f.entrySet().iterator();
                Map.Entry<p, q> next = it.next();
                while (true) {
                    entry = next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f65345e = entry.getKey();
                if (this.f65350j != null) {
                    q value = entry.getValue();
                    this.f65350j.c(value.c(), value.a(), value.b());
                    this.f65350j.d(value.c());
                }
            } else {
                this.f65345e = null;
            }
        }
        InterfaceC0653b interfaceC0653b = this.f65350j;
        if (qVarRemove == null || interfaceC0653b == null) {
            return;
        }
        d0 d0VarE = d0.e();
        id2.toString();
        d0VarE.getClass();
        interfaceC0653b.d(qVarRemove.c());
    }

    @Override // androidx.work.impl.constraints.f
    public void e(@o0 x workSpec, @o0 androidx.work.impl.constraints.b state) {
        if (state instanceof b.C0646b) {
            String str = workSpec.f65617a;
            d0.e().getClass();
            this.f65342b.c0(androidx.work.impl.model.d0.a(workSpec), ((b.C0646b) state).d());
        }
    }

    @l0
    void l(@o0 Intent intent) {
        d0.e().getClass();
        InterfaceC0653b interfaceC0653b = this.f65350j;
        if (interfaceC0653b != null) {
            interfaceC0653b.stop();
        }
    }

    @l0
    void m() {
        this.f65350j = null;
        synchronized (this.f65344d) {
            try {
                Iterator<m2> it = this.f65348h.values().iterator();
                while (it.hasNext()) {
                    it.next().d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f65342b.Q().n(this);
    }

    @l0
    void n(@o0 Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            k(intent);
            j(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            j(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            i(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            l(intent);
        }
    }

    @l0
    void o(int startId, int fgsType) {
        d0.e().getClass();
        for (Map.Entry<p, q> entry : this.f65346f.entrySet()) {
            if (entry.getValue().a() == fgsType) {
                this.f65342b.c0(entry.getKey(), z0.f65976n);
            }
        }
        InterfaceC0653b interfaceC0653b = this.f65350j;
        if (interfaceC0653b != null) {
            interfaceC0653b.stop();
        }
    }

    @l0
    void p(@o0 InterfaceC0653b callback) {
        if (this.f65350j != null) {
            d0.e().getClass();
        } else {
            this.f65350j = callback;
        }
    }

    @m1
    b(@o0 Context context, @o0 androidx.work.impl.c1 workManagerImpl, @o0 i tracker) {
        this.f65341a = context;
        this.f65344d = new Object();
        this.f65342b = workManagerImpl;
        this.f65343c = workManagerImpl.X();
        this.f65345e = null;
        this.f65346f = new LinkedHashMap();
        this.f65348h = new HashMap();
        this.f65347g = new HashMap();
        this.f65349i = tracker;
        this.f65342b.Q().e(this);
    }
}