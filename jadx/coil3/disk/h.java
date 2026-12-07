package coil3.disk;

import coil3.disk.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import okio.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001b\u0010\u0006\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcoil3/disk/a;", "d", "()Lcoil3/disk/a;", "a", "Lkotlin/Lazy;", "b", "instance", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final Lazy f69015a = LazyKt.c(new g());

    private static final a b() {
        return (a) f69015a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a c() {
        a.C0690a c0690a = new a.C0690a();
        c0690a.c(v.f115971c.s("coil3_disk_cache"));
        return c0690a.a();
    }

    @m
    public static final a d() {
        return b();
    }
}