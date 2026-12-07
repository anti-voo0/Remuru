package androidx.room.support;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: PrePackagedCopyOpenHelperFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/room/support/y;", "Lv3/e$c;", "", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "delegate", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lv3/e$c;)V", "Lv3/e$b;", "configuration", "Lv3/e;", "a", "(Lv3/e$b;)Lv3/e;", "Ljava/lang/String;", "b", "Ljava/io/File;", "c", "Ljava/util/concurrent/Callable;", "d", "Lv3/e$c;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y implements e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final String f62725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final File f62726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Callable<InputStream> f62727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e.c f62728d;

    public y(@qd.m String str, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.l e.c delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f62725a = str;
        this.f62726b = file;
        this.f62727c = callable;
        this.f62728d = delegate;
    }

    @Override // v3.e.c
    @qd.l
    public v3.e a(@qd.l e.b configuration) {
        Intrinsics.p(configuration, "configuration");
        return new x(configuration.f119221a, this.f62725a, this.f62726b, this.f62727c, configuration.f119223c.f119219a, this.f62728d.a(configuration));
    }
}