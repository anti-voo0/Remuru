package androidx.paging;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemSnapshotList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B)\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010¨\u0006\u0018"}, d2 = {"Landroidx/paging/c1;", "T", "Lkotlin/collections/AbstractList;", "", "placeholdersBefore", "placeholdersAfter", "", "items", "<init>", "(IILjava/util/List;)V", "index", "get", "(I)Ljava/lang/Object;", "c", "I", "l", "()I", "d", "j", "e", "Ljava/util/List;", "i", "()Ljava/util/List;", "size", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c1<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f59734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f59735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<T> f59736e;

    /* JADX WARN: Multi-variable type inference failed */
    public c1(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @qd.l List<? extends T> items) {
        Intrinsics.p(items, "items");
        this.f59734c = i10;
        this.f59735d = i11;
        this.f59736e = items;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f59736e.size() + this.f59734c + this.f59735d;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @qd.m
    public T get(int i10) {
        if (i10 >= 0 && i10 < this.f59734c) {
            return null;
        }
        int i11 = this.f59734c;
        if (i10 < this.f59736e.size() + i11 && i11 <= i10) {
            return this.f59736e.get(i10 - this.f59734c);
        }
        int size = this.f59736e.size() + this.f59734c;
        if (i10 < c() && size <= i10) {
            return null;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Illegal attempt to access index ", i10, " in ItemSnapshotList of size ");
        sbA.append(c());
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @qd.l
    public final List<T> i() {
        return this.f59736e;
    }

    public final int j() {
        return this.f59735d;
    }

    public final int l() {
        return this.f59734c;
    }
}