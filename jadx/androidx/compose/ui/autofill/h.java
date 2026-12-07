package androidx.compose.ui.autofill;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentType.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/autofill/h;", "Landroidx/compose/ui/autofill/z;", "", "", "androidAutofillHints", "<init>", "(Ljava/util/Set;)V", "other", "a", "(Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/autofill/z;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Set<String> f31729b;

    public h(@qd.l Set<String> set) {
        this.f31729b = set;
    }

    @Override // androidx.compose.ui.autofill.z
    @qd.l
    public z a(@qd.l z zVar) {
        Intrinsics.n(zVar, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return new h(SetsKt.C(this.f31729b, ((h) zVar).f31729b));
    }

    @qd.l
    public final Set<String> b() {
        return this.f31729b;
    }
}