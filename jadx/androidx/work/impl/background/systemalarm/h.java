package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.d0;
import androidx.work.impl.model.x;
import androidx.work.impl.v;

/* JADX INFO: compiled from: SystemAlarmScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class h implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f65170b = d0.i("SystemAlarmScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65171a;

    public h(@o0 Context context) {
        this.f65171a = context.getApplicationContext();
    }

    private void d(@o0 x workSpec) {
        d0 d0VarE = d0.e();
        String str = workSpec.f65617a;
        d0VarE.getClass();
        this.f65171a.startService(b.f(this.f65171a, androidx.work.impl.model.d0.a(workSpec)));
    }

    @Override // androidx.work.impl.v
    public boolean a() {
        return true;
    }

    @Override // androidx.work.impl.v
    public void b(@o0 String workSpecId) {
        this.f65171a.startService(b.h(this.f65171a, workSpecId));
    }

    @Override // androidx.work.impl.v
    public void c(@o0 x... workSpecs) {
        for (x xVar : workSpecs) {
            d(xVar);
        }
    }
}