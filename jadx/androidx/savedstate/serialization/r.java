package androidx.savedstate.serialization;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: compiled from: SavedStateRegistryOwnerDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a[\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"", "T", "Landroidx/savedstate/m;", "", "key", "Landroidx/savedstate/serialization/h;", "configuration", "Lkotlin/Function0;", "init", "Lkotlin/properties/ReadWriteProperty;", "a", "(Landroidx/savedstate/m;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;", "Lkotlinx/serialization/j;", "serializer", "b", "(Landroidx/savedstate/m;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {
    public static final <T> ReadWriteProperty<Object, T> a(androidx.savedstate.m mVar, String str, h configuration, Function0<? extends T> init) {
        Intrinsics.p(mVar, "<this>");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T> ReadWriteProperty<Object, T> b(@qd.l androidx.savedstate.m mVar, @qd.l kotlinx.serialization.j<T> serializer, @qd.m String str, @qd.l h configuration, @qd.l Function0<? extends T> init) {
        Intrinsics.p(mVar, "<this>");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        return new q(mVar.getSavedStateRegistry(), serializer, str, configuration, init);
    }

    public static ReadWriteProperty c(androidx.savedstate.m mVar, String str, h configuration, Function0 init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = h.f63094e;
        }
        Intrinsics.p(mVar, "<this>");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ ReadWriteProperty d(androidx.savedstate.m mVar, kotlinx.serialization.j jVar, String str, h hVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            hVar = h.f63094e;
        }
        return b(mVar, jVar, str, hVar, function0);
    }
}