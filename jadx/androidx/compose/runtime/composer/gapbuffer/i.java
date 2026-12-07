package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/i;", "", "", "key", "objectKey", "location", "nodes", "index", "<init>", "(ILjava/lang/Object;III)V", "a", "I", "b", "()I", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "c", "d", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f29755f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f29757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29760e;

    public i(int i10, @qd.m Object obj, int i11, int i12, int i13) {
        this.f29756a = i10;
        this.f29757b = obj;
        this.f29758c = i11;
        this.f29759d = i12;
        this.f29760e = i13;
    }

    public final int a() {
        return this.f29760e;
    }

    public final int b() {
        return this.f29756a;
    }

    public final int c() {
        return this.f29758c;
    }

    public final int d() {
        return this.f29759d;
    }

    @qd.m
    public final Object e() {
        return this.f29757b;
    }
}