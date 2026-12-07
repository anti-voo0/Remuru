package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001a\u0010\t¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/internal/t1;", "", "", "patternWithDelimiters", "", "delimiter", "<init>", "(Ljava/lang/String;C)V", "a", "()Ljava/lang/String;", "b", "()C", "c", "(Ljava/lang/String;C)Landroidx/compose/material3/internal/t1;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "C", "e", "g", "patternWithoutDelimiters", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23493d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f23494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f23495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f23496c;

    public t1(@qd.l String str, char c10) {
        this.f23494a = str;
        this.f23495b = c10;
        this.f23496c = StringsKt.z2(str, String.valueOf(c10), "", false, 4, null);
    }

    public static t1 d(t1 t1Var, String str, char c10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = t1Var.f23494a;
        }
        if ((i10 & 2) != 0) {
            c10 = t1Var.f23495b;
        }
        t1Var.getClass();
        return new t1(str, c10);
    }

    @qd.l
    public final String a() {
        return this.f23494a;
    }

    public final char b() {
        return this.f23495b;
    }

    @qd.l
    public final t1 c(@qd.l String str, char c10) {
        return new t1(str, c10);
    }

    public final char e() {
        return this.f23495b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return Intrinsics.g(this.f23494a, t1Var.f23494a) && this.f23495b == t1Var.f23495b;
    }

    @qd.l
    public final String f() {
        return this.f23494a;
    }

    @qd.l
    public final String g() {
        return this.f23496c;
    }

    public int hashCode() {
        return Character.hashCode(this.f23495b) + (this.f23494a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f23494a + ", delimiter=" + this.f23495b + ')';
    }
}