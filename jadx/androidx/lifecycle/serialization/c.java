package androidx.lifecycle.serialization;

import androidx.lifecycle.m1;
import androidx.savedstate.serialization.h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlinx.serialization.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SavedStateHandleDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a[\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"", "T", "Landroidx/lifecycle/m1;", "", "key", "Landroidx/savedstate/serialization/h;", "configuration", "Lkotlin/Function0;", "init", "Lkotlin/properties/ReadWriteProperty;", "a", "(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;", "Lkotlinx/serialization/j;", "serializer", "b", "(Landroidx/lifecycle/m1;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final <T> ReadWriteProperty<Object, T> a(m1 m1Var, String str, h configuration, Function0<? extends T> init) {
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        Intrinsics.P();
        throw null;
    }

    @l
    public static final <T> ReadWriteProperty<Object, T> b(@l m1 m1Var, @l j<T> serializer, @m String str, @l h configuration, @l Function0<? extends T> init) {
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        return new b(m1Var, serializer, str, configuration, init);
    }

    public static ReadWriteProperty c(m1 m1Var, String str, h configuration, Function0 init, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = h.f63094e;
        }
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ ReadWriteProperty d(m1 m1Var, j jVar, String str, h hVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            hVar = h.f63094e;
        }
        return b(m1Var, jVar, str, hVar, function0);
    }
}