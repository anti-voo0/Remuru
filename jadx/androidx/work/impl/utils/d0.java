package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkRequestCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u0000 \u00052\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0006R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/work/impl/utils/d0;", "", "wrapped", "<init>", "(Ljava/lang/Object;)V", "b", "()Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/work/impl/utils/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "f", "Landroid/net/NetworkRequest;", "e", "()Landroid/net/NetworkRequest;", "networkRequest", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f65729b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f65730c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Object f65731a;

    /* JADX INFO: compiled from: NetworkRequestCompat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/utils/d0$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final String a() {
            return d0.f65730c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        String strI = androidx.work.d0.i("NetworkRequestCompat");
        Intrinsics.o(strI, "tagWithPrefix(\"NetworkRequestCompat\")");
        f65730c = strI;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d0() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    public static d0 d(d0 d0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = d0Var.f65731a;
        }
        d0Var.getClass();
        return new d0(obj);
    }

    @qd.m
    public final Object b() {
        return this.f65731a;
    }

    @qd.l
    public final d0 c(@qd.m Object obj) {
        return new d0(obj);
    }

    @qd.m
    @androidx.annotation.x0(21)
    public final NetworkRequest e() {
        return (NetworkRequest) this.f65731a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.g(this.f65731a, ((d0) obj).f65731a);
    }

    @qd.m
    public final Object f() {
        return this.f65731a;
    }

    public int hashCode() {
        Object obj = this.f65731a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @qd.l
    public String toString() {
        return androidx.compose.foundation.text.modifiers.g.a(new StringBuilder("NetworkRequestCompat(wrapped="), this.f65731a, ')');
    }

    public d0(@qd.m Object obj) {
        this.f65731a = obj;
    }

    public /* synthetic */ d0(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}