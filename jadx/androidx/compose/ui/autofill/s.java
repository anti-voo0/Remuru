package androidx.compose.ui.autofill;

import androidx.compose.runtime.internal.y0;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Autofill.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "\n        Use the new semantics-based Autofill APIs androidx.compose.ui.autofill.ContentType and\n        androidx.compose.ui.autofill.ContentDataType instead.\n        ")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010\u0013¨\u0006\""}, d2 = {"Landroidx/compose/ui/autofill/s;", "", "", "Landroidx/compose/ui/autofill/v;", "autofillTypes", "Lo0/j;", "boundingBox", "Lkotlin/Function1;", "", "", "onFill", "<init>", "(Ljava/util/List;Lo0/j;Lkotlin/jvm/functions/Function1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lo0/j;", "()Lo0/j;", "e", "(Lo0/j;)V", "c", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "I", "id", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31742e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<v> f31743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private o0.j f31744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<String, Unit> f31745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31746d;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@qd.l List<? extends v> list, @qd.m o0.j jVar, @qd.m Function1<? super String, Unit> function1) {
        this.f31743a = list;
        this.f31744b = jVar;
        this.f31745c = function1;
        this.f31746d = androidx.compose.ui.semantics.y.d();
    }

    @qd.l
    public final List<v> a() {
        return this.f31743a;
    }

    @qd.m
    public final o0.j b() {
        return this.f31744b;
    }

    public final int c() {
        return this.f31746d;
    }

    @qd.m
    public final Function1<String, Unit> d() {
        return this.f31745c;
    }

    public final void e(@qd.m o0.j jVar) {
        this.f31744b = jVar;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.g(this.f31743a, sVar.f31743a) && Intrinsics.g(this.f31744b, sVar.f31744b) && this.f31745c == sVar.f31745c;
    }

    public int hashCode() {
        int iHashCode = this.f31743a.hashCode() * 31;
        o0.j jVar = this.f31744b;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        Function1<String, Unit> function1 = this.f31745c;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public s(List list, o0.j jVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? EmptyList.f107855a : list, (i10 & 2) != 0 ? null : jVar, function1);
    }
}