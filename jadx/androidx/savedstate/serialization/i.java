package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.savedstate.serialization.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedStateConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Landroidx/savedstate/serialization/h;", "from", "Lkotlin/Function1;", "Landroidx/savedstate/serialization/h$a;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "a", "(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;)Landroidx/savedstate/serialization/h;", "Lkotlinx/serialization/modules/f;", "Lkotlinx/serialization/modules/f;", "DEFAULT_SERIALIZERS_MODULE", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,138:1\n31#2,2:139\n243#2:141\n33#2:142\n*S KotlinDebug\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n*L\n137#1:139,2\n137#1:141\n137#1:142\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.modules.f f63101a;

    static {
        kotlinx.serialization.modules.g gVar = new kotlinx.serialization.modules.g();
        gVar.d(Reflection.d(Bundle.class), androidx.savedstate.serialization.serializers.n.f63136a);
        f63101a = kotlinx.serialization.modules.k.d(gVar.g(), g.b());
    }

    @JvmOverloads
    @qd.l
    public static final h a(@qd.l h from, @qd.l Function1<? super h.a, Unit> builderAction) {
        Intrinsics.p(from, "from");
        Intrinsics.p(builderAction, "builderAction");
        h.a aVar = new h.a(from);
        builderAction.invoke(aVar);
        return aVar.a();
    }

    @JvmOverloads
    @qd.l
    public static final h b(@qd.l Function1<? super h.a, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        return c(null, builderAction, 1, null);
    }

    public static /* synthetic */ h c(h hVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = h.f63094e;
        }
        return a(hVar, function1);
    }
}