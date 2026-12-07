package androidx.work.multiprocess;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.h0;
import com.google.common.util.concurrent.t1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: RemoteWorkContinuation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    @c1({c1.a.LIBRARY_GROUP})
    protected d() {
    }

    @o0
    public static d a(@o0 List<d> continuations) {
        return continuations.get(0).b(continuations);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    protected abstract d b(@o0 List<d> continuations);

    @o0
    public abstract t1<Void> c();

    @o0
    public final d d(@o0 h0 work) {
        return e(Collections.singletonList(work));
    }

    @o0
    public abstract d e(@o0 List<h0> work);
}