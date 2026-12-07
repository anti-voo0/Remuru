package s7;

import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Ls7/f;", "Ls7/c;", "", "a", "()J", "d", "()Ljava/lang/Long;", "Ls7/g;", "b", "()Ls7/g;", "", "sync", "()Z", "", "c", "()V", "shutdown", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface f extends c {

    /* JADX INFO: compiled from: Clock.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static long a(@l f fVar) {
            return f.super.a();
        }
    }

    @Override // s7.c
    default long a() {
        return b().e();
    }

    @l
    g b();

    void c();

    @m
    Long d();

    void shutdown();

    boolean sync();
}