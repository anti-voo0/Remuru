package androidx.navigation;

import android.annotation.SuppressLint;
import androidx.annotation.c1;
import androidx.navigation.t3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigatorProvider.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00102\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u00028\u0000\"\f\b\u0000\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00028\u0000\"\f\b\u0000\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R%\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u00040\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/navigation/u3;", "", "<init>", "()V", "Landroidx/navigation/t3;", "T", "Ljava/lang/Class;", "navigatorClass", "e", "(Ljava/lang/Class;)Landroidx/navigation/t3;", "", "name", "f", "(Ljava/lang/String;)Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "navigator", "b", "(Landroidx/navigation/t3;)Landroidx/navigation/t3;", "c", "(Ljava/lang/String;Landroidx/navigation/t3;)Landroidx/navigation/t3;", "", "a", "Ljava/util/Map;", "_navigators", "", "g", "()Ljava/util/Map;", "navigators", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"TypeParameterUnusedInFormals"})
@SourceDebugExtension({"SMAP\nNavigatorProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public class u3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f59369b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Map<Class<?>, String> f59370c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, t3<? extends a2>> f59371a = new LinkedHashMap();

    /* JADX INFO: compiled from: NavigatorProvider.android.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u0001¢\u0006\u0004\b\f\u0010\rR&\u0010\u000f\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/navigation/u3$a;", "", "<init>", "()V", "", "name", "", "b", "(Ljava/lang/String;)Z", "Ljava/lang/Class;", "Landroidx/navigation/t3;", "navigatorClass", "a", "(Ljava/lang/Class;)Ljava/lang/String;", "", "annotationNames", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final String a(@qd.l Class<? extends t3<?>> navigatorClass) {
            Intrinsics.p(navigatorClass, "navigatorClass");
            String strValue = (String) u3.f59370c.get(navigatorClass);
            if (strValue == null) {
                t3.b bVar = (t3.b) navigatorClass.getAnnotation(t3.b.class);
                strValue = bVar != null ? bVar.value() : null;
                if (!b(strValue)) {
                    throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(navigatorClass.getSimpleName()).toString());
                }
                u3.f59370c.put(navigatorClass, strValue);
            }
            Intrinsics.m(strValue);
            return strValue;
        }

        public final boolean b(@qd.m String str) {
            return str != null && str.length() > 0;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @qd.l
    public static final String d(@qd.l Class<? extends t3<?>> cls) {
        return f59369b.a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final t3<? extends a2> b(@qd.l t3<? extends a2> navigator) {
        Intrinsics.p(navigator, "navigator");
        return c(f59369b.a(navigator.getClass()), navigator);
    }

    @qd.m
    @androidx.annotation.i
    public t3<? extends a2> c(@qd.l String name, @qd.l t3<? extends a2> navigator) {
        Intrinsics.p(name, "name");
        Intrinsics.p(navigator, "navigator");
        if (!f59369b.b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        t3<? extends a2> t3Var = this.f59371a.get(name);
        if (Intrinsics.g(t3Var, navigator)) {
            return navigator;
        }
        boolean z10 = false;
        if (t3Var != null && t3Var.f()) {
            z10 = true;
        }
        if (z10) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + t3Var).toString());
        }
        if (!navigator.f()) {
            return this.f59371a.put(name, navigator);
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    @androidx.annotation.i
    @qd.l
    public final <T extends t3<?>> T e(@qd.l Class<T> navigatorClass) {
        Intrinsics.p(navigatorClass, "navigatorClass");
        return (T) f(f59369b.a(navigatorClass));
    }

    @androidx.annotation.i
    @qd.l
    public <T extends t3<?>> T f(@qd.l String name) {
        Intrinsics.p(name, "name");
        if (!f59369b.b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        t3<? extends a2> t3Var = this.f59371a.get(name);
        if (t3Var != null) {
            return t3Var;
        }
        throw new IllegalStateException(android.support.v4.media.d.a("Could not find Navigator with name \"", name, "\". You must call NavController.addNavigator() for each navigation type."));
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Map<String, t3<? extends a2>> g() {
        return MapsKt.D0(this.f59371a);
    }
}