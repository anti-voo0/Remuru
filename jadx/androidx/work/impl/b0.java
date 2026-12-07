package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StartStopToken.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/work/impl/b0;", "Landroidx/work/impl/a0;", "<init>", "()V", "Landroidx/work/impl/model/p;", "id", "Landroidx/work/impl/z;", "e", "(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;", "c", "", "workSpecId", "", "remove", "(Ljava/lang/String;)Ljava/util/List;", "", "b", "(Landroidx/work/impl/model/p;)Z", "", "Ljava/util/Map;", "runs", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStartStopToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartStopToken.kt\nandroidx/work/impl/StartStopTokensImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n361#2,7:105\n467#2,7:112\n1855#3,2:119\n*S KotlinDebug\n*F\n+ 1 StartStopToken.kt\nandroidx/work/impl/StartStopTokensImpl\n*L\n65#1:105,7\n73#1:112,7\n74#1:119,2\n*E\n"})
final class b0 implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<androidx.work.impl.model.p, z> f65058b = new LinkedHashMap();

    @Override // androidx.work.impl.a0
    public boolean b(@qd.l androidx.work.impl.model.p id2) {
        Intrinsics.p(id2, "id");
        return this.f65058b.containsKey(id2);
    }

    @Override // androidx.work.impl.a0
    @qd.m
    public z c(@qd.l androidx.work.impl.model.p id2) {
        Intrinsics.p(id2, "id");
        return this.f65058b.remove(id2);
    }

    @Override // androidx.work.impl.a0
    @qd.l
    public z e(@qd.l androidx.work.impl.model.p id2) {
        Intrinsics.p(id2, "id");
        Map<androidx.work.impl.model.p, z> map = this.f65058b;
        z zVar = map.get(id2);
        if (zVar == null) {
            zVar = new z(id2);
            map.put(id2, zVar);
        }
        return zVar;
    }

    @Override // androidx.work.impl.a0
    @qd.l
    public List<z> remove(@qd.l String workSpecId) {
        Intrinsics.p(workSpecId, "workSpecId");
        Map<androidx.work.impl.model.p, z> map = this.f65058b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<androidx.work.impl.model.p, z> entry : map.entrySet()) {
            if (Intrinsics.g(entry.getKey().f(), workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f65058b.remove((androidx.work.impl.model.p) it.next());
        }
        return CollectionsKt.a6(linkedHashMap.values());
    }
}