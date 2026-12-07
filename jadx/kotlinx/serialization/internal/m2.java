package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.j;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aP\u0010\n\u001a\u00020\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00028\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "SD", "", "other", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "otherDescriptor", "", "typeParamsAreEqual", "a", "(Lkotlinx/serialization/descriptors/f;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "", "typeParams", "", "b", "(Lkotlinx/serialization/descriptors/f;[Lkotlinx/serialization/descriptors/f;)I", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n160#2:135\n160#2:139\n1797#3,3:136\n1797#3,3:140\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n128#1:135\n129#1:139\n128#1:136,3\n129#1:140,3\n*E\n"})
public final class m2 {
    public static final <SD extends kotlinx.serialization.descriptors.f> boolean a(SD sd2, Object obj, Function1<? super SD, Boolean> typeParamsAreEqual) {
        Intrinsics.p(sd2, "<this>");
        Intrinsics.p(typeParamsAreEqual, "typeParamsAreEqual");
        if (sd2 == obj) {
            return true;
        }
        Intrinsics.P();
        throw null;
    }

    public static final int b(@qd.l kotlinx.serialization.descriptors.f fVar, @qd.l kotlinx.serialization.descriptors.f[] typeParams) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(typeParams, "typeParams");
        int iHashCode = (fVar.h().hashCode() * 31) + Arrays.hashCode(typeParams);
        j.c cVar = (j.c) kotlinx.serialization.descriptors.j.a(fVar);
        Iterator<kotlinx.serialization.descriptors.f> it = cVar.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            j.a aVar = (j.a) it;
            int iHashCode3 = 0;
            if (!aVar.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strH = aVar.next().h();
            if (strH != null) {
                iHashCode3 = strH.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator<kotlinx.serialization.descriptors.f> it2 = cVar.iterator();
        while (true) {
            j.a aVar2 = (j.a) it2;
            if (!aVar2.hasNext()) {
                return (((iHashCode * 31) + i10) * 31) + iHashCode2;
            }
            int i12 = iHashCode2 * 31;
            kotlinx.serialization.descriptors.n nVarU = aVar2.next().U();
            iHashCode2 = i12 + (nVarU != null ? nVarU.hashCode() : 0);
        }
    }
}