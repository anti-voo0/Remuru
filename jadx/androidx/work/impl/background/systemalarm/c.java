package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.work.d0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.model.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ConstraintsCommandHandler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f65124f = d0.i("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.b f65126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f65127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f65128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.impl.constraints.i f65129e;

    c(@o0 Context context, androidx.work.b clock, int startId, @o0 g dispatcher) {
        this.f65125a = context;
        this.f65126b = clock;
        this.f65127c = startId;
        this.f65128d = dispatcher;
        this.f65129e = new androidx.work.impl.constraints.i(dispatcher.g().T());
    }

    @n1
    void a() {
        List<x> listE = this.f65128d.g().U().y0().E();
        ConstraintProxy.a(this.f65125a, listE);
        ArrayList arrayList = (ArrayList) listE;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        long jCurrentTimeMillis = this.f65126b.currentTimeMillis();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            x xVar = (x) obj;
            if (jCurrentTimeMillis >= xVar.c() && (!xVar.J() || this.f65129e.a(xVar))) {
                arrayList2.add(xVar);
            }
        }
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            x xVar2 = (x) obj2;
            String str = xVar2.f65617a;
            Intent intentB = b.b(this.f65125a, androidx.work.impl.model.d0.a(xVar2));
            d0.e().getClass();
            this.f65128d.f().c().execute(new g.b(this.f65128d, intentB, this.f65127c));
        }
    }
}