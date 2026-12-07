package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.m0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.v4;
import androidx.compose.ui.input.pointer.q0;
import androidx.compose.ui.layout.a0;
import androidx.compose.ui.layout.b0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.a2;
import androidx.compose.ui.node.b2;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.x5;
import androidx.compose.ui.platform.z2;
import androidx.compose.ui.semantics.k0;
import androidx.compose.ui.unit.d0;
import androidx.compose.ui.unit.e0;
import androidx.core.view.a1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.r2;
import androidx.core.view.y1;
import androidx.lifecycle.o0;
import androidx.lifecycle.q2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: AndroidViewHolder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u008d\u0001B9\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0080\u0001\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010!\u001a\u00028\u00002`\u0010)\u001a\\\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b((\u0012\u0004\u0012\u00028\u00000\"H\u0082\b¢\u0006\u0004\b*\u0010+J3\u00101\u001a\u00020,*\u00020,2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`3¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u000209H\u0016¢\u0006\u0004\b=\u0010;J\u001f\u0010@\u001a\u0002092\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0014¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u000209¢\u0006\u0004\bB\u0010;J7\u0010E\u001a\u0002092\u0006\u0010D\u001a\u00020C2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u0002092\u0006\u0010J\u001a\u00020CH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u000209H\u0014¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u000209H\u0014¢\u0006\u0004\bN\u0010;J%\u0010T\u001a\u0004\u0018\u00010S2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0017¢\u0006\u0004\bT\u0010UJ\u001f\u0010X\u001a\u0002092\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\u000eH\u0016¢\u0006\u0004\bX\u0010YJ)\u0010\\\u001a\u00020C2\u0006\u0010V\u001a\u00020\u000e2\b\u0010Z\u001a\u0004\u0018\u00010Q2\u0006\u0010[\u001a\u00020CH\u0016¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u000209¢\u0006\u0004\b^\u0010;J\u0017\u0010`\u001a\u0002092\u0006\u0010_\u001a\u00020\nH\u0014¢\u0006\u0004\b`\u0010aJ\u0019\u0010d\u001a\u00020C2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020CH\u0016¢\u0006\u0004\bf\u0010gJ/\u0010j\u001a\u00020C2\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\n2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\nH\u0016¢\u0006\u0004\bl\u0010mJ/\u0010n\u001a\u0002092\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\n2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bn\u0010oJ\u001f\u0010p\u001a\u0002092\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bp\u0010qJG\u0010w\u001a\u0002092\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n2\u0006\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020\n2\u0006\u0010i\u001a\u00020\n2\u0006\u0010v\u001a\u00020OH\u0016¢\u0006\u0004\bw\u0010xJ?\u0010y\u001a\u0002092\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n2\u0006\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020\n2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\by\u0010zJ7\u0010}\u001a\u0002092\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010{\u001a\u00020\n2\u0006\u0010|\u001a\u00020\n2\u0006\u0010v\u001a\u00020O2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\b}\u0010~J4\u0010\u0082\u0001\u001a\u00020C2\u0006\u0010W\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\u0007\u0010\u0081\u0001\u001a\u00020\u007f2\u0006\u0010v\u001a\u00020CH\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J,\u0010\u0084\u0001\u001a\u00020C2\u0006\u0010W\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\u0007\u0010\u0081\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020CH\u0016¢\u0006\u0005\b\u0086\u0001\u0010gJ#\u0010\u0088\u0001\u001a\u00020\u00192\u0007\u0010\u0087\u0001\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u008c\u0001R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u00105R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R>\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00012\r\u0010!\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00018\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0005\b=\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009b\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R?\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00012\r\u0010!\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u0093\u0001\u001a\u0006\b\u009d\u0001\u0010\u0095\u0001\"\u0006\b\u009e\u0001\u0010\u0097\u0001R?\u0010£\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00012\r\u0010!\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u0093\u0001\u001a\u0006\b¡\u0001\u0010\u0095\u0001\"\u0006\b¢\u0001\u0010\u0097\u0001R2\u0010ª\u0001\u001a\u00030¤\u00012\u0007\u0010!\u001a\u00030¤\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b<\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R9\u0010²\u0001\u001a\u0012\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u000209\u0018\u00010«\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R3\u0010¹\u0001\u001a\u00030³\u00012\u0007\u0010!\u001a\u00030³\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b\u009a\u0001\u0010¸\u0001R8\u0010»\u0001\u001a\u0012\u0012\u0005\u0012\u00030³\u0001\u0012\u0004\u0012\u000209\u0018\u00010«\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b%\u0010\u00ad\u0001\u001a\u0006\b\u008b\u0001\u0010¯\u0001\"\u0006\bº\u0001\u0010±\u0001R7\u0010Ã\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010!\u001a\u0005\u0018\u00010¼\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R7\u0010Ë\u0001\u001a\u0005\u0018\u00010Ä\u00012\t\u0010!\u001a\u0005\u0018\u00010Ä\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R\u0016\u0010Í\u0001\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010Ì\u0001R\u0019\u0010Ï\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bp\u0010®\u0001R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010Ð\u0001R1\u0010Ó\u0001\u001a\u001b\u0012\u0007\u0012\u0005\u0018\u00010Ñ\u0001\u0012\u0004\u0012\u000209\u0018\u00010«\u0001j\u0005\u0018\u0001`Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u00ad\u0001R\u001d\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\by\u0010\u0093\u0001R\u001d\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0092\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0093\u0001R7\u0010Ø\u0001\u001a\u0011\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u000209\u0018\u00010«\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b}\u0010\u00ad\u0001\u001a\u0006\bÖ\u0001\u0010¯\u0001\"\u0006\b×\u0001\u0010±\u0001R\u0016\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010Ì\u0001R\u0018\u0010Ù\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bw\u0010\u008b\u0001R\u0018\u0010Ú\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u008b\u0001R\u0018\u0010Þ\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0019\u0010à\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010\u009a\u0001R\u001d\u0010æ\u0001\u001a\u00030á\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u0018\u0010ê\u0001\u001a\u00030ç\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bè\u0001\u0010é\u0001R\u0016\u0010ì\u0001\u001a\u00020C8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010g¨\u0006î\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/a1;", "Landroidx/compose/runtime/c0;", "Landroidx/compose/ui/node/a2;", "Landroidx/core/view/d1;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/m0;", "parentContext", "", "compositeKeyHash", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "Landroid/view/View;", "view", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/m0;ILandroidx/compose/ui/input/nestedscroll/b;Landroid/view/View;Landroidx/compose/ui/node/z1;)V", "min", "max", "preferred", "X", "(III)I", "Landroidx/core/view/o3;", "insets", "T", "(Landroidx/core/view/o3;)Landroidx/core/view/o3;", "Landroidx/core/view/r2$a;", "bounds", "S", "(Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;", "value", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "l", "t", "r", "b", "block", "U", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "Landroidx/core/graphics/m;", "left", "top", "right", "bottom", "R", "(Landroidx/core/graphics/m;IIII)Landroidx/core/graphics/m;", "Landroidx/compose/ui/viewinterop/InteropView;", "E", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "", "q", "()V", "i", "e", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Y", "", "changed", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "rectangle", "immediate", "requestChildRectangleOnScreen", "(Landroid/view/View;Landroid/graphics/Rect;Z)Z", "V", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "x", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "o", "(Landroid/view/View;Landroid/view/View;II)V", "p", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "w", "(Landroid/view/View;IIIII[I)V", "s", "(Landroid/view/View;IIIII)V", "dx", "dy", "u", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "v", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;", "a", "I", "Landroidx/compose/ui/input/nestedscroll/b;", "c", "Landroid/view/View;", "Q", "d", "Landroidx/compose/ui/node/z1;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "P", "()Lkotlin/jvm/functions/Function0;", "i0", "(Lkotlin/jvm/functions/Function0;)V", "update", "f", "Z", "hasUpdateBlock", "g", "M", "g0", "reset", "h", "L", "f0", "release", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/g0;", "H", "()Landroidx/compose/ui/g0;", "b0", "(Landroidx/compose/ui/g0;)V", "modifier", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "J", "()Lkotlin/jvm/functions/Function1;", "d0", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Landroidx/compose/ui/unit/e;", "k", "Landroidx/compose/ui/unit/e;", "D", "()Landroidx/compose/ui/unit/e;", "(Landroidx/compose/ui/unit/e;)V", "density", "c0", "onDensityChanged", "Landroidx/lifecycle/o0;", "m", "Landroidx/lifecycle/o0;", "G", "()Landroidx/lifecycle/o0;", "a0", "(Landroidx/lifecycle/o0;)V", "lifecycleOwner", "Landroidx/savedstate/m;", "n", "Landroidx/savedstate/m;", "N", "()Landroidx/savedstate/m;", "h0", "(Landroidx/savedstate/m;)V", "savedStateRegistryOwner", "[I", "position", "Landroidx/compose/ui/unit/v;", "size", "Landroidx/core/view/o3;", "Lo0/j;", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "bringIntoViewRequester", "runUpdate", "runInvalidate", "K", "e0", "onRequestDisallowInterceptTouchEvent", "lastWidthMeasureSpec", "lastHeightMeasureSpec", "Landroidx/core/view/c1;", "y", "Landroidx/core/view/c1;", "nestedScrollingParentHelper", "z", "isDrawing", "Landroidx/compose/ui/node/l0;", "A", "Landroidx/compose/ui/node/l0;", "F", "()Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/node/b2;", "O", "()Landroidx/compose/ui/node/b2;", "snapshotObserver", "E3", "isValidOwnerScope", "B", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,783:1\n672#1,6:821\n678#1,2:828\n680#1:836\n681#1:847\n682#1,7:852\n672#1,6:859\n678#1,2:866\n680#1:874\n681#1:885\n682#1,7:890\n1#2:784\n57#3,4:785\n30#4:789\n30#4:793\n30#4:803\n30#4:807\n30#4:811\n30#4:848\n30#4:886\n30#4:911\n53#5,3:790\n53#5,3:794\n60#5:798\n70#5:801\n53#5,3:804\n53#5,3:808\n53#5,3:812\n60#5:816\n70#5:819\n85#5:832\n90#5:835\n53#5,3:849\n85#5:870\n90#5:873\n53#5,3:887\n85#5:901\n90#5:904\n85#5:907\n90#5:910\n53#5,3:912\n65#6:797\n69#6:800\n65#6:815\n69#6:818\n23#7:799\n23#7:802\n23#7:817\n23#7:820\n105#8:827\n105#8:865\n105#8:897\n105#8:898\n105#8:915\n105#8:916\n105#8:917\n105#8:918\n105#8:919\n105#8:920\n61#9:830\n54#9:831\n63#9:833\n59#9:834\n54#9,10:837\n61#9:868\n54#9:869\n63#9:871\n59#9:872\n54#9,10:875\n61#9:899\n54#9:900\n63#9:902\n59#9:903\n61#9:905\n54#9:906\n63#9:908\n59#9:909\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n*L\n663#1:821,6\n663#1:828,2\n663#1:836\n663#1:847\n663#1:852,7\n667#1:859,6\n667#1:866,2\n667#1:874\n667#1:885\n667#1:890,7\n203#1:785,4\n589#1:789\n590#1:793\n607#1:803\n608#1:807\n617#1:811\n663#1:848\n667#1:886\n681#1:911\n589#1:790,3\n590#1:794,3\n593#1:798\n594#1:801\n607#1:804,3\n608#1:808,3\n617#1:812,3\n620#1:816\n621#1:819\n663#1:832\n663#1:835\n663#1:849,3\n667#1:870\n667#1:873\n667#1:887,3\n679#1:901\n679#1:904\n680#1:907\n680#1:910\n681#1:912,3\n593#1:797\n594#1:800\n620#1:815\n621#1:818\n593#1:799\n594#1:802\n620#1:817\n621#1:820\n663#1:827\n667#1:865\n677#1:897\n678#1:898\n682#1:915\n683#1:916\n694#1:917\n695#1:918\n696#1:919\n697#1:920\n663#1:830\n663#1:831\n663#1:833\n663#1:834\n663#1:837,10\n667#1:868\n667#1:869\n667#1:871\n667#1:872\n667#1:875,10\n679#1:899\n679#1:900\n679#1:902\n679#1:903\n680#1:905\n680#1:906\n680#1:908\n680#1:909\n*E\n"})
public class AndroidViewHolder extends ViewGroup implements a1, c0, a2, d1 {
    public static final int C = 8;

