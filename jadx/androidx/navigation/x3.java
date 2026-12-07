package androidx.navigation;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: NavigatorProvider.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\u0006\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000*\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "T", "Landroidx/navigation/u3;", "Lkotlin/reflect/KClass;", "clazz", "a", "(Landroidx/navigation/u3;Lkotlin/reflect/KClass;)Landroidx/navigation/t3;", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavigatorProviderKt")
final /* synthetic */ class x3 {
    @qd.l
    public static final <T extends t3<? extends a2>> T a(@qd.l u3 u3Var, @qd.l KClass<T> clazz) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(clazz, "clazz");
        return (T) u3Var.e(JvmClassMappingKt.e(clazz));
    }
}