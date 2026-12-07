package androidx.compose.runtime.composer.gapbuffer;

import kotlin.Metadata;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/a;", "Landroidx/compose/runtime/composer/gapbuffer/t;", "", "group", "<init>", "(I)V", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/n;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29609a;

    public a(int i10) {
        super(null);
        this.f29609a = i10;
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.t
    @qd.l
    public Object a(@qd.l n nVar) {
        return nVar.Y(this.f29609a);
    }

    public final int b() {
        return this.f29609a;
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof a) && ((a) obj).f29609a == this.f29609a;
    }

    public int hashCode() {
        return this.f29609a * 31;
    }
}