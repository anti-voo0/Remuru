package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputMerger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"", "className", "Landroidx/work/s;", "a", "(Ljava/lang/String;)Landroidx/work/s;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f65963a;

    static {
        String strI = d0.i("InputMerger");
        Intrinsics.o(strI, "tagWithPrefix(\"InputMerger\")");
        f65963a = strI;
    }

    @qd.m
    public static final s a(@qd.l String className) {
        Intrinsics.p(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.n(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (s) objNewInstance;
        } catch (Exception unused) {
            d0 d0VarE = d0.e();
            "Trouble instantiating ".concat(className);
            d0VarE.getClass();
            return null;
        }
    }
}