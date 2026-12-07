package androidx.savedstate.serialization;

import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedStateConfig.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/modules/f;", "b", "()Lkotlinx/serialization/modules/f;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateConfig.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,33:1\n31#2,2:34\n243#2:36\n243#2:37\n33#2:38\n*S KotlinDebug\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n*L\n26#1:34,2\n27#1:36\n28#1:37\n26#1:38\n*E\n"})
public final class g {
    @qd.l
    public static final kotlinx.serialization.modules.f b() {
        kotlinx.serialization.modules.g gVar = new kotlinx.serialization.modules.g();
        gVar.d(Reflection.d(Size.class), androidx.savedstate.serialization.serializers.p.f63140a);
        gVar.d(Reflection.d(SizeF.class), androidx.savedstate.serialization.serializers.o.f63138a);
        gVar.f(Reflection.d(SparseArray.class), new f());
        return gVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.j c(List argSerializers) {
        Intrinsics.p(argSerializers, "argSerializers");
        return new androidx.savedstate.serialization.serializers.r((kotlinx.serialization.j) CollectionsKt.G2(argSerializers));
    }
}