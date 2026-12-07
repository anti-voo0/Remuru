package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapshotPagedList.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\u00020\u00072\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010!\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/paging/e5;", "", "T", "Landroidx/paging/r2;", "pagedList", "<init>", "(Landroidx/paging/r2;)V", "", "F", "()V", "Lkotlin/Function2;", "Landroidx/paging/r1;", "Landroidx/paging/o1;", "callback", "G", "(Lkotlin/jvm/functions/Function2;)V", "", "index", "n0", "(I)V", "k", "Landroidx/paging/r2;", "", "l", "Z", "j0", "()Z", "isImmutable", "m", "i0", "isDetached", "S", "()Ljava/lang/Object;", "lastKey", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e5<T> extends r2<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final r2<T> f60059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f60060l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f60061m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(@qd.l r2<T> pagedList) {
        super(pagedList.X(), pagedList.M(), pagedList.U(), pagedList.h0().S(), pagedList.J());
        Intrinsics.p(pagedList, "pagedList");
        this.f60059k = pagedList;
        this.f60060l = true;
        this.f60061m = true;
    }

    @Override // androidx.paging.r2
    public void F() {
    }

    @Override // androidx.paging.r2
    public void G(@qd.l Function2<? super r1, ? super o1, Unit> callback) {
        Intrinsics.p(callback, "callback");
    }

    @Override // androidx.paging.r2
    @qd.m
    public Object S() {
        return this.f60059k.S();
    }

    @Override // androidx.paging.r2
    public boolean i0() {
        return this.f60061m;
    }

    @Override // androidx.paging.r2
    public boolean j0() {
        return this.f60060l;
    }

    @Override // androidx.paging.r2
    public void n0(int i10) {
    }
}