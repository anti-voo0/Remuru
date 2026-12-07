package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n*\u00020\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\t\"\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0012"}, d2 = {"Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Ljava/lang/StackTraceElement;", "e", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Ljava/lang/StackTraceElement;", "Lkotlin/coroutines/jvm/internal/DebugMetadata;", "a", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Lkotlin/coroutines/jvm/internal/DebugMetadata;", "", "b", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)I", "", "", "d", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)[Ljava/lang/String;", "c", "I", "COROUTINES_DEBUG_METADATA_VERSION_1_3", "COROUTINES_DEBUG_METADATA_VERSION_2_2", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,158:1\n37#2,2:159\n*S KotlinDebug\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n*L\n131#1:159,2\n*E\n"})
public final class DebugMetadataKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f108055a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f108056b = 2;

    private static final DebugMetadata a(BaseContinuationImpl baseContinuationImpl) {
        return (DebugMetadata) baseContinuationImpl.getClass().getAnnotation(DebugMetadata.class);
    }

    private static final int b(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @SinceKotlin(version = "2.2")
    @PublishedApi
    public static final int c(@l BaseContinuationImpl baseContinuationImpl) {
        int iB;
        Intrinsics.p(baseContinuationImpl, "<this>");
        DebugMetadata debugMetadataA = a(baseContinuationImpl);
        if (debugMetadataA != null && debugMetadataA.v() >= 2 && (iB = b(baseContinuationImpl)) >= 0 && iB < debugMetadataA.nl().length) {
            return debugMetadataA.nl()[iB];
        }
        return -1;
    }

    @m
    @SinceKotlin(version = "1.3")
    @JvmName(name = "getSpilledVariableFieldMapping")
    @PublishedApi
    public static final String[] d(@l BaseContinuationImpl baseContinuationImpl) {
        Intrinsics.p(baseContinuationImpl, "<this>");
        DebugMetadata debugMetadataA = a(baseContinuationImpl);
        if (debugMetadataA == null || debugMetadataA.v() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iB = b(baseContinuationImpl);
        int[] iArrI = debugMetadataA.i();
        int length = iArrI.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (iArrI[i10] == iB) {
                arrayList.add(debugMetadataA.s()[i10]);
                arrayList.add(debugMetadataA.n()[i10]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @m
    @SinceKotlin(version = "1.3")
    @JvmName(name = "getStackTraceElement")
    @PublishedApi
    public static final StackTraceElement e(@l BaseContinuationImpl baseContinuationImpl) {
        String strC;
        Intrinsics.p(baseContinuationImpl, "<this>");
        DebugMetadata debugMetadataA = a(baseContinuationImpl);
        if (debugMetadataA == null || debugMetadataA.v() < 1) {
            return null;
        }
        int iB = b(baseContinuationImpl);
        int i10 = iB < 0 ? -1 : debugMetadataA.l()[iB];
        String strB = a.f108058a.b(baseContinuationImpl);
        if (strB == null) {
            strC = debugMetadataA.c();
        } else {
            strC = strB + '/' + debugMetadataA.c();
        }
        return new StackTraceElement(strC, debugMetadataA.m(), debugMetadataA.f(), i10);
    }
}