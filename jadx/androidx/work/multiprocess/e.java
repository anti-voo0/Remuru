package androidx.work.multiprocess;

import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.b1;
import androidx.work.g;
import androidx.work.h0;
import androidx.work.n;
import androidx.work.o;
import androidx.work.p0;
import androidx.work.q;
import androidx.work.y0;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: RemoteWorkManager.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    @c1({c1.a.LIBRARY_GROUP})
    protected e() {
    }

    @o0
    public static e o(@o0 Context context) {
        e eVarR = androidx.work.impl.c1.O(context).R();
        if (eVarR != null) {
            return eVarR;
        }
        throw new IllegalStateException("Unable to initialize RemoteWorkManager");
    }

    @o0
    public final d a(@o0 String uniqueWorkName, @o0 o existingWorkPolicy, @o0 h0 work) {
        return b(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @o0
    public abstract d b(@o0 String uniqueWorkName, @o0 o existingWorkPolicy, @o0 List<h0> work);

    @o0
    public final d c(@o0 h0 work) {
        return d(Collections.singletonList(work));
    }

    @o0
    public abstract d d(@o0 List<h0> work);

    @o0
    public abstract t1<Void> e();

    @o0
    public abstract t1<Void> f(@o0 String tag);

    @o0
    public abstract t1<Void> g(@o0 String uniqueWorkName);

    @o0
    public abstract t1<Void> h(@o0 UUID id2);

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public abstract t1<Void> i(@o0 y0 continuation);

    @o0
    public abstract t1<Void> j(@o0 androidx.work.c1 request);

    @o0
    public abstract t1<Void> k(@o0 List<androidx.work.c1> requests);

    @o0
    public abstract t1<Void> l(@o0 String uniqueWorkName, @o0 n existingPeriodicWorkPolicy, @o0 p0 periodicWork);

    @o0
    public final t1<Void> m(@o0 String uniqueWorkName, @o0 o existingWorkPolicy, @o0 h0 work) {
        return n(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @o0
    public abstract t1<Void> n(@o0 String uniqueWorkName, @o0 o existingWorkPolicy, @o0 List<h0> work);

    @o0
    public abstract t1<List<z0>> p(@o0 b1 workQuery);

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public abstract t1<Void> q(@o0 String id2, @o0 q foregroundInfo);

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public abstract t1<Void> r(@o0 UUID id2, @o0 g data);
}