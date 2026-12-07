package coil3.network;

import coil3.network.n;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CacheNetworkResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcoil3/network/b;", "", "<init>", "()V", "Lokio/n;", "source", "Lcoil3/network/q;", "a", "(Lokio/n;)Lcoil3/network/q;", "response", "Lokio/m;", "sink", "", "b", "(Lcoil3/network/q;Lokio/m;)V", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@j4.c
@SourceDebugExtension({"SMAP\nCacheNetworkResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheNetworkResponse.kt\ncoil3/network/CacheNetworkResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f69289a = new b();

    private b() {
    }

    @qd.l
    public final q a(@qd.l okio.n nVar) {
        int i10 = Integer.parseInt(nVar.v3());
        long j10 = Long.parseLong(nVar.v3());
        long j11 = Long.parseLong(nVar.v3());
        n.a aVar = new n.a();
        int i11 = Integer.parseInt(nVar.v3());
        for (int i12 = 0; i12 < i11; i12++) {
            coil3.network.internal.e.b(aVar, nVar.v3());
        }
        return new q(i10, j10, j11, aVar.b(), null, null, 48, null);
    }

    public final void b(@qd.l q qVar, @qd.l okio.m mVar) throws IOException {
        mVar.s1(qVar.d()).writeByte(10);
        mVar.s1(qVar.g()).writeByte(10);
        mVar.s1(qVar.h()).writeByte(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = qVar.f().b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        mVar.s1(size).writeByte(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                mVar.i3(entry.getKey()).i3(":").i3(it2.next()).writeByte(10);
            }
        }
    }
}