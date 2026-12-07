package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavArgument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001dB;\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010'\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b&\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b\u001d\u0010)¨\u0006*"}, d2 = {"Landroidx/navigation/k0;", "", "Landroidx/navigation/g3;", "type", "", "isNullable", "defaultValue", "defaultValuePresent", "unknownDefaultValuePresent", "<init>", "(Landroidx/navigation/g3;ZLjava/lang/Object;ZZ)V", "", "name", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "f", "(Ljava/lang/String;Landroid/os/Bundle;)V", "g", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/navigation/g3;", "b", "()Landroidx/navigation/g3;", "Z", "e", "()Z", "c", "isDefaultValuePresent", "d", "isDefaultValueUnknown", "Ljava/lang/Object;", "()Ljava/lang/Object;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavArgument.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavArgument.kt\nandroidx/navigation/NavArgument\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,239:1\n90#2:240\n*S KotlinDebug\n*F\n+ 1 NavArgument.kt\nandroidx/navigation/NavArgument\n*L\n86#1:240\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g3<Object> f59208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f59210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f59211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Object f59212e;

    /* JADX INFO: compiled from: NavArgument.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/navigation/k0$a;", "", "<init>", "()V", "T", "Landroidx/navigation/g3;", "type", "d", "(Landroidx/navigation/g3;)Landroidx/navigation/k0$a;", "", "isNullable", "c", "(Z)Landroidx/navigation/k0$a;", "defaultValue", "b", "(Ljava/lang/Object;)Landroidx/navigation/k0$a;", "unknownDefaultValuePresent", "e", "Landroidx/navigation/k0;", "a", "()Landroidx/navigation/k0;", "Landroidx/navigation/g3;", "Z", "Ljava/lang/Object;", "defaultValuePresent", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private g3<Object> f59213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f59214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private Object f59215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f59216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f59217e;

        @qd.l
        public final k0 a() {
            g3<Object> g3VarC = this.f59213a;
            if (g3VarC == null) {
                g3VarC = g3.f59069c.c(this.f59215c);
            }
            return new k0(g3VarC, this.f59214b, this.f59215c, this.f59216d, this.f59217e);
        }

        @qd.l
        public final a b(@qd.m Object obj) {
            this.f59215c = obj;
            this.f59216d = true;
            return this;
        }

        @qd.l
        public final a c(boolean z10) {
            this.f59214b = z10;
            return this;
        }

        @qd.l
        public final <T> a d(@qd.l g3<T> type) {
            Intrinsics.p(type, "type");
            this.f59213a = type;
            return this;
        }

        @qd.l
        public final a e(boolean z10) {
            this.f59217e = z10;
            return this;
        }
    }

    public k0(@qd.l g3<Object> type, boolean z10, @qd.m Object obj, boolean z11, boolean z12) {
        Intrinsics.p(type, "type");
        if (!type.f() && z10) {
            throw new IllegalArgumentException((type.c() + " does not allow nullable values").toString());
        }
        if (!z10 && z11 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.c() + " has null value but is not nullable.").toString());
        }
        this.f59208a = type;
        this.f59209b = z10;
        this.f59212e = obj;
        this.f59210c = z11 || z12;
        this.f59211d = z12;
    }

    @qd.m
    public final Object a() {
        return this.f59212e;
    }

    @qd.l
    public final g3<Object> b() {
        return this.f59208a;
    }

    public final boolean c() {
        return this.f59210c;
    }

    public final boolean d() {
        return this.f59211d;
    }

    public final boolean e() {
        return this.f59209b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k0.class == obj.getClass()) {
            k0 k0Var = (k0) obj;
            if (this.f59209b != k0Var.f59209b || this.f59210c != k0Var.f59210c || !Intrinsics.g(this.f59208a, k0Var.f59208a)) {
                return false;
            }
            Object obj2 = this.f59212e;
            if (obj2 != null) {
                return Intrinsics.g(obj2, k0Var.f59212e);
            }
            if (k0Var.f59212e == null) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void f(@qd.l String name, @qd.l Bundle bundle) {
        Object obj;
        Intrinsics.p(name, "name");
        Intrinsics.p(bundle, "bundle");
        if (!this.f59210c || (obj = this.f59212e) == null) {
            return;
        }
        this.f59208a.k(bundle, name, obj);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean g(@qd.l String name, @qd.l Bundle bundle) {
        Intrinsics.p(name, "name");
        Intrinsics.p(bundle, "bundle");
        if (!this.f59209b && bundle.containsKey(name) && androidx.savedstate.f.C0(bundle, name)) {
            return false;
        }
        try {
            this.f59208a.b(bundle, name);
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public int hashCode() {
        int iHashCode = ((((this.f59208a.hashCode() * 31) + (this.f59209b ? 1 : 0)) * 31) + (this.f59210c ? 1 : 0)) * 31;
        Object obj = this.f59212e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((ClassReference) Reflection.d(k0.class)).V());
        sb2.append(" Type: " + this.f59208a);
        sb2.append(" Nullable: " + this.f59209b);
        if (this.f59210c) {
            sb2.append(" DefaultValue: " + this.f59212e);
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }
}