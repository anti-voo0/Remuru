package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkAnchor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR&\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/k;", "Landroidx/compose/runtime/g;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "()I", "c", "", "()Z", "valid", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class k implements androidx.compose.runtime.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30088b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30089a;

    public k(int i10) {
        this.f30089a = i10;
    }

    @Override // androidx.compose.runtime.g
    public boolean a() {
        return this.f30089a != -1;
    }

    public final int b() {
        return this.f30089a;
    }

    public final void c(int i10) {
        this.f30089a = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{ address: ");
        return android.support.v4.media.b.a(sb2, this.f30089a, " }");
    }
}