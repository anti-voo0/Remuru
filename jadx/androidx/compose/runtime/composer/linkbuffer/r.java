package androidx.compose.runtime.composer.linkbuffer;

import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.o3;
import androidx.collection.a2;
import androidx.collection.b2;
import androidx.collection.h3;
import androidx.collection.i3;
import androidx.collection.l0;
import androidx.collection.r2;
import androidx.collection.t0;
import androidx.collection.z2;
import androidx.compose.material3.ob;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.k6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.t3;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.u7;
import androidx.compose.runtime.v4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b.\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0001\u0018\u0000 ¿\u00012\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0006\u0097\u0001\u009c\u0001À\u0001B/\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00002\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b\u001cH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0002\b\u001cH\u0086\b¢\u0006\u0004\b\"\u0010#J/\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0002\b\u001cH\u0086\b¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020$¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020!¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020!¢\u0006\u0004\b.\u0010/J\u001c\u00100\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0086\u0002¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0086\u0002¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\t2\n\u00107\u001a\u00060\u0005j\u0002`6¢\u0006\u0004\b8\u00101J\u0019\u00109\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e¢\u0006\u0004\b9\u00101J\u001d\u0010<\u001a\u00020\t2\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u000202¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bB\u0010AJ5\u0010J\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020I0H2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030C2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0EH\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u0004\u0018\u00010\u00042\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u00103\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020\t2\u0006\u0010S\u001a\u00020P2\u0006\u0010T\u001a\u00020PH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>2\u0006\u0010W\u001a\u00020IH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0017H\u0016¢\u0006\u0004\bZ\u0010\u0019J\u001f\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\\2\u0006\u0010[\u001a\u00020\u0005H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0010H\u0016¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0004\bb\u0010\u0012JC\u0010f\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bf\u0010gJC\u0010h\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bh\u0010gJC\u0010i\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bi\u0010gJM\u0010k\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2\b\b\u0002\u0010j\u001a\u00020\t2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bk\u0010lJ7\u0010m\u001a\u00020\u00172%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bm\u0010nJ'\u0010o\u001a\u00020\t2\n\u0010T\u001a\u00060\u0005j\u0002`\u000e2\n\u0010S\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0004\bo\u0010pJ5\u0010s\u001a\u00020\u00172#\u0010r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010L¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(q\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\b¢\u0006\u0004\bs\u0010nJV\u0010v\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e28\u0010r\u001a4\u0012\u0015\u0012\u0013\u0018\u00010L¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(q\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(u\u0012\u0004\u0012\u00020\u00170tH\u0080\b¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u0000¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u0017H\u0016¢\u0006\u0004\bz\u0010\u0019J\u000f\u0010{\u001a\u00020\u0017H\u0016¢\u0006\u0004\b{\u0010\u0019J\u000f\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b}\u0010~J\u0018\u0010\u0080\u0001\u001a\u00020|2\u0006\u0010\u007f\u001a\u00020\t¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u0019J\u001a\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0083\u0001H\u0096\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001e\u0010\u0086\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u001d\u0010\u0089\u0001\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0005\b\u0089\u0001\u00101J(\u0010\u008a\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2\u0006\u0010u\u001a\u00020\u0005H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J \u0010\u008c\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J \u0010\u008e\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J \u0010\u008f\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u008d\u0001J\u001e\u0010\u0090\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0087\u0001J\u001e\u0010\u0091\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0087\u0001J\u001e\u0010\u0092\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0087\u0001J\u001a\u0010\u0093\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0003H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020LH\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0097\u0001\u0010Q\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\b\u001a\u00020\u00078\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R(\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010¡\u0001\u001a\u0006\b§\u0001\u0010£\u0001\"\u0006\b¨\u0001\u0010¥\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010\u00ad\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010QR)\u0010±\u0001\u001a\u00020\u00052\u0007\u0010®\u0001\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b¯\u0001\u0010Q\u001a\u0006\b°\u0001\u0010\u0099\u0001R\u0018\u0010µ\u0001\u001a\u00030²\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R \u0010¹\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010L0¶\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0014\u0010»\u0001\u001a\u00020\t8F¢\u0006\b\u001a\u0006\bº\u0001\u0010£\u0001R\u001d\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010\u0094\u0001R\u0017\u0010¾\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010£\u0001¨\u0006Á\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/r;", "Landroidx/compose/runtime/u7;", "Landroidx/compose/runtime/tooling/j;", "", "Landroidx/compose/runtime/tooling/q;", "", "root", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "", "recordSourceInformation", "recordCallByInformation", "<init>", "(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZ)V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "Landroidx/compose/runtime/m6;", "m0", "(I)Landroidx/compose/runtime/m6;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "T0", "()J", "", "B", "()V", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/linkbuffer/u;", "Lkotlin/ExtensionFunctionType;", "block", "a0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/composer/linkbuffer/r;", "T", "Landroidx/compose/runtime/composer/linkbuffer/w;", "l0", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/runtime/composer/linkbuffer/e0;", "S0", "Q0", "()Landroidx/compose/runtime/composer/linkbuffer/e0;", "reader", "e0", "(Landroidx/compose/runtime/composer/linkbuffer/e0;)V", "P0", "()Landroidx/compose/runtime/composer/linkbuffer/w;", "editor", "c0", "(Landroidx/compose/runtime/composer/linkbuffer/w;)V", "h0", "(I)Z", "Landroidx/compose/runtime/composer/linkbuffer/k;", "anchor", "i0", "(Landroidx/compose/runtime/composer/linkbuffer/k;)Z", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "j0", "J0", "groupAnchor", "childAnchor", "L0", "(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)Z", "Le0/e;", "rememberManager", "s", "(Le0/e;)V", "x", "Landroidx/compose/runtime/h;", "applier", "Landroidx/collection/z2;", "Landroidx/compose/runtime/v4;", "references", "Landroidx/collection/h3;", "Landroidx/compose/runtime/u4;", "F", "(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;", "", "identityToFind", "l", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/g;", "I", "(ILandroidx/compose/runtime/g;)Z", "parent", "child", "J", "(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z", "state", "E", "(Le0/e;Landroidx/compose/runtime/u4;)V", "M", "target", "", "O", "(I)Ljava/util/List;", "scope", "Q", "(Landroidx/compose/runtime/m6;)Z", "u0", "Lkotlin/ParameterName;", "name", "visit", "g1", "(ILkotlin/jvm/functions/Function1;)V", "f1", "c1", "includeSiblingsOfStartGroup", "d1", "(IZLkotlin/jvm/functions/Function1;)V", "i1", "(Lkotlin/jvm/functions/Function1;)V", "M0", "(II)Z", "slot", "action", "p0", "Lkotlin/Function2;", "index", "o0", "(ILkotlin/jvm/functions/Function2;)V", "N0", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "w", "t", "", "S", "()Ljava/lang/String;", "includeSlots", "Y0", "(Z)Ljava/lang/String;", "U", "", "iterator", "()Ljava/util/Iterator;", "O0", "(I)I", "n0", "C0", "G0", "(II)Ljava/lang/Object;", "F0", "(I)Ljava/lang/Object;", "A0", "E0", "D0", "I0", "B0", "G", "()Ljava/lang/Iterable;", "a1", "()Ljava/lang/Object;", "b", "x0", "()I", "X0", "(I)V", "c", "Landroidx/compose/runtime/composer/linkbuffer/t;", "q0", "()Landroidx/compose/runtime/composer/linkbuffer/t;", "d", "Z", "w0", "()Z", "W0", "(Z)V", "e", "v0", "U0", "f", "Landroidx/compose/runtime/composer/linkbuffer/w;", "currentEditor", "g", "openReaders", "value", "h", "z0", "version", "", "r0", "()[I", "groups", "", "y0", "()[Ljava/lang/Object;", "slots", "s0", "hasEditor", "n", "compositionGroups", "isEmpty", "i", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 7 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 8 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 IntSet.kt\nandroidx/collection/IntSet\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 13 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,1271:1\n326#1,5:1329\n87#1,7:1379\n87#1,7:1386\n87#1,3:1393\n91#1,3:1402\n87#1,7:1405\n342#1:1412\n343#1:1417\n333#1:1418\n350#1:1425\n351#1,2:1427\n353#1,12:1436\n334#1,11:1464\n326#1,5:1476\n87#1,3:1505\n91#1,3:1534\n319#1:1537\n319#1:1663\n333#1:1686\n350#1:1693\n351#1,2:1695\n353#1,12:1704\n334#1:1732\n314#1:1741\n314#1:1749\n324#1:1803\n324#1:1822\n70#2:1272\n70#2:1526\n702#3,4:1273\n701#3,9:1277\n1395#4,4:1286\n1395#4,4:1290\n1395#4,4:1294\n1395#4,4:1298\n1395#4,4:1302\n1395#4,4:1322\n1395#4,4:1373\n1395#4,4:1413\n1395#4,4:1551\n1395#4,4:1585\n1395#4,4:1677\n1395#4,4:1682\n527#5,10:1306\n537#5,5:1317\n542#5:1326\n549#5,6:1334\n555#5,2:1341\n557#5,3:1344\n560#5,4:1348\n564#5,4:1353\n527#5,10:1357\n537#5,5:1368\n542#5:1377\n528#5:1378\n549#5,6:1419\n709#5:1429\n710#5:1431\n711#5:1433\n712#5:1435\n555#5,2:1448\n557#5,3:1451\n560#5,4:1455\n564#5,4:1460\n549#5,6:1481\n555#5,2:1489\n557#5,3:1492\n560#5,4:1496\n564#5,4:1501\n530#5,7:1538\n537#5,5:1546\n542#5:1555\n709#5:1557\n710#5:1559\n711#5:1561\n712#5:1563\n494#5,5:1565\n500#5:1571\n530#5,7:1572\n537#5,5:1580\n542#5:1589\n518#5,2:1590\n520#5,3:1593\n524#5:1597\n549#5,8:1598\n557#5,3:1607\n560#5,4:1611\n564#5,4:1616\n549#5,8:1620\n557#5,3:1629\n560#5,8:1633\n549#5,8:1641\n557#5,3:1650\n560#5,4:1654\n564#5,4:1659\n530#5,7:1664\n537#5,5:1672\n542#5:1681\n549#5,6:1687\n709#5:1697\n710#5:1699\n711#5:1701\n712#5:1703\n555#5,2:1716\n557#5,3:1719\n560#5,4:1723\n564#5,4:1728\n709#5:1734\n710#5:1736\n711#5:1738\n712#5:1740\n494#5,5:1742\n500#5:1748\n494#5,5:1750\n500#5:1756\n709#5:1763\n710#5:1765\n711#5:1767\n712#5:1769\n702#5,2:1793\n704#5:1796\n705#5:1799\n518#5,2:1804\n520#5,3:1807\n524#5:1811\n709#5:1812\n710#5:1814\n711#5:1816\n712#5:1818\n518#5,2:1823\n520#5,2:1826\n522#5:1829\n524#5:1831\n952#6:1316\n958#6:1327\n961#6:1340\n949#6:1343\n955#6:1347\n952#6:1367\n961#6:1426\n1080#6:1430\n1077#6:1432\n1082#6:1434\n949#6:1450\n955#6:1454\n946#6:1487\n952#6:1488\n949#6:1491\n955#6:1495\n952#6:1545\n961#6:1556\n1080#6:1558\n1077#6:1560\n1082#6:1562\n958#6:1564\n949#6:1570\n952#6:1579\n955#6:1592\n949#6:1596\n949#6:1606\n955#6:1610\n949#6:1628\n955#6:1632\n949#6:1649\n955#6:1653\n952#6:1671\n961#6:1694\n1080#6:1698\n1077#6:1700\n1082#6:1702\n949#6:1718\n955#6:1722\n961#6:1733\n1080#6:1735\n1077#6:1737\n1082#6:1739\n949#6:1747\n949#6:1755\n949#6:1757\n955#6:1758\n958#6:1759\n961#6:1761\n961#6:1762\n1080#6:1764\n1077#6:1766\n1082#6:1768\n958#6:1770\n958#6:1773\n958#6:1776\n946#6:1779\n961#6:1780\n958#6:1781\n946#6:1782\n961#6:1783\n958#6:1784\n1077#6:1792\n1080#6:1795\n1082#6:1797\n1077#6:1798\n955#6:1806\n949#6:1810\n1080#6:1813\n1077#6:1815\n1082#6:1817\n952#6:1819\n961#6:1820\n958#6:1821\n955#6:1825\n958#6:1828\n949#6:1830\n987#6:1832\n958#6:1833\n984#6:1835\n958#6:1836\n529#7:1328\n529#7:1760\n529#7:1771\n529#7:1774\n529#7:1777\n529#7:1786\n529#7:1787\n529#7:1788\n529#7:1789\n529#7:1790\n529#7:1791\n529#7:1800\n529#7:1801\n529#7:1802\n529#7:1838\n84#8:1352\n84#8:1459\n84#8:1500\n84#8:1615\n84#8:1658\n84#8:1727\n287#9,6:1396\n1#10:1475\n255#11,4:1508\n225#11,7:1512\n236#11,3:1520\n239#11,2:1524\n242#11,6:1527\n259#11:1533\n1399#12:1519\n1270#12:1523\n169#13:1772\n162#13:1775\n178#13:1778\n124#13:1785\n124#13:1834\n114#13:1837\n124#13:1839\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n*L\n147#1:1329,5\n173#1:1379,7\n177#1:1386,7\n186#1:1393,3\n186#1:1402,3\n220#1:1405,7\n223#1:1412\n223#1:1417\n223#1:1418\n223#1:1425\n223#1:1427,2\n223#1:1436,12\n223#1:1464,11\n237#1:1476,5\n265#1:1505,3\n265#1:1534,3\n282#1:1537\n337#1:1663\n343#1:1686\n343#1:1693\n343#1:1695,2\n343#1:1704,12\n343#1:1732\n454#1:1741\n520#1:1749\n451#1:1803\n490#1:1822\n63#1:1272\n267#1:1526\n84#1:1273,4\n84#1:1277,9\n105#1:1286,4\n111#1:1290,4\n116#1:1294,4\n117#1:1298,4\n125#1:1302,4\n133#1:1322,4\n165#1:1373,4\n223#1:1413,4\n282#1:1551,4\n319#1:1585,4\n337#1:1677,4\n342#1:1682,4\n133#1:1306,10\n133#1:1317,5\n133#1:1326\n147#1:1334,6\n147#1:1341,2\n147#1:1344,3\n147#1:1348,4\n147#1:1353,4\n165#1:1357,10\n165#1:1368,5\n165#1:1377\n165#1:1378\n223#1:1419,6\n223#1:1429\n223#1:1431\n223#1:1433\n223#1:1435\n223#1:1448,2\n223#1:1451,3\n223#1:1455,4\n223#1:1460,4\n237#1:1481,6\n237#1:1489,2\n237#1:1492,3\n237#1:1496,4\n237#1:1501,4\n282#1:1538,7\n282#1:1546,5\n282#1:1555\n300#1:1557\n300#1:1559\n300#1:1561\n300#1:1563\n314#1:1565,5\n314#1:1571\n319#1:1572,7\n319#1:1580,5\n319#1:1589\n324#1:1590,2\n324#1:1593,3\n324#1:1597\n330#1:1598,8\n330#1:1607,3\n330#1:1611,4\n330#1:1616,4\n330#1:1620,8\n330#1:1629,3\n330#1:1633,8\n333#1:1641,8\n333#1:1650,3\n333#1:1654,4\n333#1:1659,4\n337#1:1664,7\n337#1:1672,5\n337#1:1681\n343#1:1687,6\n343#1:1697\n343#1:1699\n343#1:1701\n343#1:1703\n343#1:1716,2\n343#1:1719,3\n343#1:1723,4\n343#1:1728,4\n352#1:1734\n352#1:1736\n352#1:1738\n352#1:1740\n454#1:1742,5\n454#1:1748\n520#1:1750,5\n520#1:1756\n542#1:1763\n542#1:1765\n542#1:1767\n542#1:1769\n425#1:1793,2\n425#1:1796\n425#1:1799\n451#1:1804,2\n451#1:1807,3\n451#1:1811\n466#1:1812\n466#1:1814\n466#1:1816\n466#1:1818\n490#1:1823,2\n490#1:1826,2\n490#1:1829\n490#1:1831\n133#1:1316\n142#1:1327\n148#1:1340\n147#1:1343\n147#1:1347\n165#1:1367\n223#1:1426\n223#1:1430\n223#1:1432\n223#1:1434\n223#1:1450\n223#1:1454\n238#1:1487\n251#1:1488\n237#1:1491\n237#1:1495\n282#1:1545\n298#1:1556\n300#1:1558\n300#1:1560\n300#1:1562\n303#1:1564\n314#1:1570\n319#1:1579\n324#1:1592\n324#1:1596\n330#1:1606\n330#1:1610\n330#1:1628\n330#1:1632\n333#1:1649\n333#1:1653\n337#1:1671\n343#1:1694\n343#1:1698\n343#1:1700\n343#1:1702\n343#1:1718\n343#1:1722\n350#1:1733\n352#1:1735\n352#1:1737\n352#1:1739\n454#1:1747\n520#1:1755\n531#1:1757\n533#1:1758\n535#1:1759\n538#1:1761\n541#1:1762\n542#1:1764\n542#1:1766\n542#1:1768\n549#1:1770\n555#1:1773\n561#1:1776\n566#1:1779\n568#1:1780\n570#1:1781\n391#1:1782\n393#1:1783\n394#1:1784\n423#1:1792\n425#1:1795\n425#1:1797\n425#1:1798\n451#1:1806\n451#1:1810\n466#1:1813\n466#1:1815\n466#1:1817\n482#1:1819\n485#1:1820\n489#1:1821\n490#1:1825\n492#1:1828\n490#1:1830\n502#1:1832\n502#1:1833\n517#1:1835\n517#1:1836\n142#1:1328\n535#1:1760\n550#1:1771\n556#1:1774\n562#1:1777\n403#1:1786\n406#1:1787\n409#1:1788\n412#1:1789\n415#1:1790\n418#1:1791\n426#1:1800\n430#1:1801\n434#1:1802\n517#1:1838\n147#1:1352\n223#1:1459\n237#1:1500\n330#1:1615\n333#1:1658\n343#1:1727\n187#1:1396,6\n266#1:1508,4\n266#1:1512,7\n266#1:1520,3\n266#1:1524,2\n266#1:1527,6\n266#1:1533\n266#1:1519\n266#1:1523\n551#1:1772\n557#1:1775\n563#1:1778\n395#1:1785\n502#1:1834\n517#1:1837\n517#1:1839\n*E\n"})
public final class r extends u7 implements androidx.compose.runtime.tooling.j, Iterable<androidx.compose.runtime.tooling.q>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f30112i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30113j = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t f30115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private w f30118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30120h;

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0086\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/r$a;", "", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/linkbuffer/u;", "", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/runtime/composer/linkbuffer/r;", "a", "(Landroidx/compose/runtime/composer/linkbuffer/t;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/composer/linkbuffer/r;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ r b(a aVar, t tVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                tVar = new t();
            }
            u uVar = new u(tVar, false, false);
            uVar.f();
            function1.invoke(uVar);
            return uVar.d();
        }

        @qd.l
        public final r a(@qd.l t tVar, @qd.l Function1<? super u, Unit> function1) {
            u uVar = new u(tVar, false, false);
            uVar.f();
            function1.invoke(uVar);
            return uVar.d();
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001b\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0017\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR\u0015\u0010\u001b\u001a\u00060\u0018R\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010 \u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\"\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b)\u0010%R\u0011\u0010,\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0011\u0010.\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b-\u0010%R\u0011\u00100\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0011\u00102\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b1\u0010%¨\u00063"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/r$b;", "", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "c", "()Ljava/util/List;", "children", "l", "slots", "h", "key", "d", "flags", "Landroidx/compose/runtime/composer/linkbuffer/r$c;", "k", "()Landroidx/compose/runtime/composer/linkbuffer/r$c;", "slotRange", "j", "()Ljava/lang/Object;", "objectKey", "i", "node", "b", "aux", "", "n", "()Z", "isNode", "m", "isMovableContent", "e", "hasMovableContent", "p", "isSubComposition", "g", "hasSubComposition", "o", "isRecomposeRequired", "f", "hasRecomposeRequired", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n946#2:1272\n958#2:1273\n961#2:1274\n955#2:1290\n955#2:1294\n949#2:1298\n961#2:1300\n529#3:1275\n529#3:1277\n529#3:1279\n529#3:1281\n529#3:1282\n529#3:1283\n529#3:1284\n529#3:1285\n529#3:1286\n529#3:1287\n529#3:1288\n529#3:1289\n169#4:1276\n178#4:1278\n162#4:1280\n324#5:1291\n518#6,2:1292\n520#6,3:1295\n524#6:1299\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n*L\n606#1:1272\n609#1:1273\n612#1:1274\n668#1:1290\n670#1:1294\n670#1:1298\n675#1:1300\n616#1:1275\n622#1:1277\n628#1:1279\n633#1:1281\n636#1:1282\n639#1:1283\n642#1:1284\n645#1:1285\n648#1:1286\n651#1:1287\n665#1:1288\n666#1:1289\n617#1:1276\n623#1:1278\n629#1:1280\n670#1:1291\n670#1:1292,2\n670#1:1295,3\n670#1:1299\n*E\n"})
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30121a;

        /* JADX INFO: compiled from: SlotTable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001R\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Landroidx/compose/runtime/composer/linkbuffer/r$b;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$DebugGroup$children$1", f = "SlotTable.kt", i = {0, 0, 0}, l = {592}, m = "invokeSuspend", n = {"$this$sequence", "groups$iv$iv", "current$iv$iv"}, s = {"L$0", "L$2", "I$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup$children$1\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1271:1\n324#2:1272\n518#3,2:1273\n520#3,3:1276\n524#3:1280\n955#4:1275\n949#4:1279\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup$children$1\n*L\n592#1:1272\n592#1:1273,2\n592#1:1276,3\n592#1:1280\n592#1:1275\n592#1:1279\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super b>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f30123b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f30124c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f30125d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f30126e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private /* synthetic */ Object f30127f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ r f30128g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ b f30129h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r rVar, b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f30128g = rVar;
                this.f30129h = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f30128g, this.f30129h, continuation);
                aVar.f30127f = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0059 -> B:13:0x005c). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                r rVar;
                int[] iArr;
                int i10;
                SequenceScope sequenceScope;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f30126e;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    SequenceScope sequenceScope2 = (SequenceScope) this.f30127f;
                    r rVar2 = this.f30128g;
                    int iA = this.f30129h.a();
                    rVar = this.f30128g;
                    int[] iArrP = rVar2.q0().p();
                    int i12 = iArrP[iA + 3];
                    iArr = iArrP;
                    i10 = i12;
                    sequenceScope = sequenceScope2;
                    if (i10 > 0) {
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f30125d;
                    iArr = (int[]) this.f30124c;
                    rVar = (r) this.f30123b;
                    sequenceScope = (SequenceScope) this.f30127f;
                    ResultKt.n(obj);
                    i10 = iArr[i10 + 1];
                    if (i10 > 0) {
                        b bVar = rVar.new b(i10);
                        this.f30127f = sequenceScope;
                        this.f30123b = rVar;
                        this.f30124c = iArr;
                        this.f30125d = i10;
                        this.f30126e = 1;
                        if (sequenceScope.a(bVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i10 = iArr[i10 + 1];
                        if (i10 > 0) {
                            return Unit.f107790a;
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<? super b> sequenceScope, Continuation<? super Unit> continuation) {
                return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.runtime.composer.linkbuffer.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SlotTable.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$DebugGroup$slots$1", f = "SlotTable.kt", i = {0, 0}, l = {600}, m = "invokeSuspend", n = {"$this$sequence", "address"}, s = {"L$0", "I$0"}, v = 1)
        static final class C0215b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f30130b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f30131c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f30132d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private /* synthetic */ Object f30133e;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ r f30135g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0215b(r rVar, Continuation<? super C0215b> continuation) {
                super(2, continuation);
                this.f30135g = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0215b c0215b = b.this.new C0215b(this.f30135g, continuation);
                c0215b.f30133e = obj;
                return c0215b;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0055 -> B:13:0x0058). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                int iB;
                int i10;
                SequenceScope sequenceScope;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f30132d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    SequenceScope sequenceScope2 = (SequenceScope) this.f30133e;
                    c cVarK = b.this.k();
                    int i12 = f.i(b.this.d()) + cVarK.a();
                    iB = cVarK.b();
                    i10 = i12;
                    sequenceScope = sequenceScope2;
                    if (i10 < iB) {
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iB = this.f30131c;
                    i10 = this.f30130b;
                    sequenceScope = (SequenceScope) this.f30133e;
                    ResultKt.n(obj);
                    i10++;
                    if (i10 < iB) {
                        Object obj2 = r.Y(this.f30135g)[i10];
                        this.f30133e = sequenceScope;
                        this.f30130b = i10;
                        this.f30131c = iB;
                        this.f30132d = 1;
                        if (sequenceScope.a(obj2, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i10++;
                        if (i10 < iB) {
                            return Unit.f107790a;
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<Object> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0215b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public b(int i10) {
            this.f30121a = i10;
        }

        public final int a() {
            return this.f30121a;
        }

        @qd.m
        public final Object b() {
            if ((d() & f.f30044c) != 33554432) {
                return androidx.compose.runtime.h0.f30440a.a();
            }
            return r.Y(r.this)[Integer.bitCount(d() & 25165824) + k().a()];
        }

        @qd.l
        public final List<b> c() {
            return SequencesKt.I3(SequencesKt.b(new a(r.this, this, null)));
        }

        public final int d() {
            return r.X(r.this)[this.f30121a + 4];
        }

        public final boolean e() {
            return (d() & 536870912) == 536870912;
        }

        public final boolean f() {
            return (d() & 134217728) == 134217728;
        }

        public final boolean g() {
            return (d() & Integer.MIN_VALUE) == Integer.MIN_VALUE;
        }

        public final int h() {
            return r.X(r.this)[this.f30121a];
        }

        @qd.m
        public final Object i() {
            if ((d() & 8388608) != 8388608) {
                return androidx.compose.runtime.h0.f30440a.a();
            }
            Object[] objArrY = r.Y(r.this);
            int iA = k().a();
            d();
            return objArrY[iA];
        }

        @qd.m
        public final Object j() {
            if ((d() & 16777216) != 16777216) {
                return androidx.compose.runtime.h0.f30440a.a();
            }
            return r.Y(r.this)[Integer.bitCount(d() & 8388608) + k().a()];
        }

        @qd.l
        public final c k() {
            r rVar = r.this;
            return rVar.new c(r.X(rVar)[this.f30121a + 5]);
        }

        @qd.l
        public final List<Object> l() {
            return SequencesKt.I3(SequencesKt.b(new C0215b(r.this, null)));
        }

        public final boolean m() {
            return (d() & 268435456) == 268435456;
        }

        public final boolean n() {
            return (d() & 8388608) == 8388608;
        }

        public final boolean o() {
            return (d() & 67108864) == 67108864;
        }

        public final boolean p() {
            return (d() & 67108864) == 67108864;
        }

        @qd.l
        public String toString() {
            r rVar = r.this;
            StringBuilder sb2 = new StringBuilder("Group(");
            sb2.append(h());
            if ((d() & (-67108864)) != 0) {
                sb2.append(", flags=");
                if (m()) {
                    sb2.append('C');
                }
                if (e()) {
                    sb2.append('c');
                }
                if (p()) {
                    sb2.append('S');
                }
                if (g()) {
                    sb2.append('s');
                }
                if (o()) {
                    sb2.append('R');
                }
                if (f()) {
                    sb2.append('r');
                }
            }
            if ((d() & 16777216) == 16777216) {
                sb2.append(", object key");
            }
            if ((d() & f.f30044c) == 33554432) {
                sb2.append(", aux");
            }
            if (n()) {
                sb2.append(", node");
            }
            int[] iArrX = r.X(rVar);
            int i10 = this.f30121a;
            if (iArrX[i10 + 3] != -1) {
                int[] iArrP = rVar.q0().p();
                int i11 = 0;
                for (int i12 = iArrP[i10 + 3]; i12 > 0; i12 = iArrP[i12 + 1]) {
                    i11++;
                }
                sb2.append(", ");
                sb2.append(i11);
                sb2.append(i11 == 1 ? " child" : " children");
            }
            if (r.X(rVar)[this.f30121a + 5] != -1) {
                sb2.append(", ");
                sb2.append(k().d());
                sb2.append(" slots");
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\nR\u0011\u0010\r\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/r$c;", "", "", "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;", "range", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V", "a", "I", "c", "()I", "address", "d", "size", "b", "end", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n1077#2:1272\n1080#2:1275\n1082#2:1277\n1077#2:1278\n702#3,2:1273\n704#3:1276\n705#3:1279\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n*L\n687#1:1272\n690#1:1275\n690#1:1277\n690#1:1278\n690#1:1273,2\n690#1:1276\n690#1:1279\n*E\n"})
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30136a;

        public c(int i10) {
            this.f30136a = i10;
        }

        public final int a() {
            return this.f30136a >> 4;
        }

        public final int b() {
            return d() + (this.f30136a >> 4);
        }

        public final int c() {
            return this.f30136a;
        }

        public final int d() {
            t tVarQ0 = r.this.q0();
            int i10 = this.f30136a;
            if (i10 == -1) {
                return 0;
            }
            int i11 = (i10 & 15) + 1;
            return i11 > 15 ? tVarQ0.q().n(i10 >> 4) : i11;
        }
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/runtime/composer/linkbuffer/r$d", "", "", "", "iterator", "()Ljava/util/Iterator;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Iterable<Object>, KMappedMarker {

        /* JADX INFO: compiled from: SlotTable.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$getSlots$1$iterator$1", f = "SlotTable.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {580}, m = "invokeSuspend", n = {"$this$iterator", "this_$iv", "toVisit$iv$iv$iv", "groups$iv$iv$iv", "this_$iv$iv", "start$iv$iv$iv", "includeSiblingsOfStartGroup$iv$iv$iv", "group$iv$iv$iv", "size$iv$iv", "address$iv$iv", "index$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"}, v = 1)
        @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$getSlots$1$iterator$1\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 6 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,1271:1\n342#2:1272\n343#2:1277\n333#2:1278\n350#2:1285\n351#2,2:1287\n353#2,12:1296\n334#2,11:1324\n1395#3,4:1273\n549#4,6:1279\n709#4:1289\n710#4:1291\n711#4:1293\n712#4:1295\n555#4,2:1308\n557#4,3:1311\n560#4,4:1315\n564#4,4:1320\n961#5:1286\n1080#5:1290\n1077#5:1292\n1082#5:1294\n949#5:1310\n955#5:1314\n84#6:1319\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$getSlots$1$iterator$1\n*L\n580#1:1272\n580#1:1277\n580#1:1278\n580#1:1285\n580#1:1287,2\n580#1:1296,12\n580#1:1324,11\n580#1:1273,4\n580#1:1279,6\n580#1:1289\n580#1:1291\n580#1:1293\n580#1:1295\n580#1:1308,2\n580#1:1311,3\n580#1:1315,4\n580#1:1320,4\n580#1:1286\n580#1:1290\n580#1:1292\n580#1:1294\n580#1:1310\n580#1:1314\n580#1:1319\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f30139b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f30140c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f30141d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f30142e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f30143f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f30144g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f30145h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f30146i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f30147j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f30148k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f30149l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private /* synthetic */ Object f30150m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ r f30151n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r rVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f30151n = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f30151n, continuation);
                aVar.f30150m = obj;
                return aVar;
            }

            /* JADX WARN: Path cross not found for [B:29:0x00cd, B:30:0x00cf], limit reached: 41 */
            /* JADX WARN: Path cross not found for [B:30:0x00cf, B:29:0x00cd], limit reached: 41 */
            /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00cd A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0069 -> B:28:0x00cb). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00bf -> B:26:0x00c2). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 237
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.composer.linkbuffer.r.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<Object> sequenceScope, Continuation<? super Unit> continuation) {
                return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        d() {
        }

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return SequencesKt.a(new a(r.this, null));
        }
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001R\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Landroidx/compose/runtime/composer/linkbuffer/r$b;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$toDebugTree$1", f = "SlotTable.kt", i = {0, 0, 0}, l = {585}, m = "invokeSuspend", n = {"$this$sequence", "groups$iv$iv", "current$iv$iv"}, s = {"L$0", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1271:1\n314#2:1272\n494#3,5:1273\n500#3:1279\n949#4:1278\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n*L\n585#1:1272\n585#1:1273,5\n585#1:1279\n585#1:1278\n*E\n"})
    static final class e extends RestrictedSuspendLambda implements Function2<SequenceScope<? super b>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f30153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f30155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f30156f;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = r.this.new e(continuation);
            eVar.f30156f = obj;
            return eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0053 -> B:13:0x0056). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            r rVar;
            int[] iArrP;
            int i10;
            SequenceScope sequenceScope;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f30155e;
            if (i11 == 0) {
                ResultKt.n(obj);
                SequenceScope sequenceScope2 = (SequenceScope) this.f30156f;
                r rVar2 = r.this;
                int iX0 = rVar2.x0();
                rVar = r.this;
                iArrP = rVar2.q0().p();
                i10 = iX0;
                sequenceScope = sequenceScope2;
                if (i10 >= 0) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f30154d;
                iArrP = (int[]) this.f30153c;
                rVar = (r) this.f30152b;
                sequenceScope = (SequenceScope) this.f30156f;
                ResultKt.n(obj);
                i10 = iArrP[i10 + 1];
                if (i10 >= 0) {
                    b bVar = rVar.new b(i10);
                    this.f30156f = sequenceScope;
                    this.f30152b = rVar;
                    this.f30153c = iArrP;
                    this.f30154d = i10;
                    this.f30155e = 1;
                    if (sequenceScope.a(bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i10 = iArrP[i10 + 1];
                    if (i10 >= 0) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super b> sequenceScope, Continuation<? super Unit> continuation) {
            return ((e) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public r() {
        this(0, null, false, false, 15, null);
    }

    public static final int[] X(r rVar) {
        return rVar.f30115c.p();
    }

    public static final Object[] Y(r rVar) {
        return rVar.f30115c.r();
    }

    private static final void Z0(StringBuilder sb2, r rVar, boolean z10, int i10, String str) {
        int iN;
        sb2.append(str);
        int[] iArrP = rVar.f30115c.p();
        StringBuilder sbA = o3.a("Group(", i10, ") key: ");
        sbA.append(iArrP[i10]);
        sb2.append(sbA.toString());
        Object[] objArrR = rVar.f30115c.r();
        int i11 = iArrP[i10 + 5];
        int i12 = iArrP[i10 + 4];
        int i13 = 8388607 & i12;
        if (i13 > 0) {
            sb2.append(" Nodes: ");
            sb2.append(i13);
        }
        if (((-67108864) & i12) != 0) {
            sb2.append(" Marks: ");
            if ((i12 & 268435456) == 268435456) {
                sb2.append('C');
            }
            if ((i12 & 536870912) == 536870912) {
                sb2.append('c');
            }
            if ((i12 & 1073741824) == 1073741824) {
                sb2.append('S');
            }
            if ((i12 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                sb2.append('s');
            }
            if ((i12 & 67108864) == 67108864) {
                sb2.append('R');
            }
            if ((i12 & 134217728) == 134217728) {
                sb2.append('r');
            }
        }
        if (z10) {
            int i14 = i11 >> 4;
            if (i11 != -1) {
                t tVar = rVar.f30115c;
                if (i11 == -1) {
                    iN = 0;
                } else {
                    iN = (i11 & 15) + 1;
                    if (iN > 15) {
                        iN = tVar.q().n(i14);
                    }
                }
                int i15 = iN + i14;
                if ((i12 & 8388608) == 8388608) {
                    sb2.append(" Node: ");
                    sb2.append(d0.s(objArrR[i14], 10));
                    i14++;
                }
                if ((i12 & 16777216) == 16777216) {
                    sb2.append(" Key: ");
                    sb2.append(d0.s(objArrR[i14], 10));
                    i14++;
                }
                if ((i12 & f.f30044c) == 33554432) {
                    sb2.append(" Aux: ");
                    sb2.append(d0.s(objArrR[i14], 10));
                    i14++;
                }
                if (i14 < i15) {
                    sb2.append(" (" + i14 + org.objectweb.asm.signature.b.f117578c + i15 + ")[");
                    while (i14 < i15) {
                        int i16 = i14 + 1;
                        sb2.append(d0.s(objArrR[i14], 10));
                        if (i16 < i15) {
                            sb2.append(", ");
                        }
                        i14 = i16;
                    }
                    sb2.append("]");
                }
            }
        }
        sb2.append(':');
        sb2.append('\n');
        String str2 = str + "  ";
        int[] iArrP2 = rVar.f30115c.p();
        for (int i17 = iArrP2[i10 + 3]; i17 > 0; i17 = iArrP2[i17 + 1]) {
            Z0(sb2, rVar, z10, i17, str2);
        }
    }

    public static void e1(r rVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        int i12;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        t tVar = rVar.f30115c;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        int iJ = i10;
        while (true) {
            function1.invoke(Integer.valueOf(iJ));
            if ((iJ != i10 || z10) && (i12 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i12);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    private static final int j1(b2 b2Var, int[] iArr, r rVar, Object[] objArr, int i10, int i11) {
        r rVar2 = rVar;
        if (i11 == -1) {
            return 0;
        }
        if (b2Var.d(i11)) {
            throw new IllegalStateException(("Circular group encountered at " + i11).toString());
        }
        b2Var.G(i11);
        if (i11 % 6 != 0) {
            throw new IllegalStateException(("Invalid group address: " + i11).toString());
        }
        if (iArr[i11 + 2] != i10) {
            throw new IllegalStateException(("Invalid parent link in group " + i11).toString());
        }
        Object[] objArr2 = objArr;
        k1(rVar2, objArr2, i11, iArr[i11 + 5]);
        int i12 = i11 + 4;
        int i13 = iArr[i12] & f.f30051j;
        int[] iArrP = rVar2.f30115c.p();
        int i14 = iArrP[i11 + 3];
        int iJ1 = 0;
        int i15 = 0;
        while (i14 > 0) {
            iJ1 += j1(b2Var, iArr, rVar2, objArr2, i11, i14);
            int iH = f.h(iArr[i14 + 4]);
            i15 |= iH;
            if (iH != 0 && (i13 & iH) == 0) {
                StringBuilder sbA = i1.a("Group ", i14, " contains a flag that the parent, ", i11, ", is not recorded as having, ");
                CharsKt.a(16);
                String string = Integer.toString(iH, 16);
                Intrinsics.o(string, "toString(...)");
                sbA.append(string);
                sbA.append(StringUtil.SPACE);
                sbA.append(d0.n(iH));
                throw new IllegalStateException(sbA.toString().toString());
            }
            i14 = iArrP[i14 + 1];
            rVar2 = rVar;
            objArr2 = objArr;
        }
        int i16 = iArr[i12];
        int i17 = i16 & g.f30058e;
        if (i17 != iJ1) {
            StringBuilder sbA2 = i1.a("Unexpected node count for group ", i11, ", expected ", iJ1, ", received: ");
            sbA2.append(i17);
            throw new IllegalStateException(sbA2.toString().toString());
        }
        if (i13 == i15) {
            if ((i16 & 8388608) == 8388608) {
                return 1;
            }
            return i16 & g.f30058e;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected has mark flags for group ");
        sb2.append(i11);
        sb2.append(", expected ");
        CharsKt.a(16);
        String string2 = Integer.toString(i15, 16);
        Intrinsics.o(string2, "toString(...)");
        sb2.append(string2);
        sb2.append(StringUtil.SPACE);
        sb2.append(d0.n(i15));
        sb2.append(", received ");
        CharsKt.a(16);
        String string3 = Integer.toString(i13, 16);
        Intrinsics.o(string3, "toString(...)");
        sb2.append(string3);
        sb2.append(StringUtil.SPACE);
        sb2.append(d0.n(i13));
        throw new IllegalStateException(sb2.toString().toString());
    }

    private static final void k1(r rVar, Object[] objArr, int i10, int i11) {
        if (i11 == -1) {
            return;
        }
        t tVar = rVar.f30115c;
        int i12 = (i11 & 15) + 1;
        int i13 = i11 >> 4;
        if (i12 > 15) {
            tVar.q().n(i13);
        }
        if (i13 < 0 || i13 >= objArr.length) {
            throw new IllegalStateException(("Slot index for group " + i10 + " out of bounds: " + i13).toString());
        }
    }

    private final m6 m0(int i10) {
        int[] iArrP = this.f30115c.p();
        int i11 = i10;
        while (true) {
            if (i11 <= 0) {
                if (i11 != 0) {
                    return null;
                }
                t3.a("Traversing parent of group not in the slot table: ", i10);
                return null;
            }
            m6 m6VarU0 = u0(i11);
            if (m6VarU0 != null) {
                if (m6VarU0.x() && i11 != i10) {
                    return m6VarU0;
                }
                m6VarU0.L(true);
            }
            i11 = iArrP[i11 + 2];
        }
    }

    private final int[] r0() {
        return this.f30115c.p();
    }

    private final Object[] y0() {
        return this.f30115c.r();
    }

    @qd.m
    public final Object A0(int i10) {
        int i11 = this.f30115c.p()[i10 + 4];
        if ((i11 & f.f30044c) == 33554432) {
            return G0(i10, Integer.bitCount(i11 & 25165824));
        }
        return null;
    }

    @Override // androidx.compose.runtime.u7
    public void B() {
        int i10 = this.f30114b;
        if (i10 != -1) {
            this.f30115c.l(i10);
            this.f30114b = -1;
        }
    }

    public final int B0(int i10) {
        return this.f30115c.p()[i10 + 4];
    }

    public final boolean C0(int i10) {
        return (this.f30115c.p()[i10 + 4] & f.f30044c) == 33554432;
    }

    public final int D0(int i10) {
        return this.f30115c.p()[i10];
    }

    @Override // androidx.compose.runtime.u7
    public void E(@qd.l e0.e eVar, @qd.l u4 u4Var) {
        w wVarP0 = P0();
        try {
            d0.q(wVarP0, eVar);
            Unit unit = Unit.f107790a;
        } finally {
            wVarP0.e();
        }
    }

    @qd.m
    public final Object E0(int i10) {
        if ((this.f30115c.p()[i10 + 4] & 8388608) == 8388608) {
            return G0(i10, 0);
        }
        return null;
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public h3<v4, u4> F(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l z2<v4> z2Var) {
        r2 r2VarU = i3.u();
        w wVarP0 = P0();
        try {
            Object[] objArr = z2Var.f6297a;
            int i10 = z2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                v4 v4Var = (v4) objArr[i11];
                k kVarC = l.c(v4Var.a());
                if (wVarP0.s().i0(kVarC)) {
                    wVarP0.U(kVarC);
                    r2VarU.q0(v4Var, d0.l(v4Var.b(), v4Var, wVarP0, hVar));
                }
            }
            Unit unit = Unit.f107790a;
            wVarP0.e();
            return r2VarU;
        } catch (Throwable th) {
            wVarP0.e();
            throw th;
        }
    }

    @qd.m
    public final Object F0(int i10) {
        int i11 = this.f30115c.p()[i10 + 4];
        if ((i11 & 16777216) == 16777216) {
            return G0(i10, Integer.bitCount(i11 & 8388608));
        }
        return null;
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public Iterable<Object> G() {
        return new d();
    }

    @qd.m
    public final Object G0(int i10, int i11) {
        int i12 = i10 + 5;
        if (this.f30115c.p()[i12] == -1 || i11 < 0) {
            return null;
        }
        int i13 = this.f30115c.p()[i12];
        t tVar = this.f30115c;
        int iN = (i13 & 15) + 1;
        int i14 = i13 >> 4;
        if (iN > 15) {
            iN = tVar.q().n(i14);
        }
        if (i11 >= iN) {
            return null;
        }
        return this.f30115c.r()[i14 + i11];
    }

    @Override // androidx.compose.runtime.u7
    public boolean I(int i10, @qd.l androidx.compose.runtime.g gVar) {
        k kVarC = l.c(gVar);
        return this.f30115c.y(kVarC) && M0(kVarC.b(), i10);
    }

    public final int I0(int i10) {
        return this.f30115c.p()[i10 + 5];
    }

    @Override // androidx.compose.runtime.u7
    public boolean J(@qd.l androidx.compose.runtime.g gVar, @qd.l androidx.compose.runtime.g gVar2) {
        return L0(l.c(gVar), l.c(gVar2));
    }

    public final boolean J0(int i10) {
        int i11;
        int[] iArrP = this.f30115c.p();
        Object[] objArrR = this.f30115c.r();
        t tVar = this.f30115c;
        if (i10 < 0) {
            return false;
        }
        a3 a3Var = new a3();
        int[] iArrP2 = tVar.p();
        int iJ = i10;
        while (d0.p(objArrR, iArrP[iJ + 5]) == null) {
            if (iJ != i10 && (i11 = iArrP2[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArrP2[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return false;
                }
                iJ = a3Var.j();
            }
        }
        return true;
    }

    public final boolean L0(@qd.l k kVar, @qd.l k kVar2) {
        if (!kVar.a() || !kVar2.a()) {
            return false;
        }
        if (kVar.equals(kVar2)) {
            return true;
        }
        t tVar = this.f30115c;
        if (!tVar.y(kVar2) || !tVar.y(kVar)) {
            return false;
        }
        int iB = kVar.b();
        int iB2 = kVar2.b();
        if (!tVar.g(iB) || !tVar.g(iB2)) {
            return false;
        }
        int[] iArrP = tVar.p();
        int i10 = iArrP[iB2 + 2];
        while (i10 > 0) {
            if (i10 == iB) {
                return true;
            }
            if (iB <= 0) {
                return false;
            }
            i10 = iArrP[i10 + 2];
        }
        if (!(i10 != 0)) {
            t3.a("Traversing parent of group not in the slot table: ", iB2);
        }
        return false;
    }

    @Override // androidx.compose.runtime.u7
    public void M() {
        if (s0()) {
            androidx.compose.runtime.j0.d("Cannot read while an editor is pending");
        }
        t tVar = this.f30115c;
        int iJ = this.f30114b;
        if (iJ < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        while (true) {
            int i10 = this.f30115c.p()[iJ + 5];
            if (i10 != -1) {
                t tVar2 = this.f30115c;
                int iN = (i10 & 15) + 1;
                int i11 = i10 >> 4;
                if (iN > 15) {
                    iN = tVar2.q().n(i11);
                }
                for (int i12 = 0; i12 < iN; i12++) {
                    Object obj = this.f30115c.r()[i11 + i12];
                    if (Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
                        break;
                    }
                    k6 k6Var = obj instanceof k6 ? (k6) obj : null;
                    if (k6Var != null) {
                        k6Var.invalidate();
                    }
                }
            }
            int i13 = iArrP[iJ + 1];
            if (i13 >= 0) {
                a3Var.l(i13);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final boolean M0(int i10, int i11) {
        int[] iArrP = this.f30115c.p();
        int i12 = i10;
        while (true) {
            if (i12 <= 0) {
                if (!(i12 != 0)) {
                    t3.a("Traversing parent of group not in the slot table: ", i10);
                }
                return false;
            }
            if (i12 == i11) {
                return true;
            }
            i12 = iArrP[i12 + 2];
        }
    }

    @qd.l
    public final r N0() {
        return new r(0, this.f30115c, this.f30116d, this.f30117e, 1, null);
    }

    @Override // androidx.compose.runtime.u7
    @qd.m
    public List<m6> O(int i10) {
        boolean z10;
        List<m6> list;
        boolean z11;
        List<m6> list2;
        int i11;
        int i12;
        int i13;
        m6 m6VarM0;
        b2 b2Var;
        int i14 = 0;
        boolean z12 = true;
        List<m6> list3 = null;
        b2 b2Var2 = new b2(0, 1, null);
        ArrayList arrayList = new ArrayList();
        b2 b2Var3 = new b2(0, 1, null);
        b2Var3.G(i10);
        b2Var3.G(-3);
        a2<b2> a2VarO = this.f30115c.o();
        if (a2VarO != null && (b2Var = (b2) a2VarO.n(i10)) != null) {
            b2Var3.H(b2Var);
        }
        int i15 = this.f30114b;
        t tVar = this.f30115c;
        if (i15 >= 0) {
            a3 a3Var = new a3();
            int[] iArrP = tVar.p();
            int iJ = i15;
            while (true) {
                int i16 = this.f30115c.p()[iJ];
                if (b2Var3.d(i16)) {
                    if (i16 != -3) {
                        b2Var2.U(iJ);
                    }
                    if (z12) {
                        m6 m6VarM02 = m0(iJ);
                        if (m6VarM02 != null) {
                            arrayList.add(m6VarM02);
                            androidx.compose.runtime.g gVarI = m6VarM02.i();
                            Integer numValueOf = gVarI != null ? Integer.valueOf(l.c(gVarI).b()) : null;
                            if (numValueOf != null && numValueOf.intValue() == iJ && (m6VarM0 = m0(this.f30115c.p()[iJ + 2])) != null) {
                                arrayList.add(m6VarM0);
                            }
                        } else {
                            arrayList.clear();
                            z12 = false;
                        }
                    }
                }
                if (iJ != i15 && (i13 = iArrP[iJ + 1]) >= 0) {
                    a3Var.l(i13);
                }
                iJ = iArrP[iJ + 3];
                if (iJ < 0) {
                    if (a3Var.f29555b == 0) {
                        break;
                    }
                    iJ = a3Var.j();
                }
            }
        }
        w wVarP0 = P0();
        try {
            int[] iArr = b2Var2.f6188b;
            long[] jArr = b2Var2.f6187a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i17 = 0;
                while (true) {
                    long j10 = jArr[i17];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i18 = 8;
                        int i19 = 8 - ((~(i17 - length)) >>> 31);
                        int i20 = i14;
                        while (i20 < i19) {
                            if ((j10 & 255) < 128) {
                                list2 = list3;
                                int i21 = iArr[(i17 << 3) + i20];
                                i11 = i18;
                                i12 = i20;
                                UInt.h(i21);
                                z11 = z12;
                                wVarP0.T((((long) i21) & 4294967295L) | (((long) i14) << 32));
                                wVarP0.c(-3);
                            } else {
                                z11 = z12;
                                list2 = list3;
                                i11 = i18;
                                i12 = i20;
                            }
                            j10 >>= i11;
                            i20 = i12 + 1;
                            i18 = i11;
                            list3 = list2;
                            z12 = z11;
                            i14 = 0;
                        }
                        z10 = z12;
                        list = list3;
                        if (i19 != i18) {
                            break;
                        }
                    } else {
                        z10 = z12;
                        list = list3;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    list3 = list;
                    z12 = z10;
                    i14 = 0;
                }
            } else {
                z10 = z12;
                list = null;
            }
            Unit unit = Unit.f107790a;
            wVarP0.e();
            return z10 ? arrayList : list;
        } catch (Throwable th) {
            wVarP0.e();
            throw th;
        }
    }

    public final int O0(int i10) {
        return this.f30115c.p()[i10 + 1];
    }

    @qd.l
    public final w P0() {
        if (s0()) {
            androidx.compose.runtime.j0.d("Cannot start a writer when another writer is pending");
        }
        if (!(this.f30119g <= 0)) {
            androidx.compose.runtime.j0.d("Cannot start a writer when a reader is pending");
        }
        this.f30120h++;
        w wVar = new w(this);
        this.f30118f = wVar;
        return wVar;
    }

    @Override // androidx.compose.runtime.u7
    public boolean Q(@qd.l m6 m6Var) {
        androidx.compose.runtime.g gVarI = m6Var.i();
        if (gVarI != null) {
            k kVarC = l.c(gVarI);
            if (this.f30115c.y(kVarC) && M0(kVarC.b(), this.f30114b)) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final e0 Q0() {
        if (s0()) {
            androidx.compose.runtime.j0.d("Cannot read while a writer is pending");
        }
        this.f30119g++;
        return new e0(this);
    }

    @Override // androidx.compose.runtime.u7
    @qd.l
    public String S() {
        return Y0(true);
    }

    public final <T> T S0(@qd.l Function1<? super e0, ? extends T> function1) {
        e0 e0VarQ0 = Q0();
        try {
            return function1.invoke(e0VarQ0);
        } finally {
            e0VarQ0.f();
        }
    }

    public final long T0() {
        int i10 = this.f30114b;
        UInt.h(i10);
        return (((long) (-1)) << 32) | (((long) i10) & 4294967295L);
    }

    @Override // androidx.compose.runtime.u7
    public void U() {
        this.f30115c.e0();
        int[] iArrP = this.f30115c.p();
        Object[] objArrR = this.f30115c.r();
        b2 b2VarK = t0.k();
        int i10 = this.f30114b;
        int[] iArrP2 = this.f30115c.p();
        for (int i11 = i10; i11 >= 0; i11 = iArrP2[i11 + 1]) {
            j1(b2VarK, iArrP, this, objArrR, -1, i11);
        }
    }

    public final void U0(boolean z10) {
        this.f30117e = z10;
    }

    public final void W0(boolean z10) {
        this.f30116d = z10;
    }

    public final void X0(int i10) {
        this.f30114b = i10;
    }

    @qd.l
    public final String Y0(boolean z10) {
        StringBuilder sbA = ob.a("SlotTable(\n");
        int[] iArrP = this.f30115c.p();
        for (int i10 = this.f30114b; i10 >= 0; i10 = iArrP[i10 + 1]) {
            Z0(sbA, this, z10, i10, "  ");
        }
        sbA.append(")");
        return sbA.toString();
    }

    @qd.l
    public final r a0(@qd.l Function1<? super u, Unit> function1) {
        u uVar = new u(this.f30115c, false, false);
        uVar.f();
        function1.invoke(uVar);
        return uVar.d();
    }

    @qd.l
    public final Object a1() {
        List listI3 = SequencesKt.I3(SequencesKt.b(new e(null)));
        return listI3.size() == 1 ? CollectionsKt.G2(listI3) : listI3;
    }

    public final void c0(@qd.l w wVar) {
        if (!(this.f30118f == wVar)) {
            androidx.compose.runtime.j0.d("Attempted to close an editor that was not the current editor");
        }
        this.f30118f = null;
    }

    public final void c1(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArrP = this.f30115c.p();
        int i11 = iArrP[i10 + 3];
        while (i11 > 0) {
            i11 = iArrP[l0.a(i11, function1, i11, 1)];
        }
    }

    public final void d1(int i10, boolean z10, @qd.l Function1<? super Integer, Unit> function1) {
        int i11;
        t tVar = this.f30115c;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        int iJ = i10;
        while (true) {
            function1.invoke(Integer.valueOf(iJ));
            if ((iJ != i10 || z10) && (i11 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final void e0(@qd.l e0 e0Var) {
        if (!(e0Var.L() == this && this.f30119g > 0)) {
            androidx.compose.runtime.j0.d("Unexpected reader close()");
        }
        this.f30119g--;
    }

    public final void f1(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArrP = this.f30115c.p();
        int i11 = i10;
        while (i11 > 0) {
            i11 = iArrP[l0.a(i11, function1, i11, 2)];
        }
        if (i11 != 0) {
            return;
        }
        t3.a("Traversing parent of group not in the slot table: ", i10);
    }

    public final void g1(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArrP = this.f30115c.p();
        while (i10 >= 0) {
            i10 = iArrP[l0.a(i10, function1, i10, 1)];
        }
    }

    public final boolean h0(int i10) {
        if (i10 >= 0 && this.f30115c.g(i10)) {
            int[] iArrP = this.f30115c.p();
            int i11 = iArrP[i10 + 2];
            while (true) {
                if (i11 <= 0) {
                    if (!(i11 != 0)) {
                        t3.a("Traversing parent of group not in the slot table: ", i10);
                    }
                } else {
                    if (i11 == this.f30114b) {
                        return true;
                    }
                    i11 = iArrP[i11 + 2];
                }
            }
        }
        return false;
    }

    public final boolean i0(@qd.l k kVar) {
        return kVar.a() && this.f30115c.y(kVar) && h0(kVar.b());
    }

    public final void i1(@qd.l Function1<? super Integer, Unit> function1) {
        t tVar = this.f30115c;
        int iJ = this.f30114b;
        if (iJ < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        while (true) {
            int i10 = iArrP[l0.a(iJ, function1, iJ, 1)];
            if (i10 >= 0) {
                a3Var.l(i10);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    @Override // androidx.compose.runtime.u7, androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        return this.f30114b == -1;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<androidx.compose.runtime.tooling.q> iterator() {
        return new i(this, this.f30114b);
    }

    public final boolean j0(int i10) {
        return !isEmpty() && (this.f30115c.p()[this.f30114b + 4] & i10) == i10;
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.m
    public androidx.compose.runtime.tooling.q l(@qd.l Object obj) {
        return new a0(this, this.f30114b, this.f30120h).l(obj);
    }

    public final <T> T l0(@qd.l Function1<? super w, ? extends T> function1) {
        w wVarP0 = P0();
        try {
            return function1.invoke(wVarP0);
        } finally {
            wVarP0.e();
        }
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return this;
    }

    public final int n0(int i10) {
        return this.f30115c.p()[i10 + 3];
    }

    public final void o0(int i10, @qd.l Function2<Object, ? super Integer, Unit> function2) {
        int i11 = this.f30115c.p()[i10 + 5];
        if (i11 != -1) {
            t tVar = this.f30115c;
            int iN = (i11 & 15) + 1;
            int i12 = i11 >> 4;
            if (iN > 15) {
                iN = tVar.q().n(i12);
            }
            for (int i13 = 0; i13 < iN; i13++) {
                Object obj = this.f30115c.r()[i12 + i13];
                if (Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
                    return;
                }
                function2.invoke(obj, Integer.valueOf(i13));
            }
        }
    }

    public final void p0(@qd.l Function1<Object, Unit> function1) {
        if (s0()) {
            androidx.compose.runtime.j0.d("Cannot read while an editor is pending");
        }
        t tVar = this.f30115c;
        int iJ = this.f30114b;
        if (iJ < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        while (true) {
            int i10 = this.f30115c.p()[iJ + 5];
            if (i10 != -1) {
                t tVar2 = this.f30115c;
                int iN = (i10 & 15) + 1;
                int i11 = i10 >> 4;
                if (iN > 15) {
                    iN = tVar2.q().n(i11);
                }
                for (int i12 = 0; i12 < iN; i12++) {
                    Object obj = this.f30115c.r()[i11 + i12];
                    if (Intrinsics.g(obj, androidx.compose.runtime.h0.f30440a.a())) {
                        break;
                    }
                    function1.invoke(obj);
                }
            }
            int i13 = iArrP[iJ + 1];
            if (i13 >= 0) {
                a3Var.l(i13);
            }
            iJ = iArrP[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    @qd.l
    public final t q0() {
        return this.f30115c;
    }

    @Override // androidx.compose.runtime.u7
    public void s(@qd.l e0.e eVar) {
        w wVarP0 = P0();
        try {
            d0.q(wVarP0, eVar);
            Unit unit = Unit.f107790a;
        } finally {
            wVarP0.e();
        }
    }

    public final boolean s0() {
        return this.f30118f != null;
    }

    @Override // androidx.compose.runtime.u7
    public void t() {
        this.f30117e = true;
    }

    @qd.m
    public final m6 u0(int i10) {
        t tVar = this.f30115c;
        int[] iArrP = tVar.p();
        Object[] objArrR = tVar.r();
        int i11 = iArrP[i10 + 5];
        if (i11 == -1) {
            return null;
        }
        int iN = (i11 & 15) + 1;
        int i12 = i11 >> 4;
        if (iN > 15) {
            iN = tVar.q().n(i12);
        }
        int i13 = iN + i12;
        int i14 = f.i(iArrP[i10 + 4]) + i12;
        if (i14 <= i13) {
            Object obj = objArrR[i14];
            if (obj instanceof m6) {
                return (m6) obj;
            }
        }
        return null;
    }

    public final boolean v0() {
        return this.f30117e;
    }

    @Override // androidx.compose.runtime.u7
    public void w() {
        this.f30116d = true;
    }

    public final boolean w0() {
        return this.f30116d;
    }

    @Override // androidx.compose.runtime.u7
    public void x(@qd.l e0.e eVar) {
        w wVarP0 = P0();
        try {
            d0.j(wVarP0, eVar);
            Unit unit = Unit.f107790a;
        } finally {
            wVarP0.e();
        }
    }

    public final int x0() {
        return this.f30114b;
    }

    public final int z0() {
        return this.f30120h;
    }

    public r(int i10, @qd.l t tVar, boolean z10, boolean z11) {
        this.f30114b = i10;
        this.f30115c = tVar;
        this.f30116d = z10;
        this.f30117e = z11;
    }

    public /* synthetic */ r(int i10, t tVar, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10, (i11 & 2) != 0 ? new t() : tVar, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11);
    }
}