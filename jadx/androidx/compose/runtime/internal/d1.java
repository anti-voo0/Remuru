package androidx.compose.runtime.internal;

import android.os.Trace;
import kotlin.Metadata;

/* JADX INFO: compiled from: Trace.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/internal/d1;", "", "<init>", "()V", "", "name", "a", "(Ljava/lang/String;)Ljava/lang/Object;", "token", "", "b", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d1 f30517a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30518b = 0;

    private d1() {
    }

    @qd.m
    public final Object a(@qd.l String str) {
        Trace.beginSection(str);
        return null;
    }

    public final void b(@qd.m Object obj) {
        Trace.endSection();
    }
}