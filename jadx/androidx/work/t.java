package androidx.work;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputMergerFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/work/t;", "", "<init>", "()V", "", "className", "Landroidx/work/s;", "a", "(Ljava/lang/String;)Landroidx/work/s;", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class t {
    @qd.m
    public abstract s a(@qd.l String str);

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final s b(@qd.l String className) {
        Intrinsics.p(className, "className");
        a(className);
        return u.a(className);
    }
}