    @qd.l
    private final l0 A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.b f37271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final View f37272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final z1 f37273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f37274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f37275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f37276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f37277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private g0 f37278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Function1<? super g0, Unit> f37279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f37280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Function1<? super androidx.compose.ui.unit.e, Unit> f37281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private o0 f37282m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.savedstate.m f37283n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final int[] f37284o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private o3 f37286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private Function1<? super o0.j, Unit> f37287r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f37288s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f37289t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private Function1<? super Boolean, Unit> f37290u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final int[] f37291v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f37292w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f37293x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final c1 f37294y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f37295z;

    @qd.l
    public static final c B = new c();

    @qd.l
    private static final Function1<AndroidViewHolder, Unit> D = b.f37297b;

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$a", "Landroidx/core/view/r2$b;", "Landroidx/core/view/r2;", "animation", "Landroidx/core/view/r2$a;", "bounds", "e", "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;", "Landroidx/core/view/o3;", "insets", "", "runningAnimations", "d", "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends r2.b {
        a() {
            super(1);
        }

        @Override // androidx.core.view.r2.b
        public o3 d(o3 o3Var, List<r2> list) {
            return AndroidViewHolder.this.T(o3Var);
        }

        @Override // androidx.core.view.r2.b
        public r2.a e(r2 r2Var, r2.a aVar) {
            return AndroidViewHolder.this.S(aVar);
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "it", "", "e", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<AndroidViewHolder, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f37297b = new b(1);

        b() {
            super(1);
        }

        public static void d(Function0 function0) {
            function0.invoke();
        }

        private static final void h(Function0 function0) {
            function0.invoke();
        }

        public final void e(AndroidViewHolder androidViewHolder) {
            Handler handler = androidViewHolder.getHandler();
            final Function0 function0 = androidViewHolder.f37288s;
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.m
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AndroidViewHolder androidViewHolder) {
            e(androidViewHolder);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder$c;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "", "OnCommitAffectingUpdate", "Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/g0;", "it", "", "d", "(Landroidx/compose/ui/g0;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<g0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l0 f37298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f37299c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l0 l0Var, g0 g0Var) {
            super(1);
            this.f37298b = l0Var;
            this.f37299c = g0Var;
        }

        public final void d(g0 g0Var) throws Throwable {
            this.f37298b.l(g0Var.w3(this.f37299c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(g0 g0Var) throws Throwable {
            d(g0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/e;", "it", "", "d", "(Landroidx/compose/ui/unit/e;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<androidx.compose.ui.unit.e, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l0 f37300b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(l0 l0Var) {
            super(1);
            this.f37300b = l0Var;
        }

        public final void d(androidx.compose.ui.unit.e eVar) {
            this.f37300b.f(eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.unit.e eVar) {
            d(eVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/z1;", "owner", "", "d", "(Landroidx/compose/ui/node/z1;)V"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<z1, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l0 f37302c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(l0 l0Var) {
            super(1);
            this.f37302c = l0Var;
        }

        public final void d(z1 z1Var) {
            AndroidComposeView androidComposeView = z1Var instanceof AndroidComposeView ? (AndroidComposeView) z1Var : null;
            if (androidComposeView != null) {
                androidComposeView.r1(AndroidViewHolder.this, this.f37302c);
            }
            ViewParent parent = AndroidViewHolder.this.Q().getParent();
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            if (parent != androidViewHolder) {
                androidViewHolder.addView(androidViewHolder.Q());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z1 z1Var) {
            d(z1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/z1;", "owner", "", "d", "(Landroidx/compose/ui/node/z1;)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<z1, Unit> {
        g() {
            super(1);
        }

        public final void d(z1 z1Var) {
            if (androidx.compose.ui.l.f34025b && AndroidViewHolder.this.hasFocus()) {
                z1Var.Y().e(true);
            }
            AndroidComposeView androidComposeView = z1Var instanceof AndroidComposeView ? (AndroidComposeView) z1Var : null;
            if (androidComposeView != null) {
                androidComposeView.I2(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z1 z1Var) {
            d(z1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0016\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$h", "Landroidx/compose/ui/layout/f1;", "", "height", "g", "(I)I", "width", "f", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "e", "b", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements f1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l0 f37305b;

        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37306b = new a(1);

            a() {
                super(1);
            }

            public final void d(t2.a aVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AndroidViewHolder f37307b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l0 f37308c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(AndroidViewHolder androidViewHolder, l0 l0Var) {
                super(1);
                this.f37307b = androidViewHolder;
                this.f37308c = l0Var;
            }

            public final void d(t2.a aVar) {
                androidx.compose.ui.viewinterop.n.f(this.f37307b, this.f37308c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        h(l0 l0Var) {
            this.f37305b = l0Var;
        }

        private final int f(int i10) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            androidViewHolder.measure(androidViewHolder.X(0, i10, androidViewHolder.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return AndroidViewHolder.this.getMeasuredHeight();
        }

        private final int g(int i10) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.X(0, i10, androidViewHolder2.getLayoutParams().height));
            return AndroidViewHolder.this.getMeasuredWidth();
        }

        @Override // androidx.compose.ui.layout.f1
        public g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            if (AndroidViewHolder.this.getChildCount() == 0) {
                return h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, a.f37306b, 4, null);
            }
            if (androidx.compose.ui.unit.c.r(j10) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumWidth(androidx.compose.ui.unit.c.r(j10));
            }
            if (androidx.compose.ui.unit.c.q(j10) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumHeight(androidx.compose.ui.unit.c.q(j10));
            }
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            androidViewHolder.measure(androidViewHolder.X(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10), AndroidViewHolder.this.getLayoutParams().width), AndroidViewHolder.this.X(androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10), AndroidViewHolder.this.getLayoutParams().height));
            return h1.h8(h1Var, AndroidViewHolder.this.getMeasuredWidth(), AndroidViewHolder.this.getMeasuredHeight(), null, new b(AndroidViewHolder.this, this.f37305b), 4, null);
        }

        @Override // androidx.compose.ui.layout.f1
        public int b(b0 b0Var, List<? extends a0> list, int i10) {
            return f(i10);
        }

        @Override // androidx.compose.ui.layout.f1
        public int c(b0 b0Var, List<? extends a0> list, int i10) {
            return g(i10);
        }

        @Override // androidx.compose.ui.layout.f1
        public int d(b0 b0Var, List<? extends a0> list, int i10) {
            return f(i10);
        }

        @Override // androidx.compose.ui.layout.f1
        public int e(b0 b0Var, List<? extends a0> list, int i10) {
            return g(i10);
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function1<k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f37309b = new i(1);

        i() {
            super(1);
        }

        public final void d(k0 k0Var) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(k0 k0Var) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,783:1\n233#2:784\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n*L\n393#1:784\n*E\n"})
    static final class j extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l0 f37311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f37312d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(l0 l0Var, AndroidViewHolder androidViewHolder) {
            super(1);
            this.f37311c = l0Var;
            this.f37312d = androidViewHolder;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            l0 l0Var = this.f37311c;
            AndroidViewHolder androidViewHolder2 = this.f37312d;
            androidx.compose.ui.graphics.z1 z1VarG = fVar.j5().g();
            if (androidViewHolder.Q().getVisibility() != 8) {
                androidViewHolder.f37295z = true;
                z1 z1VarK0 = l0Var.K0();
                AndroidComposeView androidComposeView = z1VarK0 instanceof AndroidComposeView ? (AndroidComposeView) z1VarK0 : null;
                if (androidComposeView != null) {
                    androidComposeView.D1(androidViewHolder2, h0.e(z1VarG));
                }
                androidViewHolder.f37295z = false;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/j0;", "it", "", "d", "(Landroidx/compose/ui/layout/j0;)V"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l0 f37314c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(l0 l0Var) {
            super(1);
            this.f37314c = l0Var;
        }

        public final void d(j0 j0Var) {
            WindowInsets windowInsetsK;
            androidx.compose.ui.viewinterop.n.f(AndroidViewHolder.this, this.f37314c);
            AndroidViewHolder.this.f37273d.q(AndroidViewHolder.this);
            int i10 = AndroidViewHolder.this.f37284o[0];
            int i11 = AndroidViewHolder.this.f37284o[1];
            AndroidViewHolder.this.Q().getLocationOnScreen(AndroidViewHolder.this.f37284o);
            long j10 = AndroidViewHolder.this.f37285p;
            AndroidViewHolder.this.f37285p = j0Var.b();
            o3 o3Var = AndroidViewHolder.this.f37286q;
            if (o3Var != null) {
                if ((i10 == AndroidViewHolder.this.f37284o[0] && i11 == AndroidViewHolder.this.f37284o[1] && androidx.compose.ui.unit.v.h(j10, AndroidViewHolder.this.f37285p)) || (windowInsetsK = AndroidViewHolder.this.T(o3Var).K()) == null) {
                    return;
                }
                AndroidViewHolder.this.Q().dispatchApplyWindowInsets(windowInsetsK);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j0 j0Var) {
            d(j0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "Lo0/j;", "", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "it", "d", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function1<Function1<? super o0.j, ? extends Unit>, Unit> {
        l() {
            super(1);
        }

        public final void d(Function1<? super o0.j, Unit> function1) {
            AndroidViewHolder.this.f37287r = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function1<? super o0.j, ? extends Unit> function1) {
            d(function1);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {634, 636}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f37317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f37318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f37319d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(boolean z10, AndroidViewHolder androidViewHolder, long j10, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f37317b = z10;
            this.f37318c = androidViewHolder;
            this.f37319d = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f37317b, this.f37318c, this.f37319d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
        
            if (r11 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37316a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f37317b) {
                    androidx.compose.ui.input.nestedscroll.b bVar = this.f37318c.f37271b;
                    long j10 = this.f37319d;
                    d0.f37227b.getClass();
                    long j11 = d0.f37228c;
                    this.f37316a = 2;
                    obj = bVar.a(j10, j11, this);
                } else {
                    androidx.compose.ui.input.nestedscroll.b bVar2 = this.f37318c.f37271b;
                    d0.f37227b.getClass();
                    long j12 = d0.f37228c;
                    long j13 = this.f37319d;
                    this.f37316a = 1;
                    obj = bVar2.a(j12, j13, this);
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                ResultKt.n(obj);
                ((d0) obj).getClass();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                ((d0) obj).getClass();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {645}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37320a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f37322c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(long j10, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f37322c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewHolder.this.new n(this.f37322c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37320a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.nestedscroll.b bVar = AndroidViewHolder.this.f37271b;
                long j10 = this.f37322c;
                this.f37320a = 1;
                if (bVar.c(j10, this) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class o extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f37323b = new o(0);

        o() {
            super(0);
        }

        public final void d() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class p extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f37324b = new p(0);

        p() {
            super(0);
        }

        public final void d() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class q extends Lambda implements Function0<Unit> {
        q() {
            super(0);
        }

        public final void d() {
            AndroidViewHolder.this.F().c1();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$runUpdate$1\n+ 2 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,783:1\n138#2,2:784\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$runUpdate$1\n*L\n215#1:784,2\n*E\n"})
    static final class r extends Lambda implements Function0<Unit> {
        r() {
            super(0);
        }

        public final void d() {
            if (AndroidViewHolder.this.f37275f && AndroidViewHolder.this.isAttachedToWindow()) {
                ViewParent parent = AndroidViewHolder.this.Q().getParent();
                AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
                if (parent == androidViewHolder) {
                    b2 b2VarO = androidViewHolder.O();
                    b2VarO.f34526a.m(AndroidViewHolder.this, AndroidViewHolder.D, AndroidViewHolder.this.P());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class s extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f37327b = new s(0);

        s() {
            super(0);
        }

        public final void d() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidViewHolder(@qd.l Context context, @qd.m m0 m0Var, int i10, @qd.l androidx.compose.ui.input.nestedscroll.b bVar, @qd.l View view, @qd.l z1 z1Var) throws Throwable {
        super(context);
        this.f37270a = i10;
        this.f37271b = bVar;
        this.f37272c = view;
        this.f37273d = z1Var;
        if (m0Var != null) {
            x5.l(this, m0Var);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        y1.I2(this, new a());
        y1.l2(this, this);
        this.f37274e = s.f37327b;
        this.f37276g = p.f37324b;
        this.f37277h = o.f37323b;
        g0.a aVar = g0.O;
        this.f37278i = aVar;
        this.f37280k = androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null);
        this.f37284o = new int[2];
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f37285p = androidx.compose.ui.unit.v.f37267c;
        this.f37288s = new r();
        this.f37289t = new q();
        this.f37291v = new int[2];
        this.f37292w = Integer.MIN_VALUE;
        this.f37293x = Integer.MIN_VALUE;
        this.f37294y = new c1();
        Object[] objArr = 0 == true ? 1 : 0;
        l0 l0Var = new l0(false, objArr, 3, null);
        l0Var.k2(this);
        g0 g0VarW3 = x1.a(androidx.compose.ui.draw.q.b(q0.c(androidx.compose.ui.semantics.y.e(androidx.compose.ui.input.nestedscroll.d.a(aVar, androidx.compose.ui.viewinterop.n.f37357b, bVar), true, i.f37309b), this), new j(l0Var, this)), new k(l0Var)).w3(new androidx.compose.ui.viewinterop.p(new l()));
        l0Var.g(i10);
        l0Var.l(this.f37278i.w3(g0VarW3));
        this.f37279j = new d(l0Var, g0VarW3);
        l0Var.f(this.f37280k);
        this.f37281l = new e(l0Var);
        l0Var.o2(new f(l0Var));
        l0Var.p2(new g());
        l0Var.k(new h(l0Var));
        this.A = l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b2 O() {
        if (!isAttachedToWindow()) {
            u0.a.i("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f37273d.B();
    }

    private final androidx.core.graphics.m R(androidx.core.graphics.m mVar, int i10, int i11, int i12, int i13) {
        int i14 = mVar.f43020a - i10;
        if (i14 < 0) {
            i14 = 0;
        }
        int i15 = mVar.f43021b - i11;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = mVar.f43022c - i12;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = mVar.f43023d - i13;
        return androidx.core.graphics.m.d(i14, i15, i16, i17 >= 0 ? i17 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r2.a S(r2.a aVar) {
        m1 m1VarI0 = this.A.i0();
        if (m1VarI0.z()) {
            long jG = androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.h(m1VarI0));
            int i10 = (int) (jG >> 32);
            int i11 = i10 < 0 ? 0 : i10;
            int i12 = (int) (jG & 4294967295L);
            int i13 = i12 < 0 ? 0 : i12;
            long jB = androidx.compose.ui.layout.k0.f(m1VarI0).b();
            int i14 = (int) (jB >> 32);
            int i15 = (int) (jB & 4294967295L);
            long jB2 = m1VarI0.b();
            long jG2 = androidx.compose.ui.unit.s.g(m1VarI0.j0((((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L)));
            int i16 = i14 - ((int) (jG2 >> 32));
            if (i16 < 0) {
                i16 = 0;
            }
            int i17 = i15 - ((int) (jG2 & 4294967295L));
            int i18 = i17 < 0 ? 0 : i17;
            if (i11 != 0 || i13 != 0 || i16 != 0 || i18 != 0) {
                int i19 = i16;
                return new r2.a(R(aVar.a(), i11, i13, i19, i18), R(aVar.b(), i11, i13, i19, i18));
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o3 T(o3 o3Var) {
        if (o3Var.u()) {
            m1 m1VarI0 = this.A.i0();
            if (m1VarI0.z()) {
                long jG = androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.h(m1VarI0));
                int i10 = (int) (jG >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (jG & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long jB = androidx.compose.ui.layout.k0.f(m1VarI0).b();
                int i12 = (int) (jB >> 32);
                int i13 = (int) (jB & 4294967295L);
                long jB2 = m1VarI0.b();
                long jG2 = androidx.compose.ui.unit.s.g(m1VarI0.j0((((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L)));
                int i14 = i12 - ((int) (jG2 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (4294967295L & jG2));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                    return o3Var.x(i10, i11, i14, i16);
                }
            }
        }
        return o3Var;
    }

    private final <T> T U(T t10, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function4) {
        m1 m1VarI0 = this.A.i0();
        if (m1VarI0.z()) {
            long jG = androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.h(m1VarI0));
            int i10 = (int) (jG >> 32);
            if (i10 < 0) {
                i10 = 0;
            }
            int i11 = (int) (jG & 4294967295L);
            if (i11 < 0) {
                i11 = 0;
            }
            long jB = androidx.compose.ui.layout.k0.f(m1VarI0).b();
            int i12 = (int) (jB >> 32);
            int i13 = (int) (jB & 4294967295L);
            long jB2 = m1VarI0.b();
            long jG2 = androidx.compose.ui.unit.s.g(m1VarI0.j0((((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L)));
            int i14 = i12 - ((int) (jG2 >> 32));
            if (i14 < 0) {
                i14 = 0;
            }
            int i15 = i13 - ((int) (4294967295L & jG2));
            int i16 = i15 >= 0 ? i15 : 0;
            if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                return function4.H(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i14), Integer.valueOf(i16));
            }
        }
        return t10;
    }

    private static final void W(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int X(int i10, int i11, int i12) {
        return (i12 >= 0 || i10 == i11) ? View.MeasureSpec.makeMeasureSpec(RangesKt.I(i12, i10, i11), 1073741824) : (i12 != -2 || i11 == Integer.MAX_VALUE) ? (i12 != -1 || i11 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public static void f(Function0 function0) {
        function0.invoke();
    }

    @qd.l
    public final androidx.compose.ui.unit.e D() {
        return this.f37280k;
    }

    @qd.m
    public final View E() {
        return this.f37272c;
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return isAttachedToWindow();
    }

    @qd.l
    public final l0 F() {
        return this.A;
    }

    @qd.m
    public final o0 G() {
        return this.f37282m;
    }

    @qd.l
    public final g0 H() {
        return this.f37278i;
    }

    @qd.m
    public final Function1<androidx.compose.ui.unit.e, Unit> I() {
        return this.f37281l;
    }

    @qd.m
    public final Function1<g0, Unit> J() {
        return this.f37279j;
    }

    @qd.m
    public final Function1<Boolean, Unit> K() {
        return this.f37290u;
    }

    @qd.l
    public final Function0<Unit> L() {
        return this.f37277h;
    }

    @qd.l
    public final Function0<Unit> M() {
        return this.f37276g;
    }

    @qd.m
    public final androidx.savedstate.m N() {
        return this.f37283n;
    }

    @qd.l
    public final Function0<Unit> P() {
        return this.f37274e;
    }

    @qd.l
    public final View Q() {
        return this.f37272c;
    }

    public final void V() {
        if (!this.f37295z) {
            this.A.c1();
            return;
        }
        View view = this.f37272c;
        final Function0<Unit> function0 = this.f37289t;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.l
            @Override // java.lang.Runnable
            public final void run() {
                AndroidViewHolder.f(function0);
            }
        });
    }

    public final void Y() {
        int i10;
        int i11 = this.f37292w;
        if (i11 == Integer.MIN_VALUE || (i10 = this.f37293x) == Integer.MIN_VALUE) {
            return;
        }
        measure(i11, i10);
    }

    public final void Z(@qd.l androidx.compose.ui.unit.e eVar) {
        if (eVar != this.f37280k) {
            this.f37280k = eVar;
            Function1<? super androidx.compose.ui.unit.e, Unit> function1 = this.f37281l;
            if (function1 != null) {
                function1.invoke(eVar);
            }
        }
    }

    public final void a0(@qd.m o0 o0Var) {
        if (o0Var != this.f37282m) {
            this.f37282m = o0Var;
            q2.b(this, o0Var);
        }
    }

    public final void b0(@qd.l g0 g0Var) {
        if (g0Var != this.f37278i) {
            this.f37278i = g0Var;
            Function1<? super g0, Unit> function1 = this.f37279j;
            if (function1 != null) {
                function1.invoke(g0Var);
            }
        }
    }

    public final void c0(@qd.m Function1<? super androidx.compose.ui.unit.e, Unit> function1) {
        this.f37281l = function1;
    }

    public final void d0(@qd.m Function1<? super g0, Unit> function1) {
        this.f37279j = function1;
    }

    @Override // androidx.compose.runtime.c0
    public void e() {
        this.f37277h.invoke();
    }

    public final void e0(@qd.m Function1<? super Boolean, Unit> function1) {
        this.f37290u = function1;
    }

    protected final void f0(@qd.l Function0<Unit> function0) {
        this.f37277h = function0;
    }

    protected final void g0(@qd.l Function0<Unit> function0) {
        this.f37276g = function0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(@qd.m Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.f37291v);
        int[] iArr = this.f37291v;
        int i10 = iArr[0];
        region.op(i10, iArr[1], getWidth() + i10, getHeight() + this.f37291v[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @qd.l
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @Override // android.view.View
    @qd.m
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f37272c.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    @Override // android.view.ViewGroup, androidx.core.view.b1
    public int getNestedScrollAxes() {
        return this.f37294y.a();
    }

    public final void h0(@qd.m androidx.savedstate.m mVar) {
        if (mVar != this.f37283n) {
            this.f37283n = mVar;
            androidx.savedstate.r.b(this, mVar);
        }
    }

    @Override // androidx.compose.runtime.c0
    public void i() {
        this.f37276g.invoke();
        removeAllViewsInLayout();
    }

    protected final void i0(@qd.l Function0<Unit> function0) {
        this.f37274e = function0;
        this.f37275f = true;
        this.f37288s.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @Deprecated(message = "Super method is deprecated")
    @qd.m
    public ViewParent invalidateChildInParent(@qd.m int[] iArr, @qd.m Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        V();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f37272c.isNestedScrollingEnabled();
    }

    @Override // androidx.core.view.z0
    public void o(@qd.l View view, @qd.l View view2, int i10, int i11) {
        this.f37294y.c(view, view2, i10, i11);
    }

    @Override // androidx.core.view.d1
    @qd.l
    public o3 onApplyWindowInsets(@qd.l View view, @qd.l o3 o3Var) {
        this.f37286q = new o3(o3Var);
        return T(o3Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f37288s.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@qd.l View view, @qd.l View view2) {
        super.onDescendantInvalidated(view, view2);
        V();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        O().i(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f37272c.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f37272c.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
            return;
        }
        if (this.f37272c.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.f37272c.measure(i10, i11);
        setMeasuredDimension(this.f37272c.getMeasuredWidth(), this.f37272c.getMeasuredHeight());
        this.f37292w = i10;
        this.f37293x = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(@qd.l View view, float f10, float f11, boolean z10) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.k.f(this.f37271b.f(), null, null, new m(z10, this, e0.a(f10 * (-1.0f), (-1.0f) * f11), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedPreFling(@qd.l View view, float f10, float f11) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.k.f(this.f37271b.f(), null, null, new n(e0.a(f10 * (-1.0f), f11 * (-1.0f)), null), 3, null);
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // androidx.core.view.z0
    public void p(@qd.l View view, int i10) {
        this.f37294y.e(view, i10);
    }

    @Override // androidx.compose.runtime.c0
    public void q() {
        if (this.f37272c.getParent() != this) {
            addView(this.f37272c);
        } else {
            this.f37276g.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(@qd.l View view, @qd.m Rect rect, boolean z10) {
        Function1<? super o0.j, Unit> function1 = this.f37287r;
        if (function1 == null) {
            return true;
        }
        function1.invoke(rect != null ? v4.e(rect) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        Function1<? super Boolean, Unit> function1 = this.f37290u;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // androidx.core.view.z0
    public void s(@qd.l View view, int i10, int i11, int i12, int i13, int i14) {
        if (isNestedScrollingEnabled()) {
            float f10 = i10;
            float f11 = -1;
            this.f37271b.b((((long) Float.floatToRawIntBits(f10 * f11)) << 32) | (((long) Float.floatToRawIntBits(i11 * f11)) & 4294967295L), (((long) Float.floatToRawIntBits(i12 * f11)) << 32) | (((long) Float.floatToRawIntBits(i13 * f11)) & 4294967295L), androidx.compose.ui.viewinterop.n.i(i14));
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // androidx.core.view.z0
    public void u(@qd.l View view, int i10, int i11, @qd.l int[] iArr, int i12) {
        if (isNestedScrollingEnabled()) {
            float f10 = -1;
            long jD = this.f37271b.d((((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L) | (Float.floatToRawIntBits(i10 * f10) << 32), androidx.compose.ui.viewinterop.n.i(i12));
            iArr[0] = z2.f(Float.intBitsToFloat((int) (jD >> 32)));
            iArr[1] = z2.f(Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
    }

    @Override // androidx.core.view.a1
    public void w(@qd.l View view, int i10, int i11, int i12, int i13, int i14, @qd.l int[] iArr) {
        if (isNestedScrollingEnabled()) {
            float f10 = i10;
            float f11 = -1;
            long jB = this.f37271b.b((((long) Float.floatToRawIntBits(f10 * f11)) << 32) | (((long) Float.floatToRawIntBits(i11 * f11)) & 4294967295L), (((long) Float.floatToRawIntBits(i12 * f11)) << 32) | (((long) Float.floatToRawIntBits(i13 * f11)) & 4294967295L), androidx.compose.ui.viewinterop.n.i(i14));
            iArr[0] = z2.f(Float.intBitsToFloat((int) (jB >> 32)));
            iArr[1] = z2.f(Float.intBitsToFloat((int) (jB & 4294967295L)));
        }
    }

    @Override // androidx.core.view.z0
    public boolean x(@qd.l View view, @qd.l View view2, int i10, int i11) {
        return ((i10 & 2) == 0 && (i10 & 1) == 0) ? false : true;
    }
}