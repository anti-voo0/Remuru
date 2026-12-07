package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.c1;
import androidx.work.impl.WorkDatabase;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkProgressUpdater.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class v0 implements androidx.work.r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f65839c = androidx.work.d0.i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WorkDatabase f65840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.utils.taskexecutor.b f65841b;

    public v0(@androidx.annotation.o0 WorkDatabase workDatabase, @androidx.annotation.o0 androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        this.f65840a = workDatabase;
        this.f65841b = taskExecutor;
    }

    public static /* synthetic */ Void b(v0 v0Var, UUID uuid, androidx.work.g gVar) {
        v0Var.getClass();
        String string = uuid.toString();
        androidx.work.d0 d0VarE = androidx.work.d0.e();
        uuid.toString();
        Objects.toString(gVar);
        d0VarE.getClass();
        v0Var.f65840a.j();
        try {
            androidx.work.impl.model.x xVarG = v0Var.f65840a.y0().G(string);
            if (xVarG == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (xVarG.f65618b == z0.c.RUNNING) {
                v0Var.f65840a.x0().l(new androidx.work.impl.model.t(string, gVar));
            } else {
                androidx.work.d0.e().getClass();
            }
            v0Var.f65840a.n0();
            v0Var.f65840a.t();
            return null;
        } catch (Throwable th) {
            try {
                androidx.work.d0.e().getClass();
                throw th;
            } catch (Throwable th2) {
                v0Var.f65840a.t();
                throw th2;
            }
        }
    }

    @Override // androidx.work.r0
    @androidx.annotation.o0
    public t1<Void> a(@androidx.annotation.o0 final Context context, @androidx.annotation.o0 final UUID id2, @androidx.annotation.o0 final androidx.work.g data) {
        return androidx.work.a0.f(this.f65841b.d(), "updateProgress", new Function0() { // from class: androidx.work.impl.utils.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                v0.b(this.f65836a, id2, data);
                return null;
            }
        });
    }
}