package androidx.savedstate.serialization;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0007\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "T", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "Landroidx/savedstate/serialization/h;", "configuration", "a", "(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)Ljava/lang/Object;", "Lkotlinx/serialization/e;", "deserializer", "c", "(Lkotlinx/serialization/e;Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)Ljava/lang/Object;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    public static final <T> T a(Bundle savedState, h configuration) {
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.P();
        throw null;
    }

    @JvmOverloads
    @qd.l
    public static final <T> T b(@qd.l kotlinx.serialization.e<? extends T> deserializer, @qd.l Bundle savedState) {
        Intrinsics.p(deserializer, "deserializer");
        Intrinsics.p(savedState, "savedState");
        return (T) e(deserializer, savedState, null, 4, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T> T c(@qd.l kotlinx.serialization.e<? extends T> deserializer, @qd.l Bundle savedState, @qd.l h configuration) {
        Intrinsics.p(deserializer, "deserializer");
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(configuration, "configuration");
        return (T) new j(savedState, configuration).E(deserializer);
    }

    public static Object d(Bundle savedState, h configuration, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = h.f63094e;
        }
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ Object e(kotlinx.serialization.e eVar, Bundle bundle, h hVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            hVar = h.f63094e;
        }
        return c(eVar, bundle, hVar);
    }
}