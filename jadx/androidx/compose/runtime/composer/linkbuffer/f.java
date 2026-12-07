package androidx.compose.runtime.composer.linkbuffer;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GroupFlags.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\u001a\u001c\u0010\u0003\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0004\u001a(\u0010\u0007\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0006\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\n\u001a\u00020\t2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\f\u0010\u0004\u001a\u001c\u0010\r\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\r\u0010\u0004\u001a\u001c\u0010\u000e\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u001c\u0010\u000f\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001b\u0010\u0010\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0004\"\u0018\u0010\u0012\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u0011\"\u0018\u0010\u0013\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011\"\u0018\u0010\u0014\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011\"\u0018\u0010\u0015\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0011\"\u0018\u0010\u0016\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011\"\u0018\u0010\u0017\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011\"\u0018\u0010\u0018\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011\"\u0018\u0010\u0019\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\u0011\"\u0018\u0010\u001a\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u001c\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011\"\u0014\u0010\u001e\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011\"\u0018\u0010 \u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011*\f\b\u0000\u0010!\"\u00020\u00002\u00020\u0000¨\u0006\""}, d2 = {"", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "e", "(I)I", "b", "count", "c", "(II)I", "", "d", "(I)Z", "h", "a", "g", "f", "i", "I", "IsNodeFlag", "HasObjectKeyFlag", "HasAuxSlotFlag", "IsRecompositionRequiredFlag", "HasRecompositionRequiredFlag", "IsMovableContentFlag", "HasMovableContentFlag", "IsSubcompositionContextFlag", "HasSubcompositionContextFlag", "j", "HasMarkFlags", "k", "IsMarkFlags", "l", "UtilitySlotsMask", "GroupFlags", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGroupFlags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 2 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n1#1,208:1\n124#1:210\n529#2:209\n*S KotlinDebug\n*F\n+ 1 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n114#1:210\n114#1:209\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30042a = 8388608;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30043b = 16777216;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30044c = 33554432;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30045d = 67108864;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30046e = 134217728;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30047f = 268435456;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30048g = 536870912;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f30049h = 1073741824;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30050i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30051j = -1476395008;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f30052k = 1409286144;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f30053l = 58720256;

    public static final int a(int i10) {
        return Integer.bitCount(i10 & 25165824);
    }

    public static final int b(int i10) {
        return i10 & g.f30058e;
    }

    public static final int c(int i10, int i11) {
        return (i10 & (-8388608)) | i11;
    }

    public static final boolean d(int i10) {
        return (i10 & g.f30058e) == 8388607;
    }

    public static final int e(int i10) {
        if ((i10 & 8388608) == 8388608) {
            return 1;
        }
        return i10 & g.f30058e;
    }

    public static final int f(int i10) {
        return 0;
    }

    public static final int g(int i10) {
        return Integer.bitCount(i10 & 8388608);
    }

    public static final int h(int i10) {
        return ((i10 & f30052k) << 1) | ((-1476395008) & i10);
    }

    public static final int i(int i10) {
        return Integer.bitCount(i10 & f30053l);
    }
}