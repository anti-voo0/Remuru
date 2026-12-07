package androidx.navigation;

import kotlin.Metadata;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/navigation/w3", "androidx/navigation/x3"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class v3 {
    @qd.l
    public static final <T extends t3<? extends a2>> T a(@qd.l u3 u3Var, @qd.l String str) {
        return (T) w3.a(u3Var, str);
    }

    @qd.l
    public static final <T extends t3<? extends a2>> T b(@qd.l u3 u3Var, @qd.l KClass<T> kClass) {
        return (T) x3.a(u3Var, kClass);
    }

    public static final void c(@qd.l u3 u3Var, @qd.l t3<? extends a2> t3Var) {
        w3.b(u3Var, t3Var);
    }

    @qd.m
    public static final t3<? extends a2> d(@qd.l u3 u3Var, @qd.l String str, @qd.l t3<? extends a2> t3Var) {
        return w3.c(u3Var, str, t3Var);
    }
}