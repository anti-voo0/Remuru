package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.h80;
import androidx.compose.material3.qs;
import androidx.compose.material3.t70;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.style.j;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u001c\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aJ\u0010\"\u001a\u00020\b*\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160 H\u0082@¢\u0006\u0004\b\"\u0010#\u001a3\u0010$\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0010H\u0001¢\u0006\u0004\b$\u0010%\u001a3\u0010&\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0010H\u0001¢\u0006\u0004\b&\u0010%\u001a'\u0010'\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b+\u0010*\u001a\u001f\u0010,\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b,\u0010*\u001a'\u0010-\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b-\u0010.\u001a'\u0010/\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b/\u0010.\u001a?\u00105\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0003¢\u0006\u0004\b5\u00106\u001aS\u0010@\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u0002022\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\b092\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u0010?\u001a\u0018\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\b0;¢\u0006\u0002\b=¢\u0006\u0002\b>H\u0003¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010B\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\bB\u0010C\u001a7\u0010G\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\bG\u0010H\u001a/\u0010I\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0010H\u0001¢\u0006\u0004\bI\u0010J\u001a#\u0010K\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010L\u001a/\u0010M\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0010H\u0003¢\u0006\u0004\bM\u0010N\u001ah\u0010W\u001a\u00020\b2\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010D\u001a\u00020O2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\r2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00100R2!\u0010V\u001a\u001d\u0012\u0013\u0012\u00110O¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\b0;H\u0002¢\u0006\u0004\bW\u0010X\u001a_\u0010^\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010D\u001a\u00020O2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\b0;2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010F\u001a\u00020E2\b\b\u0002\u0010[\u001a\u00020Z2\b\b\u0002\u0010]\u001a\u00020\\2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b^\u0010_\u001a6\u0010a\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010`\u001a\u00020\u00162\u0011\u0010?\u001a\r\u0012\u0004\u0012\u00020\b09¢\u0006\u0002\b=H\u0003¢\u0006\u0004\ba\u0010b\u001a'\u0010e\u001a\u00020d2\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\rH\u0001¢\u0006\u0004\be\u0010f\u001a/\u0010k\u001a\u00020\u00162\u0006\u0010g\u001a\u00020\u00162\u0006\u0010h\u001a\u00020\u00162\u0006\u0010i\u001a\u00020\r2\u0006\u0010j\u001a\u00020\rH\u0002¢\u0006\u0004\bk\u0010l\u001a\u001f\u0010m\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bm\u0010n\u001a\u001b\u0010p\u001a\u00020\u0002*\u00020\u00022\u0006\u0010o\u001a\u00020\u0010H\u0003¢\u0006\u0004\bp\u0010q\"\u0014\u0010t\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\br\u0010s\"\u0014\u0010v\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010s\"\u0014\u0010z\u001a\u00020w8\u0002X\u0082T¢\u0006\u0006\n\u0004\bx\u0010y\"\u0014\u0010|\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b{\u0010s\"\u0014\u0010~\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b}\u0010s\"\u0015\u0010\u0080\u0001\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u007f\u0010s\"\u0016\u0010\u0082\u0001\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010s\"\u0016\u0010\u0084\u0001\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010s\"\u0017\u0010\u0087\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010s\"\u0017\u0010\u0089\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010s\"\u0017\u0010\u008b\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010s\"\u0017\u0010\u008d\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010s\"\u0017\u0010\u008f\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010s\"\u0017\u0010\u0091\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010s\"\u0017\u0010\u0093\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010s\"\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0018\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001\"\u0018\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0096\u0001\"\u0017\u0010\u009d\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010s\"\u0017\u0010\u009f\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010s\"\u0017\u0010¡\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010s\"\u0017\u0010£\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010s\"\u001f\u0010§\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b¤\u0001\u0010s\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0018\u0010ª\u0001\u001a\u00020\u0010*\u00020\u00008F¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001\"\u001b\u0010\u00ad\u0001\u001a\u00020\r*\u00020\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001\"\u001c\u0010±\u0001\u001a\u00030®\u0001*\u00020\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001\"\u001f\u0010¶\u0001\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0010\u0012\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b²\u0001\u0010³\u0001¨\u0006¿\u0001²\u0006\r\u0010·\u0001\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u000f\u0010¸\u0001\u001a\u00020O8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010¹\u0001\u001a\u00020O8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u001b\u001a\u00030º\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010»\u0001\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010½\u0001\u001a\u00030¼\u00018\n@\nX\u008a\u008e\u0002²\u0006\r\u0010¾\u0001\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/i80;", "state", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/v50;", "colors", "Landroidx/compose/material3/g80;", "layoutType", "", "H0", "(Landroidx/compose/material3/i80;Landroidx/compose/ui/g0;Landroidx/compose/material3/v50;ILandroidx/compose/runtime/h0;II)V", "v0", "(Landroidx/compose/material3/i80;Landroidx/compose/ui/g0;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;II)V", "", "initialHour", "initialMinute", "", "is24Hour", "R1", "(IIZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/i80;", "I0", "(IIZ)Landroidx/compose/material3/i80;", "", "x", "y", "maxDist", "Landroidx/compose/ui/unit/r;", "center", "O1", "(Landroidx/compose/material3/i80;FFFJ)V", "Landroidx/compose/material3/k;", "autoSwitchToMinute", "Landroidx/compose/animation/core/n;", "animationSpec", "Q1", "(Landroidx/compose/material3/k;FFFZJLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a1", "(Landroidx/compose/material3/k;Landroidx/compose/ui/g0;Landroidx/compose/material3/v50;ZLandroidx/compose/runtime/h0;II)V", "n0", "x0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/v50;Landroidx/compose/material3/i80;Landroidx/compose/runtime/h0;I)V", "j0", "(Landroidx/compose/material3/i80;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V", "W0", "O", "l0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/i80;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V", "Y0", "Landroidx/compose/ui/layout/f1;", "measurePolicy", "Landroidx/compose/ui/graphics/j5;", "startShape", "endShape", "q0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/i80;Landroidx/compose/material3/v50;Landroidx/compose/ui/layout/f1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V", "checked", "shape", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "T0", "(ZLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/v50;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "g0", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V", "value", "Landroidx/compose/material3/h80;", "selection", "P0", "(Landroidx/compose/ui/g0;ILandroidx/compose/material3/i80;ILandroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V", "Q", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;Landroidx/compose/material3/v50;ZLandroidx/compose/runtime/h0;I)V", "G1", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;Landroidx/compose/material3/v50;)Landroidx/compose/ui/g0;", "S", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;IZLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/text/input/y0;", "prevValue", "max", "Landroidx/compose/ui/node/h2;", "userOverride", "Lkotlin/ParameterName;", "name", "onNewValue", "T1", "(ILandroidx/compose/material3/i80;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;ILandroidx/compose/ui/node/h2;Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "J0", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/i80;ILandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;II)V", "radiusToSizeRatio", "M", "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "number", "", "P1", "(IZILandroidx/compose/runtime/h0;I)Ljava/lang/String;", "x1", "y1", "x2", "y2", "F1", "(FFII)F", "E1", "(FF)F", "visible", "U1", "(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;", "a", "F", "FullCircle", "b", "HalfCircle", "", "c", "D", "QuarterCircle", "d", "RadiansPerMinute", "e", "RadiansPerHour", "f", "SeparatorZIndex", "g", "OuterCircleToSizeRatio", "h", "InnerCircleToSizeRatio", "Landroidx/compose/ui/unit/i;", "i", "ClockDisplayBottomMargin", "j", "ClockFaceBottomMargin", "k", "DisplaySeparatorWidth", "l", "SupportLabelTop", "m", "TimeInputBottomPadding", "n", "MaxDistance", "o", "MinimumInteractiveSize", "Landroidx/collection/m0;", "p", "Landroidx/collection/m0;", "Minutes", "q", "Hours", "r", "ExtraHours", "s", "PeriodToggleMargin", "t", "TimePickerMaxHeight", "u", "TimePickerMidHeight", "v", "ClockDialMidContainerSize", "w", "I1", "()F", "ClockDialMinContainerSize", "N1", "(Landroidx/compose/material3/i80;)Z", "isPm", "L1", "(Landroidx/compose/material3/i80;)I", "hourForDisplay", "Landroidx/compose/ui/unit/k;", "M1", "(Landroidx/compose/material3/k;)J", "selectorPos", "J1", "(Landroidx/compose/runtime/h0;I)I", "K1", "()V", "defaultTimePickerLayoutType", "a11yServicesEnabled", "hourValue", "minuteValue", "Lo0/g;", "parentCenter", "Lo0/j;", "boundsInParent", "selected", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 16 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 17 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,2144:1\n1282#2,6:2145\n1282#2,6:2151\n1282#2,6:2157\n1282#2,6:2163\n1282#2,6:2194\n1282#2,6:2241\n1282#2,6:2288\n1282#2,6:2294\n1282#2,6:2300\n1282#2,6:2306\n1282#2,6:2560\n1282#2,6:2566\n1282#2,6:2573\n1282#2,6:2606\n1282#2,6:2612\n1282#2,6:2621\n1282#2,6:2629\n1282#2,6:2677\n1282#2,6:2683\n1282#2,6:2691\n1282#2,6:2697\n1282#2,6:2703\n1282#2,3:2716\n1285#2,3:2720\n1282#2,6:2723\n1282#2,6:2729\n1282#2,6:2735\n1282#2,6:2777\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2875\n1282#2,6:2886\n1282#2,6:2898\n1282#2,6:2904\n63#3:2169\n58#3,9:2170\n66#3:2179\n66#3:2180\n52#3:2181\n49#3:2183\n66#3:2184\n60#3:2185\n49#3:2186\n66#3:2187\n60#3:2188\n49#3:2189\n63#3:2974\n63#3:2976\n113#4:2182\n188#4:2190\n113#4:2627\n113#4:2973\n113#4:2975\n113#4:2977\n113#4:2978\n113#4:2979\n113#4:2980\n113#4:2981\n113#4:2982\n113#4:2983\n113#4:2991\n113#4:2992\n113#4:2993\n113#4:2994\n113#4:2995\n53#5,3:2191\n53#5,3:2952\n53#5,3:2956\n53#5,3:2969\n87#6:2200\n84#6,9:2201\n94#6:2240\n87#6:2394\n83#6,10:2395\n94#6:2476\n87#6:2799\n84#6,9:2800\n94#6:2897\n79#7,6:2210\n86#7,3:2225\n89#7,2:2234\n93#7:2239\n79#7,6:2257\n86#7,3:2272\n89#7,2:2281\n93#7:2286\n79#7,6:2322\n86#7,3:2337\n89#7,2:2346\n79#7,6:2359\n86#7,3:2374\n89#7,2:2383\n93#7:2388\n93#7:2392\n79#7,6:2405\n86#7,3:2420\n89#7,2:2429\n79#7,6:2442\n86#7,3:2457\n89#7,2:2466\n93#7:2471\n93#7:2475\n79#7,6:2488\n86#7,3:2503\n89#7,2:2512\n79#7,6:2525\n86#7,3:2540\n89#7,2:2549\n93#7:2554\n93#7:2558\n79#7,6:2579\n86#7,3:2594\n89#7,2:2603\n93#7:2620\n79#7,6:2644\n86#7,3:2659\n89#7,2:2668\n93#7:2673\n79#7,6:2750\n86#7,3:2765\n89#7,2:2774\n93#7:2785\n79#7,6:2809\n86#7,3:2824\n89#7,2:2833\n79#7,6:2848\n86#7,3:2863\n89#7,2:2872\n93#7:2884\n93#7:2896\n79#7,6:2910\n86#7,3:2925\n89#7,2:2934\n93#7:2939\n347#8,9:2216\n356#8,3:2236\n347#8,9:2263\n356#8,3:2283\n347#8,9:2328\n356#8:2348\n347#8,9:2365\n356#8,3:2385\n357#8,2:2390\n347#8,9:2411\n356#8:2431\n347#8,9:2448\n356#8,3:2468\n357#8,2:2473\n347#8,9:2494\n356#8:2514\n347#8,9:2531\n356#8,3:2551\n357#8,2:2556\n347#8,9:2585\n356#8:2605\n357#8,2:2618\n347#8,9:2650\n356#8,3:2670\n347#8,9:2756\n356#8:2776\n357#8,2:2783\n347#8,9:2815\n356#8:2835\n347#8,9:2854\n356#8:2874\n357#8,2:2882\n357#8,2:2894\n347#8,9:2916\n356#8,3:2936\n4206#9,6:2228\n4206#9,6:2275\n4206#9,6:2340\n4206#9,6:2377\n4206#9,6:2423\n4206#9,6:2460\n4206#9,6:2506\n4206#9,6:2543\n4206#9,6:2597\n4206#9,6:2662\n4206#9,6:2768\n4206#9,6:2827\n4206#9,6:2866\n4206#9,6:2928\n99#10:2247\n96#10,9:2248\n106#10:2287\n99#10:2312\n96#10,9:2313\n106#10:2393\n99#10:2477\n95#10,10:2478\n106#10:2559\n70#11:2349\n67#11,9:2350\n77#11:2389\n70#11:2432\n67#11,9:2433\n77#11:2472\n70#11:2515\n67#11,9:2516\n77#11:2555\n70#11:2635\n68#11,8:2636\n77#11:2674\n70#11:2741\n68#11,8:2742\n77#11:2786\n70#11:2838\n67#11,9:2839\n77#11:2885\n210#12:2572\n216#12:2675\n213#12:2676\n237#12:2836\n234#12:2837\n228#12:2892\n231#12:2893\n222#12:2940\n225#12:2941\n219#12:2942\n75#13:2628\n75#13:2689\n75#13:2881\n1#14:2690\n607#15:2709\n604#15,6:2710\n605#16:2719\n110#17:2943\n85#18:2944\n85#18:2945\n117#18,2:2946\n85#18:2948\n117#18,2:2949\n85#18:2959\n117#18,2:2960\n85#18:2962\n117#18,2:2963\n85#18:2965\n117#18,2:2966\n85#18:2972\n30#19:2951\n30#19:2955\n30#19:2968\n65#20:2984\n237#20,6:2985\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n*L\n227#1:2145,6\n229#1:2151,6\n231#1:2157,6\n590#1:2163,6\n960#1:2194,6\n983#1:2241,6\n1003#1:2288,6\n1006#1:2294,6\n1008#1:2300,6\n1010#1:2306,6\n1208#1:2560,6\n1254#1:2566,6\n1311#1:2573,6\n1322#1:2606,6\n1340#1:2612,6\n1366#1:2621,6\n1391#1:2629,6\n1419#1:2677,6\n1423#1:2683,6\n1732#1:2691,6\n1733#1:2697,6\n1734#1:2703,6\n1735#1:2716,3\n1735#1:2720,3\n1745#1:2723,6\n1758#1:2729,6\n1766#1:2735,6\n1785#1:2777,6\n1868#1:2787,6\n1869#1:2793,6\n1909#1:2875,6\n1949#1:2886,6\n1963#1:2898,6\n1980#1:2904,6\n933#1:2169\n934#1:2170,9\n937#1:2179\n939#1:2180\n941#1:2181\n944#1:2183\n945#1:2184\n945#1:2185\n945#1:2186\n946#1:2187\n946#1:2188\n946#1:2189\n2066#1:2974\n2067#1:2976\n942#1:2182\n948#1:2190\n1367#1:2627\n2066#1:2973\n2067#1:2975\n2068#1:2977\n2069#1:2978\n2070#1:2979\n2072#1:2980\n2073#1:2981\n2074#1:2982\n2075#1:2983\n2080#1:2991\n2082#1:2992\n2083#1:2993\n2084#1:2994\n2085#1:2995\n948#1:2191,3\n1662#1:2952,3\n1691#1:2956,3\n1748#1:2969,3\n959#1:2200\n959#1:2201,9\n959#1:2240\n1135#1:2394\n1135#1:2395,10\n1135#1:2476\n1877#1:2799\n1877#1:2800,9\n1877#1:2897\n959#1:2210,6\n959#1:2225,3\n959#1:2234,2\n959#1:2239\n982#1:2257,6\n982#1:2272,3\n982#1:2281,2\n982#1:2286\n1018#1:2322,6\n1018#1:2337,3\n1018#1:2346,2\n1121#1:2359,6\n1121#1:2374,3\n1121#1:2383,2\n1121#1:2388\n1018#1:2392\n1135#1:2405,6\n1135#1:2420,3\n1135#1:2429,2\n1138#1:2442,6\n1138#1:2457,3\n1138#1:2466,2\n1138#1:2471\n1135#1:2475\n1155#1:2488,6\n1155#1:2503,3\n1155#1:2512,2\n1158#1:2525,6\n1158#1:2540,3\n1158#1:2549,2\n1158#1:2554\n1155#1:2558\n1308#1:2579,6\n1308#1:2594,3\n1308#1:2603,2\n1308#1:2620\n1391#1:2644,6\n1391#1:2659,3\n1391#1:2668,2\n1391#1:2673\n1754#1:2750,6\n1754#1:2765,3\n1754#1:2774,2\n1754#1:2785\n1877#1:2809,6\n1877#1:2824,3\n1877#1:2833,2\n1902#1:2848,6\n1902#1:2863,3\n1902#1:2872,2\n1902#1:2884\n1877#1:2896\n1980#1:2910,6\n1980#1:2925,3\n1980#1:2934,2\n1980#1:2939\n959#1:2216,9\n959#1:2236,3\n982#1:2263,9\n982#1:2283,3\n1018#1:2328,9\n1018#1:2348\n1121#1:2365,9\n1121#1:2385,3\n1018#1:2390,2\n1135#1:2411,9\n1135#1:2431\n1138#1:2448,9\n1138#1:2468,3\n1135#1:2473,2\n1155#1:2494,9\n1155#1:2514\n1158#1:2531,9\n1158#1:2551,3\n1155#1:2556,2\n1308#1:2585,9\n1308#1:2605\n1308#1:2618,2\n1391#1:2650,9\n1391#1:2670,3\n1754#1:2756,9\n1754#1:2776\n1754#1:2783,2\n1877#1:2815,9\n1877#1:2835\n1902#1:2854,9\n1902#1:2874\n1902#1:2882,2\n1877#1:2894,2\n1980#1:2916,9\n1980#1:2936,3\n959#1:2228,6\n982#1:2275,6\n1018#1:2340,6\n1121#1:2377,6\n1135#1:2423,6\n1138#1:2460,6\n1155#1:2506,6\n1158#1:2543,6\n1308#1:2597,6\n1391#1:2662,6\n1754#1:2768,6\n1877#1:2827,6\n1902#1:2866,6\n1980#1:2928,6\n982#1:2247\n982#1:2248,9\n982#1:2287\n1018#1:2312\n1018#1:2313,9\n1018#1:2393\n1155#1:2477\n1155#1:2478,10\n1155#1:2559\n1121#1:2349\n1121#1:2350,9\n1121#1:2389\n1138#1:2432\n1138#1:2433,9\n1138#1:2472\n1158#1:2515\n1158#1:2516,9\n1158#1:2555\n1391#1:2635\n1391#1:2636,8\n1391#1:2674\n1754#1:2741\n1754#1:2742,8\n1754#1:2786\n1902#1:2838\n1902#1:2839,9\n1902#1:2885\n1307#1:2572\n1409#1:2675\n1411#1:2676\n1896#1:2836\n1898#1:2837\n1953#1:2892\n1955#1:2893\n2023#1:2940\n2025#1:2941\n2027#1:2942\n1382#1:2628\n1730#1:2689\n1913#1:2881\n1735#1:2709\n1735#1:2710,6\n1735#1:2719\n2096#1:2943\n226#1:2944\n1003#1:2945\n1003#1:2946,2\n1006#1:2948\n1006#1:2949,2\n1732#1:2959\n1732#1:2960,2\n1733#1:2962\n1733#1:2963,2\n1734#1:2965\n1734#1:2966,2\n1745#1:2972\n1662#1:2951\n1691#1:2955\n1748#1:2968\n2079#1:2984\n2079#1:2985,6\n*E\n"})
public final class t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f27467a = 6.2831855f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f27468b = 3.1415927f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f27469c = 1.5707963267948966d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f27470d = 0.10471976f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f27471e = 0.5235988f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f27472f = 2.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f27473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f27474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f27475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f27476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f27477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f27478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f27479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f27480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f27481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.m0 f27482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.m0 f27483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.m0 f27484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f27485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f27486t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f27487u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f27488v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f27489w;

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n230#2,3:2145\n34#2,6:2148\n233#2:2154\n150#2,3:2155\n34#2,6:2158\n153#2:2164\n117#2,2:2165\n34#2,6:2167\n119#2:2173\n117#2,2:2174\n34#2,6:2176\n119#2:2182\n70#2,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n*L\n1985#1:2145,3\n1985#1:2148,6\n1985#1:2154\n1988#1:2155,3\n1988#1:2158,6\n1988#1:2164\n1989#1:2165,2\n1989#1:2167,6\n1989#1:2173\n1990#1:2174,2\n1990#1:2176,6\n1990#1:2182\n1998#1:2183,6\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f27490a;

        a(float f10) {
            this.f27490a = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, List list, androidx.compose.ui.layout.t2 t2Var2, long j10, float f10, float f11, t2.a aVar) {
            if (t2Var != null) {
                t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.t2 t2Var3 = (androidx.compose.ui.layout.t2) list.get(i10);
                int iP = (androidx.compose.ui.unit.c.p(j10) / 2) - (t2Var3.w1() / 2);
                int iO = (androidx.compose.ui.unit.c.o(j10) / 2) - (t2Var3.t1() / 2);
                double d10 = f10;
                double d11 = ((double) (i10 * f11)) - t70.f27469c;
                t2.a.P(aVar, t2Var3, MathKt.K0((Math.cos(d11) * d10) + ((double) iP)), MathKt.K0((Math.sin(d11) * d10) + ((double) iO)), 0.0f, 4, null);
            }
            if (t2Var2 != null) {
                t2.a.P(aVar, t2Var2, androidx.compose.material.o3.a(t2Var2, androidx.compose.ui.unit.c.r(j10), 2), androidx.compose.material.p3.a(t2Var2, androidx.compose.ui.unit.c.q(j10), 2), 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, final long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            androidx.compose.ui.layout.e1 e1Var2;
            final float fO = androidx.compose.ui.unit.c.o(j10) * this.f27490a;
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            ArrayList arrayList = new ArrayList(list.size());
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            int size = list2.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.ui.layout.e1 e1Var3 = list.get(i11);
                androidx.compose.ui.layout.e1 e1Var4 = e1Var3;
                if (androidx.compose.ui.layout.n0.a(e1Var4) != ej.Selector && androidx.compose.ui.layout.n0.a(e1Var4) != ej.InnerCircle) {
                    arrayList.add(e1Var3);
                }
            }
            final ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int iA = 0; iA < size2; iA = androidx.compose.foundation.lazy.layout.h1.a((androidx.compose.ui.layout.e1) arrayList.get(iA), jD, arrayList2, iA, 1)) {
            }
            int size3 = list2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size3) {
                    e1Var = null;
                    break;
                }
                e1Var = list.get(i12);
                if (androidx.compose.ui.layout.n0.a(e1Var) == ej.Selector) {
                    break;
                }
                i12++;
            }
            androidx.compose.ui.layout.e1 e1Var5 = e1Var;
            int size4 = list2.size();
            while (true) {
                if (i10 >= size4) {
                    e1Var2 = null;
                    break;
                }
                e1Var2 = list.get(i10);
                if (androidx.compose.ui.layout.n0.a(e1Var2) == ej.InnerCircle) {
                    break;
                }
                i10++;
            }
            androidx.compose.ui.layout.e1 e1Var6 = e1Var2;
            final float size5 = t70.f27467a / arrayList2.size();
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var5 != null ? e1Var5.Z0(jD) : null;
            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var6 != null ? e1Var6.Z0(jD) : null;
            final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new Function1() { // from class: androidx.compose.material3.s70
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return t70.a.g(t2Var, arrayList2, t2VarZ02, j10, fO, size5, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2186\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2185\n347#4,9:2162\n356#4,3:2182\n4206#5,6:2174\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n*L\n1180#1:2145\n1180#1:2146,10\n1180#1:2186\n1180#1:2156,6\n1180#1:2171,3\n1180#1:2180,2\n1180#1:2185\n1180#1:2162,9\n1180#1:2182,3\n1180#1:2174,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i80 f27491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v50 f27492b;

        b(i80 i80Var, v50 v50Var) {
            this.f27491a = i80Var;
            this.f27492b = v50Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-477913269, i10, -1, "androidx.compose.material3.ClockDisplayNumbers.<anonymous> (TimePicker.kt:1179)");
            }
            i80 i80Var = this.f27491a;
            v50 v50Var = this.f27492b;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.w(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            c0.b3 b3Var = c0.b3.f66760a;
            androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(aVar, b3Var.N(), b3Var.L());
            int iL1 = t70.L1(i80Var);
            h80.f22464b.getClass();
            t70.P0(g0VarY, iL1, i80Var, h80.f22465c, v50Var, h0Var, 3078);
            t70.g0(androidx.compose.foundation.layout.u9.y(aVar, t70.f27477k, b3Var.I()), h0Var, 6);
            t70.P0(androidx.compose.foundation.layout.u9.y(aVar, b3Var.N(), b3Var.L()), i80Var.c(), i80Var, h80.f22466d, v50Var, h0Var, 3078);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n1282#2,6:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n*L\n1611#1:2145,6\n*E\n"})
    static final class c implements Function3<androidx.collection.m0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v50 f27493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.k f27494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27495c;

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v50 f27496a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.collection.m0 f27497b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.k f27498c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f27499d;

            /* JADX INFO: renamed from: androidx.compose.material3.t70$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TimePicker.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n*L\n1617#1:2145\n1625#1:2146,6\n*E\n"})
            static final class C0199a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ androidx.collection.m0 f27500a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.material3.k f27501b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f27502c;

                /* JADX INFO: renamed from: androidx.compose.material3.t70$c$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: TimePicker.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n*L\n1640#1:2145\n1644#1:2146,6\n*E\n"})
                static final class C0200a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ androidx.compose.material3.k f27503a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ boolean f27504b;

                    C0200a(androidx.compose.material3.k kVar, boolean z10) {
                        this.f27503a = kVar;
                        this.f27504b = z10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit h(int i10, androidx.compose.ui.semantics.k0 k0Var) {
                        androidx.compose.ui.semantics.h0.n2(k0Var, 12 + i10);
                        return Unit.f107790a;
                    }

                    @androidx.compose.runtime.q
                    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                    public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
                        if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                            h0Var.E();
                            return;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1385767514, i10, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1639)");
                        }
                        int i11 = t70.f27484r.f6066b;
                        androidx.compose.material3.k kVar = this.f27503a;
                        boolean z10 = this.f27504b;
                        for (final int i12 = 0; i12 < i11; i12++) {
                            int iW = t70.f27484r.w(i12);
                            g0.a aVar = androidx.compose.ui.g0.O;
                            boolean zT = h0Var.T(i12);
                            Object objR0 = h0Var.r0();
                            if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function1() { // from class: androidx.compose.material3.w70
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return t70.c.a.C0199a.C0200a.h(i12, (androidx.compose.ui.semantics.k0) obj);
                                    }
                                };
                                h0Var.h0(objR0);
                            }
                            t70.S(androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), kVar, iW, z10, h0Var, 0);
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                        e(h0Var, num.intValue());
                        return Unit.f107790a;
                    }
                }

                C0199a(androidx.collection.m0 m0Var, androidx.compose.material3.k kVar, boolean z10) {
                    this.f27500a = m0Var;
                    this.f27501b = kVar;
                    this.f27502c = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit h(int i10, androidx.compose.ui.semantics.k0 k0Var) {
                    androidx.compose.ui.semantics.h0.n2(k0Var, i10 + 1.0f);
                    return Unit.f107790a;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
                @androidx.compose.runtime.q
                @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
                    int iW;
                    if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                        h0Var.E();
                        return;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-596940007, i10, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1616)");
                    }
                    h0Var.N(1866272144);
                    androidx.collection.m0 m0Var = this.f27500a;
                    int i11 = m0Var.f6066b;
                    androidx.compose.material3.k kVar = this.f27501b;
                    boolean z10 = this.f27502c;
                    for (final int i12 = 0; i12 < i11; i12++) {
                        if (kVar.h()) {
                            int iE = kVar.e();
                            h80.f22464b.getClass();
                            iW = iE == h80.f22466d ? m0Var.w(i12) : m0Var.w(i12) % 12;
                        }
                        g0.a aVar = androidx.compose.ui.g0.O;
                        boolean zT = h0Var.T(i12);
                        Object objR0 = h0Var.r0();
                        if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function1() { // from class: androidx.compose.material3.v70
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return t70.c.a.C0199a.h(i12, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0Var.h0(objR0);
                        }
                        boolean z11 = z10;
                        t70.S(androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), kVar, iW, z11, h0Var, 0);
                        z10 = z11;
                    }
                    h0Var.J();
                    int iE2 = this.f27501b.e();
                    h80.f22464b.getClass();
                    if (iE2 == h80.f22465c && this.f27501b.h()) {
                        h0Var.N(2020585964);
                        androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, ej.InnerCircle), c0.b3.f66760a.b());
                        androidx.compose.foundation.shape.n nVarK = androidx.compose.foundation.shape.o.k();
                        androidx.compose.ui.graphics.h2.f32494b.getClass();
                        t70.M(androidx.compose.foundation.y.c(g0VarW, androidx.compose.ui.graphics.h2.f32506n, nVarK), t70.f27474h, androidx.compose.runtime.internal.a0.e(-1385767514, true, new C0200a(this.f27501b, this.f27502c), h0Var, 54), h0Var, 432, 0);
                        h0Var.J();
                    } else {
                        h0Var.N(2021505641);
                        h0Var.J();
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                    e(h0Var, num.intValue());
                    return Unit.f107790a;
                }
            }

            a(v50 v50Var, androidx.collection.m0 m0Var, androidx.compose.material3.k kVar, boolean z10) {
                this.f27496a = v50Var;
                this.f27497b = m0Var;
                this.f27498c = kVar;
                this.f27499d = z10;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-99063847, i10, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous> (TimePicker.kt:1613)");
                }
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f27496a.a(false))), androidx.compose.runtime.internal.a0.e(-596940007, true, new C0199a(this.f27497b, this.f27498c, this.f27499d), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        c(v50 v50Var, androidx.compose.material3.k kVar, boolean z10) {
            this.f27493a = v50Var;
            this.f27494b = kVar;
            this.f27495c = z10;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.y1(k0Var);
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.y1(k0Var);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.collection.m0 m0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(747010833, i10, -1, "androidx.compose.material3.ClockFace.<anonymous> (TimePicker.kt:1609)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.ui.g0.O, c0.b3.f66760a.b());
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new u70();
                h0Var.h0(objR0);
            }
            t70.M(androidx.compose.ui.semantics.y.f(g0VarW, false, (Function1) objR0, 1, null), t70.f27473g, androidx.compose.runtime.internal.a0.e(-99063847, true, new a(this.f27493a, m0Var, this.f27494b, this.f27495c), h0Var, 54), h0Var, 432, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.collection.m0 m0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            e(m0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", f = "TimePicker.kt", i = {}, l = {1769}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n*L\n1770#1:2145\n1771#1:2148\n1770#1:2146\n1771#1:2149\n1770#1:2147\n1771#1:2150\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.k f27506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f27507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27508d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<o0.g> f27509e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.unit.r> f27510f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.material3.k kVar, float f10, boolean z10, androidx.compose.runtime.e5<o0.g> e5Var, androidx.compose.runtime.e5<androidx.compose.ui.unit.r> e5Var2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f27506b = kVar;
            this.f27507c = f10;
            this.f27508d = z10;
            this.f27509e = e5Var;
            this.f27510f = e5Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f27506b, this.f27507c, this.f27508d, this.f27509e, this.f27510f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27505a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.material3.k kVar = this.f27506b;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (t70.T(this.f27509e) >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (t70.T(this.f27509e) & 4294967295L));
                float f10 = this.f27507c;
                boolean z10 = this.f27508d;
                long jV = t70.V(this.f27510f);
                androidx.compose.animation.core.m2 m2Var = new androidx.compose.animation.core.m2(0, 1, null);
                this.f27505a = 1;
                if (t70.Q1(kVar, fIntBitsToFloat, fIntBitsToFloat2, f10, z10, jV, m2Var, this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n563#2,2:2145\n34#2,6:2147\n565#2:2153\n230#2,3:2154\n34#2,6:2157\n233#2:2163\n150#2,3:2164\n34#2,6:2167\n153#2:2173\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1\n*L\n1210#1:2145,2\n1210#1:2147,6\n1210#1:2153\n1221#1:2154,3\n1221#1:2157,6\n1221#1:2163\n1222#1:2164,3\n1222#1:2167,6\n1222#1:2173\n*E\n"})
    static final class e implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f27511a = new e();

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(0), 0, 0, 0.0f, 4, null);
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(1), ((androidx.compose.ui.layout.t2) list.get(0)).w1(), 0, 0.0f, 4, null);
            t2.a.P(aVar, t2Var, ((androidx.compose.ui.layout.t2) list.get(0)).w1() - (t2Var.w1() / 2), 0, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int size = list.size();
            int iA = 0;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Spacer")) {
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, h1Var.f8(c0.b3.f66760a.y()), 0, 0, 12, null));
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                        if (!Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "Spacer")) {
                            arrayList.add(e1Var2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    while (iA < size3) {
                        iA = androidx.compose.foundation.lazy.layout.h1.a((androidx.compose.ui.layout.e1) arrayList.get(iA), androidx.compose.ui.unit.c.d(j10, 0, androidx.compose.ui.unit.c.p(j10) / 2, 0, 0, 12, null), arrayList2, iA, 1);
                    }
                    return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.material3.x70
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return t70.e.g(arrayList2, t2VarZ0, (t2.a) obj);
                        }
                    }, 4, null);
                }
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<Boolean> f27513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i80 f27514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27515d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27516e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.ui.node.h2<Boolean> h2Var, i80 i80Var, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f27513b = h2Var;
            this.f27514c = i80Var;
            this.f27515d = e5Var;
            this.f27516e = e5Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f27513b, this.f27514c, this.f27515d, this.f27516e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f27512a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Boolean boolA = this.f27513b.a();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.g(boolA, bool)) {
                this.f27515d.setValue(t70.y0(this.f27514c));
                this.f27516e.setValue(t70.G0(this.f27514c));
            }
            this.f27513b.b(bool);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeInputImpl$2$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2222\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2221\n347#4,9:2162\n356#4:2182\n357#4,2:2219\n4206#5,6:2174\n1282#6,6:2183\n1282#6,6:2189\n1282#6,6:2195\n1282#6,6:2201\n1282#6,6:2207\n1282#6,6:2213\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeInputImpl$2$1\n*L\n1033#1:2145\n1033#1:2146,10\n1033#1:2222\n1033#1:2156,6\n1033#1:2171,3\n1033#1:2180,2\n1033#1:2221\n1033#1:2162,9\n1033#1:2182\n1033#1:2219,2\n1033#1:2174,6\n1036#1:2183,6\n1050#1:2189,6\n1071#1:2195,6\n1080#1:2201,6\n1092#1:2207,6\n1113#1:2213,6\n*E\n"})
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i80 f27518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<Boolean> f27519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v50 f27520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27521e;

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function1<androidx.compose.ui.input.key.c, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i80 f27522a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27523b;

            a(i80 i80Var, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
                this.f27522a = i80Var;
                this.f27523b = e5Var;
            }

            public final Boolean d(KeyEvent keyEvent) {
                int unicodeChar = keyEvent.getUnicodeChar();
                if (48 <= unicodeChar && unicodeChar < 58 && androidx.compose.ui.text.t4.n(t70.j1(this.f27523b).l()) == 2 && this.f27523b.getValue().m().length() == 2) {
                    i80 i80Var = this.f27522a;
                    h80.f22464b.getClass();
                    i80Var.d(h80.f22466d);
                }
                return Boolean.FALSE;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
                d(cVar.h());
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function1<androidx.compose.ui.input.key.c, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i80 f27524a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f27525b;

            b(i80 i80Var, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
                this.f27524a = i80Var;
                this.f27525b = e5Var;
            }

            public final Boolean d(KeyEvent keyEvent) {
                boolean z10 = keyEvent.getUnicodeChar() == 0 && androidx.compose.ui.text.t4.n(t70.l1(this.f27525b).l()) == 0;
                if (z10) {
                    i80 i80Var = this.f27524a;
                    h80.f22464b.getClass();
                    i80Var.d(h80.f22465c);
                }
                return Boolean.valueOf(z10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
                return d(cVar.h());
            }
        }

        g(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, i80 i80Var, androidx.compose.ui.node.h2<Boolean> h2Var, v50 v50Var, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var2) {
            this.f27517a = e5Var;
            this.f27518b = i80Var;
            this.f27519c = h2Var;
            this.f27520d = v50Var;
            this.f27521e = e5Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit A(i80 i80Var, androidx.compose.ui.node.h2 h2Var, final androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            h80.f22464b.getClass();
            t70.T1(h80.f22466d, i80Var, y0Var, t70.l1(e5Var), 59, h2Var, new Function1() { // from class: androidx.compose.material3.z70
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    t70.m1(e5Var, (androidx.compose.ui.text.input.y0) obj);
                    return Unit.f107790a;
                }
            });
            return Unit.f107790a;
        }

        private static final Unit B(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            t70.m1(e5Var, y0Var);
            return Unit.f107790a;
        }

        public static Unit d(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            t70.m1(e5Var, y0Var);
            return Unit.f107790a;
        }

        public static Unit l(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            t70.k1(e5Var, y0Var);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(i80 i80Var, androidx.compose.foundation.text.j5 j5Var) {
            h80.f22464b.getClass();
            i80Var.d(h80.f22466d);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(i80 i80Var, androidx.compose.ui.node.h2 h2Var, final androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            h80.f22464b.getClass();
            t70.T1(h80.f22465c, i80Var, y0Var, t70.j1(e5Var), i80Var.h() ? 23 : 12, h2Var, new Function1() { // from class: androidx.compose.material3.y70
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    t70.k1(e5Var, (androidx.compose.ui.text.input.y0) obj);
                    return Unit.f107790a;
                }
            });
            return Unit.f107790a;
        }

        private static final Unit w(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
            t70.k1(e5Var, y0Var);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(i80 i80Var, androidx.compose.foundation.text.j5 j5Var) {
            h80.f22464b.getClass();
            i80Var.d(h80.f22466d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            n(h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void n(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1306700887, i10, -1, "androidx.compose.material3.TimeInputImpl.<anonymous>.<anonymous> (TimePicker.kt:1032)");
            }
            final androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var = this.f27517a;
            final i80 i80Var = this.f27518b;
            final androidx.compose.ui.node.h2<Boolean> h2Var = this.f27519c;
            v50 v50Var = this.f27520d;
            final androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var2 = this.f27521e;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.w(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            boolean zM = h0Var.M(e5Var) | h0Var.t0(i80Var);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(i80Var, e5Var);
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.input.key.g.a(aVar, (Function1) objR0);
            androidx.compose.ui.text.input.y0 y0VarJ1 = t70.j1(e5Var);
            boolean zT0 = h0Var.t0(i80Var) | h0Var.M(e5Var) | h0Var.t0(h2Var);
            Object objR02 = h0Var.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.a80
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.g.q(i80Var, h2Var, e5Var, (androidx.compose.ui.text.input.y0) obj);
                    }
                };
                h0Var.h0(objR02);
            }
            Function1 function1 = (Function1) objR02;
            h80.f22464b.getClass();
            int i11 = h80.f22465c;
            androidx.compose.ui.text.input.t.f36758b.getClass();
            int i12 = androidx.compose.ui.text.input.t.f36766j;
            androidx.compose.ui.text.input.b0.f36631b.getClass();
            androidx.compose.foundation.text.m5 m5Var = new androidx.compose.foundation.text.m5(0, (Boolean) null, androidx.compose.ui.text.input.b0.f36635f, i12, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117645b2, (DefaultConstructorMarker) null);
            boolean zT02 = h0Var.t0(i80Var);
            Object objR03 = h0Var.r0();
            if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.b80
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.g.z(i80Var, (androidx.compose.foundation.text.j5) obj);
                    }
                };
                h0Var.h0(objR03);
            }
            t70.J0(g0VarA, y0VarJ1, function1, i80Var, i11, m5Var, new androidx.compose.foundation.text.k5(null, null, (Function1) objR03, null, null, null, 59, null), v50Var, h0Var, 24576, 0);
            t70.g0(androidx.compose.foundation.layout.u9.y(aVar, t70.f27477k, c0.a3.f66670a.g()), h0Var, 6);
            boolean zM2 = h0Var.M(e5Var2) | h0Var.t0(i80Var);
            Object objR04 = h0Var.r0();
            if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new b(i80Var, e5Var2);
                h0Var.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.input.key.g.b(aVar, (Function1) objR04);
            androidx.compose.ui.text.input.y0 value = e5Var2.getValue();
            boolean zT03 = h0Var.t0(i80Var) | h0Var.M(e5Var2) | h0Var.t0(h2Var);
            Object objR05 = h0Var.r0();
            if (zT03 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                objR05 = new Function1() { // from class: androidx.compose.material3.c80
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.g.A(i80Var, h2Var, e5Var2, (androidx.compose.ui.text.input.y0) obj);
                    }
                };
                h0Var.h0(objR05);
            }
            Function1 function12 = (Function1) objR05;
            int i13 = h80.f22466d;
            androidx.compose.foundation.text.m5 m5Var2 = new androidx.compose.foundation.text.m5(0, (Boolean) null, androidx.compose.ui.text.input.b0.f36635f, androidx.compose.ui.text.input.t.f36767k, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117645b2, (DefaultConstructorMarker) null);
            boolean zT04 = h0Var.t0(i80Var);
            Object objR06 = h0Var.r0();
            if (zT04 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                objR06 = new Function1() { // from class: androidx.compose.material3.d80
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.g.o(i80Var, (androidx.compose.foundation.text.j5) obj);
                    }
                };
                h0Var.h0(objR06);
            }
            t70.J0(g0VarB, value, function12, i80Var, i13, m5Var2, new androidx.compose.foundation.text.k5(null, null, (Function1) objR06, null, null, null, 59, null), v50Var, h0Var, 24576, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimePicker$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<Boolean> f27527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.k f27528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i80 f27529d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(androidx.compose.ui.node.h2<Boolean> h2Var, androidx.compose.material3.k kVar, i80 i80Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f27527b = h2Var;
            this.f27528c = kVar;
            this.f27529d = i80Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f27527b, this.f27528c, this.f27529d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f27526a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Boolean boolA = this.f27527b.a();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.g(boolA, bool)) {
                this.f27528c.f(this.f27529d.b());
                this.f27528c.g(this.f27529d.c());
            }
            this.f27527b.b(bool);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2144:1\n113#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n*L\n1934#1:2145\n*E\n"})
    static final class i implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.y0 f27530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j40 f27532c;

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f27533a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j40 f27534b;

            a(androidx.compose.foundation.interaction.j jVar, j40 j40Var) {
                this.f27533a = jVar;
                this.f27534b = j40Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(769667466, i10, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1935)");
                }
                nq.f25238a.d(true, false, this.f27533a, null, this.f27534b, dx.i(c0.a3.f66670a.x(), h0Var, 6), 0.0f, 0.0f, h0Var, 100663734, 200);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        i(androidx.compose.ui.text.input.y0 y0Var, androidx.compose.foundation.interaction.j jVar, j40 j40Var) {
            this.f27530a = y0Var;
            this.f27531b = jVar;
            this.f27532c = j40Var;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1007938103, i11, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1925)");
            }
            nq nqVar = nq.f25238a;
            String strM = this.f27530a.m();
            androidx.compose.ui.text.input.j1 j1VarC = androidx.compose.ui.text.input.j1.f36709a.c();
            androidx.compose.foundation.layout.g8 g8VarF = androidx.compose.foundation.layout.d8.f(0);
            androidx.compose.foundation.interaction.j jVar = this.f27531b;
            j40 j40Var = this.f27532c;
            nqVar.h(strM, function2, true, true, j1VarC, jVar, false, null, null, null, null, null, null, null, j40Var, g8VarF, androidx.compose.runtime.internal.a0.e(769667466, true, new a(jVar, j40Var), h0Var, 54), h0Var, ((i11 << 3) & org.objectweb.asm.w.Y1) | 224640, 14352384, 16320);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(function2, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i80 f27536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f27537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f27538d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(i80 i80Var, int i10, androidx.compose.ui.focus.k0 k0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f27536b = i80Var;
            this.f27537c = i10;
            this.f27538d = k0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f27536b, this.f27537c, this.f27538d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f27535a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f27536b.e() == this.f27537c) {
                androidx.compose.ui.focus.k0.j(this.f27538d, 0, 1, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n70#2:2145\n66#2,10:2146\n77#2:2192\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2191\n347#4,9:2162\n356#4:2182\n357#4,2:2189\n4206#5,6:2174\n1282#6,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n*L\n1439#1:2145\n1439#1:2146,10\n1439#1:2192\n1439#1:2156,6\n1439#1:2171,3\n1439#1:2180,2\n1439#1:2191\n1439#1:2162,9\n1439#1:2182\n1439#1:2189,2\n1439#1:2174,6\n1441#1:2183,6\n*E\n"})
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i80 f27540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f27541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f27542d;

        k(int i10, i80 i80Var, int i11, long j10) {
            this.f27539a = i10;
            this.f27540b = i80Var;
            this.f27541c = i11;
            this.f27542d = j10;
        }

        public static Unit d(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.D1(k0Var, str);
            return Unit.f107790a;
        }

        private static final Unit h(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.D1(k0Var, str);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1477282471, i10, -1, "androidx.compose.material3.TimeSelector.<anonymous> (TimePicker.kt:1431)");
            }
            final String strP1 = t70.P1(this.f27539a, this.f27540b.h(), this.f27541c, h0Var, 0);
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            int i11 = this.f27541c;
            long j10 = this.f27542d;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            boolean zM = h0Var.M(strP1);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.e80
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.h0.D1((androidx.compose.ui.semantics.k0) obj, strP1);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            q50.t(d4.c(i11, 2, 0, false, null, 14, null), androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), j10, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262136);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n563#2,2:2145\n34#2,6:2147\n565#2:2153\n230#2,3:2154\n34#2,6:2157\n233#2:2163\n150#2,3:2164\n34#2,6:2167\n153#2:2173\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n*L\n1256#1:2145,2\n1256#1:2147,6\n1256#1:2153\n1267#1:2154,3\n1267#1:2157,6\n1267#1:2163\n1268#1:2164,3\n1268#1:2167,6\n1268#1:2173\n*E\n"})
    static final class l implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f27543a = new l();

        l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(0), 0, 0, 0.0f, 4, null);
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(1), 0, ((androidx.compose.ui.layout.t2) list.get(0)).t1(), 0.0f, 4, null);
            t2.a.P(aVar, t2Var, 0, ((androidx.compose.ui.layout.t2) list.get(0)).t1() - (t2Var.t1() / 2), 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int size = list.size();
            int iA = 0;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Spacer")) {
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, h1Var.f8(c0.b3.f66760a.y()), 3, null));
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                        if (!Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "Spacer")) {
                            arrayList.add(e1Var2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    while (iA < size3) {
                        iA = androidx.compose.foundation.lazy.layout.h1.a((androidx.compose.ui.layout.e1) arrayList.get(iA), androidx.compose.ui.unit.c.d(j10, 0, 0, 0, androidx.compose.ui.unit.c.o(j10) / 2, 3, null), arrayList2, iA, 1);
                    }
                    return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.material3.f80
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return t70.l.g(arrayList2, t2VarZ0, (t2.a) obj);
                        }
                    }, 4, null);
                }
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt", f = "TimePicker.kt", i = {0, 0, 1, 1}, l = {920, 923}, m = "onTap-uYHVD98", n = {"$this$onTap_u2duYHVD98", "autoSwitchToMinute", "$this$onTap_u2duYHVD98", "autoSwitchToMinute"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
    static final class m extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f27545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f27546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27547d;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f27546c = obj;
            this.f27547d |= Integer.MIN_VALUE;
            return t70.Q1(null, 0.0f, 0.0f, 0.0f, false, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n*L\n1#1,110:1\n2097#2,3:111\n*E\n"})
    public static final class n extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27548b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z10) {
            super(1);
            this.f27548b = z10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("visible");
            n2Var.b().c("visible", Boolean.valueOf(this.f27548b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    static {
        c0.b3 b3Var = c0.b3.f66760a;
        f27473g = 101 / b3Var.b();
        f27474h = 69 / b3Var.b();
        f27475i = 36;
        float f10 = 24;
        f27476j = f10;
        f27477k = f10;
        f27478l = 7;
        f27479m = f10;
        f27480n = 74;
        f27481o = 48;
        f27482p = androidx.collection.n0.h(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
        androidx.collection.m0 m0VarH = androidx.collection.n0.h(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f27483q = m0VarH;
        androidx.collection.y1 y1Var = new androidx.collection.y1(m0VarH.f6066b, null);
        int[] iArr = m0VarH.f6065a;
        int i10 = m0VarH.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            y1Var.b0((iArr[i11] % 12) + 12);
        }
        f27484r = y1Var;
        f27485s = 12;
        f27486t = androidx.media3.exoplayer.i5.R0;
        f27487u = 330;
        f27488v = 238;
        f27489w = 200;
    }

    private static final androidx.compose.ui.text.input.y0 A0(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
        return e5Var.getValue();
    }

    private static final void B0(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.e5 C0(i80 i80Var) {
        return androidx.compose.runtime.y8.g(G0(i80Var), null, 2, null);
    }

    private static final androidx.compose.ui.text.input.y0 D0(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
        return e5Var.getValue();
    }

    public static /* synthetic */ boolean E(kotlinx.coroutines.r0 r0Var, androidx.compose.material3.k kVar, float f10, boolean z10, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2) {
        d0(r0Var, kVar, f10, z10, e5Var, e5Var2);
        return true;
    }

    private static final void E0(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float E1(float f10, float f11) {
        float fAtan2 = ((float) Math.atan2(f10, f11)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + f27467a : fAtan2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(androidx.compose.ui.g0 g0Var, v50 v50Var, i80 i80Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        x0(g0Var, v50Var, i80Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final float F1(float f10, float f11, int i10, int i11) {
        return (float) Math.hypot(i10 - f10, i11 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.y0 G0(i80 i80Var) {
        return new androidx.compose.ui.text.input.y0(d4.c(i80Var.c(), 2, 0, false, null, 14, null), 0L, (androidx.compose.ui.text.t4) null, 6, (DefaultConstructorMarker) null);
    }

    private static final androidx.compose.ui.g0 G1(androidx.compose.ui.g0 g0Var, final androidx.compose.material3.k kVar, final v50 v50Var) {
        return androidx.compose.ui.draw.q.d(g0Var, new Function1() { // from class: androidx.compose.material3.v60
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t70.H1(kVar, v50Var, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0128  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H0(@qd.l final i80 i80Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m v50 v50Var, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        v50 v50Var2;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final v50 v50Var3;
        final int i15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        v50 v50VarA;
        int i16;
        v50 v50Var4;
        int iD;
        Object objR0;
        h0.a aVar;
        androidx.compose.ui.node.h2 h2Var;
        boolean z10;
        Object objR02;
        androidx.compose.material3.k kVar;
        boolean zT0;
        Object objR03;
        v50 v50Var5;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-619286452);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = ((i11 & 8) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 == 0) {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    v50Var2 = v50Var;
                    int i18 = h0VarA0.M(v50Var2) ? 256 : 128;
                    i13 |= i18;
                } else {
                    v50Var2 = v50Var;
                }
                i13 |= i18;
            } else {
                v50Var2 = v50Var;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    i14 = i10;
                    int i19 = h0VarA0.T(i14) ? 2048 : 1024;
                    i13 |= i19;
                } else {
                    i14 = i10;
                }
                i13 |= i19;
            } else {
                i14 = i10;
            }
            if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                v50Var3 = v50Var2;
                i15 = i14;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 4) != 0) {
                        v50VarA = w50.f28388a.a(h0VarA0, 6);
                        i13 &= -897;
                    } else {
                        v50VarA = v50Var2;
                    }
                    if ((i12 & 8) != 0) {
                        i16 = i13 & (-7169);
                        v50Var4 = v50VarA;
                        iD = w50.f28388a.d(h0VarA0, 6);
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-619286452, i16, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
                        }
                        androidx.compose.runtime.d9<Boolean> d9VarN = androidx.compose.material3.internal.h.n(false, false, false, h0VarA0, 0, 7);
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new androidx.compose.ui.node.h2();
                            h0VarA0.h0(objR0);
                        }
                        h2Var = (androidx.compose.ui.node.h2) objR0;
                        int i20 = i16 & 14;
                        z10 = i20 != 4 || ((i16 & 8) != 0 && h0VarA0.M(i80Var));
                        objR02 = h0VarA0.r0();
                        if (!z10 || objR02 == aVar.a()) {
                            objR02 = new androidx.compose.material3.k(i80Var, h2Var);
                            h0VarA0.h0(objR02);
                        }
                        kVar = (androidx.compose.material3.k) objR02;
                        Integer numValueOf = Integer.valueOf(i80Var.b());
                        Integer numValueOf2 = Integer.valueOf(i80Var.c());
                        zT0 = h0VarA0.t0(h2Var) | h0VarA0.t0(kVar) | (i20 != 4 || ((i16 & 8) != 0 && h0VarA0.t0(i80Var)));
                        objR03 = h0VarA0.r0();
                        if (!zT0 || objR03 == aVar.a()) {
                            objR03 = new h(h2Var, kVar, i80Var, null);
                            h0VarA0.h0(objR03);
                        }
                        androidx.compose.runtime.y1.h(numValueOf, numValueOf2, (Function2) objR03, h0VarA0, 0);
                        g80.f22188b.getClass();
                        if (iD == g80.f22190d) {
                            v50Var5 = v50Var4;
                            g0Var5 = g0Var4;
                            h0VarA0.N(2017750673);
                            n0(kVar, g0Var5, v50Var5, !N0(d9VarN), h0VarA0, i16 & 1008, 0);
                            h0Var2 = h0VarA0;
                            h0Var2.J();
                        } else {
                            h0VarA0.N(2017551219);
                            v50Var5 = v50Var4;
                            g0Var5 = g0Var4;
                            a1(kVar, g0Var5, v50Var5, !N0(d9VarN), h0VarA0, i16 & 1008, 0);
                            h0Var2 = h0VarA0;
                            h0Var2.J();
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var5;
                        v50Var3 = v50Var5;
                        i15 = iD;
                    } else {
                        i16 = i13;
                        v50Var4 = v50VarA;
                    }
                } else {
                    h0VarA0.E();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    i16 = i13;
                    g0Var4 = g0Var2;
                    v50Var4 = v50Var2;
                }
                iD = i14;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                androidx.compose.runtime.d9<Boolean> d9VarN2 = androidx.compose.material3.internal.h.n(false, false, false, h0VarA0, 0, 7);
                objR0 = h0VarA0.r0();
                aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                }
                h2Var = (androidx.compose.ui.node.h2) objR0;
                int i202 = i16 & 14;
                if (i202 != 4) {
                    objR02 = h0VarA0.r0();
                    if (!z10) {
                        objR02 = new androidx.compose.material3.k(i80Var, h2Var);
                        h0VarA0.h0(objR02);
                        kVar = (androidx.compose.material3.k) objR02;
                        Integer numValueOf3 = Integer.valueOf(i80Var.b());
                        Integer numValueOf22 = Integer.valueOf(i80Var.c());
                        if (i202 != 4) {
                            zT0 = h0VarA0.t0(h2Var) | h0VarA0.t0(kVar) | (i202 != 4 || ((i16 & 8) != 0 && h0VarA0.t0(i80Var)));
                            objR03 = h0VarA0.r0();
                            if (!zT0) {
                                objR03 = new h(h2Var, kVar, i80Var, null);
                                h0VarA0.h0(objR03);
                                androidx.compose.runtime.y1.h(numValueOf3, numValueOf22, (Function2) objR03, h0VarA0, 0);
                                g80.f22188b.getClass();
                                if (iD == g80.f22190d) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                g0Var3 = g0Var5;
                                v50Var3 = v50Var5;
                                i15 = iD;
                            }
                        }
                    }
                }
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o60
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return t70.O0(i80Var, g0Var3, v50Var3, i15, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 48;
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H1(androidx.compose.material3.k kVar, v50 v50Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(cVar.va(androidx.compose.ui.unit.k.j(M1(kVar))))) << 32) | (((long) Float.floatToRawIntBits(cVar.va(androidx.compose.ui.unit.k.l(M1(kVar))))) & 4294967295L);
        c0.b3 b3Var = c0.b3.f66760a;
        float fVa = ((cVar.va(b3Var.j()) / 2.0f) * cVar.f8(kVar.v())) / cVar.f8(b3Var.b());
        long jM = v50Var.m();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32495c;
        n1.a aVar = androidx.compose.ui.graphics.n1.f32781b;
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.X5(cVar, j10, fVa, jFloatToRawIntBits, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 56, null);
        cVar.d6();
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.X5(cVar, jM, fVa, jFloatToRawIntBits, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32793n, 56, null);
        float fVa2 = cVar.va(b3Var.l());
        float fCos = ((float) Math.cos(kVar.u())) * fVa;
        long jV = o0.g.v(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(((float) Math.sin(kVar.u())) * fVa)) & 4294967295L) | (Float.floatToRawIntBits(fCos) << 32));
        long jB = o0.o.b(cVar.e());
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.Y2(cVar, jM, jB, jV, fVa2, 0, null, 0.0f, null, androidx.compose.ui.graphics.n1.f32785f, androidx.media3.extractor.ts.c0.A, null);
        androidx.compose.ui.graphics.drawscope.f.X5(cVar, jM, cVar.va(b3Var.g()) / 2, o0.o.b(cVar.e()), 0.0f, null, null, 0, 120, null);
        long jA = v50Var.a(true);
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.X5(cVar, jA, fVa, jFloatToRawIntBits, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32786g, 56, null);
        return Unit.f107790a;
    }

    @qd.l
    @af
    public static final i80 I0(int i10, int i11, boolean z10) {
        return new l80(i10, i11, z10);
    }

    public static final float I1() {
        return f27489w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:183:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fe  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J0(final androidx.compose.ui.g0 g0Var, final androidx.compose.ui.text.input.y0 y0Var, final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, i80 i80Var, int i10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, final v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        androidx.compose.foundation.text.k5 k5Var2;
        int i16;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.k5 k5Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.k5 k5VarA;
        androidx.compose.foundation.interaction.j jVar;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        Object objR0;
        i80 i80Var2 = i80Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1299172990);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(y0Var) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function1) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else if ((i11 & 3072) == 0) {
                i13 |= (i11 & 4096) == 0 ? h0VarA0.M(i80Var2) : h0VarA0.t0(i80Var2) ? 2048 : 1024;
            }
            if ((i12 & 16) == 0) {
                i13 |= 24576;
            } else if ((i11 & 24576) == 0) {
                i13 |= h0VarA0.T(i10) ? 16384 : 8192;
            }
            i14 = i12 & 32;
            if (i14 != 0) {
                if ((196608 & i11) == 0) {
                    i13 |= h0VarA0.M(m5Var) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                    k5Var2 = k5Var;
                } else {
                    k5Var2 = k5Var;
                    if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.M(k5Var2) ? 1048576 : 524288;
                    }
                }
                if ((i12 & 128) != 0) {
                    i13 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    i13 |= h0VarA0.M(v50Var) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((4793491 & i13) != 4793490, i13 & 1)) {
                    if (i14 != 0) {
                        androidx.compose.foundation.text.m5.f14781h.getClass();
                        m5VarA = androidx.compose.foundation.text.m5.a();
                    } else {
                        m5VarA = m5Var;
                    }
                    if (i15 != 0) {
                        androidx.compose.foundation.text.k5.f14699g.getClass();
                        k5VarA = androidx.compose.foundation.text.k5.a();
                    } else {
                        k5VarA = k5Var2;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1299172990, i13, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1866)");
                    }
                    Object objR02 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR02 == aVar.a()) {
                        objR02 = androidx.compose.foundation.interaction.i.a();
                        h0VarA0.h0(objR02);
                    }
                    androidx.compose.foundation.interaction.j jVar2 = (androidx.compose.foundation.interaction.j) objR02;
                    Object objR03 = h0VarA0.r0();
                    if (objR03 == aVar.a()) {
                        objR03 = new androidx.compose.ui.focus.k0();
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR03;
                    androidx.compose.foundation.text.m5 m5Var3 = m5VarA;
                    j40 j40VarK = nq.f25238a.k(v50Var.u(true), 0L, 0L, 0L, v50Var.t(true), v50Var.t(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 0, 0, 3072, 2147483598, org.apache.tools.zip.d.f116354h2);
                    boolean z12 = i10 == i80Var2.e();
                    t.n nVarY = androidx.compose.foundation.layout.t.f10416a.y();
                    e.a aVar2 = androidx.compose.ui.e.f31990a;
                    androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar2.u(), h0VarA0, 0);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
                    g.a aVar3 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
                    if (z12) {
                        jVar = jVar2;
                        i17 = i10;
                        h0Var2 = h0VarA0;
                        i18 = 57344;
                        i19 = i13;
                        h0Var2.N(2023879982);
                        h0Var2.J();
                    } else {
                        h0VarA0.N(2023424468);
                        g0.a aVar4 = androidx.compose.ui.g0.O;
                        c0.a3 a3Var = c0.a3.f66670a;
                        androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(aVar4, a3Var.y(), a3Var.w());
                        h80.f22464b.getClass();
                        int i20 = i13 >> 3;
                        i18 = 57344;
                        int i21 = (i20 & 896) | 6 | (i20 & 7168) | ((i13 >> 9) & 57344);
                        i19 = i13;
                        h0Var2 = h0VarA0;
                        jVar = jVar2;
                        P0(g0VarY, i10 == h80.f22465c ? L1(i80Var2) : i80Var2.c(), i80Var2, i10, v50Var, h0Var2, i21);
                        i17 = i10;
                        h0Var2.J();
                    }
                    h80.f22464b.getClass();
                    final String strB = androidx.compose.material3.internal.m3.b(i17 == h80.f22466d ? qs.b.f26526f0 : qs.b.f26518b0, h0Var2, 0);
                    g0.a aVar5 = androidx.compose.ui.g0.O;
                    androidx.compose.ui.g0 g0VarU1 = U1(aVar5, z12);
                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                    int iJ2 = androidx.compose.runtime.a0.j(h0Var2, 0);
                    androidx.compose.runtime.z0 z0VarU2 = h0Var2.u();
                    androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var2, g0VarU1);
                    Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                    if (h0Var2.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0Var2.A();
                    if (h0Var2.Y()) {
                        h0Var2.z0(function0B2);
                    } else {
                        h0Var2.v();
                    }
                    Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var2, f1VarK, h0Var2, z0VarU2);
                    if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ2))) {
                        androidx.compose.material.o.a(iJ2, h0Var2, iJ2, function2A2);
                    }
                    androidx.compose.runtime.q9.o(h0Var2, g0VarN2, aVar3.g());
                    androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(aVar5, k0Var);
                    c0.a3 a3Var2 = c0.a3.f66670a;
                    androidx.compose.ui.g0 g0VarY2 = androidx.compose.foundation.layout.u9.y(g0VarA, a3Var2.y(), a3Var2.w());
                    boolean zM = h0Var2.M(strB);
                    Object objR04 = h0Var2.r0();
                    if (zM || objR04 == aVar.a()) {
                        objR04 = new Function1() { // from class: androidx.compose.material3.n70
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return t70.c(strB, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0Var2.h0(objR04);
                    }
                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarY2, false, (Function1) objR04, 1, null);
                    androidx.compose.ui.text.v4 v4Var = (androidx.compose.ui.text.v4) h0Var2.f0(q50.I());
                    x1.a aVar6 = androidx.compose.ui.graphics.x1.f33459c;
                    Float fValueOf = Float.valueOf(0.0f);
                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                    Pair pair = new Pair(fValueOf, androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.f32506n));
                    Pair pair2 = new Pair(Float.valueOf(0.1f), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.f32506n));
                    Float fValueOf2 = Float.valueOf(0.1f);
                    qj qjVar = qj.f26453a;
                    int i22 = i19 >> 3;
                    int i23 = i19 << 3;
                    int i24 = i19;
                    androidx.compose.runtime.h0 h0Var3 = h0Var2;
                    androidx.compose.foundation.text.k5 k5Var4 = k5VarA;
                    androidx.compose.foundation.text.b1.E(y0Var, function1, g0VarF, true, false, v4Var, m5Var3, k5Var4, true, 0, 0, null, null, jVar, x1.a.u(aVar6, new Pair[]{pair, pair2, new Pair(fValueOf2, androidx.compose.ui.graphics.h2.n(qjVar.a(h0Var2, 6).D0())), new Pair(Float.valueOf(0.9f), androidx.compose.ui.graphics.h2.n(qjVar.a(h0Var2, 6).D0())), new Pair(Float.valueOf(0.9f), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.f32506n)), new Pair(Float.valueOf(1.0f), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.f32506n))}, 0.0f, 0.0f, 0, 14, null), androidx.compose.runtime.internal.a0.e(1007938103, true, new i(y0Var, jVar, j40VarK), h0Var2, 54), h0Var3, (i22 & org.objectweb.asm.w.Y1) | (i22 & 14) | 100666368 | (3670016 & i23) | (i23 & 29360128), 199680, 7696);
                    h0Var3.y();
                    androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(aVar5, 0.0f, f27478l, 1, null);
                    Object objR05 = h0Var3.r0();
                    if (objR05 == aVar.a()) {
                        objR05 = new o70();
                        h0Var3.h0(objR05);
                    }
                    i16 = i10;
                    q50.t(androidx.compose.material3.internal.m3.b(i10 == h80.f22465c ? qs.b.X : qs.b.f26520c0, h0Var3, 0), androidx.compose.ui.semantics.y.c(g0VarM, (Function1) objR05), r6.r(a3Var2.I(), h0Var3, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ma0.e(a3Var2.J(), h0Var3, 6), h0Var3, 0, 0, 131064);
                    h0VarA0 = h0Var3;
                    h0VarA0.y();
                    h80 h80VarC = h80.c(i80Var.e());
                    if ((i24 & 7168) != 2048) {
                        if ((i24 & 4096) != 0) {
                            i80Var2 = i80Var;
                            if (h0VarA0.t0(i80Var2)) {
                            }
                            z11 = z10 | ((i24 & i18) == 16384);
                            objR0 = h0VarA0.r0();
                            if (z11 || objR0 == aVar.a()) {
                                objR0 = new j(i80Var2, i16, k0Var, null);
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.runtime.y1.i(h80VarC, (Function2) objR0, h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            m5Var2 = m5Var3;
                            k5Var3 = k5Var4;
                        } else {
                            i80Var2 = i80Var;
                        }
                        z10 = false;
                        z11 = z10 | ((i24 & i18) == 16384);
                        objR0 = h0VarA0.r0();
                        if (z11) {
                            objR0 = new j(i80Var2, i16, k0Var, null);
                            h0VarA0.h0(objR0);
                            androidx.compose.runtime.y1.i(h80VarC, (Function2) objR0, h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            m5Var2 = m5Var3;
                            k5Var3 = k5Var4;
                        }
                    } else {
                        i80Var2 = i80Var;
                    }
                    z10 = true;
                    z11 = z10 | ((i24 & i18) == 16384);
                    objR0 = h0VarA0.r0();
                    if (z11) {
                    }
                } else {
                    i16 = i10;
                    h0VarA0.E();
                    m5Var2 = m5Var;
                    k5Var3 = k5Var2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final i80 i80Var3 = i80Var2;
                    final int i25 = i16;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p70
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return t70.M0(g0Var, y0Var, function1, i80Var3, i25, m5Var2, k5Var3, v50Var, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= n.c.f61245m;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            if ((i12 & 128) != 0) {
            }
            if (h0VarA0.r((4793491 & i13) != 4793490, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 8) == 0) {
        }
        if ((i12 & 16) == 0) {
        }
        i14 = i12 & 32;
        if (i14 != 0) {
        }
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        if ((i12 & 128) != 0) {
        }
        if (h0VarA0.r((4793491 & i13) != 4793490, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    @JvmName(name = "getDefaultTimePickerLayoutType")
    public static final int J1(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(435687004, i10, -1, "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.kt:2051)");
        }
        int iA = m80.a(h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return iA;
    }

    private static final Unit K0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    public static /* synthetic */ void K1() {
    }

    public static Unit L(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    private static final Unit L0(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static final int L1(@qd.l i80 i80Var) {
        if (i80Var.h()) {
            return i80Var.b() % 24;
        }
        if (i80Var.b() % 12 == 0) {
            return 12;
        }
        return N1(i80Var) ? i80Var.b() - 12 : i80Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void M(androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1041042571);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1041042571, i12, -1, "androidx.compose.material3.CircularLayout (TimePicker.kt:1978)");
            }
            boolean z10 = (i12 & org.objectweb.asm.w.Y1) == 32;
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(f10);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int i14 = ((i12 >> 6) & 14) | ((i12 << 3) & org.objectweb.asm.w.Y1);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            int i15 = ((i14 << 6) & 896) | 6;
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a((i15 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.N(g0Var2, f10, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.input.y0 y0Var, Function1 function1, i80 i80Var, int i10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, v50 v50Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        J0(g0Var, y0Var, function1, i80Var, i10, m5Var, k5Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long M1(@qd.l androidx.compose.material3.k kVar) {
        float fV;
        float f10;
        float fV2 = kVar.v();
        c0.b3 b3Var = c0.b3.f66760a;
        float fJ = (b3Var.j() / 2.0f) * (fV2 / b3Var.b());
        if (kVar.h() && N1(kVar)) {
            int iE = kVar.e();
            h80.f22464b.getClass();
            if (iE == h80.f22465c) {
                fV = kVar.v();
                f10 = f27474h;
            }
        } else {
            fV = kVar.v();
            f10 = f27473g;
        }
        float fU = ((androidx.compose.ui.unit.i) RangesKt.w(androidx.compose.ui.unit.i.d((fV * f10) - fJ), androidx.compose.ui.unit.i.d(0))).u() + fJ;
        float f11 = 2;
        return (((long) Float.floatToRawIntBits((kVar.v() / f11) + (((float) Math.cos(kVar.u())) * fU))) << 32) | (((long) Float.floatToRawIntBits((kVar.v() / f11) + (fU * ((float) Math.sin(kVar.u()))))) & 4294967295L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(androidx.compose.ui.g0 g0Var, float f10, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        M(g0Var, f10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final boolean N0(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    public static final boolean N1(@qd.l i80 i80Var) {
        return i80Var.b() >= 12;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void O(final i80 i80Var, final v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-934561141);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-934561141, i11, -1, "androidx.compose.material3.ClockDisplayNumbers (TimePicker.kt:1173)");
            }
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{q50.I().e(ma0.e(c0.b3.f66760a.O(), h0VarA0, 6)), androidx.compose.ui.platform.o1.u().e(androidx.compose.ui.unit.x.Ltr)}, androidx.compose.runtime.internal.a0.e(-477913269, true, new b(i80Var, v50Var), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.P(i80Var, v50Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(i80 i80Var, androidx.compose.ui.g0 g0Var, v50 v50Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        H0(i80Var, g0Var, v50Var, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(i80 i80Var, float f10, float f11, float f12, long j10) {
        int iE = i80Var.e();
        h80.f22464b.getClass();
        if (iE == h80.f22465c && i80Var.h()) {
            float fF1 = F1(f10, f11, (int) (j10 >> 32), (int) (j10 & 4294967295L));
            if (N1(i80Var)) {
                i80Var.f(i80Var.b() - (fF1 >= f12 ? 12 : 0));
            } else {
                i80Var.f(i80Var.b() + (fF1 < f12 ? 12 : 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(i80 i80Var, v50 v50Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        O(i80Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void P0(final androidx.compose.ui.g0 g0Var, final int i10, final i80 i80Var, final int i11, final v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i12) {
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1148055889);
        if ((i12 & 6) == 0) {
            i13 = (h0VarA0.M(g0Var) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= (i12 & 512) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= h0VarA0.T(i11) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i13 |= h0VarA0.M(v50Var) ? 16384 : 8192;
        }
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1148055889, i13, -1, "androidx.compose.material3.TimeSelector (TimePicker.kt:1403)");
            }
            boolean z10 = i80Var.e() == i11;
            h80.f22464b.getClass();
            final String strB = androidx.compose.material3.internal.m3.b(i11 == h80.f22465c ? qs.b.Z : qs.b.f26522d0, h0VarA0, 0);
            long jT = v50Var.t(z10);
            boolean z11 = false;
            long jU = v50Var.u(z10);
            boolean zM = h0VarA0.M(strB);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.r70
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.Q0(strB, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0Var, true, (Function1) objR0);
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.b3.f66760a.M(), h0VarA0, 6);
            boolean z12 = (i13 & 7168) == 2048;
            if ((i13 & 896) == 256 || ((i13 & 512) != 0 && h0VarA0.t0(i80Var))) {
                z11 = true;
            }
            boolean z13 = z12 | z11;
            Object objR02 = h0VarA0.r0();
            if (z13 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.material3.h60
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t70.R0(i11, i80Var);
                    }
                };
                h0VarA0.h0(objR02);
            }
            h0Var2 = h0VarA0;
            t10.d(z10, (Function0) objR02, g0VarE, false, j5VarI, jT, 0L, 0.0f, 0.0f, null, null, androidx.compose.runtime.internal.a0.e(-1477282471, true, new k(i11, i80Var, i10, jU), h0VarA0, 54), h0Var2, 0, 48, 1992);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.S0(g0Var, i10, i80Var, i11, v50Var, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.j6
    @qd.l
    @androidx.compose.runtime.q
    public static final String P1(int i10, boolean z10, int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(194237364, i12, -1, "androidx.compose.material3.numberContentDescription (TimePicker.kt:2019)");
        }
        h80.f22464b.getClass();
        String strC = androidx.compose.material3.internal.m3.c(i10 == h80.f22466d ? qs.b.f26524e0 : z10 ? qs.b.Y : qs.b.f26516a0, new Object[]{Integer.valueOf(i11)}, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return strC;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void Q(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.material3.k kVar, @qd.l final v50 v50Var, final boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final androidx.compose.material3.k kVar2 = kVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-478841003);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(kVar2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-478841003, i11, -1, "androidx.compose.material3.ClockFace (TimePicker.kt:1591)");
            }
            kVar2 = kVar;
            androidx.compose.animation.g0.b(kVar2.t(), G1(androidx.compose.foundation.y.c(g0Var, v50Var.d(), androidx.compose.foundation.shape.o.k()).w3(new f6(kVar, z10, kVar.e(), jm.b(c0.h1.DefaultSpatial, h0VarA0, 6), null)), kVar2, v50Var), jm.b(c0.h1.DefaultEffects, h0VarA0, 6), null, androidx.compose.runtime.internal.a0.e(747010833, true, new c(v50Var, kVar2, z10), h0VarA0, 54), h0VarA0, 24576, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.R(g0Var, kVar2, v50Var, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35992f);
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Q1(androidx.compose.material3.k kVar, float f10, float f11, float f12, boolean z10, long j10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super Unit> continuation) {
        m mVar;
        float f13;
        float fRint;
        androidx.compose.material3.k kVar2;
        boolean z11;
        androidx.compose.material3.k kVar3;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f27547d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f27547d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        }
        m mVar2 = mVar;
        Object obj = mVar2.f27546c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar2.f27547d;
        if (i11 == 0) {
            ResultKt.n(obj);
            float fE1 = E1(f11 - ((int) (j10 & 4294967295L)), f10 - ((int) (j10 >> 32)));
            int iE = kVar.e();
            h80.f22464b.getClass();
            if (iE == h80.f22466d) {
                f13 = f27470d;
                fRint = ((float) Math.rint((fE1 / f27470d) / 5.0f)) * 5.0f;
            } else {
                f13 = f27471e;
                fRint = (float) Math.rint(fE1 / f27471e);
            }
            float f14 = fRint * f13;
            O1(kVar, f10, f11, f12, j10);
            mVar2.f27544a = kVar;
            mVar2.f27545b = z10;
            mVar2.f27547d = 1;
            if (kVar.C(f14, nVar, true, mVar2) != coroutineSingletons) {
                kVar2 = kVar;
                z11 = z10;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = mVar2.f27545b;
            kVar3 = (androidx.compose.material3.k) mVar2.f27544a;
            ResultKt.n(obj);
            kVar2 = kVar3;
            if (z11) {
                h80.f22464b.getClass();
                kVar2.d(h80.f22466d);
            }
            return Unit.f107790a;
        }
        z11 = mVar2.f27545b;
        androidx.compose.material3.k kVar4 = (androidx.compose.material3.k) mVar2.f27544a;
        ResultKt.n(obj);
        kVar2 = kVar4;
        int iE2 = kVar2.e();
        h80.f22464b.getClass();
        if (iE2 == h80.f22465c && z11) {
            mVar2.f27544a = kVar2;
            mVar2.f27545b = z11;
            mVar2.f27547d = 2;
            if (kotlinx.coroutines.c1.b(100L, mVar2) != coroutineSingletons) {
                kVar3 = kVar2;
                kVar2 = kVar3;
            }
            return coroutineSingletons;
        }
        if (z11) {
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(androidx.compose.ui.g0 g0Var, androidx.compose.material3.k kVar, v50 v50Var, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        Q(g0Var, kVar, v50Var, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(int i10, i80 i80Var) {
        if (i10 != i80Var.e()) {
            i80Var.d(i10);
        }
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final i80 R1(final int i10, final int i11, final boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z10 = u50.a(h0Var, 0);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1237715277, i12, -1, "androidx.compose.material3.rememberTimePickerState (TimePicker.kt:587)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<l80, ?> d0VarC = l80.f24545e.c();
        boolean z11 = true;
        boolean z12 = ((((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i11)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.P(z10)) && (i12 & androidx.media3.exoplayer.i5.R0) != 256) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objR0 = h0Var.r0();
        if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.f70
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t70.n(i10, i11, z10);
                }
            };
            h0Var.h0(objR0);
        }
        l80 l80Var = (l80) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l80Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void S(final androidx.compose.ui.g0 g0Var, final androidx.compose.material3.k kVar, final int i10, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-206784607);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.t0(kVar) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.T(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        int i13 = i12;
        if (h0VarA0.r((i13 & 1171) != 1170, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-206784607, i13, -1, "androidx.compose.material3.ClockText (TimePicker.kt:1727)");
            }
            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.b3.f66760a.c(), h0VarA0, 6);
            final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            final float fVa = eVar.va(f27480n);
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                o0.g.f114490b.getClass();
                objR0 = androidx.compose.runtime.y8.g(o0.g.d(o0.g.f114491c), null, 2, null);
                h0VarA0.h0(objR0);
            }
            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                androidx.compose.ui.unit.r.f37255b.getClass();
                objR02 = androidx.compose.runtime.y8.g(androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c), null, 2, null);
                h0VarA0.h0(objR02);
            }
            final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR02;
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                o0.j.f114495e.getClass();
                objR03 = androidx.compose.runtime.y8.g(o0.j.f114497g, null, 2, null);
                h0VarA0.h0(objR03);
            }
            final androidx.compose.runtime.e5 e5Var3 = (androidx.compose.runtime.e5) objR03;
            Object objR04 = h0VarA0.r0();
            if (objR04 == aVar.a()) {
                objR04 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR04);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR04;
            final String strP1 = P1(kVar.e(), kVar.h(), i10, h0VarA0, i13 & 896);
            String strC = d4.c(i10, 0, 0, false, null, 15, null);
            boolean zM = h0VarA0.M(kVar);
            Object objR05 = h0VarA0.r0();
            if (zM || objR05 == aVar.a()) {
                objR05 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.j60
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(t70.Z(kVar, eVar, e5Var3));
                    }
                });
                h0VarA0.h0(objR05);
            }
            final androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR05;
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            Object objR06 = h0VarA0.r0();
            if (objR06 == aVar.a()) {
                objR06 = new Function1() { // from class: androidx.compose.material3.k60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.b0(e5Var2, e5Var3, e5Var, (androidx.compose.ui.layout.j0) obj);
                    }
                };
                h0VarA0.h0(objR06);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.b3.c(androidx.compose.foundation.layout.u9.w(xi.j(androidx.compose.ui.layout.x1.a(g0Var, (Function1) objR06)), f27481o), false, null, 3, null);
            boolean zT0 = h0VarA0.t0(r0Var) | h0VarA0.t0(kVar) | h0VarA0.R(fVa) | ((i13 & 7168) == 2048) | h0VarA0.M(d9Var);
            Object objR07 = h0VarA0.r0();
            if (zT0 || objR07 == aVar.a()) {
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.l60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.c0(r0Var, kVar, fVa, z10, e5Var, e5Var2, d9Var, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(function1);
                objR07 = function1;
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0VarC, true, (Function1) objR07);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            g0.a aVar3 = androidx.compose.ui.g0.O;
            boolean zM2 = h0VarA0.M(strP1);
            Object objR08 = h0VarA0.r0();
            if (zM2 || objR08 == aVar.a()) {
                objR08 = new Function1() { // from class: androidx.compose.material3.m60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.s(strP1, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR08);
            }
            h0Var2 = h0VarA0;
            q50.t(strC, androidx.compose.ui.semantics.y.c(aVar3, (Function1) objR08), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, v4VarE, h0Var2, 0, 0, 131068);
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.n60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.f0(g0Var, kVar, i10, z10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(androidx.compose.ui.g0 g0Var, int i10, i80 i80Var, int i11, v50 v50Var, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        P0(g0Var, i10, i80Var, i11, v50Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1));
        return Unit.f107790a;
    }

    private static final l80 S1(int i10, int i11, boolean z10) {
        return new l80(i10, i11, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long T(androidx.compose.runtime.e5<o0.g> e5Var) {
        return e5Var.getValue().B();
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void T0(final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final Function0<Unit> function0, final v50 v50Var, final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1523811083);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function3) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1523811083, i11, -1, "androidx.compose.material3.ToggleItem (TimePicker.kt:1359)");
            }
            long jS = v50Var.s(z10);
            long jR = v50Var.r(z10);
            androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.q0.a(androidx.compose.ui.g0.O, z10 ? 0.0f : 1.0f), 0.0f, 1, null);
            boolean z11 = (i11 & 14) == 4;
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.w60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.z(z10, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            b4.p(function0, androidx.compose.ui.semantics.y.f(g0VarF, false, (Function1) objR0, 1, null), false, j5Var, t3.f27369a.G(jR, jS, 0L, 0L, h0VarA0, 24576, 12), null, null, androidx.compose.foundation.layout.d8.f(0), null, function3, h0VarA0, ((i11 >> 6) & 14) | 12582912 | ((i11 << 6) & 7168) | ((i11 << 15) & androidx.media3.common.z.J), 356);
            h0Var2 = h0VarA0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.V0(z10, j5Var, function0, v50Var, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T1(int i10, i80 i80Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.y0 y0Var2, int i11, androidx.compose.ui.node.h2<Boolean> h2Var, Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
        h2Var.b(Boolean.FALSE);
        if (Intrinsics.g(y0Var.m(), y0Var2.m())) {
            function1.invoke(y0Var);
            return;
        }
        if (y0Var.m().length() == 0) {
            h80.f22464b.getClass();
            if (i10 == h80.f22465c) {
                i80Var.f((!N1(i80Var) || i80Var.h()) ? 0 : 12);
            } else {
                i80Var.g(0);
            }
            function1.invoke(androidx.compose.ui.text.input.y0.i(y0Var, "", 0L, null, 6, null));
            return;
        }
        try {
            int iF = (y0Var.m().length() == 3 && androidx.compose.ui.text.t4.n(y0Var.l()) == 1) ? CharsKt.F(y0Var.m().charAt(0)) : Integer.parseInt(y0Var.m());
            if (iF <= i11) {
                h80.a aVar = h80.f22464b;
                aVar.getClass();
                if (i10 == h80.f22465c) {
                    if (iF != 12 || !N1(i80Var)) {
                        if (iF != 12 || N1(i80Var) || i80Var.h()) {
                            if (!N1(i80Var) || i80Var.h()) {
                                i = 0;
                            }
                            i += iF;
                        } else {
                            i = 0;
                        }
                    }
                    i80Var.f(i);
                    if (iF > 1 && !i80Var.h()) {
                        aVar.getClass();
                        i80Var.d(h80.f22466d);
                    }
                } else {
                    i80Var.g(iF);
                }
                function1.invoke(y0Var.m().length() <= 2 ? y0Var : androidx.compose.ui.text.input.y0.i(y0Var, String.valueOf(y0Var.m().charAt(0)), 0L, null, 6, null));
            }
        } catch (NumberFormatException | IllegalArgumentException unused) {
        }
    }

    private static final void U(androidx.compose.runtime.e5<o0.g> e5Var, long j10) {
        e5Var.setValue(o0.g.d(j10));
    }

    private static final Unit U0(boolean z10, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.V1(k0Var, z10);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    private static final androidx.compose.ui.g0 U1(androidx.compose.ui.g0 g0Var, boolean z10) {
        return g0Var.w3(new qa0(z10, androidx.compose.ui.platform.l2.e() ? new n(z10) : androidx.compose.ui.platform.l2.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long V(androidx.compose.runtime.e5<androidx.compose.ui.unit.r> e5Var) {
        return e5Var.getValue().x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(boolean z10, androidx.compose.ui.graphics.j5 j5Var, Function0 function0, v50 v50Var, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        T0(z10, j5Var, function0, v50Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final void W(androidx.compose.runtime.e5<androidx.compose.ui.unit.r> e5Var, long j10) {
        e5Var.setValue(androidx.compose.ui.unit.r.c(j10));
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void W0(final i80 i80Var, final v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2054675515);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2054675515, i11, -1, "androidx.compose.material3.VerticalClockDisplay (TimePicker.kt:1153)");
            }
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            g0.a aVar = androidx.compose.ui.g0.O;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(fVarM, aVar2.w(), h0VarA0, 6);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            O(i80Var, v50Var, h0VarA0, i11 & 126);
            if (i80Var.h()) {
                h0VarA0.N(1364727499);
                h0VarA0.J();
            } else {
                h0VarA0.N(1364287361);
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, f27485s, 0.0f, 0.0f, 0.0f, 14, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                c0.b3 b3Var = c0.b3.f66760a;
                int i12 = i11 << 3;
                Y0(androidx.compose.foundation.layout.u9.y(aVar, b3Var.J(), b3Var.I()), i80Var, v50Var, h0VarA0, 6 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896));
                h0VarA0.y();
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.X0(i80Var, v50Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final o0.j X(androidx.compose.runtime.e5<o0.j> e5Var) {
        return e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X0(i80 i80Var, v50 v50Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        W0(i80Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final void Y(androidx.compose.runtime.e5<o0.j> e5Var, o0.j jVar) {
        e5Var.setValue(jVar);
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void Y0(androidx.compose.ui.g0 g0Var, i80 i80Var, v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final androidx.compose.ui.g0 g0Var2;
        final i80 i80Var2;
        final v50 v50Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1898918107);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1898918107, i11, -1, "androidx.compose.material3.VerticalPeriodToggle (TimePicker.kt:1252)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = l.f27543a;
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.b3.f66760a.t(), h0VarA0, 6);
            Intrinsics.n(j5VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            androidx.compose.foundation.shape.e eVar = (androidx.compose.foundation.shape.e) j5VarI;
            g0Var2 = g0Var;
            i80Var2 = i80Var;
            v50Var2 = v50Var;
            q0(g0Var2, i80Var2, v50Var2, f1Var, dx.m(eVar, null, 1, null), dx.d(eVar, null, 1, null), h0VarA0, (i11 & 14) | 3072 | (i11 & org.objectweb.asm.w.Y1) | (i11 & 896));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g0Var2 = g0Var;
            i80Var2 = i80Var;
            v50Var2 = v50Var;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.Z0(g0Var2, i80Var2, v50Var2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean Z(androidx.compose.material3.k kVar, androidx.compose.ui.unit.e eVar, androidx.compose.runtime.e5 e5Var) {
        long jM1 = M1(kVar);
        float fVa = eVar.va(androidx.compose.ui.unit.k.j(jM1));
        float fVa2 = eVar.va(androidx.compose.ui.unit.k.l(jM1));
        long jFloatToRawIntBits = Float.floatToRawIntBits(fVa);
        return ((o0.j) e5Var.getValue()).f((((long) Float.floatToRawIntBits(fVa2)) & 4294967295L) | (jFloatToRawIntBits << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z0(androidx.compose.ui.g0 g0Var, i80 i80Var, v50 v50Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        Y0(g0Var, i80Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    private static final boolean a0(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a1(@qd.l final androidx.compose.material3.k kVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m v50 v50Var, final boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        v50 v50Var2;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final v50 v50Var3;
        androidx.compose.runtime.o7 o7VarC0;
        int i13;
        v50 v50VarA;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1249591487);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(kVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    v50Var2 = v50Var;
                    int i15 = h0VarA0.M(v50Var2) ? 256 : 128;
                    i12 |= i15;
                } else {
                    v50Var2 = v50Var;
                }
                i12 |= i15;
            } else {
                v50Var2 = v50Var;
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            g0Var4 = g0Var5;
                            i13 = i12 & (-897);
                            v50VarA = w50.f28388a.a(h0VarA0, 6);
                        } else {
                            androidx.compose.ui.g0 g0Var6 = g0Var5;
                            i13 = i12;
                            v50VarA = v50Var2;
                            g0Var4 = g0Var6;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        i13 = i12;
                        v50VarA = v50Var2;
                        g0Var4 = g0Var2;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1249591487, i13, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                    }
                    Object objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new t60();
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, 1, null);
                    androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.m(), h0VarA0, 48);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarF);
                    g.a aVar = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarB, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                    W0(kVar, v50VarA, h0VarA0, (i13 & 14) | ((i13 >> 3) & org.objectweb.asm.w.Y1));
                    g0.a aVar2 = androidx.compose.ui.g0.O;
                    androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.i(aVar2, f27475i), h0VarA0, 6);
                    Q(androidx.compose.foundation.layout.u9.w(aVar2, c0.b3.f66760a.b()), kVar, v50VarA, z11, h0VarA0, ((i13 << 3) & org.objectweb.asm.w.Y1) | 6 | (i13 & 896) | (i13 & 7168));
                    androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.i(aVar2, f27476j), h0VarA0, 6);
                    h0VarA0.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    v50Var3 = v50VarA;
                    g0Var3 = g0Var4;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    v50Var3 = v50Var2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.u60
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return t70.b1(kVar, g0Var3, v50Var3, z10, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 8) != 0) {
        }
        z11 = z10;
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit b0(androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2, androidx.compose.runtime.e5 e5Var3, androidx.compose.ui.layout.j0 j0Var) {
        long jB;
        androidx.compose.ui.layout.j0 j0VarX0 = j0Var.x0();
        if (j0VarX0 != null) {
            jB = androidx.compose.ui.unit.w.b(j0VarX0.b());
        } else {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jB = androidx.compose.ui.unit.r.f37256c;
        }
        W(e5Var, jB);
        e5Var2.setValue(androidx.compose.ui.layout.k0.a(j0Var));
        U(e5Var3, ((o0.j) e5Var2.getValue()).o());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b1(androidx.compose.material3.k kVar, androidx.compose.ui.g0 g0Var, v50 v50Var, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        a1(kVar, g0Var, v50Var, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static Unit c(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(final kotlinx.coroutines.r0 r0Var, final androidx.compose.material3.k kVar, final float f10, final boolean z10, final androidx.compose.runtime.e5 e5Var, final androidx.compose.runtime.e5 e5Var2, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material3.i70
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                t70.E(r0Var, kVar, f10, z10, e5Var, e5Var2);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.V1(k0Var, a0(d9Var));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c1(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        return Unit.f107790a;
    }

    private static final boolean d0(kotlinx.coroutines.r0 r0Var, androidx.compose.material3.k kVar, float f10, boolean z10, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2) {
        kotlinx.coroutines.k.f(r0Var, null, null, new d(kVar, f10, z10, e5Var, e5Var2, null), 3, null);
        return true;
    }

    private static final Unit e0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.ui.g0 g0Var, androidx.compose.material3.k kVar, int i10, boolean z10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        S(g0Var, kVar, i10, z10, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void g0(final androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2100674302);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2100674302, i11, -1, "androidx.compose.material3.DisplaySeparator (TimePicker.kt:1379)");
            }
            androidx.compose.ui.text.v4 v4Var = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
            androidx.compose.ui.text.style.l.f37047b.getClass();
            int i12 = androidx.compose.ui.text.style.l.f37050e;
            j.a.f37028b.getClass();
            float f10 = j.a.f37030d;
            j.d.f37039b.getClass();
            androidx.compose.ui.text.v4 v4VarM = androidx.compose.ui.text.v4.m(v4Var, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i12, 0, 0L, null, null, new androidx.compose.ui.text.style.j(f10, j.d.f37044g, (DefaultConstructorMarker) null), 0, 0, null, 15695871, null);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new p60();
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(g0Var, (Function1) objR0);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            h0Var2 = h0VarA0;
            q50.t(":", null, r6.r(c0.a3.f66670a.G(), h0VarA0, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, v4VarM, h0Var2, 6, 0, 131066);
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.i0(g0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit h0(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(androidx.compose.ui.g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g0(g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void j0(final i80 i80Var, final v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(755539561);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(755539561, i11, -1, "androidx.compose.material3.HorizontalClockDisplay (TimePicker.kt:1133)");
            }
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            g0.a aVar = androidx.compose.ui.g0.O;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(fVarM, aVar2.u(), h0VarA0, 6);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            O(i80Var, v50Var, h0VarA0, i11 & 126);
            if (i80Var.h()) {
                h0VarA0.N(999020143);
                h0VarA0.J();
            } else {
                h0VarA0.N(998576161);
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, 0.0f, f27485s, 0.0f, 0.0f, 13, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                c0.b3 b3Var = c0.b3.f66760a;
                int i12 = i11 << 3;
                l0(androidx.compose.foundation.layout.u9.y(aVar, b3Var.v(), b3Var.u()), i80Var, v50Var, h0VarA0, (i12 & 896) | (i12 & org.objectweb.asm.w.Y1) | 6);
                h0VarA0.y();
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.k0(i80Var, v50Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.compose.ui.text.input.y0 j1(androidx.compose.runtime.e5 e5Var) {
        return (androidx.compose.ui.text.input.y0) e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(i80 i80Var, v50 v50Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        j0(i80Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final void k1(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void l0(androidx.compose.ui.g0 g0Var, i80 i80Var, v50 v50Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final androidx.compose.ui.g0 g0Var2;
        final i80 i80Var2;
        final v50 v50Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1261215927);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1261215927, i11, -1, "androidx.compose.material3.HorizontalPeriodToggle (TimePicker.kt:1206)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = e.f27511a;
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.b3.f66760a.t(), h0VarA0, 6);
            Intrinsics.n(j5VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            androidx.compose.foundation.shape.e eVar = (androidx.compose.foundation.shape.e) j5VarI;
            g0Var2 = g0Var;
            i80Var2 = i80Var;
            v50Var2 = v50Var;
            q0(g0Var2, i80Var2, v50Var2, f1Var, dx.k(eVar, null, 1, null), dx.f(eVar, null, 1, null), h0VarA0, (i11 & 14) | 3072 | (i11 & org.objectweb.asm.w.Y1) | (i11 & 896));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g0Var2 = g0Var;
            i80Var2 = i80Var;
            v50Var2 = v50Var;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.m0(g0Var2, i80Var2, v50Var2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.compose.ui.text.input.y0 l1(androidx.compose.runtime.e5 e5Var) {
        return (androidx.compose.ui.text.input.y0) e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(androidx.compose.ui.g0 g0Var, i80 i80Var, v50 v50Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l0(g0Var, i80Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final void m1(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    public static l80 n(int i10, int i11, boolean z10) {
        return new l80(i10, i11, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n0(@qd.l final androidx.compose.material3.k kVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m v50 v50Var, final boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        v50 v50Var2;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final v50 v50Var3;
        androidx.compose.runtime.o7 o7VarC0;
        int i13;
        v50 v50VarA;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1432307537);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(kVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    v50Var2 = v50Var;
                    int i15 = h0VarA0.M(v50Var2) ? 256 : 128;
                    i12 |= i15;
                } else {
                    v50Var2 = v50Var;
                }
                i12 |= i15;
            } else {
                v50Var2 = v50Var;
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            g0Var4 = g0Var5;
                            i13 = i12 & (-897);
                            v50VarA = w50.f28388a.a(h0VarA0, 6);
                        } else {
                            androidx.compose.ui.g0 g0Var6 = g0Var5;
                            i13 = i12;
                            v50VarA = v50Var2;
                            g0Var4 = g0Var6;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        i13 = i12;
                        v50VarA = v50Var2;
                        g0Var4 = g0Var2;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1432307537, i13, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                    }
                    Object objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new j70();
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, 1, null);
                    androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarF);
                    g.a aVar = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                    j0(kVar, v50VarA, h0VarA0, (i13 & 14) | ((i13 >> 3) & org.objectweb.asm.w.Y1));
                    androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(androidx.compose.ui.g0.O, f27475i), h0VarA0, 6);
                    Q(new l6(), kVar, v50VarA, z11, h0VarA0, ((i13 << 3) & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168));
                    h0VarA0.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    v50Var3 = v50VarA;
                    g0Var3 = g0Var4;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    v50Var3 = v50Var2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k70
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return t70.p0(kVar, g0Var3, v50Var3, z10, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 8) != 0) {
        }
        z11 = z10;
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(androidx.compose.material3.k kVar, androidx.compose.ui.g0 g0Var, v50 v50Var, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n0(kVar, g0Var, v50Var, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void q0(final androidx.compose.ui.g0 g0Var, final i80 i80Var, final v50 v50Var, final androidx.compose.ui.layout.f1 f1Var, final androidx.compose.ui.graphics.j5 j5Var, final androidx.compose.ui.graphics.j5 j5Var2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1374241901);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(f1Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            j5Var3 = j5Var2;
            i11 |= h0VarA0.M(j5Var3) ? 131072 : 65536;
        } else {
            j5Var3 = j5Var2;
        }
        boolean z10 = true;
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1374241901, i11, -1, "androidx.compose.material3.PeriodToggleImpl (TimePicker.kt:1301)");
            }
            c0.b3 b3Var = c0.b3.f66760a;
            androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(b3Var.y(), v50Var.h());
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(b3Var.t(), h0VarA0, 6);
            Intrinsics.n(j5VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            androidx.compose.foundation.shape.e eVar = (androidx.compose.foundation.shape.e) j5VarI;
            final String strB = androidx.compose.material3.internal.m3.b(qs.b.f26528g0, h0VarA0, 0);
            boolean zM = h0VarA0.M(strB);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.a70
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t70.r0(strB, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.c1.k(androidx.compose.foundation.selection.c.b(androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null)), l1VarA.d(), l1VarA.c(), eVar);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarK);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            boolean z11 = !N1(i80Var);
            int i12 = i11 & org.objectweb.asm.w.Y1;
            boolean z12 = i12 == 32 || ((i11 & 64) != 0 && h0VarA0.t0(i80Var));
            Object objR02 = h0VarA0.r0();
            if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.material3.b70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t70.s0(i80Var);
                    }
                };
                h0VarA0.h0(objR02);
            }
            d7 d7Var = d7.f21394a;
            int i13 = (i11 << 3) & 7168;
            T0(z11, j5Var, (Function0) objR02, v50Var, d7Var.b(), h0VarA0, ((i11 >> 9) & org.objectweb.asm.w.Y1) | 24576 | i13);
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.d(androidx.compose.foundation.layout.u9.f(androidx.compose.ui.q0.a(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Spacer"), 2.0f), 0.0f, 1, null), v50Var.h(), null, 2, null), h0VarA0, 0);
            boolean zN1 = N1(i80Var);
            if (i12 != 32 && ((i11 & 64) == 0 || !h0VarA0.t0(i80Var))) {
                z10 = false;
            }
            Object objR03 = h0VarA0.r0();
            if (z10 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function0() { // from class: androidx.compose.material3.d70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t70.t0(i80Var);
                    }
                };
                h0VarA0.h0(objR03);
            }
            T0(zN1, j5Var3, (Function0) objR03, v50Var, d7Var.a(), h0VarA0, ((i11 >> 12) & org.objectweb.asm.w.Y1) | 24576 | i13);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.u0(g0Var, i80Var, v50Var, f1Var, j5Var, j5Var2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    public static Unit s(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(i80 i80Var) {
        if (N1(i80Var)) {
            i80Var.f(i80Var.b() - 12);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(i80 i80Var) {
        if (!N1(i80Var)) {
            i80Var.f(i80Var.b() + 12);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(androidx.compose.ui.g0 g0Var, i80 i80Var, v50 v50Var, androidx.compose.ui.layout.f1 f1Var, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j5 j5Var2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        q0(g0Var, i80Var, v50Var, f1Var, j5Var, j5Var2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v0(@qd.l final i80 i80Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m v50 v50Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-760850373);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(i80Var) : h0VarA0.t0(i80Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= ((i11 & 4) == 0 && h0VarA0.M(v50Var)) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if (i13 != 0) {
                    g0Var = androidx.compose.ui.g0.O;
                }
                if ((i11 & 4) != 0) {
                    v50Var = w50.f28388a.a(h0VarA0, 6);
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-760850373, i12, -1, "androidx.compose.material3.TimeInput (TimePicker.kt:274)");
                }
                x0(g0Var, v50Var, i80Var, h0VarA0, ((i12 >> 3) & 126) | ((i12 << 6) & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                x0(g0Var, v50Var, i80Var, h0VarA0, ((i12 >> 3) & 126) | ((i12 << 6) & 896));
                if (androidx.compose.runtime.j0.G()) {
                }
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        final v50 v50Var2 = v50Var;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.w0(i80Var, g0Var2, v50Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(i80 i80Var, androidx.compose.ui.g0 g0Var, v50 v50Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        v0(i80Var, g0Var, v50Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void x0(androidx.compose.ui.g0 g0Var, v50 v50Var, i80 i80Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final androidx.compose.ui.g0 g0Var2;
        final v50 v50Var2;
        androidx.compose.ui.node.h2 h2Var;
        androidx.compose.runtime.e5 e5Var;
        androidx.compose.runtime.e5 e5Var2;
        final i80 i80Var2 = i80Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-475657989);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v50Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0VarA0.M(i80Var2) : h0VarA0.t0(i80Var2) ? 256 : 128;
        }
        int i12 = i11;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-475657989, i12, -1, "androidx.compose.material3.TimeInputImpl (TimePicker.kt:997)");
            }
            Object[] objArr = new Object[0];
            androidx.compose.ui.text.input.y0.f36793d.getClass();
            androidx.compose.runtime.saveable.d0 d0Var = androidx.compose.ui.text.input.y0.f36795f;
            int i13 = i12 & 896;
            boolean z10 = i13 == 256 || ((i12 & 512) != 0 && h0VarA0.t0(i80Var2));
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.r60
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t70.z0(i80Var2);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.e5 e5VarJ = androidx.compose.runtime.saveable.j.j(objArr, d0Var, (Function0) objR0, h0VarA0, 0);
            Object[] objArr2 = new Object[0];
            androidx.compose.runtime.saveable.d0 d0Var2 = androidx.compose.ui.text.input.y0.f36795f;
            boolean z11 = i13 == 256 || ((i12 & 512) != 0 && h0VarA0.t0(i80Var2));
            Object objR02 = h0VarA0.r0();
            if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.material3.c70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t70.C0(i80Var2);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.e5 e5VarJ2 = androidx.compose.runtime.saveable.j.j(objArr2, d0Var2, (Function0) objR02, h0VarA0, 0);
            Object objR03 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR03 == aVar.a()) {
                objR03 = new androidx.compose.ui.node.h2();
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) objR03;
            Integer numValueOf = Integer.valueOf(i80Var2.b());
            Integer numValueOf2 = Integer.valueOf(i80Var2.c());
            boolean zT0 = h0VarA0.t0(h2Var2) | h0VarA0.M(e5VarJ) | (i13 == 256 || ((i12 & 512) != 0 && h0VarA0.t0(i80Var2))) | h0VarA0.M(e5VarJ2);
            Object objR04 = h0VarA0.r0();
            if (zT0 || objR04 == aVar.a()) {
                f fVar = new f(h2Var2, i80Var, e5VarJ, e5VarJ2, null);
                h2Var = h2Var2;
                e5Var = e5VarJ;
                e5Var2 = e5VarJ2;
                h0VarA0.h0(fVar);
                objR04 = fVar;
            } else {
                e5Var = e5VarJ;
                e5Var2 = e5VarJ2;
                h2Var = h2Var2;
            }
            androidx.compose.runtime.y1.h(numValueOf, numValueOf2, (Function2) objR04, h0VarA0, 0);
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0Var, 0.0f, 0.0f, 0.0f, f27479m, 7, null);
            g0Var2 = g0Var;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), aVar2.w(), h0VarA0, 48);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            c0.a3 a3Var = c0.a3.f66670a;
            androidx.compose.ui.text.v4 v4VarE = ma0.e(a3Var.F(), h0VarA0, 6);
            androidx.compose.ui.text.style.l.f37047b.getClass();
            v50Var2 = v50Var;
            i80Var2 = i80Var;
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{q50.I().e(androidx.compose.ui.text.v4.m(v4VarE, v50Var.u(true), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744446, null)), androidx.compose.ui.platform.o1.u().e(androidx.compose.ui.unit.x.Ltr)}, androidx.compose.runtime.internal.a0.e(1306700887, true, new g(e5Var, i80Var2, h2Var, v50Var2, e5Var2), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (i80Var2.h()) {
                h0VarA0.N(-1381607893);
                h0VarA0.J();
            } else {
                h0VarA0.N(-1381942321);
                g0.a aVar4 = androidx.compose.ui.g0.O;
                androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(aVar4, f27485s, 0.0f, 0.0f, 0.0f, 14, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW2);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                Y0(androidx.compose.foundation.layout.u9.y(aVar4, a3Var.i(), a3Var.g()), i80Var2, v50Var2, h0VarA0, ((i12 >> 3) & org.objectweb.asm.w.Y1) | 6 | ((i12 << 3) & 896));
                h0VarA0.y();
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g0Var2 = g0Var;
            v50Var2 = v50Var;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t70.F0(g0Var2, v50Var2, i80Var2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.y0 y0(i80 i80Var) {
        return new androidx.compose.ui.text.input.y0(d4.c(L1(i80Var), 2, 0, false, null, 14, null), 0L, (androidx.compose.ui.text.t4) null, 6, (DefaultConstructorMarker) null);
    }

    public static Unit z(boolean z10, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.V1(k0Var, z10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.e5 z0(i80 i80Var) {
        return androidx.compose.runtime.y8.g(y0(i80Var), null, 2, null);
    }
}