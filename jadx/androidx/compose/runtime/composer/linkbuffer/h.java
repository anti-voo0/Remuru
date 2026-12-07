package androidx.compose.runtime.composer.linkbuffer;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GroupHandle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a,\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0003\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\n\u001a\u00060\u0004j\u0002`\u00052\n\u0010\b\u001a\u00060\u0000j\u0002`\u00012\n\u0010\t\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0003\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000e\u001a\u00060\u0004j\u0002`\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u001c\u0010\u0010\u001a\u00020\u0000*\u00060\u0004j\u0002`\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f\"\u001c\u0010\u0003\u001a\u00020\u0000*\u00060\u0004j\u0002`\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f*\f\b\u0000\u0010\u0012\"\u00020\u00042\u00020\u0004¨\u0006\u0013"}, d2 = {"", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "groupContext", "group", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "c", "(II)J", "parent", "predecessor", "d", "(III)J", "a", "J", "NULL_GROUP_HANDLE", "(J)I", "context", "b", "GroupHandle", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGroupHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,131:1\n70#1:132\n70#1:133\n*S KotlinDebug\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n129#1:132\n130#1:133\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f30066a = -1;

    public static final int a(long j10) {
        return (int) (j10 >>> 32);
    }

    public static final int b(long j10) {
        return (int) j10;
    }

    public static final long c(int i10, int i11) {
        long j10 = ((long) i10) << 32;
        UInt.h(i11);
        return (((long) i11) & 4294967295L) | j10;
    }

    public static final long d(int i10, int i11, int i12) {
        long j10;
        if (i12 >= 0) {
            j10 = ((long) i11) << 32;
            UInt.h(i12);
        } else {
            j10 = ((long) i10) << 32;
            i12 = -1;
            UInt.h(-1);
        }
        return j10 | (4294967295L & ((long) i12));
    }
}