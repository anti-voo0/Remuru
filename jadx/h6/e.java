package h6;

import androidx.annotation.q0;
import java.util.Stack;

/* JADX INFO: compiled from: TrimmedThrowableData.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f98344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f98345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f98346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final e f98347d;

    private e(String str, String str2, StackTraceElement[] stackTraceElementArr, @q0 e eVar) {
        this.f98344a = str;
        this.f98345b = str2;
        this.f98346c = stackTraceElementArr;
        this.f98347d = eVar;
    }

    public static e a(Throwable th, d dVar) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        e eVar = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            eVar = new e(th2.getLocalizedMessage(), th2.getClass().getName(), dVar.a(th2.getStackTrace()), eVar);
        }
        return eVar;
    }
}