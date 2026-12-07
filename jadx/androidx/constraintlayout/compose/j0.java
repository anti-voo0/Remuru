package androidx.constraintlayout.compose;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ,\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJJ\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001cR>\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/constraintlayout/compose/j0;", "", "", "id", "type", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "a", "()Ljava/lang/String;", "b", "c", "()Ljava/util/HashMap;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroidx/constraintlayout/compose/j0;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "i", "(Ljava/lang/String;)V", "h", "k", "Ljava/util/HashMap;", "g", "j", "(Ljava/util/HashMap;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38090d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private String f38091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private String f38092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private HashMap<String, String> f38093c;

    public j0(@qd.l String str, @qd.l String str2, @qd.l HashMap<String, String> map) {
        this.f38091a = str;
        this.f38092b = str2;
        this.f38093c = map;
    }

    public static j0 e(j0 j0Var, String str, String str2, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = j0Var.f38091a;
        }
        if ((i10 & 2) != 0) {
            str2 = j0Var.f38092b;
        }
        if ((i10 & 4) != 0) {
            map = j0Var.f38093c;
        }
        j0Var.getClass();
        return new j0(str, str2, map);
    }

    @qd.l
    public final String a() {
        return this.f38091a;
    }

    @qd.l
    public final String b() {
        return this.f38092b;
    }

    @qd.l
    public final HashMap<String, String> c() {
        return this.f38093c;
    }

    @qd.l
    public final j0 d(@qd.l String str, @qd.l String str2, @qd.l HashMap<String, String> map) {
        return new j0(str, str2, map);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.g(this.f38091a, j0Var.f38091a) && Intrinsics.g(this.f38092b, j0Var.f38092b) && Intrinsics.g(this.f38093c, j0Var.f38093c);
    }

    @qd.l
    public final String f() {
        return this.f38091a;
    }

    @qd.l
    public final HashMap<String, String> g() {
        return this.f38093c;
    }

    @qd.l
    public final String h() {
        return this.f38092b;
    }

    public int hashCode() {
        return this.f38093c.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f38092b, this.f38091a.hashCode() * 31, 31);
    }

    public final void i(@qd.l String str) {
        this.f38091a = str;
    }

    public final void j(@qd.l HashMap<String, String> map) {
        this.f38093c = map;
    }

    public final void k(@qd.l String str) {
        this.f38092b = str;
    }

    @qd.l
    public String toString() {
        return "DesignElement(id=" + this.f38091a + ", type=" + this.f38092b + ", params=" + this.f38093c + ')';
    }
}