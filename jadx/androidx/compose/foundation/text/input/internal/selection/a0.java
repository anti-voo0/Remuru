package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.x1;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.text.input.internal.d7;
import androidx.compose.foundation.text.input.internal.e7;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.foundation.text.input.internal.p7;
import androidx.compose.foundation.text.input.internal.r3;
import androidx.compose.foundation.text.input.internal.selection.a0;
import androidx.compose.foundation.text.q8;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.c1;
import androidx.compose.foundation.text.selection.d2;
import androidx.compose.foundation.text.selection.f2;
import androidx.compose.foundation.text.selection.i2;
import androidx.compose.foundation.text.selection.i3;
import androidx.compose.foundation.text.selection.y5;
import androidx.compose.foundation.text.v6;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h1;
import androidx.compose.ui.text.l4;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import androidx.constraintlayout.core.motion.utils.v;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import o0.g;
import v.h;

/* JADX INFO: compiled from: TextFieldSelectionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0006\u008c\u0001\u0090\u0001\u0094\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0014\u0010#\u001a\u00020\"*\u00020!H\u0082@¢\u0006\u0004\b#\u0010$J\u001c\u0010&\u001a\u00020\"*\u00020!2\u0006\u0010%\u001a\u00020\bH\u0082@¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\"H\u0082@¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\"H\u0082@¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\"H\u0082@¢\u0006\u0004\b2\u0010)J\u0018\u00104\u001a\u00020\"2\u0006\u00103\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\"H\u0002¢\u0006\u0004\b6\u00101J9\u0010>\u001a\u00020:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010%\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020\bH\u0000¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u001d¢\u0006\u0004\bD\u0010,J\r\u0010E\u001a\u00020\u001d¢\u0006\u0004\bE\u0010,JE\u0010J\u001a\u00020\"2\u0006\u0010G\u001a\u00020F2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010I\u001a\u00020H2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ\u0014\u0010L\u001a\u00020\"*\u00020!H\u0086@¢\u0006\u0004\bL\u0010$J\u001c\u0010M\u001a\u00020\"*\u00020!2\u0006\u0010%\u001a\u00020\bH\u0086@¢\u0006\u0004\bM\u0010'J\u0010\u0010N\u001a\u00020\"H\u0086@¢\u0006\u0004\bN\u0010)J\u0015\u0010Q\u001a\u00020\"2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\"¢\u0006\u0004\bS\u00101J\u0014\u0010T\u001a\u00020\"*\u00020!H\u0086@¢\u0006\u0004\bT\u0010$J:\u0010Z\u001a\u00020\"*\u00020!2\b\u0010V\u001a\u0004\u0018\u00010U2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\"0W2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\"0WH\u0086@¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u00020-¢\u0006\u0004\b]\u0010^J\"\u0010_\u001a\u00020\"*\u00020!2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\"0WH\u0086@¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020\"¢\u0006\u0004\ba\u00101J\u001f\u0010b\u001a\u00020A2\u0006\u0010%\u001a\u00020\b2\u0006\u0010@\u001a\u00020\bH\u0000¢\u0006\u0004\bb\u0010cJ\u001d\u0010g\u001a\u00020\"2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020-¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\"¢\u0006\u0004\bi\u00101J\r\u0010j\u001a\u00020\b¢\u0006\u0004\bj\u0010\u0018J\u0010\u0010k\u001a\u00020\bH\u0086\b¢\u0006\u0004\bk\u0010\u0018J\u0010\u0010l\u001a\u00020\"H\u0086@¢\u0006\u0004\bl\u0010)J\u000f\u0010n\u001a\u0004\u0018\u00010m¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\b¢\u0006\u0004\bp\u0010\u0018J\u0010\u0010q\u001a\u00020\bH\u0086\b¢\u0006\u0004\bq\u0010\u0018J\u001a\u0010s\u001a\u00020\"2\b\b\u0002\u0010r\u001a\u00020\bH\u0086@¢\u0006\u0004\bs\u0010tJ\u001b\u0010u\u001a\u0004\u0018\u00010m2\b\b\u0002\u0010r\u001a\u00020\bH\u0000¢\u0006\u0004\bu\u0010vJ\u0010\u0010w\u001a\u00020\"H\u0086@¢\u0006\u0004\bw\u0010)J\r\u0010x\u001a\u00020\b¢\u0006\u0004\bx\u0010\u0018J\u0010\u0010y\u001a\u00020\bH\u0086\b¢\u0006\u0004\by\u0010\u0018J\u0010\u0010z\u001a\u00020\"H\u0086@¢\u0006\u0004\bz\u0010)J\u0017\u0010|\u001a\u00020\"2\u0006\u0010{\u001a\u00020mH\u0000¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\b¢\u0006\u0004\b~\u0010\u0018J\r\u0010\u007f\u001a\u00020\"¢\u0006\u0004\b\u007f\u00101J\u000f\u0010\u0080\u0001\u001a\u00020\b¢\u0006\u0005\b\u0080\u0001\u0010\u0018J\u000f\u0010\u0081\u0001\u001a\u00020\"¢\u0006\u0005\b\u0081\u0001\u00101J\u000f\u0010\u0082\u0001\u001a\u00020\"¢\u0006\u0005\b\u0082\u0001\u00101J_\u0010\u008a\u0001\u001a\u00020:2\u0007\u0010\u0083\u0001\u001a\u00020\u001b2\u0007\u0010\u0084\u0001\u001a\u0002072\u0007\u0010\u0085\u0001\u001a\u0002072\u0006\u0010%\u001a\u00020\b2\u0006\u0010=\u001a\u00020<2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\b2\t\b\u0002\u0010\u0087\u0001\u001a\u00020\b2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R'\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010\u0018\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0097\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R \u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R'\u0010\t\u001a\u00020\b2\u0006\u0010{\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¦\u0001\u0010\u0097\u0001\u001a\u0005\b§\u0001\u0010\u0018R'\u0010\n\u001a\u00020\b2\u0006\u0010{\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¨\u0001\u0010\u0097\u0001\u001a\u0005\b©\u0001\u0010\u0018R*\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R\u001b\u0010²\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R2\u0010¸\u0001\u001a\u00020\b2\u0007\u0010³\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0005\b¶\u0001\u0010\u0018\"\u0006\b·\u0001\u0010\u009a\u0001R1\u0010¿\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R4\u0010Ä\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010À\u0001\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010º\u0001\u001a\u0006\bÂ\u0001\u0010¼\u0001\"\u0006\bÃ\u0001\u0010¾\u0001R3\u0010Ê\u0001\u001a\u00020-2\u0007\u0010³\u0001\u001a\u00020-8B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\bÅ\u0001\u0010µ\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R3\u0010Î\u0001\u001a\u00020-2\u0007\u0010³\u0001\u001a\u00020-8B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\bË\u0001\u0010µ\u0001\u001a\u0006\bÌ\u0001\u0010Ç\u0001\"\u0006\bÍ\u0001\u0010É\u0001R7\u0010Ô\u0001\u001a\u0004\u0018\u00010d2\t\u0010³\u0001\u001a\u0004\u0018\u00010d8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÏ\u0001\u0010µ\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R5\u0010Û\u0001\u001a\u00030Õ\u00012\b\u0010³\u0001\u001a\u00030Õ\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÖ\u0001\u0010µ\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R2\u0010ß\u0001\u001a\u00020\b2\u0007\u0010³\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\bÜ\u0001\u0010µ\u0001\u001a\u0005\bÝ\u0001\u0010\u0018\"\u0006\bÞ\u0001\u0010\u009a\u0001R1\u0010P\u001a\u00020O2\u0007\u0010³\u0001\u001a\u00020O8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\bà\u0001\u0010µ\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0005\bã\u0001\u0010RR2\u0010ç\u0001\u001a\u00020\b2\u0007\u0010³\u0001\u001a\u00020\b8F@@X\u0086\u008e\u0002¢\u0006\u0017\n\u0006\bä\u0001\u0010µ\u0001\u001a\u0005\bå\u0001\u0010\u0018\"\u0006\bæ\u0001\u0010\u009a\u0001R\u001c\u0010ë\u0001\u001a\u0005\u0018\u00010è\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010í\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bì\u0001\u0010sR,\u0010ô\u0001\u001a\u0005\u0018\u00010î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R \u0010÷\u0001\u001a\u0004\u0018\u00010\u001d8@X\u0080\u0084\u0002¢\u0006\u000e\n\u0005\b\u001e\u0010õ\u0001\u001a\u0005\bö\u0001\u0010,R\u0019\u0010ú\u0001\u001a\u00030ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010ù\u0001R\u0017\u0010ü\u0001\u001a\u00020-8BX\u0082\u0004¢\u0006\b\u001a\u0006\bû\u0001\u0010Ç\u0001R\u001a\u0010\u0080\u0002\u001a\u0005\u0018\u00010ý\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0014\u0010\u0082\u0002\u001a\u00020-8F¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010Ç\u0001R\u0016\u0010\u0084\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010\u0018¨\u0006\u0085\u0002"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/a0;", "", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/ui/unit/e;", "density", "", "enabled", "readOnly", "isFocused", "isPassword", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "toolbarRequester", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/foundation/text/selection/b0;", "platformSelectionBehaviors", "Landroidx/compose/ui/platform/h1;", "clipboard", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/unit/e;ZZZZLandroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/selection/b0;Landroidx/compose/ui/platform/h1;)V", "K0", "()Z", "Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/foundation/text/input/m;", "visualText", "Lo0/j;", "A", "(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;", "B", "Landroidx/compose/ui/input/pointer/n0;", "", "R", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartHandle", "X", "(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T0", "g0", "()Lo0/j;", "Lo0/g;", "r0", "(Z)J", "P0", "()V", "Y0", "contentRect", "p1", "(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I0", "", "rawStartOffset", "rawEndOffset", "Landroidx/compose/ui/text/t4;", "previousSelection", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "C0", "(IILandroidx/compose/ui/text/t4;ZLandroidx/compose/foundation/text/selection/c1;)J", "includePosition", "Landroidx/compose/foundation/text/input/internal/selection/g;", "i0", "(Z)Landroidx/compose/foundation/text/input/internal/selection/g;", "j0", "p0", "Lq0/a;", "hapticFeedBack", "Landroidx/compose/foundation/text/input/internal/selection/q0;", "showTextToolbar", "s1", "(Lq0/a;Landroidx/compose/ui/platform/h1;Landroidx/compose/foundation/text/input/internal/selection/q0;Landroidx/compose/ui/unit/e;ZZZ)V", "M", "b1", "q1", "Landroidx/compose/foundation/text/input/internal/selection/r0;", "textToolbarState", "x1", "(Landroidx/compose/foundation/text/input/internal/selection/r0;)V", "f0", "e0", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function0;", "requestFocus", "showKeyboard", "d0", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "Z0", "(J)Z", "r1", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q0", "z0", "(ZZ)Landroidx/compose/foundation/text/input/internal/selection/g;", "Landroidx/compose/foundation/text/m4;", "handle", "position", "u1", "(Landroidx/compose/foundation/text/m4;J)V", "H", "E", "L0", "N", "Landroidx/compose/ui/text/f;", "O", "()Landroidx/compose/ui/text/f;", "D", "J0", "cancelSelection", "I", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Z)Landroidx/compose/ui/text/f;", "t1", "F", "O0", "X0", "value", "W0", "(Landroidx/compose/ui/text/f;)V", "G", "a1", "C", "z", "Q", "textFieldCharSequence", "startOffset", "endOffset", "allowPreviousSelectionCollapsed", "isStartOfSelection", "Lq0/b;", "hapticFeedbackType", "v1", "(Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;)J", "a", "Landroidx/compose/foundation/text/input/internal/n7;", "D0", "()Landroidx/compose/foundation/text/input/internal/n7;", "b", "Landroidx/compose/foundation/text/input/internal/d7;", "F0", "()Landroidx/compose/foundation/text/input/internal/d7;", "c", "Landroidx/compose/ui/unit/e;", "d", "Z", "M0", "e1", "(Z)V", "e", "f", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "g", "Lkotlinx/coroutines/r0;", "h", "Landroidx/compose/foundation/text/selection/b0;", "t0", "()Landroidx/compose/foundation/text/selection/b0;", "i", "Landroidx/compose/ui/platform/h1;", "j", "o0", "k", "w0", "l", "Lq0/a;", "s0", "()Lq0/a;", "f1", "(Lq0/a;)V", "m", "Landroidx/compose/foundation/text/input/internal/selection/q0;", "textToolbarHandler", "<set-?>", "n", "Landroidx/compose/runtime/e5;", "N0", "g1", "isInTouchMode", "o", "Lkotlin/jvm/functions/Function0;", "y0", "()Lkotlin/jvm/functions/Function0;", "k1", "(Lkotlin/jvm/functions/Function0;)V", "requestAutofillAction", "Landroidx/compose/foundation/content/internal/c;", "p", "x0", "j1", "receiveContentConfiguration", "q", "B0", "()J", "m1", "(J)V", "startTextLayoutPositionInWindow", "r", "v0", "i1", "rawHandleDragPosition", "s", "m0", "()Landroidx/compose/foundation/text/m4;", "d1", "(Landroidx/compose/foundation/text/m4;)V", "draggingHandle", "Landroidx/compose/foundation/text/input/internal/selection/a0$a;", "t", "l0", "()Landroidx/compose/foundation/text/input/internal/selection/a0$a;", "c1", "(Landroidx/compose/foundation/text/input/internal/selection/a0$a;)V", "directDragGestureInitiator", "u", "A0", "l1", "showCursorHandle", "v", "H0", "()Landroidx/compose/foundation/text/input/internal/selection/r0;", "o1", "w", "G0", "n1", "textToolbarShown", "Landroidx/compose/foundation/text/selection/f2;", "x", "Landroidx/compose/foundation/text/selection/f2;", "previousSelectionLayout", "y", "previousRawDragOffset", "Landroidx/compose/foundation/interaction/l$b;", "Landroidx/compose/foundation/interaction/l$b;", "u0", "()Landroidx/compose/foundation/interaction/l$b;", "h1", "(Landroidx/compose/foundation/interaction/l$b;)V", "pressInteraction", "Landroidx/compose/runtime/d9;", "k0", "derivedVisibleContentBounds", "Landroidx/compose/foundation/text/input/internal/selection/b;", "Landroidx/compose/foundation/text/input/internal/selection/b;", "clipboardPasteState", "h0", "currentTextLayoutPositionInWindow", "Landroidx/compose/ui/layout/j0;", "E0", "()Landroidx/compose/ui/layout/j0;", "textLayoutCoordinates", "q0", "handleDragPosition", "n0", "editable", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n+ 9 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1977:1\n1469#1:2070\n1469#1:2071\n1510#1:2072\n1510#1:2073\n1566#1:2074\n1566#1:2075\n85#2:1978\n117#2,2:1979\n85#2:1981\n117#2,2:1982\n85#2:1984\n117#2,2:1985\n85#2:1989\n117#2,2:1990\n85#2:1992\n117#2,2:1993\n85#2:1995\n117#2,2:1996\n85#2:1998\n117#2,2:1999\n85#2:2001\n117#2,2:2002\n85#2:2041\n278#3:1987\n278#3:1988\n30#3:2047\n30#3:2054\n273#3:2076\n273#3:2077\n1#4:2004\n614#5,7:2005\n54#6:2012\n85#7:2013\n53#7,3:2048\n70#7:2052\n53#7,3:2055\n70#7:2059\n60#7:2062\n60#7:2065\n70#7:2068\n744#8,23:2014\n1918#9,4:2037\n72#10,5:2042\n69#11:2051\n69#11:2058\n65#11:2061\n65#11:2064\n69#11:2067\n23#12:2053\n23#12:2060\n23#12:2063\n23#12:2066\n23#12:2069\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1456#1:2070\n1490#1:2071\n1499#1:2072\n1533#1:2073\n1554#1:2074\n1621#1:2075\n162#1:1978\n162#1:1979,2\n180#1:1981\n180#1:1982,2\n198#1:1984\n198#1:1985,2\n230#1:1989\n230#1:1990,2\n243#1:1992\n243#1:1993,2\n246#1:1995\n246#1:1996,2\n252#1:1998\n252#1:1999,2\n255#1:2001\n255#1:2002,2\n1278#1:2041\n213#1:1987\n218#1:1988\n1339#1:2047\n1343#1:2054\n667#1:2076\n1152#1:2077\n336#1:2005,7\n414#1:2012\n414#1:2013\n1339#1:2048,3\n1340#1:2052\n1343#1:2055,3\n1344#1:2059\n1346#1:2062\n1347#1:2065\n1349#1:2068\n609#1:2014,23\n1217#1:2037,4\n1321#1:2042,5\n1340#1:2051\n1344#1:2058\n1346#1:2061\n1347#1:2064\n1349#1:2067\n1340#1:2053\n1344#1:2060\n1346#1:2063\n1347#1:2066\n1349#1:2069\n*E\n"})
public final class a0 {
    public static final int C = 8;

    @qd.l
    private final d9 A;

    @qd.l
    private androidx.compose.foundation.text.input.internal.selection.b B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n7 f14203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d7 f14204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f14205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.contextmenu.modifier.u f14208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f14209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.selection.b0 f14210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private h1 f14211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f14212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private q0.a f14214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private q0 f14215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final e5 f14216n = y8.g(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f14217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function0<? extends androidx.compose.foundation.content.internal.c> f14218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final e5 f14219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final e5 f14220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final e5 f14221s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final e5 f14222t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final e5 f14223u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final e5 f14224v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final e5 f14225w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private f2 f14226x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14227y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private l.b f14228z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/a0$a;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Touch", "Mouse", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a None = new a("None", 0);
        public static final a Touch = new a("Touch", 1);
        public static final a Mouse = new a("Mouse", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{None, Touch, Mouse};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/a0$b;", "Landroidx/compose/foundation/text/selection/v;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function0;)V", "Lo0/g;", "dragPosition", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "Landroidx/compose/ui/text/m4;", "layoutResult", "", "isStartOfSelection", "Landroidx/compose/ui/text/t4;", "f", "(JLandroidx/compose/foundation/text/selection/c1;Landroidx/compose/ui/text/m4;Z)J", "downPosition", "", "clickCount", "b", "(JLandroidx/compose/foundation/text/selection/c1;I)Z", "a", "(JLandroidx/compose/foundation/text/selection/c1;)Z", "c", "()V", "e", "(J)Z", "d", "Lkotlin/jvm/functions/Function0;", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "Z", "isDoubleOrTripleClickOnly", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldMouseSelectionObserver\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,1977:1\n1918#2,4:1978\n1918#2,4:1982\n1918#2,4:1986\n1918#2,4:1990\n1918#2,4:1994\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldMouseSelectionObserver\n*L\n750#1:1978,4\n772#1:1982,4\n842#1:1986,4\n855#1:1990,4\n869#1:1994,4\n*E\n"})
    private final class b implements androidx.compose.foundation.text.selection.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function0<Unit> f14229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14230b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f14232d;

        public b(@qd.l Function0<Unit> function0) {
            this.f14229a = function0;
            o0.g.f114490b.getClass();
            this.f14231c = o0.g.f114493e;
            this.f14232d = true;
        }

        private final long f(long j10, c1 c1Var, m4 m4Var, boolean z10) {
            int length = m4Var.l().n().length();
            int iH = this.f14230b;
            if (iH < 0 || iH > length) {
                iH = a0.this.F0().h(this.f14231c, false);
            }
            int i10 = iH;
            int iH2 = a0.this.F0().h(j10, false);
            a0 a0Var = a0.this;
            long jV1 = a0Var.v1(a0Var.D0().w(), i10, iH2, false, c1Var, false, z10, null);
            if (this.f14230b == -1 && !t4.h(jV1)) {
                this.f14230b = (int) (jV1 >> 32);
            }
            if (t4.m(jV1)) {
                jV1 = g0.l(jV1);
            }
            a0.this.D0().O(jV1);
            a0.this.x1(r0.Selection);
            return jV1;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean a(long j10, @qd.l c1 c1Var) {
            m4 m4VarF = a0.this.F0().f();
            if (!a0.this.o0() || m4VarF == null || a0.this.D0().w().length() == 0) {
                return false;
            }
            if (t4.g(a0.this.D0().w().h(), f(j10, c1Var, m4VarF, false))) {
                return true;
            }
            this.f14232d = false;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean b(long j10, @qd.l c1 c1Var, int i10) {
            m4 m4VarF = a0.this.F0().f();
            if (!a0.this.o0() || m4VarF == null || a0.this.D0().w().length() == 0) {
                return false;
            }
            this.f14232d = i10 >= 2;
            a0.this.c1(a.Mouse);
            this.f14229a.invoke();
            a0.this.f14227y = -1;
            this.f14230b = -1;
            this.f14231c = j10;
            this.f14230b = (int) (f(j10, c1Var, m4VarF, true) >> 32);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public void c() {
            a0.this.c1(a.None);
            if (this.f14232d) {
                a0.this.Q0();
            }
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean d(long j10) {
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean e(long j10) {
            m4 m4VarF = a0.this.F0().f();
            if (!a0.this.o0() || m4VarF == null || a0.this.D0().w().length() == 0) {
                return false;
            }
            this.f14232d = false;
            this.f14229a.invoke();
            f(j10, c1.f15314a.m(), m4VarF, false);
            return true;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/a0$c;", "Landroidx/compose/foundation/text/r6;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function0;)V", "e", "()V", "Lo0/g;", "point", "a", "(J)V", "d", "onStop", "onCancel", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "Lkotlin/jvm/functions/Function0;", "", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "dragTotalDistance", "Landroidx/compose/foundation/text/m4;", "Landroidx/compose/foundation/text/m4;", "actingHandle", "", "f", "Z", "isLongPressSelectionOnly", "g", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustmentMode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldTextDragObserver\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1977:1\n273#2:1978\n1918#3,4:1979\n1918#3,4:1983\n1918#3,4:1987\n1#4:1991\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldTextDragObserver\n*L\n897#1:1978\n898#1:1979,4\n924#1:1983,4\n990#1:1987,4\n*E\n"})
    private final class c implements r6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function0<Unit> f14234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14235b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f14237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private androidx.compose.foundation.text.m4 f14238e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14239f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private c1 f14240g;

        public c(@qd.l Function0<Unit> function0) {
            this.f14234a = function0;
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            this.f14236c = o0.g.f114493e;
            aVar.getClass();
            this.f14237d = o0.g.f114491c;
            this.f14238e = androidx.compose.foundation.text.m4.SelectionEnd;
            this.f14239f = true;
            this.f14240g = c1.f15314a.m();
        }

        private final void e() {
            if ((this.f14236c & 9223372034707292159L) != o0.d.f114479d) {
                a0.this.H();
                this.f14235b = -1;
                g.a aVar = o0.g.f114490b;
                aVar.getClass();
                this.f14236c = o0.g.f114493e;
                aVar.getClass();
                this.f14237d = o0.g.f114491c;
                a0.this.f14227y = -1;
                this.f14240g = c1.f15314a.m();
                a0.this.c1(a.None);
                this.f14234a.invoke();
                if (this.f14239f) {
                    a0.this.Q0();
                }
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
        }

        @Override // androidx.compose.foundation.text.r6
        public void b(long j10) {
            int iIntValue;
            int iH;
            c1 c1VarM;
            l4 l4VarL;
            androidx.compose.ui.text.f fVarN;
            if (!a0.this.o0() || a0.this.F0().f() == null || a0.this.D0().w().length() == 0) {
                return;
            }
            long jW = o0.g.w(this.f14237d, j10);
            this.f14237d = jW;
            long jW2 = o0.g.w(this.f14236c, jW);
            if (this.f14235b >= 0 || a0.this.F0().l(jW2)) {
                if (k2.f9705q) {
                    m4 m4VarF = a0.this.F0().f();
                    int length = (m4VarF == null || (l4VarL = m4VarF.l()) == null || (fVarN = l4VarL.n()) == null) ? 0 : fVarN.length();
                    int i10 = this.f14235b;
                    Integer numValueOf = Integer.valueOf(i10);
                    if (i10 >= 0 && i10 <= length) {
                        numValueOf = numValueOf;
                    }
                    iIntValue = numValueOf != null ? numValueOf.intValue() : a0.this.F0().h(this.f14236c, false);
                } else {
                    int i11 = this.f14235b;
                    numValueOf = i11 >= 0 ? Integer.valueOf(i11) : null;
                    iIntValue = numValueOf != null ? numValueOf.intValue() : a0.this.F0().h(this.f14236c, false);
                }
                iH = a0.this.F0().h(jW2, false);
                if (this.f14235b < 0 && iIntValue == iH) {
                    return;
                }
                c1VarM = this.f14240g;
                a0.this.x1(r0.Selection);
            } else {
                iIntValue = d7.i(a0.this.F0(), this.f14236c, false, 2, null);
                iH = d7.i(a0.this.F0(), jW2, false, 2, null);
                c1VarM = iIntValue == iH ? c1.f15314a.m() : this.f14240g;
            }
            int i12 = iIntValue;
            int i13 = iH;
            c1 c1Var = c1VarM;
            long jH = a0.this.D0().w().h();
            a0 a0Var = a0.this;
            androidx.compose.foundation.text.input.m mVarW = a0Var.D0().w();
            q0.b.f118198b.getClass();
            long jW1 = a0.w1(a0Var, mVarW, i12, i13, false, c1Var, false, false, q0.b.a(q0.d.f118202a.j()), 64, null);
            if (this.f14235b == -1 && !t4.h(jW1)) {
                this.f14235b = (int) (jW1 >> 32);
            }
            if (t4.m(jW1)) {
                jW1 = g0.l(jW1);
            }
            if (!t4.g(jW1, jH)) {
                int i14 = (int) (jW1 >> 32);
                int i15 = (int) (jH >> 32);
                androidx.compose.foundation.text.m4 m4Var = (i14 == i15 || ((int) (jW1 & 4294967295L)) != ((int) (jH & 4294967295L))) ? ((i14 != i15 || ((int) (jW1 & 4294967295L)) == ((int) (jH & 4294967295L))) && ((float) (i14 + ((int) (jW1 & 4294967295L)))) / 2.0f <= ((float) (i15 + ((int) (4294967295L & jH)))) / 2.0f) ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd : androidx.compose.foundation.text.m4.SelectionStart;
                this.f14238e = m4Var;
                this.f14239f = false;
            }
            if (t4.h(jH) || !t4.h(jW1)) {
                a0.this.D0().O(jW1);
            }
            a0.this.u1(this.f14238e, jW2);
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, @qd.l c1 c1Var) {
            if (a0.this.o0()) {
                a0.this.u1(this.f14238e, j10);
                a0.this.l1(false);
                a0.this.c1(a.Touch);
                this.f14236c = j10;
                o0.g.f114490b.getClass();
                this.f14237d = o0.g.f114491c;
                a0.this.f14227y = -1;
                this.f14239f = true;
                this.f14240g = c1Var;
                if (a0.this.F0().f() == null) {
                    return;
                }
                if (!a0.this.F0().l(j10)) {
                    int i10 = d7.i(a0.this.F0(), j10, false, 2, null);
                    q0.a aVarS0 = a0.this.s0();
                    if (aVarS0 != null) {
                        q0.b.f118198b.getClass();
                        aVarS0.a(q0.d.f118202a.f());
                    }
                    a0.this.D0().G(i10);
                    a0.this.l1(true);
                    this.f14239f = false;
                    a0.this.x1(r0.Cursor);
                    return;
                }
                if (a0.this.D0().w().length() == 0) {
                    return;
                }
                int i11 = d7.i(a0.this.F0(), j10, false, 2, null);
                a0 a0Var = a0.this;
                androidx.compose.foundation.text.input.m mVarW = a0Var.D0().w();
                t4.f37106b.getClass();
                androidx.compose.foundation.text.input.m mVar = new androidx.compose.foundation.text.input.m(mVarW, t4.f37107c, null, null, null, null, 60, null);
                c1 c1Var2 = this.f14240g;
                q0.b.f118198b.getClass();
                long jW1 = a0.w1(a0Var, mVar, i11, i11, false, c1Var2, false, false, q0.b.a(q0.d.f118202a.f()), 96, null);
                a0.this.D0().O(jW1);
                a0.this.x1(r0.Selection);
                this.f14235b = (int) (jW1 >> 32);
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
        }

        @Override // androidx.compose.foundation.text.r6
        public void onCancel() {
            e();
        }

        @Override // androidx.compose.foundation.text.r6
        public void onStop() {
            e();
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14242a;

        static {
            int[] iArr = new int[r3.values().length];
            try {
                iArr[r3.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r3.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r3.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r3.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14242a = iArr;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14244b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14246d;

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {org.apache.tools.zip.d.f116359m2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14248b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14249c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14248b = a0Var;
                this.f14249c = n0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f14248b, this.f14249c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14247a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14248b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14249c;
                    this.f14247a = 1;
                    if (a0Var.e0(n0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14250a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14252c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14251b = a0Var;
                this.f14252c = n0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f14251b, this.f14252c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14250a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14251b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14252c;
                    this.f14250a = 1;
                    if (a0Var.R(n0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {496}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14254b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a0 f14255c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(androidx.compose.ui.input.pointer.n0 n0Var, a0 a0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f14254b = n0Var;
                this.f14255c = a0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(a0 a0Var, o0.g gVar) {
                r0 r0VarH0 = a0Var.H0();
                r0 r0Var = r0.Cursor;
                if (r0VarH0 == r0Var) {
                    r0Var = r0.None;
                }
                a0Var.o1(r0Var);
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f14254b, this.f14255c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14253a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14254b;
                    final a0 a0Var = this.f14255c;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return a0.e.c.n(a0Var, (o0.g) obj2);
                        }
                    };
                    this.f14253a = 1;
                    if (j5.o(n0Var, null, null, null, function1, this, 7, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f14246d = n0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = a0.this.new e(this.f14246d, continuation);
            eVar.f14244b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f14243a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f14244b;
            t0 t0Var = t0.UNDISPATCHED;
            kotlinx.coroutines.k.f(r0Var, null, t0Var, new a(a0.this, this.f14246d, null), 1, null);
            kotlinx.coroutines.k.f(r0Var, null, t0Var, new b(a0.this, this.f14246d, null), 1, null);
            return kotlinx.coroutines.k.f(r0Var, null, t0Var, new c(this.f14246d, a0.this, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super m2> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0}, l = {676}, m = "detectCursorHandleDragGestures", n = {"cursorDragStart", "cursorDragDelta"}, s = {"L$0", "L$1"}, v = 1)
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f14256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f14257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f14258c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f14260e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14258c = obj;
            this.f14260e |= Integer.MIN_VALUE;
            return a0.this.R(null, this);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0}, l = {1162}, m = "detectSelectionHandleDragGestures", n = {"dragBeginPosition", "dragTotalDistance", "handle"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f14261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f14262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f14263c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f14264d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f14266f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14264d = obj;
            this.f14266f |= Integer.MIN_VALUE;
            return a0.this.X(null, false, this);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", i = {0}, l = {566}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"}, v = 1)
    static final class h extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f14268c;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = a0.this.new h(continuation);
            hVar.f14268c = obj;
            return hVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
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
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.f14267b
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r4.f14268c
                androidx.compose.ui.input.pointer.c r1 = (androidx.compose.ui.input.pointer.c) r1
                kotlin.ResultKt.n(r5)
                goto L2e
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L19:
                kotlin.ResultKt.n(r5)
                java.lang.Object r5 = r4.f14268c
                androidx.compose.ui.input.pointer.c r5 = (androidx.compose.ui.input.pointer.c) r5
                r1 = r5
            L21:
                androidx.compose.ui.input.pointer.u r5 = androidx.compose.ui.input.pointer.u.Initial
                r4.f14268c = r1
                r4.f14267b = r2
                java.lang.Object r5 = r1.W8(r5, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                androidx.compose.ui.input.pointer.s r5 = (androidx.compose.ui.input.pointer.s) r5
                androidx.compose.foundation.text.input.internal.selection.a0 r3 = androidx.compose.foundation.text.input.internal.selection.a0.this
                boolean r5 = androidx.compose.foundation.text.selection.a2.b(r5)
                r5 = r5 ^ r2
                r3.g1(r5)
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.a0.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((h) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1", f = "TextFieldSelectionState.kt", i = {}, l = {1120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.b0 f14271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CharSequence f14272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f14273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0 f14274e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(androidx.compose.foundation.text.selection.b0 b0Var, CharSequence charSequence, long j10, a0 a0Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f14271b = b0Var;
            this.f14272c = charSequence;
            this.f14273d = j10;
            this.f14274e = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f14271b, this.f14272c, this.f14273d, this.f14274e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14270a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.selection.b0 b0Var = this.f14271b;
                CharSequence charSequence = this.f14272c;
                long j10 = this.f14273d;
                this.f14270a = 1;
                obj = b0Var.c(charSequence, j10, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            t4 t4Var = (t4) obj;
            if (!this.f14274e.f14207e && t4Var != null && Intrinsics.g(this.f14274e.D0().w().i(), this.f14272c) && t4.g(this.f14274e.D0().w().h(), this.f14273d)) {
                if (!t4.g(t4Var.r(), this.f14274e.D0().w().h())) {
                    this.f14274e.D0().O(t4Var.r());
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function2<androidx.compose.foundation.text.input.m, CharSequence, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f14275a = new j();

        j() {
            super(2, androidx.compose.foundation.text.input.m.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.foundation.text.input.m mVar, CharSequence charSequence) {
            return Boolean.valueOf(mVar.a(charSequence));
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class k<T> implements kotlinx.coroutines.flow.j {
        k() {
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(androidx.compose.foundation.text.input.m mVar, Continuation<? super Unit> continuation) {
            a0.this.l1(false);
            a0.this.x1(r0.None);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class l<T> implements kotlinx.coroutines.flow.j {
        l() {
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(o0.j jVar, Continuation<? super Unit> continuation) {
            if (jVar != null) {
                Object objP1 = a0.this.p1(jVar, continuation);
                return objP1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objP1 : Unit.f107790a;
            }
            a0.this.I0();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {1}, l = {1570, 1572, 1572}, m = "paste", n = {"receiveContentConfiguration"}, s = {"L$0"}, v = 1)
    static final class m extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f14278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f14279b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f14281d;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14279b = obj;
            this.f14281d |= Integer.MIN_VALUE;
            return a0.this.X0(this);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {}, l = {1603, 1603}, m = "pasteAsPlainText", n = {}, s = {}, v = 1)
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f14282a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14284c;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14282a = obj;
            this.f14284c |= Integer.MIN_VALUE;
            return a0.this.Y0(this);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14286b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14289e;

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {v.g.f39484n}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14290a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14291b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14292c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14291b = a0Var;
                this.f14292c = n0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f14291b, this.f14292c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14290a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14291b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14292c;
                    this.f14290a = 1;
                    if (a0Var.e0(n0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {v.g.f39486p}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14294b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a0 f14295c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f14296d;

            /* JADX INFO: compiled from: TextFieldSelectionState.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class a implements androidx.compose.foundation.text.input.internal.selection.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ a0 f14297a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f14298b;

                a(a0 a0Var, boolean z10) {
                    this.f14297a = a0Var;
                    this.f14298b = z10;
                }

                @Override // androidx.compose.foundation.text.input.internal.selection.f
                public final void a(long j10) {
                    this.f14297a.P0();
                    a0 a0Var = this.f14297a;
                    boolean z10 = this.f14298b;
                    a0Var.u1(z10 ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd, d2.a(a0Var.r0(z10)));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.input.pointer.n0 n0Var, a0 a0Var, boolean z10, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14294b = n0Var;
                this.f14295c = a0Var;
                this.f14296d = z10;
            }

            public static Unit j(a0 a0Var) {
                a0Var.H();
                return Unit.f107790a;
            }

            private static final Unit n(a0 a0Var) {
                a0Var.H();
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f14294b, this.f14295c, this.f14296d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14293a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14294b;
                    final a0 a0Var = this.f14295c;
                    a aVar = new a(a0Var, this.f14296d);
                    Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            a0Var.H();
                            return Unit.f107790a;
                        }
                    };
                    this.f14293a = 1;
                    if (androidx.compose.foundation.text.input.internal.selection.d.a(n0Var, aVar, function0, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$4", f = "TextFieldSelectionState.kt", i = {}, l = {526}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14299a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14300b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14301c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f14302d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f14300b = a0Var;
                this.f14301c = n0Var;
                this.f14302d = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f14300b, this.f14301c, this.f14302d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14299a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14300b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f14301c;
                    boolean z10 = this.f14302d;
                    this.f14299a = 1;
                    if (a0Var.X(n0Var, z10, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f14288d = n0Var;
            this.f14289e = z10;
        }

        public static Unit j(a0 a0Var, Throwable th) {
            a0Var.H();
            return Unit.f107790a;
        }

        private static final Unit n(a0 a0Var, Throwable th) {
            a0Var.H();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = a0.this.new o(this.f14288d, this.f14289e, continuation);
            oVar.f14286b = obj;
            return oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f14285a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f14286b;
            t0 t0Var = t0.UNDISPATCHED;
            kotlinx.coroutines.k.f(r0Var, null, t0Var, new a(a0.this, this.f14288d, null), 1, null);
            m2 m2VarF = kotlinx.coroutines.k.f(r0Var, null, t0Var, new b(this.f14288d, a0.this, this.f14289e, null), 1, null);
            final a0 a0Var = a0.this;
            m2VarF.A(new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    a0Var.H();
                    return Unit.f107790a;
                }
            });
            return kotlinx.coroutines.k.f(r0Var, null, t0Var, new c(a0.this, this.f14288d, this.f14289e, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super m2> continuation) {
            return ((o) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {}, l = {537}, m = "startToolbarAndHandlesVisibilityObserver", n = {}, s = {}, v = 1)
    static final class p extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f14303a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14305c;

        p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14303a = obj;
            this.f14305c |= Integer.MIN_VALUE;
            return a0.this.q1(this);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14307b;

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {538}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14309a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14310b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a0 a0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14310b = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f14310b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14309a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14310b;
                    this.f14309a = 1;
                    if (a0Var.R0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {539}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14311a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0 f14312b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a0 a0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14312b = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f14312b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14311a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0 a0Var = this.f14312b;
                    this.f14311a = 1;
                    if (a0Var.T0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            q qVar = a0.this.new q(continuation);
            qVar.f14307b = obj;
            return qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f14306a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f14307b;
            kotlinx.coroutines.k.f(r0Var, null, null, new a(a0.this, null), 3, null);
            return kotlinx.coroutines.k.f(r0Var, null, null, new b(a0.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super m2> continuation) {
            return ((q) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a0(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.ui.unit.e eVar, boolean z10, boolean z11, boolean z12, boolean z13, @qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.m androidx.compose.foundation.text.selection.b0 b0Var, @qd.l h1 h1Var) {
        this.f14203a = n7Var;
        this.f14204b = d7Var;
        this.f14205c = eVar;
        this.f14206d = z12;
        this.f14207e = z13;
        this.f14208f = uVar;
        this.f14209g = r0Var;
        this.f14210h = b0Var;
        this.f14211i = h1Var;
        this.f14212j = z10;
        this.f14213k = z11;
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f14219q = y8.g(o0.g.d(o0.g.f114493e), null, 2, null);
        aVar.getClass();
        this.f14220r = y8.g(o0.g.d(o0.g.f114493e), null, 2, null);
        this.f14221s = y8.g(null, null, 2, null);
        this.f14222t = y8.g(a.None, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.f14223u = y8.g(bool, null, 2, null);
        this.f14224v = y8.g(r0.None, null, 2, null);
        this.f14225w = y8.g(bool, null, 2, null);
        this.f14227y = -1;
        this.A = t8.e(new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a0.P(this.f14434a);
            }
        });
        this.B = new androidx.compose.foundation.text.input.internal.selection.b(this.f14211i);
    }

    private final o0.j A(m4 m4Var, androidx.compose.foundation.text.input.m mVar) {
        if (!t4.h(mVar.h())) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        o0.j jVarE = m4Var.e((int) (mVar.h() >> 32));
        float fFloor = (float) Math.floor(this.f14205c.va(v6.a()));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        float fT = m4Var.l().f() == androidx.compose.ui.unit.x.Ltr ? (fFloor / 2) + jVarE.t() : jVarE.x() - (fFloor / 2);
        float f10 = fFloor / 2;
        float fC = ((int) (m4Var.C() >> 32)) - f10;
        if (fT > fC) {
            fT = fC;
        }
        if (fT < f10) {
            fT = f10;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(fT)) + 0.5f : (float) Math.rint(fT);
        return new o0.j(fFloor2 - f10, jVarE.B(), fFloor2 + f10, jVarE.j());
    }

    private final o0.j B(m4 m4Var, androidx.compose.foundation.text.input.m mVar) {
        if (t4.h(mVar.h())) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        int iR = m4Var.r((int) (mVar.h() >> 32));
        int iR2 = m4Var.r((int) (mVar.h() & 4294967295L));
        if (iR != iR2) {
            return ((v0) m4Var.A(t4.l(mVar.h()), t4.k(mVar.h()))).getBounds();
        }
        float fJ = m4Var.j((int) (mVar.h() >> 32), true);
        float fJ2 = m4Var.j((int) (mVar.h() & 4294967295L), true);
        return new o0.j(Math.min(fJ, fJ2), m4Var.w(iR), Math.max(fJ, fJ2), m4Var.n(iR2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long B0() {
        return ((o0.g) this.f14219q.getValue()).B();
    }

    private final long C0(int i10, int i11, t4 t4Var, boolean z10, c1 c1Var) {
        long jR;
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null) {
            t4.f37106b.getClass();
            return t4.f37107c;
        }
        if (t4Var == null && Intrinsics.g(c1Var, c1.f15314a.k())) {
            return u4.b(i10, i11);
        }
        int i12 = this.f14227y;
        if (t4Var != null) {
            jR = t4Var.r();
        } else {
            t4.f37106b.getClass();
            jR = t4.f37107c;
        }
        f2 f2VarB = i2.b(m4VarF, i10, i11, i12, jR, t4Var == null, z10);
        if (t4Var != null && !f2VarB.f(this.f14226x)) {
            return t4Var.r();
        }
        long j10 = c1Var.a(f2VarB).j();
        this.f14226x = f2VarB;
        this.f14227y = z10 ? i10 : i11;
        return j10;
    }

    private final androidx.compose.ui.layout.j0 E0() {
        androidx.compose.ui.layout.j0 j0VarK = this.f14204b.k();
        if (j0VarK == null || !j0VarK.z()) {
            return null;
        }
        return j0VarK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final r0 H0() {
        return (r0) this.f14224v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0() {
        if (k2.f9690b) {
            this.f14208f.c();
            return;
        }
        q0 q0Var = this.f14215m;
        if (q0Var != null) {
            q0Var.b();
        }
    }

    public static /* synthetic */ Object J(a0 a0Var, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return a0Var.I(z10, continuation);
    }

    private final boolean K0() {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            long jL = j0().l();
            aVar.z(mVarG, mVarM, function1L);
            androidx.compose.ui.layout.j0 j0VarE0 = E0();
            if (j0VarE0 != null) {
                return i3.g(i3.q(j0VarE0), jL);
            }
            return false;
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    public static /* synthetic */ androidx.compose.ui.text.f L(a0 a0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return a0Var.K(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j P(a0 a0Var) {
        androidx.compose.ui.layout.j0 j0VarE0;
        boolean zH = t4.h(a0Var.f14203a.w().h());
        if ((!(zH && a0Var.H0() == r0.Cursor) && (zH || a0Var.H0() != r0.Selection)) || a0Var.m0() != null || !a0Var.N0() || (j0VarE0 = a0Var.E0()) == null) {
            return null;
        }
        o0.j jVarQ = i3.q(j0VarE0);
        o0.j jVarC = o0.k.c(j0VarE0.j0(jVarQ.E()), jVarQ.z());
        o0.j jVarG0 = a0Var.g0();
        if (jVarG0.R(jVarC)) {
            return jVarG0.K(jVarC);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0() {
        m1(h0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) throws Throwable {
        f fVar;
        Ref.LongRef longRef;
        Throwable th;
        Ref.LongRef longRef2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f14260e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f14260e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        f fVar2 = fVar;
        Object obj = fVar2.f14258c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar2.f14260e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef2 = (Ref.LongRef) fVar2.f14257b;
            longRef = (Ref.LongRef) fVar2.f14256a;
            try {
                ResultKt.n(obj);
                W(longRef, longRef2, this);
                return Unit.f107790a;
            } catch (Throwable th2) {
                th = th2;
                W(longRef, longRef2, this);
                throw th;
            }
        }
        ResultKt.n(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        longRef3.f108335a = o0.g.f114493e;
        final Ref.LongRef longRef4 = new Ref.LongRef();
        aVar.getClass();
        longRef4.f108335a = o0.g.f114493e;
        try {
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return a0.S(longRef3, this, longRef4, (o0.g) obj2);
                }
            };
            Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return a0.b(longRef3, longRef4, this);
                }
            };
            Function0 function02 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return a0.a(longRef3, longRef4, this);
                }
            };
            Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.input.internal.selection.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return a0.V(longRef4, this, longRef3, (androidx.compose.ui.input.pointer.f0) obj2, (o0.g) obj3);
                }
            };
            fVar2.f14256a = longRef3;
            fVar2.f14257b = longRef4;
            fVar2.f14260e = 1;
            if (x1.K(n0Var, function1, function0, function02, function2, fVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            longRef = longRef3;
            longRef2 = longRef4;
            W(longRef, longRef2, this);
            return Unit.f107790a;
        } catch (Throwable th3) {
            longRef = longRef3;
            th = th3;
            longRef2 = longRef4;
            W(longRef, longRef2, this);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object R0(Continuation<? super Unit> continuation) {
        Object objCollect = ((y.c) kotlinx.coroutines.flow.k.j0(kotlinx.coroutines.flow.k.h0(t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a0.c(this.f14435a);
            }
        }), j.f14275a), 1)).collect(new k(), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2, o0.g gVar) {
        longRef.f108335a = d2.a(a0Var.j0().l());
        o0.g.f114490b.getClass();
        longRef2.f108335a = o0.g.f114491c;
        a0Var.g1(true);
        a0Var.P0();
        a0Var.u1(androidx.compose.foundation.text.m4.Cursor, longRef.f108335a);
        return Unit.f107790a;
    }

    private static final androidx.compose.foundation.text.input.m S0(a0 a0Var) {
        return a0Var.f14203a.w();
    }

    private static final Unit T(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var) {
        W(longRef, longRef2, a0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object T0(Continuation<? super Unit> continuation) {
        kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f14416a.k0();
            }
        });
        if (k2.f9690b) {
            iVarZ = kotlinx.coroutines.flow.k.i0(iVarZ, new r());
        }
        Object objCollect = iVarZ.collect(new l(), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    private static final Unit U(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var) {
        W(longRef, longRef2, a0Var);
        return Unit.f107790a;
    }

    private static final o0.j U0(a0 a0Var) {
        return a0Var.k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2, androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
        long jW = o0.g.w(longRef.f108335a, gVar.B());
        longRef.f108335a = jW;
        a0Var.u1(androidx.compose.foundation.text.m4.Cursor, o0.g.w(longRef2.f108335a, jW));
        if (a0Var.Z0(a0Var.q0())) {
            f0Var.a();
            q0.a aVar = a0Var.f14214l;
            if (aVar != null) {
                q0.b.f118198b.getClass();
                aVar.a(q0.d.f118202a.j());
            }
        }
        return Unit.f107790a;
    }

    private static final boolean V0(o0.j jVar) {
        return jVar == null;
    }

    private static final void W(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var) {
        if ((longRef.f108335a & 9223372034707292159L) != o0.d.f114479d) {
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            longRef.f108335a = o0.g.f114493e;
            aVar.getClass();
            longRef2.f108335a = o0.g.f114493e;
            a0Var.H();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X(androidx.compose.ui.input.pointer.n0 n0Var, final boolean z10, Continuation<? super Unit> continuation) throws Throwable {
        g gVar;
        androidx.compose.foundation.text.m4 m4Var;
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f14266f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f14266f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        g gVar2 = gVar;
        Object obj = gVar2.f14264d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar2.f14266f;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m4Var = (androidx.compose.foundation.text.m4) gVar2.f14263c;
            longRef2 = (Ref.LongRef) gVar2.f14262b;
            longRef = (Ref.LongRef) gVar2.f14261a;
            try {
                ResultKt.n(obj);
                if (m0() == m4Var) {
                    c0(longRef, this, longRef2);
                }
                return Unit.f107790a;
            } catch (Throwable th) {
                th = th;
                if (m0() == m4Var) {
                }
                throw th;
            }
        }
        ResultKt.n(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        longRef3.f108335a = o0.g.f114493e;
        final Ref.LongRef longRef4 = new Ref.LongRef();
        aVar.getClass();
        longRef4.f108335a = o0.g.f114491c;
        final androidx.compose.foundation.text.m4 m4Var2 = z10 ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd;
        try {
            try {
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return a0.Y(longRef3, this, z10, m4Var2, longRef4, (o0.g) obj2);
                    }
                };
                m4Var2 = m4Var2;
                longRef3 = longRef3;
                Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a0.h(longRef3, this, longRef4);
                    }
                };
                Function0 function02 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a0.l(longRef3, this, longRef4);
                    }
                };
                try {
                    Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.input.internal.selection.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return a0.b0(longRef4, this, m4Var2, longRef3, z10, (androidx.compose.ui.input.pointer.f0) obj2, (o0.g) obj3);
                        }
                    };
                    longRef4 = longRef4;
                    gVar2.f14261a = longRef3;
                    gVar2.f14262b = longRef4;
                    gVar2.f14263c = m4Var2;
                    gVar2.f14266f = 1;
                    if (x1.K(n0Var, function1, function0, function02, function2, gVar2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    m4Var = m4Var2;
                    longRef = longRef3;
                    longRef2 = longRef4;
                    if (m0() == m4Var) {
                    }
                    return Unit.f107790a;
                } catch (Throwable th2) {
                    th = th2;
                    longRef4 = longRef4;
                    m4Var = m4Var2;
                    longRef = longRef3;
                    longRef2 = longRef4;
                    if (m0() == m4Var) {
                        c0(longRef, this, longRef2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                m4Var2 = m4Var2;
                longRef3 = longRef3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(Ref.LongRef longRef, a0 a0Var, boolean z10, androidx.compose.foundation.text.m4 m4Var, Ref.LongRef longRef2, o0.g gVar) {
        long jA = d2.a(a0Var.r0(z10));
        longRef.f108335a = jA;
        a0Var.u1(m4Var, jA);
        o0.g.f114490b.getClass();
        longRef2.f108335a = o0.g.f114491c;
        a0Var.f14227y = -1;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Y0(Continuation<? super Unit> continuation) {
        n nVar;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i10 = nVar.f14284c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f14284c = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        }
        Object objB = nVar.f14282a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f14284c;
        if (i11 == 0) {
            ResultKt.n(objB);
            h1 h1Var = this.f14211i;
            nVar.f14284c = 1;
            objB = h1Var.b(nVar);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objB);
            String str = (String) objB;
            if (str != null) {
                n7.K(this.f14203a, str, false, androidx.compose.foundation.text.input.internal.undo.c.NeverMerge, false, 10, null);
                return Unit.f107790a;
            }
            return Unit.f107790a;
        }
        ResultKt.n(objB);
        f1 f1Var = (f1) objB;
        if (f1Var != null) {
            nVar.f14284c = 2;
            objB = androidx.compose.foundation.internal.a.d(f1Var);
        }
        return Unit.f107790a;
    }

    private static final Unit Z(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2) {
        c0(longRef, a0Var, longRef2);
        return Unit.f107790a;
    }

    public static Unit a(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var) {
        W(longRef, longRef2, a0Var);
        return Unit.f107790a;
    }

    private static final Unit a0(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2) {
        c0(longRef, a0Var, longRef2);
        return Unit.f107790a;
    }

    public static Unit b(Ref.LongRef longRef, Ref.LongRef longRef2, a0 a0Var) {
        W(longRef, longRef2, a0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(Ref.LongRef longRef, a0 a0Var, androidx.compose.foundation.text.m4 m4Var, Ref.LongRef longRef2, boolean z10, androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
        longRef.f108335a = o0.g.w(longRef.f108335a, gVar.B());
        m4 m4VarF = a0Var.f14204b.f();
        if (m4VarF == null) {
            return Unit.f107790a;
        }
        a0Var.u1(m4Var, o0.g.w(longRef2.f108335a, longRef.f108335a));
        int iY = z10 ? m4VarF.y(a0Var.q0()) : t4.n(a0Var.f14203a.w().h());
        int i10 = z10 ? t4.i(a0Var.f14203a.w().h()) : m4VarF.y(a0Var.q0());
        long jH = a0Var.f14203a.w().h();
        androidx.compose.foundation.text.input.m mVarW = a0Var.f14203a.w();
        c1 c1VarL = c1.f15314a.l();
        q0.b.f118198b.getClass();
        long jW1 = w1(a0Var, mVarW, iY, i10, z10, c1VarL, false, false, q0.b.a(q0.d.f118202a.j()), 96, null);
        if (t4.h(jH) || !t4.h(jW1)) {
            a0Var.f14203a.O(jW1);
        }
        return Unit.f107790a;
    }

    public static androidx.compose.foundation.text.input.m c(a0 a0Var) {
        return a0Var.f14203a.w();
    }

    private static final void c0(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2) {
        if ((longRef.f108335a & 9223372034707292159L) != o0.d.f114479d) {
            a0Var.H();
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            longRef.f108335a = o0.g.f114493e;
            aVar.getClass();
            longRef2.f108335a = o0.g.f114491c;
            a0Var.f14227y = -1;
        }
    }

    public static boolean d(o0.j jVar) {
        return jVar == null;
    }

    public static o0.j f(a0 a0Var) {
        return a0Var.k0();
    }

    private final o0.j g0() {
        androidx.compose.ui.layout.j0 j0VarE0 = E0();
        if (j0VarE0 == null) {
            androidx.compose.foundation.internal.g.j("textLayoutCoordinates should not be null.");
            throw new KotlinNothingValueException();
        }
        androidx.compose.foundation.text.input.m mVarW = this.f14203a.w();
        if (t4.h(mVarW.h())) {
            o0.j jVarJ0 = j0();
            return o0.k.c(j0VarE0.j0(jVarJ0.E()), jVarJ0.z());
        }
        long jJ0 = j0VarE0.j0(r0(true));
        long jJ02 = j0VarE0.j0(r0(false));
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        float fB = m4VarF.e((int) (mVarW.h() >> 32)).B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j0VarE0.j0((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L)) & 4294967295L));
        float fB2 = m4VarF.e((int) (mVarW.h() & 4294967295L)).B();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j0VarE0.j0((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & 4294967295L)) & 4294967295L));
        int i10 = (int) (jJ0 >> 32);
        int i11 = (int) (jJ02 >> 32);
        return new o0.j(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat((int) (jJ0 & 4294967295L)), Float.intBitsToFloat((int) (jJ02 & 4294967295L))));
    }

    public static Unit h(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2) {
        c0(longRef, a0Var, longRef2);
        return Unit.f107790a;
    }

    private final long h0() {
        androidx.compose.ui.layout.j0 j0VarE0 = E0();
        if (j0VarE0 != null) {
            return androidx.compose.ui.layout.k0.i(j0VarE0);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    private final void i1(long j10) {
        this.f14220r.setValue(o0.g.d(j10));
    }

    public static Unit l(Ref.LongRef longRef, a0 a0Var, Ref.LongRef longRef2) {
        c0(longRef, a0Var, longRef2);
        return Unit.f107790a;
    }

    private final void m1(long j10) {
        this.f14219q.setValue(o0.g.d(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o1(r0 r0Var) {
        this.f14224v.setValue(r0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object p1(o0.j jVar, Continuation<? super Unit> continuation) {
        if (k2.f9690b) {
            this.f14208f.g();
        } else {
            q0 q0Var = this.f14215m;
            if (q0Var != null) {
                Object objA = q0Var.a(this, jVar, continuation);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long r0(boolean z10) {
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        long jH = this.f14203a.w().h();
        return y5.b(m4VarF, z10 ? t4.n(jH) : t4.i(jH), z10, t4.m(jH));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long v0() {
        return ((o0.g) this.f14220r.getValue()).B();
    }

    public static /* synthetic */ long w1(a0 a0Var, androidx.compose.foundation.text.input.m mVar, int i10, int i11, boolean z10, c1 c1Var, boolean z11, boolean z12, q0.b bVar, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            z11 = false;
        }
        if ((i12 & 64) != 0) {
            z12 = false;
        }
        return a0Var.v1(mVar, i10, i11, z10, c1Var, z11, z12, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A0() {
        return ((Boolean) this.f14223u.getValue()).booleanValue();
    }

    public final boolean C() {
        return n0() && t4.h(this.f14203a.w().h());
    }

    public final boolean D() {
        return (t4.h(this.f14203a.w().h()) || this.f14207e) ? false : true;
    }

    @qd.l
    public final n7 D0() {
        return this.f14203a;
    }

    public final boolean E() {
        return (t4.h(this.f14203a.w().h()) || !n0() || this.f14207e) ? false : true;
    }

    public final boolean F() {
        if (n0()) {
            if (this.B.b()) {
                return true;
            }
            Function0<? extends androidx.compose.foundation.content.internal.c> function0 = this.f14218p;
            if ((function0 != null ? function0.invoke() : null) != null && this.B.a()) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final d7 F0() {
        return this.f14204b;
    }

    public final boolean G() {
        return t4.j(this.f14203a.w().h()) != this.f14203a.w().length();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G0() {
        return ((Boolean) this.f14225w.getValue()).booleanValue();
    }

    public final void H() {
        d1(null);
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        i1(o0.g.f114493e);
        aVar.getClass();
        m1(o0.g.f114493e);
    }

    @qd.m
    public final Object I(boolean z10, @qd.l Continuation<? super Unit> continuation) {
        androidx.compose.ui.text.f fVarK = K(z10);
        if (fVarK == null) {
            return Unit.f107790a;
        }
        Object objC = this.f14211i.c(androidx.compose.foundation.internal.a.e(fVarK), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public final boolean J0() {
        return (t4.h(this.f14203a.w().h()) || this.f14207e) ? false : true;
    }

    @qd.m
    public final androidx.compose.ui.text.f K(boolean z10) {
        if (t4.h(this.f14203a.w().h()) || this.f14207e) {
            return null;
        }
        androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(androidx.compose.foundation.text.input.n.a(this.f14203a.w()).toString(), null, 2, null);
        if (z10) {
            this.f14203a.l();
        }
        return fVar;
    }

    public final boolean L0() {
        return (t4.h(this.f14203a.w().h()) || !n0() || this.f14207e) ? false : true;
    }

    @qd.m
    public final Object M(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objG = s0.g(new e(n0Var, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public final boolean M0() {
        return this.f14206d;
    }

    @qd.m
    public final Object N(@qd.l Continuation<? super Unit> continuation) {
        androidx.compose.ui.text.f fVarO = O();
        if (fVarO == null) {
            return Unit.f107790a;
        }
        Object objC = this.f14211i.c(androidx.compose.foundation.internal.a.e(fVarO), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean N0() {
        return ((Boolean) this.f14216n.getValue()).booleanValue();
    }

    @qd.m
    public final androidx.compose.ui.text.f O() {
        if (t4.h(this.f14203a.w().h()) || !n0() || this.f14207e) {
            return null;
        }
        androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(androidx.compose.foundation.text.input.n.a(this.f14203a.w()).toString(), null, 2, null);
        this.f14203a.o();
        return fVar;
    }

    public final boolean O0() {
        return n0();
    }

    public final void Q() {
        if (!t4.h(this.f14203a.w().h())) {
            this.f14203a.k();
        }
        l1(false);
        o1(r0.None);
    }

    public final void Q0() {
        androidx.compose.foundation.text.selection.b0 b0Var = this.f14210h;
        if (b0Var == null) {
            return;
        }
        CharSequence charSequenceI = this.f14203a.w().i();
        long jH = this.f14203a.w().h();
        if (charSequenceI.length() <= 0 || t4.h(jH)) {
            return;
        }
        kotlinx.coroutines.k.f(this.f14209g, null, t0.UNDISPATCHED, new i(b0Var, charSequenceI, jH, this, null), 1, null);
    }

    public final void W0(@qd.l androidx.compose.ui.text.f fVar) {
        if (n0()) {
            n7.K(this.f14203a, fVar.m(), false, androidx.compose.foundation.text.input.internal.undo.c.NeverMerge, false, 10, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (Y0(r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b5, code lost:
    
        if (Y0(r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X0(@qd.l Continuation<? super Unit> continuation) {
        m mVar;
        androidx.compose.foundation.content.internal.c cVarInvoke;
        f1 f1Var;
        f1 f1VarA;
        String strC;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f14281d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f14281d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        }
        Object objB = mVar.f14279b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f14281d;
        if (i11 == 0) {
            ResultKt.n(objB);
            Function0<? extends androidx.compose.foundation.content.internal.c> function0 = this.f14218p;
            if (function0 == null || (cVarInvoke = function0.invoke()) == null) {
                mVar.f14281d = 1;
            } else {
                h1 h1Var = this.f14211i;
                mVar.f14278a = cVarInvoke;
                mVar.f14281d = 2;
                objB = h1Var.b(mVar);
                if (objB != obj) {
                    f1Var = (f1) objB;
                    if (f1Var == null) {
                    }
                }
            }
            return obj;
        }
        if (i11 == 1) {
            ResultKt.n(objB);
            return Unit.f107790a;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objB);
            return Unit.f107790a;
        }
        cVarInvoke = (androidx.compose.foundation.content.internal.c) mVar.f14278a;
        ResultKt.n(objB);
        f1Var = (f1) objB;
        if (f1Var == null) {
            g1 g1VarB = f1Var.b();
            v.e eVarA = cVarInvoke.a();
            h.a.f119190b.getClass();
            v.h hVarC = eVarA.c(new v.h(f1Var, g1VarB, h.a.f119193e, null, 8, null));
            if (hVarC != null && (f1VarA = hVarC.a()) != null && (strC = v.i.c(f1VarA)) != null) {
                n7.K(this.f14203a, strC, false, androidx.compose.foundation.text.input.internal.undo.c.NeverMerge, false, 10, null);
            }
            return Unit.f107790a;
        }
        mVar.f14278a = null;
        mVar.f14281d = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z0(long j10) {
        int iY;
        boolean z10;
        char c10;
        long j11;
        long jB;
        androidx.compose.foundation.text.input.internal.u4 u4Var;
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null || (iY = m4VarF.y(j10)) == -1) {
            return false;
        }
        n7 n7Var = this.f14203a;
        long jZ = n7Var.z(iY);
        long jD = n7Var.D(jZ);
        int i10 = d.f14242a[((t4.h(jZ) && t4.h(jD)) ? r3.Untransformed : (t4.h(jZ) || t4.h(jD)) ? (!t4.h(jZ) || t4.h(jD)) ? r3.Deletion : r3.Insertion : r3.Replacement).ordinal()];
        androidx.compose.foundation.text.input.internal.u4 u4Var2 = null;
        if (i10 == 1 || i10 == 2) {
            z10 = true;
            c10 = StringUtil.SPACE;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                z10 = true;
                c10 = StringUtil.SPACE;
                if (androidx.compose.foundation.text.input.internal.l4.c(j10, m4VarF.e((int) (jD >> 32)), m4VarF.e((int) (jD & 4294967295L))) >= 0) {
                    j11 = jZ & 4294967295L;
                }
                int i11 = (int) j11;
                jB = u4.b(i11, i11);
                if (!t4.g(jB, this.f14203a.u().h()) && (u4Var2 == null || u4Var2.equals(this.f14203a.s()))) {
                    return false;
                }
                this.f14203a.P(jB);
                if (u4Var2 != null) {
                    this.f14203a.Q(u4Var2);
                }
                return z10;
            }
            z10 = true;
            c10 = StringUtil.SPACE;
            if (androidx.compose.foundation.text.input.internal.l4.c(j10, m4VarF.e((int) (jD >> 32)), m4VarF.e((int) (jD & 4294967295L))) < 0) {
                p7 p7Var = p7.Start;
                u4Var = new androidx.compose.foundation.text.input.internal.u4(p7Var, p7Var);
            } else {
                p7 p7Var2 = p7.End;
                u4Var = new androidx.compose.foundation.text.input.internal.u4(p7Var2, p7Var2);
            }
            u4Var2 = u4Var;
        }
        j11 = jZ >> c10;
        int i112 = (int) j11;
        jB = u4.b(i112, i112);
        if (!t4.g(jB, this.f14203a.u().h())) {
        }
        this.f14203a.P(jB);
        if (u4Var2 != null) {
        }
        return z10;
    }

    public final void a1() {
        this.f14203a.N();
    }

    @qd.m
    public final Object b1(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, @qd.l Continuation<? super Unit> continuation) {
        Object objG = s0.g(new o(n0Var, z10, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public final void c1(@qd.l a aVar) {
        this.f14222t.setValue(aVar);
    }

    @qd.m
    public final Object d0(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Continuation<? super Unit> continuation) {
        Object objS = o0.s(this, n0Var, jVar, function0, function02, continuation);
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f107790a;
    }

    public final void d1(@qd.m androidx.compose.foundation.text.m4 m4Var) {
        this.f14221s.setValue(m4Var);
    }

    @qd.m
    public final Object e0(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objT6 = n0Var.T6(new h(null), continuation);
        return objT6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT6 : Unit.f107790a;
    }

    public final void e1(boolean z10) {
        this.f14206d = z10;
    }

    public final void f0() {
        I0();
        this.f14214l = null;
    }

    public final void f1(@qd.m q0.a aVar) {
        this.f14214l = aVar;
    }

    public final void g1(boolean z10) {
        this.f14216n.setValue(Boolean.valueOf(z10));
    }

    public final void h1(@qd.m l.b bVar) {
        this.f14228z = bVar;
    }

    @qd.l
    public final androidx.compose.foundation.text.input.internal.selection.g i0(boolean z10) {
        long jL;
        androidx.compose.foundation.text.input.m mVarW = this.f14203a.w();
        boolean zA0 = A0();
        boolean z11 = l0() == a.None;
        androidx.compose.foundation.text.m4 m4VarM0 = m0();
        if (!zA0 || !z11 || !t4.h(mVarW.h()) || !mVarW.j() || mVarW.length() <= 0 || (m4VarM0 != androidx.compose.foundation.text.m4.Cursor && !K0())) {
            androidx.compose.foundation.text.input.internal.selection.g.f14347f.getClass();
            return androidx.compose.foundation.text.input.internal.selection.g.f14349h;
        }
        if (z10) {
            jL = j0().l();
        } else {
            o0.g.f114490b.getClass();
            jL = o0.g.f114493e;
        }
        return new androidx.compose.foundation.text.input.internal.selection.g(true, jL, 0.0f, androidx.compose.ui.text.style.k.Ltr, false, null);
    }

    @qd.l
    public final o0.j j0() {
        m4 m4VarF = this.f14204b.f();
        if (m4VarF != null) {
            return A(m4VarF, this.f14203a.w());
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    public final void j1(@qd.m Function0<? extends androidx.compose.foundation.content.internal.c> function0) {
        this.f14218p = function0;
    }

    @qd.m
    public final o0.j k0() {
        return (o0.j) this.A.getValue();
    }

    public final void k1(@qd.m Function0<Unit> function0) {
        this.f14217o = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final a l0() {
        return (a) this.f14222t.getValue();
    }

    public final void l1(boolean z10) {
        this.f14223u.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.foundation.text.m4 m0() {
        return (androidx.compose.foundation.text.m4) this.f14221s.getValue();
    }

    public final boolean n0() {
        return this.f14212j && !this.f14213k;
    }

    public final void n1(boolean z10) {
        this.f14225w.setValue(Boolean.valueOf(z10));
    }

    public final boolean o0() {
        return this.f14212j;
    }

    @qd.l
    public final o0.j p0() {
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        if (!this.f14206d) {
            return androidx.compose.ui.focus.c0.f32031a.a();
        }
        androidx.compose.foundation.text.input.m mVarW = this.f14203a.w();
        return e7.d(this.f14204b, t4.h(mVarW.h()) ? A(m4VarF, mVarW) : B(m4VarF, mVarW));
    }

    public final long q0() {
        if ((v0() & 9223372034707292159L) != o0.d.f114479d) {
            return (B0() & 9223372034707292159L) == o0.d.f114479d ? e7.b(this.f14204b, v0()) : o0.g.w(v0(), o0.g.v(B0(), h0()));
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q1(@qd.l Continuation<? super Unit> continuation) {
        p pVar;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i10 = pVar.f14305c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f14305c = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(continuation);
            }
        }
        Object objG = pVar.f14303a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = pVar.f14305c;
        try {
            if (i11 == 0) {
                ResultKt.n(objG);
                q qVar = new q(null);
                pVar.f14305c = 1;
                objG = s0.g(qVar, pVar);
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(objG);
            }
            return Unit.f107790a;
        } finally {
            l1(false);
            if (H0() != r0.None) {
                I0();
            }
        }
    }

    @qd.m
    public final Object r1(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function0<Unit> function0, @qd.l Continuation<? super Unit> continuation) {
        Object objT = o0.t(this, n0Var, new b(function0), new c(function0), continuation);
        return objT == CoroutineSingletons.COROUTINE_SUSPENDED ? objT : Unit.f107790a;
    }

    @qd.m
    public final q0.a s0() {
        return this.f14214l;
    }

    public final void s1(@qd.l q0.a aVar, @qd.l h1 h1Var, @qd.l q0 q0Var, @qd.l androidx.compose.ui.unit.e eVar, boolean z10, boolean z11, boolean z12) {
        if (!z10) {
            I0();
        }
        this.f14214l = aVar;
        this.f14211i = h1Var;
        this.f14215m = q0Var;
        this.f14205c = eVar;
        this.f14212j = z10;
        this.f14213k = z11;
        this.f14207e = z12;
    }

    @qd.m
    public final androidx.compose.foundation.text.selection.b0 t0() {
        return this.f14210h;
    }

    @qd.m
    public final Object t1(@qd.l Continuation<? super Unit> continuation) {
        Object objC = this.B.c(continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @qd.m
    public final l.b u0() {
        return this.f14228z;
    }

    public final void u1(@qd.l androidx.compose.foundation.text.m4 m4Var, long j10) {
        d1(m4Var);
        i1(j10);
    }

    public final long v1(@qd.l androidx.compose.foundation.text.input.m mVar, int i10, int i11, boolean z10, @qd.l c1 c1Var, boolean z11, boolean z12, @qd.m q0.b bVar) {
        q0.a aVar;
        t4 t4VarB = t4.b(mVar.h());
        long jR = t4VarB.r();
        if (z12 || (!z11 && t4.h(jR))) {
            t4VarB = null;
        }
        long jC0 = C0(i10, i11, t4VarB, z10, c1Var);
        if (bVar != null && ((t4.l(jC0) != t4.l(mVar.h()) || t4.k(jC0) != t4.k(mVar.h())) && (aVar = this.f14214l) != null)) {
            aVar.a(bVar.g());
        }
        return jC0;
    }

    public final boolean w0() {
        return this.f14213k;
    }

    @qd.m
    public final Function0<androidx.compose.foundation.content.internal.c> x0() {
        return this.f14218p;
    }

    public final void x1(@qd.l r0 r0Var) {
        o1(r0Var);
    }

    @qd.m
    public final Function0<Unit> y0() {
        return this.f14217o;
    }

    public final void z() {
        Function0<Unit> function0 = this.f14217o;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.compose.foundation.text.input.internal.selection.g z0(boolean z10, boolean z11) {
        boolean z12;
        androidx.compose.foundation.text.m4 m4Var = z10 ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd;
        m4 m4VarF = this.f14204b.f();
        if (m4VarF == null) {
            androidx.compose.foundation.text.input.internal.selection.g.f14347f.getClass();
            return androidx.compose.foundation.text.input.internal.selection.g.f14349h;
        }
        long jH = this.f14203a.w().h();
        if (t4.h(jH)) {
            androidx.compose.foundation.text.input.internal.selection.g.f14347f.getClass();
            return androidx.compose.foundation.text.input.internal.selection.g.f14349h;
        }
        long jR0 = r0(z10);
        if (l0() != a.None) {
            z12 = false;
        } else {
            if (m0() != m4Var) {
                androidx.compose.ui.layout.j0 j0VarE0 = E0();
                if (j0VarE0 != null ? i3.g(i3.q(j0VarE0), jR0) : false) {
                }
            }
            z12 = true;
        }
        if (!z12) {
            androidx.compose.foundation.text.input.internal.selection.g.f14347f.getClass();
            return androidx.compose.foundation.text.input.internal.selection.g.f14349h;
        }
        if (!this.f14203a.w().j()) {
            androidx.compose.foundation.text.input.internal.selection.g.f14347f.getClass();
            return androidx.compose.foundation.text.input.internal.selection.g.f14349h;
        }
        androidx.compose.ui.text.style.k kVarC = m4VarF.c(z10 ? (int) (jH >> 32) : Math.max(((int) (jH & 4294967295L)) - 1, 0));
        boolean zM = t4.m(jH);
        if (z11) {
            androidx.compose.ui.layout.j0 j0VarE02 = E0();
            if (j0VarE02 != null) {
                jR0 = e7.a(jR0, i3.q(j0VarE02));
            }
        } else {
            o0.g.f114490b.getClass();
            jR0 = o0.g.f114493e;
        }
        return new androidx.compose.foundation.text.input.internal.selection.g(true, jR0, q8.b(m4VarF, (int) (z10 ? jH >> 32 : jH & 4294967295L)), kVarC, zM, null);
    }
}