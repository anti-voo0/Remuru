package androidx.work.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "a", "Ljava/lang/String;", "TAG", "b", "WORK_DATABASE_NAME", "", "c", "[Ljava/lang/String;", "DATABASE_EXTRA_FILES", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f65449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f65450b = "androidx.work.workdb";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String[] f65451c;

    static {
        String strI = androidx.work.d0.i("WrkDbPathHelper");
        Intrinsics.o(strI, "tagWithPrefix(\"WrkDbPathHelper\")");
        f65449a = strI;
        f65451c = new String[]{"-journal", "-shm", "-wal"};
    }
}