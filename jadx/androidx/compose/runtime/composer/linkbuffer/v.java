package androidx.compose.runtime.composer.linkbuffer;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\n¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\u000e\u001a\u00060\u0000j\u0002`\n2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0082\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "other", "", "b", "(II)Z", "Landroidx/compose/runtime/composer/linkbuffer/u;", "", "Landroidx/compose/runtime/tooling/d;", "a", "(Landroidx/compose/runtime/composer/linkbuffer/u;)Ljava/util/List;", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "c", "(ILandroidx/compose/runtime/composer/linkbuffer/t;)I", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTableBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,556:1\n494#2,5:557\n500#2:563\n949#3:562\n*S KotlinDebug\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n553#1:557,5\n553#1:563\n553#1:562\n*E\n"})
public final class v {
    @qd.l
    public static final List<androidx.compose.runtime.tooling.d> a(@qd.l u uVar) {
        return (uVar.w() || uVar.x()) ? EmptyList.f107855a : s.h(uVar.r().q0(), uVar.m(), Integer.valueOf(uVar.q()), new c(uVar));
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    private static final int c(int i10, t tVar) {
        int i11 = -1;
        if (i10 == -1) {
            return -1;
        }
        int[] iArrP = tVar.p();
        while (i10 >= 0) {
            i11 = i10;
            i10 = iArrP[i10 + 1];
        }
        return i11;
    }
}