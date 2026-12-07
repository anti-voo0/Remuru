package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.model.p;
import androidx.work.impl.model.x;
import androidx.work.impl.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: CommandHandler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b implements androidx.work.impl.f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final long f65118p = 600000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p, f> f65120b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f65121c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.b f65122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f65123e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f65109g = "ACTION_SCHEDULE_WORK";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f65110h = "ACTION_DELAY_MET";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f65111i = "ACTION_STOP_WORK";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f65112j = "ACTION_CONSTRAINTS_CHANGED";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f65113k = "ACTION_RESCHEDULE";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f65114l = "ACTION_EXECUTION_COMPLETED";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f65115m = "KEY_WORKSPEC_ID";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f65116n = "KEY_WORKSPEC_GENERATION";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f65117o = "KEY_NEEDS_RESCHEDULE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f65108f = d0.i("CommandHandler");

    b(@o0 Context context, androidx.work.b clock, @o0 a0 startStopTokens) {
        this.f65119a = context;
        this.f65122d = clock;
        this.f65123e = startStopTokens;
    }

    static Intent a(@o0 Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent b(@o0 Context context, @o0 p id2) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        s(intent, id2);
        return intent;
    }

    static Intent c(@o0 Context context, @o0 p id2, boolean needsReschedule) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", needsReschedule);
        s(intent, id2);
        return intent;
    }

    static Intent e(@o0 Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    static Intent f(@o0 Context context, @o0 p id2) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        s(intent, id2);
        return intent;
    }

    static Intent g(@o0 Context context, @o0 p id2) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        s(intent, id2);
        return intent;
    }

    static Intent h(@o0 Context context, @o0 String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    private void i(@o0 Intent intent, int startId, @o0 g dispatcher) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        new c(this.f65119a, this.f65122d, startId, dispatcher).a();
    }

    private void j(@o0 Intent intent, int startId, @o0 g dispatcher) {
        synchronized (this.f65121c) {
            try {
                p pVarR = r(intent);
                d0 d0VarE = d0.e();
                pVarR.toString();
                d0VarE.getClass();
                if (this.f65120b.containsKey(pVarR)) {
                    d0 d0VarE2 = d0.e();
                    pVarR.toString();
                    d0VarE2.getClass();
                } else {
                    f fVar = new f(this.f65119a, startId, dispatcher, this.f65123e.e(pVarR));
                    this.f65120b.put(pVarR, fVar);
                    fVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k(@o0 Intent intent, int startId) {
        p pVarR = r(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        d0 d0VarE = d0.e();
        intent.toString();
        d0VarE.getClass();
        d(pVarR, z10);
    }

    private void l(@o0 Intent intent, int startId, @o0 g dispatcher) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        dispatcher.g().Z();
    }

    private void m(@o0 Intent intent, int startId, @o0 g dispatcher) {
        p pVarR = r(intent);
        d0 d0VarE = d0.e();
        pVarR.toString();
        d0VarE.getClass();
        WorkDatabase workDatabaseU = dispatcher.g().U();
        workDatabaseU.j();
        try {
            x xVarG = workDatabaseU.y0().G(pVarR.f());
            if (xVarG == null) {
                d0 d0VarE2 = d0.e();
                pVarR.toString();
                d0VarE2.getClass();
                return;
            }
            if (xVarG.f65618b.b()) {
                d0 d0VarE3 = d0.e();
                pVarR.toString();
                d0VarE3.getClass();
                return;
            }
            long jC = xVarG.c();
            if (xVarG.J()) {
                d0 d0VarE4 = d0.e();
                pVarR.toString();
                d0VarE4.getClass();
                a.c(this.f65119a, workDatabaseU, pVarR, jC);
                dispatcher.f().c().execute(new g.b(dispatcher, a(this.f65119a), startId));
            } else {
                d0 d0VarE5 = d0.e();
                pVarR.toString();
                d0VarE5.getClass();
                a.c(this.f65119a, workDatabaseU, pVarR, jC);
            }
            workDatabaseU.n0();
        } finally {
            workDatabaseU.t();
        }
    }

    private void n(@o0 Intent intent, @o0 g gVar) {
        List<z> listRemove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList = new ArrayList(1);
            z zVarC = this.f65123e.c(new p(string, i10));
            listRemove = arrayList;
            if (zVarC != null) {
                arrayList.add(zVarC);
                listRemove = arrayList;
            }
        } else {
            listRemove = this.f65123e.remove(string);
        }
        for (z zVar : listRemove) {
            d0.e().getClass();
            gVar.i().e(zVar);
            a.a(this.f65119a, gVar.g().U(), zVar.a());
            gVar.d(zVar.a(), false);
        }
    }

    private static boolean o(@q0 Bundle bundle, @o0 String... keys) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : keys) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static p r(@o0 Intent intent) {
        return new p(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent s(@o0 Intent intent, @o0 p id2) {
        intent.putExtra("KEY_WORKSPEC_ID", id2.f());
        intent.putExtra("KEY_WORKSPEC_GENERATION", id2.e());
        return intent;
    }

    @Override // androidx.work.impl.f
    public void d(@o0 p id2, boolean needsReschedule) {
        synchronized (this.f65121c) {
            try {
                f fVarRemove = this.f65120b.remove(id2);
                this.f65123e.c(id2);
                if (fVarRemove != null) {
                    fVarRemove.g(needsReschedule);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        boolean z10;
        synchronized (this.f65121c) {
            z10 = !this.f65120b.isEmpty();
        }
        return z10;
    }

    @n1
    void q(@o0 Intent intent, int startId, @o0 g dispatcher) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            i(intent, startId, dispatcher);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            l(intent, startId, dispatcher);
            return;
        }
        if (!o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            d0.e().getClass();
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m(intent, startId, dispatcher);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            j(intent, startId, dispatcher);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            n(intent, dispatcher);
        } else {
            if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
                k(intent, startId);
                return;
            }
            d0 d0VarE = d0.e();
            intent.toString();
            d0VarE.getClass();
        }
    }
}