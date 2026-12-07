package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.o0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkAnchor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\b*\u00020\u00042\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0012\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/g;", "Landroidx/compose/runtime/composer/linkbuffer/k;", "c", "(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;", "Landroidx/compose/runtime/composer/linkbuffer/t;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "handle", "Landroidx/compose/runtime/composer/linkbuffer/a;", "a", "(Landroidx/compose/runtime/composer/linkbuffer/t;J)Landroidx/compose/runtime/composer/linkbuffer/a;", "anchorHandle", "", "f", "(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/a;)Z", "Landroidx/compose/runtime/composer/linkbuffer/k;", "e", "()Landroidx/compose/runtime/composer/linkbuffer/k;", "NullAnchor", "b", "d", "LazyAnchor", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final k f30092a = new k(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final k f30093b = new k(0);

    @qd.l
    public static final a a(@qd.l t tVar, long j10) {
        return new a(b(tVar, (int) j10), b(tVar, (int) (j10 >>> 32)));
    }

    private static final k b(t tVar, int i10) {
        return i10 != -1 ? i10 != 0 ? tVar.e(i10) : f30093b : f30092a;
    }

    @qd.l
    public static final k c(@qd.l androidx.compose.runtime.g gVar) {
        k kVar = gVar instanceof k ? (k) gVar : null;
        if (kVar != null) {
            return kVar;
        }
        throw o0.a("Inconsistent composition");
    }

    @qd.l
    public static final k d() {
        return f30093b;
    }

    @qd.l
    public static final k e() {
        return f30092a;
    }

    public static final boolean f(@qd.l t tVar, @qd.l a aVar) {
        return aVar.b(tVar);
    }
}