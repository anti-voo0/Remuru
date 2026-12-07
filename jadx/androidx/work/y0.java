package androidx.work;

import androidx.annotation.c1;
import com.google.common.util.concurrent.t1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkContinuation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y0 {
    @androidx.annotation.o0
    public static y0 a(@androidx.annotation.o0 List<y0> continuations) {
        return continuations.get(0).b(continuations);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected abstract y0 b(@androidx.annotation.o0 List<y0> continuations);

    @androidx.annotation.o0
    public abstract j0 c();

    @androidx.annotation.o0
    public abstract t1<List<z0>> d();

    @androidx.annotation.o0
    public abstract androidx.lifecycle.v0<List<z0>> e();

    @androidx.annotation.o0
    public final y0 f(@androidx.annotation.o0 h0 work) {
        return g(Collections.singletonList(work));
    }

    @androidx.annotation.o0
    public abstract y0 g(@androidx.annotation.o0 List<h0> work);
}