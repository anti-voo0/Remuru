package androidx.compose.runtime.composer.linkbuffer;

import kotlin.Metadata;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/b;", "Landroidx/compose/runtime/composer/linkbuffer/i0;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "<init>", "(I)V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/t;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class b extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29880a;

    public b(int i10) {
        super(null);
        this.f29880a = i10;
    }

    @Override // androidx.compose.runtime.composer.linkbuffer.i0
    @qd.l
    public Object a(@qd.l t tVar) {
        return tVar.e(this.f29880a);
    }

    public final int b() {
        return this.f29880a;
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof b) && ((b) obj).f29880a == this.f29880a;
    }

    public int hashCode() {
        return this.f29880a * 31;
    }
}