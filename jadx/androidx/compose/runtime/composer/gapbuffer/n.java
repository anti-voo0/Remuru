package androidx.compose.runtime.composer.gapbuffer;

import androidx.camera.camera2.internal.i1;
import androidx.collection.a2;
import androidx.collection.b2;
import androidx.collection.h3;
import androidx.collection.i3;
import androidx.collection.n2;
import androidx.collection.r2;
import androidx.collection.z2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.k6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.p2;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.u7;
import androidx.compose.runtime.v4;
import androidx.compose.runtime.z5;
import androidx.constraintlayout.core.motion.utils.v;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b \b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J'\u0010\u0015\u001a\u00020\u0007*\u00060\u0012j\u0002`\u00132\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J9\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00028\u00000#H\u0086\b¢\u0006\u0004\b)\u0010*J9\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(,\u0012\u0004\u0012\u00028\u00000#H\u0086\b¢\u0006\u0004\b-\u0010*J\r\u0010.\u001a\u00020$¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020+¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b2\u0010\u000bJ\u0015\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\t¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u0002062\u0006\u00103\u001a\u00020\t¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0002062\u0006\u0010\f\u001a\u00020\u00072\u0006\u00103\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u0002062\u0006\u0010<\u001a\u0002092\u0006\u0010=\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010?J?\u0010D\u001a\u00020\u00102\u0006\u0010'\u001a\u00020$2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`BH\u0000¢\u0006\u0004\bD\u0010EJ\u008f\u0001\u0010S\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u0006\u0010L\u001a\u00020\u00072\u0016\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\b\u0012\u0004\u0012\u00020\t`N2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000¢\u0006\u0004\bS\u0010TJ\u0087\u0001\u0010U\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u0006\u0010L\u001a\u00020\u00072\u0016\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\b\u0012\u0004\u0012\u00020\t`N2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00172\u0006\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u0002062\u0006\u0010Z\u001a\u00020\rH\u0016¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u000206¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u0004\u0018\u00010A2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0010H\u0016¢\u0006\u0004\ba\u0010\u0006J\u0017\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u0003H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0010H\u0016¢\u0006\u0004\bd\u0010\u0006J\u000f\u0010e\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010\u0006J\u0017\u0010f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bf\u0010!J\u000f\u0010g\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u0010\u0006J5\u0010o\u001a\u000e\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020n0m2\n\u0010i\u001a\u0006\u0012\u0002\b\u00030h2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0jH\u0016¢\u0006\u0004\bo\u0010pJ\u001f\u0010r\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020nH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0010H\u0016¢\u0006\u0004\bt\u0010\u0006J\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u00172\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\bx\u0010YJ!\u0010z\u001a\u0004\u0018\u00010J2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010y\u001a\u00020\u0007H\u0000¢\u0006\u0004\bz\u0010{J\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00040|H\u0096\u0002¢\u0006\u0004\b}\u0010~J\u001c\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u007f\u001a\u00020JH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010G\u001a\u00020F2\u0007\u0010\u0082\u0001\u001a\u00020F8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010H\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010:\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R9\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u000f\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010L\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010:\u001a\u0006\b\u008f\u0001\u0010\u0089\u0001R\u0018\u0010\u0091\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010:R\u001c\u0010\u0095\u0001\u001a\u00070Jj\u0003`\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R(\u0010,\u001a\u0002062\u0007\u0010\u0082\u0001\u001a\u0002068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010^R(\u0010\u009d\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0099\u0001\u0010:\u001a\u0006\b\u009a\u0001\u0010\u0089\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R8\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\b\u0012\u0004\u0012\u00020\t`N8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001RH\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R0\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010¯\u0001\u001a\u0002068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010^R\u001c\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010c¨\u0006²\u0001"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/n;", "Landroidx/compose/runtime/u7;", "Landroidx/compose/runtime/tooling/j;", "", "Landroidx/compose/runtime/tooling/q;", "<init>", "()V", "", "index", "Landroidx/compose/runtime/composer/gapbuffer/e;", "T0", "(I)Landroidx/compose/runtime/composer/gapbuffer/e;", "group", "Landroidx/compose/runtime/m6;", "p0", "(I)Landroidx/compose/runtime/m6;", "", "U0", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "level", "j0", "(Ljava/lang/StringBuilder;II)I", "", "B0", "()Ljava/util/List;", "C0", "G0", "i0", "z0", "Le0/e;", "rememberManager", "s", "(Le0/e;)V", "T", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/gapbuffer/l;", "Lkotlin/ParameterName;", "name", "reader", "block", "I0", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "writer", "Y0", "D0", "()Landroidx/compose/runtime/composer/gapbuffer/l;", "E0", "()Landroidx/compose/runtime/composer/gapbuffer/q;", "Y", "anchor", "a0", "(Landroidx/compose/runtime/composer/gapbuffer/e;)I", "", "F0", "(Landroidx/compose/runtime/composer/gapbuffer/e;)Z", "Landroidx/compose/runtime/g;", "I", "(ILandroidx/compose/runtime/g;)Z", "parent", "child", "J", "(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z", "Ljava/util/HashMap;", "Landroidx/compose/runtime/composer/gapbuffer/g;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "c0", "(Landroidx/compose/runtime/composer/gapbuffer/l;Ljava/util/HashMap;)V", "", "groups", "groupsSize", "", "", "slots", "slotsSize", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "anchors", "Landroidx/collection/a2;", "Landroidx/collection/b2;", "calledByMap", "e0", "(Landroidx/compose/runtime/composer/gapbuffer/q;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V", "N0", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V", "target", "O", "(I)Ljava/util/List;", "scope", "Q", "(Landroidx/compose/runtime/m6;)Z", "h0", "()Z", "S0", "(I)Landroidx/compose/runtime/composer/gapbuffer/g;", "U", "G", "()Ljava/lang/Iterable;", "t", "w", "x", "B", "Landroidx/compose/runtime/h;", "applier", "Landroidx/collection/z2;", "Landroidx/compose/runtime/v4;", "references", "Landroidx/collection/h3;", "Landroidx/compose/runtime/u4;", "F", "(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;", "state", "E", "(Le0/e;Landroidx/compose/runtime/u4;)V", "M", "", "S", "()Ljava/lang/String;", "Q0", "slotIndex", "P0", "(II)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "identityToFind", "l", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;", "value", "b", "[I", "s0", "()[I", "c", "u0", "()I", "d", "[Ljava/lang/Object;", "v0", "()[Ljava/lang/Object;", "e", "q", "f", "readers", "Landroidx/compose/runtime/platform/SynchronizedObject;", "g", "Ljava/lang/Object;", "lock", "h", "Z", "y0", "i", "x0", "O0", "(I)V", "version", "j", "Ljava/util/ArrayList;", "q0", "()Ljava/util/ArrayList;", "J0", "(Ljava/util/ArrayList;)V", "k", "Ljava/util/HashMap;", "w0", "()Ljava/util/HashMap;", "M0", "(Ljava/util/HashMap;)V", "Landroidx/collection/a2;", "r0", "()Landroidx/collection/a2;", "L0", "(Landroidx/collection/a2;)V", "isEmpty", "n", "compositionGroups", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 10 ObjectList.kt\nandroidx/collection/ObjectList\n+ 11 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,4244:1\n207#1,4:4249\n212#1,3:4254\n191#1,7:4309\n207#1,4:4316\n212#1,3:4326\n207#1,4:4381\n212#1,3:4386\n207#1,4:4406\n212#1,3:4417\n207#1,4:4420\n212#1,3:4425\n26#2,4:4245\n33#2:4304\n1#3:4253\n1#3:4257\n1#3:4325\n1#3:4329\n1#3:4370\n1#3:4385\n1#3:4416\n1#3:4424\n1#3:4430\n1395#4,4:4258\n1395#4,4:4262\n1395#4,4:4266\n1395#4,4:4280\n1395#4,4:4284\n1395#4,4:4292\n1395#4,4:4296\n1395#4,4:4300\n1395#4,4:4509\n34#5,4:4270\n34#5,4:4288\n34#5,4:4305\n49#5,4:4332\n49#5,4:4336\n34#5,4:4343\n34#5,4:4347\n34#5,4:4352\n34#5,4:4356\n49#5,4:4376\n49#5,4:4443\n49#5,4:4447\n49#5,4:4451\n49#5,4:4457\n49#5,4:4461\n49#5,4:4465\n49#5,4:4472\n49#5,4:4478\n49#5,4:4483\n49#5,4:4487\n49#5,4:4493\n34#5,4:4500\n34#5,4:4504\n4100#6,6:4274\n3976#6:4330\n4024#6:4331\n826#6,2:4428\n4004#6:4431\n4010#6:4432\n3967#6:4433\n3976#6:4434\n3950#6:4435\n3944#6:4436\n3947#6:4437\n3959#6:4438\n4055#6:4439\n4055#6:4440\n4055#6:4441\n4024#6:4442\n4055#6:4455\n4055#6:4456\n3944#6:4469\n3950#6:4470\n3959#6:4471\n3944#6:4476\n3947#6:4477\n4010#6:4482\n3986#6:4491\n3976#6:4492\n4055#6:4513\n35#7,5:4320\n35#7,3:4340\n39#7:4351\n35#7,3:4373\n39#7:4380\n35#7,3:4497\n39#7:4508\n11546#8,9:4360\n13472#8:4369\n13473#8:4371\n11555#8:4372\n29#9,8:4389\n37#9:4403\n287#10,6:4397\n287#10,6:4410\n919#11,2:4404\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n181#1:4249,4\n181#1:4254,3\n387#1:4309,7\n425#1:4316,4\n425#1:4326,3\n625#1:4381,4\n625#1:4386,3\n643#1:4406,4\n643#1:4417,3\n687#1:4420,4\n687#1:4425,3\n152#1:4245,4\n309#1:4304\n181#1:4253\n425#1:4325\n595#1:4370\n625#1:4385\n643#1:4416\n687#1:4424\n235#1:4258,4\n236#1:4262,4\n253#1:4266,4\n260#1:4280,4\n271#1:4284,4\n288#1:4292,4\n289#1:4296,4\n306#1:4300,4\n659#1:4509,4\n254#1:4270,4\n272#1:4288,4\n335#1:4305,4\n539#1:4332,4\n546#1:4336,4\n555#1:4343,4\n558#1:4347,4\n579#1:4352,4\n580#1:4356,4\n598#1:4376,4\n480#1:4443,4\n485#1:4447,4\n488#1:4451,4\n494#1:4457,4\n497#1:4461,4\n499#1:4465,4\n504#1:4472,4\n508#1:4478,4\n517#1:4483,4\n522#1:4487,4\n527#1:4493,4\n567#1:4500,4\n568#1:4504,4\n255#1:4274,6\n445#1:4330\n464#1:4331\n691#1:4428,2\n732#1:4431\n737#1:4432\n740#1:4433\n743#1:4434\n749#1:4435\n756#1:4436\n757#1:4437\n759#1:4438\n804#1:4439\n805#1:4440\n811#1:4441\n479#1:4442\n492#1:4455\n493#1:4456\n501#1:4469\n502#1:4470\n503#1:4471\n507#1:4476\n508#1:4477\n515#1:4482\n526#1:4491\n527#1:4492\n733#1:4513\n427#1:4320,5\n553#1:4340,3\n553#1:4351\n596#1:4373,3\n596#1:4380\n564#1:4497,3\n564#1:4508\n595#1:4360,9\n595#1:4369\n595#1:4371\n595#1:4372\n639#1:4389,8\n639#1:4403\n639#1:4397,6\n662#1:4410,6\n639#1:4404,2\n*E\n"})
public final class n extends u7 implements androidx.compose.runtime.tooling.j, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f29781m = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29783c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29786f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29789i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private HashMap<e, g> f29791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private a2<b2> f29792l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f29782b = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Object[] f29784d = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Object f29787g = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private ArrayList<e> f29790j = new ArrayList<>();

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/runtime/composer/gapbuffer/n$a", "", "", "", "iterator", "()Ljava/util/Iterator;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Iterable<Object>, KMappedMarker {

        /* JADX INFO: renamed from: androidx.compose.runtime.composer.gapbuffer.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SlotTable.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.runtime.composer.gapbuffer.SlotTable$getSlots$1$iterator$1", f = "SlotTable.kt", i = {0, 0}, l = {v.e.A}, m = "invokeSuspend", n = {"$this$iterator", "index"}, s = {"L$0", "I$0"}, v = 1)
        static final class C0213a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f29794b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f29795c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f29796d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private /* synthetic */ Object f29797e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ n f29798f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0213a(n nVar, Continuation<? super C0213a> continuation) {
                super(2, continuation);
                this.f29798f = nVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0213a c0213a = new C0213a(this.f29798f, continuation);
                c0213a.f29797e = obj;
                return c0213a;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0042 -> B:13:0x0045). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                int iQ;
                int i10;
                SequenceScope sequenceScope;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f29796d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    SequenceScope sequenceScope2 = (SequenceScope) this.f29797e;
                    iQ = this.f29798f.q();
                    i10 = 0;
                    sequenceScope = sequenceScope2;
                    if (i10 < iQ) {
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iQ = this.f29795c;
                    i10 = this.f29794b;
                    sequenceScope = (SequenceScope) this.f29797e;
                    ResultKt.n(obj);
                    i10++;
                    if (i10 < iQ) {
                        Object obj2 = this.f29798f.v0()[i10];
                        this.f29797e = sequenceScope;
                        this.f29794b = i10;
                        this.f29795c = iQ;
                        this.f29796d = 1;
                        if (sequenceScope.a(obj2, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i10++;
                        if (i10 < iQ) {
                            return Unit.f107790a;
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<Object> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0213a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
        }

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return SequencesKt.a(new C0213a(n.this, null));
        }
    }

    private static final void A0(l lVar, b2 b2Var, List<e> list, Ref.BooleanRef booleanRef, n nVar, List<m6> list2) {
        m6 m6VarP0;
        int iP = lVar.p();
        if (!b2Var.d(iP)) {
            lVar.f0();
            while (!lVar.P()) {
                A0(lVar, b2Var, list, booleanRef, nVar, list2);
            }
            lVar.h();
            return;
        }
        if (iP != -3) {
            list.add(l.b(lVar, 0, 1, null));
        }
        if (booleanRef.f108329a) {
            m6 m6VarP02 = nVar.p0(lVar.m());
            if (m6VarP02 != null) {
                list2.add(m6VarP02);
                androidx.compose.runtime.g gVarI = m6VarP02.i();
                if (gVarI != null && f.a(gVarI).b() == lVar.m() && (m6VarP0 = nVar.p0(lVar.z())) != null) {
                    list2.add(m6VarP0);
                }
            } else {
                booleanRef.f108329a = false;
                list2.clear();
            }
        }
        lVar.c0();
    }

    private final List<Integer> B0() {
        return p.Z(this.f29782b, this.f29783c * 5);
    }

    private final List<Integer> C0() {
        return p.d0(this.f29782b, this.f29783c * 5);
    }

    private final List<Integer> G0() {
        return p.i0(this.f29782b, this.f29783c * 5);
    }

    private final e T0(int i10) {
        int i11;
        if (this.f29788h) {
            j0.d("use active SlotWriter to crate an anchor for location instead");
        }
        if (i10 < 0 || i10 >= (i11 = this.f29783c)) {
            return null;
        }
        return p.L(this.f29790j, i10, i11);
    }

    private final void U0() {
        Object[] objArr = this.f29784d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            m6 m6Var = obj instanceof m6 ? (m6) obj : null;
            if (m6Var != null) {
                arrayList.add(m6Var);
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            m6 m6Var2 = (m6) arrayList.get(i10);
            androidx.compose.runtime.g gVarI = m6Var2.i();
            if (gVarI != null) {
                e eVarA = f.a(gVarI);
                if (!Q0(a0(eVarA)).contains(m6Var2)) {
                    z5.e("Misaligned anchor " + eVarA + " in scope " + m6Var2 + " encountered, scope found at " + ArraysKt.ag(this.f29784d, m6Var2));
                }
            }
        }
    }

    private static final int W0(Ref.IntRef intRef, n nVar, int i10, int i11) {
        int i12 = intRef.f108334a;
        int i13 = i12 + 1;
        intRef.f108334a = i13;
        int i14 = i12 * 5;
        int i15 = nVar.f29782b[i14 + 2];
        if (!(i15 == i10)) {
            StringBuilder sbA = i1.a("Invalid parent index detected at ", i12, ", expected parent index to be ", i10, " found ");
            sbA.append(i15);
            z5.e(sbA.toString());
        }
        int iQ = p.Q(nVar.f29782b, i12) + i12;
        if (!(iQ <= nVar.f29783c)) {
            z5.e("A group extends past the end of the table at " + i12);
        }
        if (!(iQ <= i11)) {
            z5.e("A group extends past its parent group at " + i12);
        }
        int[] iArr = nVar.f29782b;
        int i16 = i14 + 4;
        int i17 = iArr[i16];
        int i18 = i12 >= nVar.f29783c - 1 ? nVar.f29785e : iArr[(i13 * 5) + 4];
        if (!(i18 <= nVar.f29784d.length)) {
            z5.e("Slots for " + i12 + " extend past the end of the slot table");
        }
        if (!(i17 <= i18)) {
            z5.e("Invalid data anchor at " + i12);
        }
        if (!(p.m0(nVar.f29782b, i12) <= i18)) {
            z5.e("Slots start out of range at " + i12);
        }
        int i19 = i14 + 1;
        int i20 = nVar.f29782b[i19];
        if (!(i18 - i17 >= (((i20 & 1073741824) != 0 ? 1 : 0) + ((536870912 & i20) != 0 ? 1 : 0)) + ((i20 & 268435456) != 0 ? 1 : 0))) {
            z5.e("Not enough slots added for group " + i12);
        }
        int[] iArr2 = nVar.f29782b;
        boolean z10 = (iArr2[i19] & 1073741824) != 0;
        if (!((z10 && nVar.f29784d[iArr2[i16]] == null) ? false : true)) {
            z5.e("No node recorded for a node group at " + i12);
        }
        int iW0 = 0;
        while (intRef.f108334a < iQ) {
            iW0 += W0(intRef, nVar, i12, iQ);
        }
        int[] iArr3 = nVar.f29782b;
        int i21 = iArr3[i19] & 67108863;
        int iQ2 = p.Q(iArr3, i12);
        if (!(i21 == iW0)) {
            StringBuilder sbA2 = i1.a("Incorrect node count detected at ", i12, ", expected ", i21, ", received ");
            sbA2.append(iW0);
            z5.e(sbA2.toString());
        }
        int i22 = intRef.f108334a - i12;
        if (!(iQ2 == i22)) {
            StringBuilder sbA3 = i1.a("Incorrect slot count detected at ", i12, ", expected ", iQ2, ", received ");
            sbA3.append(i22);
            z5.e(sbA3.toString());
        }
        int[] iArr4 = nVar.f29782b;
        if ((iArr4[i19] & 201326592) != 0) {
            if (!(i12 <= 0 || (iArr4[(i10 * 5) + 1] & 67108864) != 0)) {
                z5.e("Expected group " + i10 + " to record it contains a mark because " + i12 + " does");
            }
        }
        if (z10) {
            return 1;
        }
        return iW0;
    }

    private static final void X0(n nVar, g gVar) {
        ArrayList<Object> arrayListA = gVar.a();
        if (arrayListA != null) {
            int size = arrayListA.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayListA.get(i10);
                if (obj instanceof e) {
                    e eVar = (e) obj;
                    if (!eVar.a()) {
                        z5.d("Source map contains invalid anchor");
                    }
                    if (!nVar.F0(eVar)) {
                        z5.d("Source map anchor is not owned by the slot table");
                    }
                } else if (obj instanceof g) {
                    X0(nVar, (g) obj);
                }
            }
        }
    }

    private final List<Integer> i0() {
        return p.G(this.f29782b, this.f29783c * 5);
    }

    private final int j0(StringBuilder sb2, int i10, int i11) {
        String strE;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(StringUtil.SPACE);
        }
        sb2.append("Group(");
        sb2.append(i10);
        sb2.append(")");
        g gVarS0 = S0(i10);
        if (gVarS0 != null && (strE = gVarS0.e()) != null && (StringsKt.J2(strE, "C(", false, 2, null) || StringsKt.J2(strE, "CC(", false, 2, null))) {
            int iJ3 = StringsKt.J3(strE, "(", 0, false, 6, null) + 1;
            int iI3 = StringsKt.I3(strE, ')', 0, false, 6, null);
            sb2.append(" ");
            String strSubstring = strE.substring(iJ3, iI3);
            Intrinsics.o(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            sb2.append("()");
        }
        sb2.append(" key=");
        int i13 = i10 * 5;
        sb2.append(this.f29782b[i13]);
        int iQ = p.Q(this.f29782b, i10);
        sb2.append(", nodes=");
        int i14 = i13 + 1;
        sb2.append(this.f29782b[i14] & 67108863);
        sb2.append(", size=");
        sb2.append(iQ);
        if ((this.f29782b[i14] & 134217728) != 0) {
            sb2.append(", mark");
        }
        if ((this.f29782b[i14] & 67108864) != 0) {
            sb2.append(", contains mark");
        }
        int iL0 = l0(this, i10);
        int iJ0 = i10 + 1;
        int iL02 = l0(this, iJ0);
        if (iL0 < 0 || iL0 > iL02 || iL02 > this.f29785e) {
            sb2.append(", *invalid data offsets " + iL0 + org.objectweb.asm.signature.b.f117578c + iL02 + '*');
        } else {
            int[] iArr = this.f29782b;
            if ((iArr[i14] & 536870912) != 0) {
                sb2.append(" objectKey=".concat(p.n0(String.valueOf(this.f29784d[p.g0(iArr, i10)]), 10)));
            }
            int[] iArr2 = this.f29782b;
            if ((iArr2[i14] & 1073741824) != 0) {
                sb2.append(" node=".concat(p.n0(String.valueOf(this.f29784d[iArr2[i13 + 4]]), 10)));
            }
            int[] iArr3 = this.f29782b;
            if ((iArr3[i14] & 268435456) != 0) {
                sb2.append(" aux=".concat(p.n0(String.valueOf(this.f29784d[p.A(iArr3, i10)]), 10)));
            }
            int iM0 = p.m0(this.f29782b, i10);
            if (iM0 < iL02) {
                sb2.append(", slots=[");
                sb2.append(iM0);
                sb2.append(": ");
                for (int i15 = iM0; i15 < iL02; i15++) {
                    if (i15 != iM0) {
                        sb2.append(", ");
                    }
                    sb2.append(p.n0(String.valueOf(this.f29784d[i15]), 10));
                }
                sb2.append("]");
            }
        }
        sb2.append('\n');
        int i16 = i10 + iQ;
        while (iJ0 < i16) {
            iJ0 += j0(sb2, iJ0, i11 + 1);
        }
        return iQ;
    }

    private static final int l0(n nVar, int i10) {
        return i10 >= nVar.f29783c ? nVar.f29785e : nVar.f29782b[(i10 * 5) + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer m0(n nVar, v4 v4Var) {
        return Integer.valueOf(nVar.a0(f.a(v4Var.a())));
    }

    private static final void n0(q qVar, int i10) {
        while (qVar.l0() >= 0 && qVar.j0() <= i10) {
            qVar.w1();
            qVar.W();
        }
    }

    private static final void o0(q qVar, int i10) {
        n0(qVar, i10);
        while (qVar.i0() != i10 && !qVar.G0()) {
            if (i10 < p.N(qVar)) {
                qVar.H1();
            } else {
                qVar.v1();
            }
        }
        if (!(qVar.i0() == i10)) {
            j0.d("Unexpected slot table structure");
        }
        qVar.H1();
    }

    private final m6 p0(int i10) {
        int i11 = i10;
        while (i11 > 0) {
            d dVar = new d(this, i11);
            while (dVar.hasNext()) {
                Object next = dVar.next();
                if (next instanceof m6) {
                    m6 m6Var = (m6) next;
                    if (m6Var.x() && i11 != i10) {
                        return m6Var;
                    }
                    m6Var.L(true);
                }
            }
            i11 = this.f29782b[(i11 * 5) + 2];
        }
        return null;
    }

    private final List<Integer> z0() {
        return p.R(this.f29782b, this.f29783c * 5);
    }

    @Override // androidx.compose.runtime.u7
    public void B() {
    }

    @qd.l
    public final l D0() {
        if (this.f29788h) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f29786f++;
        return new l(this);
    }

    @Override // androidx.compose.runtime.u7
    public void E(@qd.l e0.e eVar, @qd.l u4 u4Var) {
        q qVarE0 = E0();
        try {
            j0.H(qVarE0, eVar);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    @qd.l
    public final q E0() {
        if (this.f29788h) {
            j0.d("Cannot start a writer when another writer is pending");
        }
        if (!(this.f29786f <= 0)) {
            j0.d("Cannot start a writer when a reader is pending");
        }
        this.f29788h = true;
        this.f29789i++;
        return new q(this);
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public h3<v4, u4> F(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l z2<v4> z2Var) {
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            if (F0(f.a(((v4) objArr[i11]).a()))) {
                i11++;
            } else {
                n2 n2Var = new n2(0, 1, null);
                Object[] objArr2 = z2Var.f6297a;
                int i12 = z2Var.f6298b;
                for (int i13 = 0; i13 < i12; i13++) {
                    Object obj = objArr2[i13];
                    if (F0(f.a(((v4) obj).a()))) {
                        n2Var.a0(obj);
                    }
                }
                z2Var = n2Var;
            }
        }
        z2 z2VarG = androidx.compose.runtime.collection.b.g(z2Var, new Function1() { // from class: androidx.compose.runtime.composer.gapbuffer.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return n.m0(this.f29780a, (v4) obj2);
            }
        });
        if (z2VarG.H()) {
            return i3.b();
        }
        r2 r2VarU = i3.u();
        q qVarE0 = E0();
        try {
            Object[] objArr3 = z2VarG.f6297a;
            int i14 = z2VarG.f6298b;
            for (int i15 = 0; i15 < i14; i15++) {
                v4 v4Var = (v4) objArr3[i15];
                int iE = qVarE0.E(f.a(v4Var.a()));
                int iZ0 = qVarE0.Z0(iE);
                n0(qVarE0, iZ0);
                o0(qVarE0, iZ0);
                qVarE0.B(iE - qVarE0.i0());
                r2VarU.q0(v4Var, j0.h(v4Var.b(), v4Var, qVarE0, hVar));
            }
            n0(qVarE0, Integer.MAX_VALUE);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
            return r2VarU;
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    public final boolean F0(@qd.l e eVar) {
        int iK0;
        return eVar.a() && (iK0 = p.k0(this.f29790j, eVar.b(), this.f29783c)) >= 0 && Intrinsics.g(this.f29790j.get(iK0), eVar);
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public Iterable<Object> G() {
        return new a();
    }

    @Override // androidx.compose.runtime.u7
    public boolean I(int i10, @qd.l androidx.compose.runtime.g gVar) {
        if (this.f29788h) {
            j0.d("Writer is active");
        }
        if (!(i10 >= 0 && i10 < this.f29783c)) {
            j0.d("Invalid group index");
        }
        e eVarA = f.a(gVar);
        if (F0(eVarA)) {
            int iQ = p.Q(this.f29782b, i10) + i10;
            int iB = eVarA.b();
            if (i10 <= iB && iB < iQ) {
                return true;
            }
        }
        return false;
    }

    public final <T> T I0(@qd.l Function1<? super l, ? extends T> function1) {
        l lVarD0 = D0();
        try {
            return function1.invoke(lVarD0);
        } finally {
            lVarD0.e();
        }
    }

    @Override // androidx.compose.runtime.u7
    public boolean J(@qd.l androidx.compose.runtime.g gVar, @qd.l androidx.compose.runtime.g gVar2) {
        int iB = f.a(gVar).b();
        int iQ = p.Q(this.f29782b, iB) + iB;
        int iB2 = f.a(gVar2).b();
        return iB <= iB2 && iB2 < iQ;
    }

    public final void J0(@qd.l ArrayList<e> arrayList) {
        this.f29790j = arrayList;
    }

    public final void L0(@qd.m a2<b2> a2Var) {
        this.f29792l = a2Var;
    }

    @Override // androidx.compose.runtime.u7
    public void M() {
        for (Object obj : this.f29784d) {
            k6 k6Var = obj instanceof k6 ? (k6) obj : null;
            if (k6Var != null) {
                k6Var.invalidate();
            }
        }
    }

    public final void M0(@qd.m HashMap<e, g> map) {
        this.f29791k = map;
    }

    public final void N0(@qd.l int[] iArr, int i10, @qd.l Object[] objArr, int i11, @qd.l ArrayList<e> arrayList, @qd.m HashMap<e, g> map, @qd.m a2<b2> a2Var) {
        this.f29782b = iArr;
        this.f29783c = i10;
        this.f29784d = objArr;
        this.f29785e = i11;
        this.f29790j = arrayList;
        this.f29791k = map;
        this.f29792l = a2Var;
    }

    @Override // androidx.compose.runtime.u7
    @qd.m
    public List<m6> O(int i10) {
        b2 b2Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        b2 b2Var2 = new b2(0, 1, null);
        b2Var2.G(i10);
        b2Var2.G(-3);
        a2<b2> a2Var = this.f29792l;
        if (a2Var != null && (b2Var = (b2) a2Var.n(i10)) != null) {
            b2Var2.H(b2Var);
        }
        l lVarD0 = D0();
        try {
            A0(lVarD0, b2Var2, arrayList, booleanRef, this, arrayList2);
            Unit unit = Unit.f107790a;
            lVarD0.e();
            q qVarE0 = E0();
            try {
                qVarE0.H1();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    e eVar = (e) arrayList.get(i11);
                    eVar.getClass();
                    if (qVarE0.E(eVar) >= qVarE0.i0()) {
                        qVarE0.q1(eVar);
                        qVarE0.H();
                    }
                }
                qVarE0.w1();
                qVarE0.W();
                qVarE0.N(true);
                if (booleanRef.f108329a) {
                    return arrayList2;
                }
                return null;
            } catch (Throwable th) {
                qVarE0.N(false);
                throw th;
            }
        } catch (Throwable th2) {
            lVarD0.e();
            throw th2;
        }
    }

    public final void O0(int i10) {
        this.f29789i = i10;
    }

    @qd.m
    public final Object P0(int i10, int i11) {
        int iM0 = p.m0(this.f29782b, i10);
        int i12 = i10 + 1;
        return (i11 < 0 || i11 >= (i12 < this.f29783c ? this.f29782b[(i12 * 5) + 4] : this.f29784d.length) - iM0) ? h0.f30440a.a() : this.f29784d[iM0 + i11];
    }

    @Override // androidx.compose.runtime.u7
    public boolean Q(@qd.l m6 m6Var) {
        androidx.compose.runtime.g gVarI = m6Var.i();
        return gVarI != null && F0(f.a(gVarI));
    }

    @qd.l
    public final List<Object> Q0(int i10) {
        int[] iArr = this.f29782b;
        int i11 = iArr[(i10 * 5) + 4];
        int i12 = i10 + 1;
        return ArraysKt.cz(this.f29784d).subList(i11, i12 < this.f29783c ? iArr[(i12 * 5) + 4] : this.f29784d.length);
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public String S() {
        if (this.f29788h) {
            return toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(toString());
        sb2.append('\n');
        int i10 = this.f29783c;
        if (i10 > 0) {
            int iJ0 = 0;
            while (iJ0 < i10) {
                iJ0 += j0(sb2, iJ0, 0);
            }
        } else {
            sb2.append("<EMPTY>");
        }
        return sb2.toString();
    }

    @qd.m
    public final g S0(int i10) {
        e eVarT0;
        HashMap<e, g> map = this.f29791k;
        if (map == null || (eVarT0 = T0(i10)) == null) {
            return null;
        }
        return map.get(eVarT0);
    }

    @Override // androidx.compose.runtime.u7
    public void U() {
        int i10;
        int i11;
        Ref.IntRef intRef = new Ref.IntRef();
        int i12 = -1;
        if (this.f29783c > 0) {
            while (true) {
                i10 = intRef.f108334a;
                i11 = this.f29783c;
                if (i10 >= i11) {
                    break;
                } else {
                    W0(intRef, this, -1, p.Q(this.f29782b, i10) + i10);
                }
            }
            if (!(i10 == i11)) {
                z5.e("Incomplete group at root " + intRef.f108334a + " expected to be " + this.f29783c);
            }
        }
        int length = this.f29784d.length;
        for (int i13 = this.f29785e; i13 < length; i13++) {
            if (!(this.f29784d[i13] == null)) {
                z5.e("Non null value in the slot gap at index " + i13);
            }
        }
        ArrayList<e> arrayList = this.f29790j;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            e eVar = arrayList.get(i14);
            eVar.getClass();
            int iA0 = a0(eVar);
            if (!(iA0 >= 0 && iA0 <= this.f29783c)) {
                z5.d("Invalid anchor, location out of bound");
            }
            if (!(i12 < iA0)) {
                z5.d("Anchor is out of order");
            }
            i14++;
            i12 = iA0;
        }
        HashMap<e, g> map = this.f29791k;
        if (map != null) {
            for (Map.Entry<e, g> entry : map.entrySet()) {
                e key = entry.getKey();
                g value = entry.getValue();
                if (!key.a()) {
                    z5.d("Source map contains invalid anchor");
                }
                if (!F0(key)) {
                    z5.d("Source map anchor is not owned by the slot table");
                }
                X0(this, value);
            }
        }
        U0();
    }

    @qd.l
    public final e Y(int i10) {
        if (this.f29788h) {
            j0.d("use active SlotWriter to create an anchor location instead");
        }
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f29783c) {
            z10 = true;
        }
        if (!z10) {
            z5.d("Parameter index is out of range");
        }
        ArrayList<e> arrayList = this.f29790j;
        int iK0 = p.k0(arrayList, i10, this.f29783c);
        if (iK0 >= 0) {
            return arrayList.get(iK0);
        }
        e eVar = new e(i10);
        arrayList.add(-(iK0 + 1), eVar);
        return eVar;
    }

    public final <T> T Y0(@qd.l Function1<? super q, ? extends T> function1) {
        q qVarE0 = E0();
        try {
            T tInvoke = function1.invoke(qVarE0);
            qVarE0.N(true);
            return tInvoke;
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    public final int a0(@qd.l e eVar) {
        if (this.f29788h) {
            j0.d("Use active SlotWriter to determine anchor location instead");
        }
        if (!eVar.a()) {
            z5.d("Anchor refers to a group that was removed");
        }
        return eVar.b();
    }

    public final void c0(@qd.l l lVar, @qd.m HashMap<e, g> map) {
        if (!(lVar.E() == this && this.f29786f > 0)) {
            j0.d("Unexpected reader close()");
        }
        this.f29786f--;
        if (map != null) {
            synchronized (this.f29787g) {
                try {
                    HashMap<e, g> map2 = this.f29791k;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.f29791k = map;
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e0(@qd.l q qVar, @qd.l int[] iArr, int i10, @qd.l Object[] objArr, int i11, @qd.l ArrayList<e> arrayList, @qd.m HashMap<e, g> map, @qd.m a2<b2> a2Var) {
        if (!(qVar.o0() == this && this.f29788h)) {
            z5.d("Unexpected writer close()");
        }
        this.f29788h = false;
        N0(iArr, i10, objArr, i11, arrayList, map, a2Var);
    }

    public final boolean h0() {
        return this.f29783c > 0 && (this.f29782b[1] & 67108864) != 0;
    }

    @Override // androidx.compose.runtime.u7, androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        return this.f29783c == 0;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        return new h(this, 0, this.f29783c);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.m
    public androidx.compose.runtime.tooling.q l(@qd.l Object obj) {
        return new o(this, 0, 0, 4, null).l(obj);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this;
    }

    public final int q() {
        return this.f29785e;
    }

    @qd.l
    public final ArrayList<e> q0() {
        return this.f29790j;
    }

    @qd.m
    public final a2<b2> r0() {
        return this.f29792l;
    }

    @Override // androidx.compose.runtime.u7
    public void s(@qd.l e0.e eVar) {
        q qVarE0 = E0();
        try {
            j0.H(qVarE0, eVar);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    @qd.l
    public final int[] s0() {
        return this.f29782b;
    }

    @Override // androidx.compose.runtime.u7
    public void t() {
        this.f29792l = new a2<>(0, 1, null);
    }

    public final int u0() {
        return this.f29783c;
    }

    @qd.l
    public final Object[] v0() {
        return this.f29784d;
    }

    @Override // androidx.compose.runtime.u7
    public void w() {
        this.f29791k = new HashMap<>();
    }

    @qd.m
    public final HashMap<e, g> w0() {
        return this.f29791k;
    }

    @Override // androidx.compose.runtime.u7
    public void x(@qd.l e0.e eVar) {
        q qVarE0 = E0();
        try {
            p2.w(qVarE0, eVar);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    public final int x0() {
        return this.f29789i;
    }

    public final boolean y0() {
        return this.f29788h;
    }
}