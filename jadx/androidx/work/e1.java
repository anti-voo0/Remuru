package androidx.work;

import android.content.Context;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/work/e1;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/c0;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c0;", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class e1 {
    private static final c0 c(Context context, String str, WorkerParameters workerParameters) {
        try {
            c0 c0VarNewInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            Intrinsics.o(c0VarNewInstance, "{\n                val co…Parameters)\n            }");
            return c0VarNewInstance;
        } catch (Throwable th) {
            d0 d0VarE = d0.e();
            String unused = f1.f65001a;
            d0VarE.getClass();
            throw th;
        }
    }

    private static final Class<? extends c0> d(String str) {
        try {
            Class clsAsSubclass = Class.forName(str).asSubclass(c0.class);
            Intrinsics.o(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            return clsAsSubclass;
        } catch (Throwable th) {
            d0 d0VarE = d0.e();
            String unused = f1.f65001a;
            d0VarE.getClass();
            throw th;
        }
    }

    @qd.m
    public abstract c0 a(@qd.l Context context, @qd.l String str, @qd.l WorkerParameters workerParameters);

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final c0 b(@qd.l Context appContext, @qd.l String workerClassName, @qd.l WorkerParameters workerParameters) {
        Intrinsics.p(appContext, "appContext");
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(workerParameters, "workerParameters");
        c0 c0VarA = a(appContext, workerClassName, workerParameters);
        if (c0VarA == null) {
            c0VarA = c(appContext, workerClassName, workerParameters);
        }
        if (!c0VarA.p()) {
            return c0VarA;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}