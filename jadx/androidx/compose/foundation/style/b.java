package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/style/b;", "Landroidx/compose/foundation/style/k;", "", "styles", "<init>", "([Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/foundation/style/a0;", "", "a", "(Landroidx/compose/foundation/style/a0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "[Landroidx/compose/foundation/style/k;", "()[Landroidx/compose/foundation/style/k;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Style.kt\nandroidx/compose/foundation/style/CombinedStyle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class b implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12870c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k[] f12871b;

    public b(@qd.l k... kVarArr) {
        this.f12871b = kVarArr;
    }

    @Override // androidx.compose.foundation.style.k
    public void a(@qd.l a0 a0Var) {
        for (k kVar : this.f12871b) {
            kVar.a(a0Var);
        }
    }

    @qd.l
    public final k[] b() {
        return this.f12871b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return Arrays.equals(this.f12871b, ((b) obj).f12871b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f12871b);
    }
}