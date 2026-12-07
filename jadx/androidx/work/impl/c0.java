package androidx.work.impl;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StartStopToken.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/c0;", "Landroidx/work/impl/a0;", "delegate", "<init>", "(Landroidx/work/impl/a0;)V", "Landroidx/work/impl/model/p;", "id", "Landroidx/work/impl/z;", "e", "(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;", "c", "", "workSpecId", "", "remove", "(Ljava/lang/String;)Ljava/util/List;", "", "b", "(Landroidx/work/impl/model/p;)Z", "Landroidx/work/impl/a0;", "", "Ljava/lang/Object;", "lock", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStartStopToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartStopToken.kt\nandroidx/work/impl/SynchronizedStartStopTokensImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
final class c0 implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a0 f65195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f65196c;

    public c0(@qd.l a0 delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f65195b = delegate;
        this.f65196c = new Object();
    }

    @Override // androidx.work.impl.a0
    public boolean b(@qd.l androidx.work.impl.model.p id2) {
        boolean zB;
        Intrinsics.p(id2, "id");
        synchronized (this.f65196c) {
            zB = this.f65195b.b(id2);
        }
        return zB;
    }

    @Override // androidx.work.impl.a0
    @qd.m
    public z c(@qd.l androidx.work.impl.model.p id2) {
        z zVarC;
        Intrinsics.p(id2, "id");
        synchronized (this.f65196c) {
            zVarC = this.f65195b.c(id2);
        }
        return zVarC;
    }

    @Override // androidx.work.impl.a0
    @qd.l
    public z e(@qd.l androidx.work.impl.model.p id2) {
        z zVarE;
        Intrinsics.p(id2, "id");
        synchronized (this.f65196c) {
            zVarE = this.f65195b.e(id2);
        }
        return zVarE;
    }

    @Override // androidx.work.impl.a0
    @qd.l
    public List<z> remove(@qd.l String workSpecId) {
        List<z> listRemove;
        Intrinsics.p(workSpecId, "workSpecId");
        synchronized (this.f65196c) {
            listRemove = this.f65195b.remove(workSpecId);
        }
        return listRemove;
    }
}