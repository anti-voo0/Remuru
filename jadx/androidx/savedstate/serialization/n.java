package androidx.savedstate.serialization;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.b0;

/* JADX INFO: compiled from: SavedStateEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0002\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "T", "value", "Landroidx/savedstate/serialization/h;", "configuration", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "a", "(Ljava/lang/Object;Landroidx/savedstate/serialization/h;)Landroid/os/Bundle;", "Lkotlinx/serialization/b0;", "serializer", "c", "(Lkotlinx/serialization/b0;Ljava/lang/Object;Landroidx/savedstate/serialization/h;)Landroid/os/Bundle;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoderKt\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,281:1\n27#2:282\n46#2:283\n32#2,4:284\n31#2,7:294\n126#3:288\n153#3,3:289\n37#4,2:292\n1#5:301\n106#6:302\n46#7:303\n*S KotlinDebug\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoderKt\n*L\n67#1:282\n67#1:283\n67#1:284,4\n67#1:294,7\n67#1:288\n67#1:289,3\n67#1:292,2\n67#1:301\n67#1:302\n67#1:303\n*E\n"})
public final class n {
    public static final <T> Bundle a(T value, h configuration) {
        Intrinsics.p(value, "value");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.P();
        throw null;
    }

    @JvmOverloads
    @qd.l
    public static final <T> Bundle b(@qd.l b0<? super T> serializer, @qd.l T value) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(value, "value");
        return e(serializer, value, null, 4, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T> Bundle c(@qd.l b0<? super T> serializer, @qd.l T value, @qd.l h configuration) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(value, "value");
        Intrinsics.p(configuration, "configuration");
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        new m(bundleB, configuration).d(serializer, value);
        return bundleB;
    }

    public static Bundle d(Object value, h configuration, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            configuration = h.f63094e;
        }
        Intrinsics.p(value, "value");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ Bundle e(b0 b0Var, Object obj, h hVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            hVar = h.f63094e;
        }
        return c(b0Var, obj, hVar);
    }
}