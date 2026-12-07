package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.c1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a;\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001aE\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00012\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a!\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\t\u001aC\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"T", "Landroidx/navigation/g3;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "d", "(Landroidx/navigation/g3;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "previousValue", "e", "(Landroidx/navigation/g3;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "type", "a", "(Ljava/lang/String;)Landroidx/navigation/g3;", "", "b", "c", "(Ljava/lang/Object;)Landroidx/navigation/g3;", "f", "g", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/NavTypeKt\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,897:1\n90#2:898\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/NavTypeKt\n*L\n316#1:898\n*E\n"})
public final class h3 {
    @qd.m
    public static final g3<?> a(@qd.m String str) {
        g3<Integer> g3Var = g3.f59070d;
        if (Intrinsics.g(g3Var.c(), str)) {
            return g3Var;
        }
        g3 g3Var2 = g3.f59072f;
        if (Intrinsics.g(g3Var2.c(), str)) {
            return g3Var2;
        }
        g3<List<Integer>> g3Var3 = g3.f59073g;
        if (Intrinsics.g(g3Var3.c(), str)) {
            return g3Var3;
        }
        g3<Long> g3Var4 = g3.f59074h;
        if (Intrinsics.g(g3Var4.c(), str)) {
            return g3Var4;
        }
        g3 g3Var5 = g3.f59075i;
        if (Intrinsics.g(g3Var5.c(), str)) {
            return g3Var5;
        }
        g3<List<Long>> g3Var6 = g3.f59076j;
        if (Intrinsics.g(g3Var6.c(), str)) {
            return g3Var6;
        }
        g3<Boolean> g3Var7 = g3.f59080n;
        if (Intrinsics.g(g3Var7.c(), str)) {
            return g3Var7;
        }
        g3 g3Var8 = g3.f59081o;
        if (Intrinsics.g(g3Var8.c(), str)) {
            return g3Var8;
        }
        g3<List<Boolean>> g3Var9 = g3.f59082p;
        if (Intrinsics.g(g3Var9.c(), str)) {
            return g3Var9;
        }
        g3<String> g3Var10 = g3.f59083q;
        if (Intrinsics.g(g3Var10.c(), str)) {
            return g3Var10;
        }
        g3 g3Var11 = g3.f59084r;
        if (Intrinsics.g(g3Var11.c(), str)) {
            return g3Var11;
        }
        g3<List<String>> g3Var12 = g3.f59085s;
        if (Intrinsics.g(g3Var12.c(), str)) {
            return g3Var12;
        }
        g3<Float> g3Var13 = g3.f59077k;
        if (Intrinsics.g(g3Var13.c(), str)) {
            return g3Var13;
        }
        g3 g3Var14 = g3.f59078l;
        if (Intrinsics.g(g3Var14.c(), str)) {
            return g3Var14;
        }
        g3<List<Float>> g3Var15 = g3.f59079m;
        if (Intrinsics.g(g3Var15.c(), str)) {
            return g3Var15;
        }
        return null;
    }

    @qd.l
    public static final g3<Object> b(@qd.l String value) {
        Intrinsics.p(value, "value");
        try {
            try {
                try {
                    try {
                        g3<Integer> g3Var = g3.f59070d;
                        g3Var.o(value);
                        return g3Var;
                    } catch (IllegalArgumentException unused) {
                        g3<Float> g3Var2 = g3.f59077k;
                        g3Var2.o(value);
                        return g3Var2;
                    }
                } catch (IllegalArgumentException unused2) {
                    g3<Long> g3Var3 = g3.f59074h;
                    g3Var3.o(value);
                    return g3Var3;
                }
            } catch (IllegalArgumentException unused3) {
                g3<String> g3Var4 = g3.f59083q;
                Intrinsics.n(g3Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return g3Var4;
            }
        } catch (IllegalArgumentException unused4) {
            g3<Boolean> g3Var5 = g3.f59080n;
            g3Var5.o(value);
            return g3Var5;
        }
    }

    @qd.m
    public static final g3<Object> c(@qd.m Object obj) {
        if (obj instanceof Integer) {
            g3<Integer> g3Var = g3.f59070d;
            Intrinsics.n(g3Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var;
        }
        if (obj instanceof int[]) {
            g3<int[]> g3Var2 = g3.f59072f;
            Intrinsics.n(g3Var2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var2;
        }
        if (obj instanceof Long) {
            g3<Long> g3Var3 = g3.f59074h;
            Intrinsics.n(g3Var3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var3;
        }
        if (obj instanceof long[]) {
            g3<long[]> g3Var4 = g3.f59075i;
            Intrinsics.n(g3Var4, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var4;
        }
        if (obj instanceof Float) {
            g3<Float> g3Var5 = g3.f59077k;
            Intrinsics.n(g3Var5, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var5;
        }
        if (obj instanceof float[]) {
            g3<float[]> g3Var6 = g3.f59078l;
            Intrinsics.n(g3Var6, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var6;
        }
        if (obj instanceof Boolean) {
            g3<Boolean> g3Var7 = g3.f59080n;
            Intrinsics.n(g3Var7, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var7;
        }
        if (obj instanceof boolean[]) {
            g3<boolean[]> g3Var8 = g3.f59081o;
            Intrinsics.n(g3Var8, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return g3Var8;
        }
        if (!(obj instanceof String) && obj != null) {
            return null;
        }
        g3<String> g3Var9 = g3.f59083q;
        Intrinsics.n(g3Var9, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
        return g3Var9;
    }

    public static final <T> T d(@qd.l g3<T> g3Var, @qd.l Bundle bundle, @qd.l String key, @qd.l String value) {
        Intrinsics.p(g3Var, "<this>");
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        T tO = g3Var.o(value);
        g3Var.k(bundle, key, tO);
        return tO;
    }

    public static final <T> T e(@qd.l g3<T> g3Var, @qd.l Bundle bundle, @qd.l String str, @qd.m String str2, T t10) {
        Intrinsics.p(g3Var, "<this>");
        if (!n.a(bundle, "bundle", str, "key", str)) {
            throw new IllegalArgumentException("There is no previous value in this savedState.");
        }
        if (str2 == null) {
            return t10;
        }
        T tJ = g3Var.j(str2, t10);
        g3Var.k(bundle, str, tJ);
        return tJ;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <T> T f(@qd.l g3<T> g3Var, @qd.l Bundle bundle, @qd.l String key, @qd.l String value) {
        Intrinsics.p(g3Var, "<this>");
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        return g3Var.g(bundle, key, j3.f59207a.a(value));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <T> T g(@qd.l g3<T> g3Var, @qd.l Bundle bundle, @qd.l String key, @qd.l String value, T t10) {
        Intrinsics.p(g3Var, "<this>");
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        return g3Var.h(bundle, key, j3.f59207a.a(value), t10);
    }
}