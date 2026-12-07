package androidx.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NamedNavArgument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/navigation/c0;", "", "", "name", "Landroidx/navigation/k0;", "argument", "<init>", "(Ljava/lang/String;Landroidx/navigation/k0;)V", "a", "()Ljava/lang/String;", "b", "()Landroidx/navigation/k0;", "Ljava/lang/String;", "d", "Landroidx/navigation/k0;", "c", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f58680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k0 f58681b;

    public c0(@qd.l String name, @qd.l k0 argument) {
        Intrinsics.p(name, "name");
        Intrinsics.p(argument, "argument");
        this.f58680a = name;
        this.f58681b = argument;
    }

    @qd.l
    public final String a() {
        return this.f58680a;
    }

    @qd.l
    public final k0 b() {
        return this.f58681b;
    }

    @qd.l
    public final k0 c() {
        return this.f58681b;
    }

    @qd.l
    public final String d() {
        return this.f58680a;
    }
}