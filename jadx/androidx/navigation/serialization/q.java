package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.navigation.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RouteDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/navigation/serialization/q;", "Landroidx/navigation/serialization/a;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "", "", "Landroidx/navigation/g3;", "typeMap", "<init>", "(Landroid/os/Bundle;Ljava/util/Map;)V", "key", "", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "", "a", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRouteDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/SavedStateArgStore\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,186:1\n90#2:187\n*S KotlinDebug\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/SavedStateArgStore\n*L\n183#1:187\n*E\n"})
final class q extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Bundle f59350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, g3<?>> f59351b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@qd.l Bundle savedState, @qd.l Map<String, ? extends g3<?>> typeMap) {
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(typeMap, "typeMap");
        this.f59350a = savedState;
        this.f59351b = typeMap;
    }

    @Override // androidx.navigation.serialization.a
    public boolean a(@qd.l String key) {
        Intrinsics.p(key, "key");
        Bundle source = this.f59350a;
        Intrinsics.p(source, "source");
        return source.containsKey(key);
    }

    @Override // androidx.navigation.serialization.a
    @qd.m
    public Object b(@qd.l String key) {
        Intrinsics.p(key, "key");
        g3<?> g3Var = this.f59351b.get(key);
        if (g3Var != null) {
            return g3Var.b(this.f59350a, key);
        }
        return null;
    }
}