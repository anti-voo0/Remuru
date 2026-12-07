package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.c1;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.t1;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class t0 implements androidx.work.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f65827d = androidx.work.d0.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.utils.taskexecutor.b f65828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.foreground.a f65829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final androidx.work.impl.model.y f65830c;

    @SuppressLint({"LambdaLast"})
    public t0(@androidx.annotation.o0 WorkDatabase workDatabase, @androidx.annotation.o0 androidx.work.impl.foreground.a foregroundProcessor, @androidx.annotation.o0 androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        this.f65829b = foregroundProcessor;
        this.f65828a = taskExecutor;
        this.f65830c = workDatabase.y0();
    }

    public static /* synthetic */ Void b(t0 t0Var, UUID uuid, androidx.work.q qVar, Context context) {
        t0Var.getClass();
        String string = uuid.toString();
        androidx.work.impl.model.x xVarG = t0Var.f65830c.G(string);
        if (xVarG == null || xVarG.f65618b.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        t0Var.f65829b.a(string, qVar);
        context.startService(androidx.work.impl.foreground.b.f(context, androidx.work.impl.model.d0.a(xVarG), qVar));
        return null;
    }

    @Override // androidx.work.r
    @androidx.annotation.o0
    public t1<Void> a(@androidx.annotation.o0 final Context context, @androidx.annotation.o0 final UUID id2, @androidx.annotation.o0 final androidx.work.q foregroundInfo) {
        return androidx.work.a0.f(this.f65828a.d(), "setForegroundAsync", new Function0() { // from class: androidx.work.impl.utils.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                t0.b(this.f65823a, id2, foregroundInfo, context);
                return null;
            }
        });
    }
}