package androidx.work.impl;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "a", "(Landroid/content/Context;)Ljava/io/File;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.annotation.x0(21)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f65054a = new a();

    private a() {
    }

    @qd.l
    public final File a(@qd.l Context context) {
        Intrinsics.p(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Intrinsics.o(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}