package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkAnchor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/a;", "", "Landroidx/compose/runtime/composer/linkbuffer/k;", "groupAnchor", "contextAnchor", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "anchor", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)Z", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "c", "()J", "", "toString", "()Ljava/lang/String;", "b", "(Landroidx/compose/runtime/composer/linkbuffer/t;)Z", "Landroidx/compose/runtime/composer/linkbuffer/k;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLinkAnchor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,80:1\n70#2:81\n*S KotlinDebug\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n*L\n52#1:81\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f29874c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k f29875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k f29876b;

    public a(@qd.l k kVar, @qd.l k kVar2) {
        this.f29875a = kVar;
        this.f29876b = kVar2;
    }

    private final boolean a(t tVar, k kVar) {
        if (Intrinsics.g(kVar, l.e()) || Intrinsics.g(kVar, l.d())) {
            return true;
        }
        return tVar.y(kVar);
    }

    public final boolean b(@qd.l t tVar) {
        return a(tVar, this.f29875a) && a(tVar, this.f29876b);
    }

    public final long c() {
        int iB = this.f29876b.b();
        int iB2 = this.f29875a.b();
        long j10 = ((long) iB) << 32;
        UInt.h(iB2);
        return (((long) iB2) & 4294967295L) | j10;
    }

    @qd.l
    public String toString() {
        return super.toString() + ": " + this.f29875a.b() + ':' + this.f29876b.b();
    }
}