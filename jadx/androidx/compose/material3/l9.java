package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.grid.b;
import androidx.compose.material3.internal.p2;
import androidx.compose.material3.l9;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\u001ay\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aO\u0010!\u001a\u00020\u00002\n\u0010 \u001a\u00060\u001ej\u0002`\u001f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"\u001a\u0081\u0001\u0010)\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0013\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0001¢\u0006\u0004\b)\u0010*\u001a;\u0010.\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00182\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0,2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b.\u0010/\u001a£\u0001\u0010:\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u00101\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00182#\u00105\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\t0,2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\t0,2\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b:\u0010;\u001a\u008f\u0001\u0010<\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u00101\u001a\u00020\u00132!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\t0,2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\t0,2\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b<\u0010=\u001aW\u0010B\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020&2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0001¢\u0006\u0004\bB\u0010C\u001a\u008f\u0001\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020D2\b\u00100\u001a\u0004\u0018\u00010\u00132!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\t0,2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\t0,2\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bF\u0010G\u001aK\u0010H\u001a\u00020\t2\u0006\u0010E\u001a\u00020D2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\t0,2\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\bH\u0010I\u001a\u001f\u0010J\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\bJ\u0010K\u001a\u0084\u0001\u0010S\u001a\u00020\t2\u0006\u0010M\u001a\u00020L2!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\t0,2\u0006\u0010N\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u00010\u00132\b\u0010P\u001a\u0004\u0018\u00010\u00132\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0001¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010V\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\bV\u0010W\u001a9\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\r2\u0006\u0010[\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\rH\u0003¢\u0006\u0004\b^\u0010_\u001ae\u0010h\u001a\u00020\t2\u0006\u0010`\u001a\u00020]2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\r2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010c\u001a\u00020\r2\u0006\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\r2\u0006\u0010f\u001a\u00020\r2\u0006\u0010g\u001a\u00020]2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bh\u0010i\u001ab\u0010l\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00132!\u0010k\u001a\u001d\u0012\u0013\u0012\u00110U¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\t0,2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bl\u0010m\u001aU\u0010o\u001a\u00020\t2\u0006\u0010`\u001a\u00020]2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\r2\u0006\u0010n\u001a\u00020\r2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010d\u001a\u00020\r2\u0006\u0010g\u001a\u00020]2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bo\u0010p\u001ai\u0010x\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010q\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r2\u0006\u0010s\u001a\u00020\r2\u0006\u0010t\u001a\u00020]2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bx\u0010y\u001aB\u0010{\u001a\u00020\t2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010z\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b{\u0010|\u001aD\u0010\u0080\u0001\u001a\u00020\t2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020]2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010d\u001a\u00020\rH\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u001f\u0010\u0086\u0001\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u001f\u0010\u0089\u0001\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0083\u0001\u001a\u0006\b\u0088\u0001\u0010\u0085\u0001\"\u001f\u0010\u008c\u0001\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0083\u0001\u001a\u0006\b\u008b\u0001\u0010\u0085\u0001\" \u0010\u0092\u0001\u001a\u00030\u008d\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0018\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u008f\u0001\"\u0018\u0010\u0096\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u008f\u0001\"\u0017\u0010\u0098\u0001\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0083\u0001\"\u0016\u0010\u009a\u0001\u001a\u00020U8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010)\"\u0016\u0010\u009c\u0001\u001a\u00020U8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010)¨\u0006\u009d\u0001²\u0006\u000e\u0010s\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/ba;", "state", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/b8;", "dateFormatter", "Landroidx/compose/material3/u7;", "colors", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "headline", "", "showModeToggle", "Landroidx/compose/ui/focus/k0;", "focusRequester", "L", "(Landroidx/compose/material3/ba;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/hd;", "initialDisplayMode", "Landroidx/compose/material3/xw;", "selectableDates", "X0", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/ba;", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "X", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;)Landroidx/compose/material3/ba;", "modeToggleButton", "Landroidx/compose/ui/text/v4;", "headlineTextStyle", "Landroidx/compose/ui/unit/i;", "headerMinHeight", "content", "I", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/u7;Landroidx/compose/ui/text/v4;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "displayMode", "Lkotlin/Function1;", "onDisplayModeChange", "c0", "(Landroidx/compose/ui/g0;ILkotlin/jvm/functions/Function1;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "selectedDateMillis", "displayedMonthMillis", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDateSelectionChange", "monthInMillis", "onDisplayedMonthChange", "Landroidx/compose/material3/internal/h1;", "calendarModel", "o0", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V", "N", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/h2;", "titleContentColor", "headlineContentColor", "minHeight", "V", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/lazy/o1;", "lazyListState", "e0", "(Landroidx/compose/foundation/lazy/o1;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "Z0", "(Landroidx/compose/foundation/lazy/o1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x0", "(Landroidx/compose/material3/u7;Landroidx/compose/material3/internal/h1;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material3/internal/l1;", "month", "todayMillis", "startDateMillis", "endDateMillis", "Landroidx/compose/material3/yw;", "rangeSelectionInfo", "i0", "(Landroidx/compose/material3/internal/l1;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/yw;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Ljava/util/Locale;Landroidx/compose/runtime/h0;I)V", "", "W0", "(Lkotlin/ranges/IntRange;)I", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "", "R0", "(ZZZZZLandroidx/compose/runtime/h0;I)Ljava/lang/String;", "text", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "Z", "(Ljava/lang/String;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "year", "onYearSelected", "D0", "(Landroidx/compose/ui/g0;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/xw;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "currentYear", "A0", "(Ljava/lang/String;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", "m0", "(Landroidx/compose/ui/g0;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "expanded", "F0", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/vector/d;", "icon", "contentDescription", "g0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/h0;II)V", "a", "F", "V0", "()F", "RecommendedSizeForAccessibility", "b", "U0", "MonthYearHeight", "c", "S0", "DatePickerHorizontalPadding", "Landroidx/compose/foundation/layout/g8;", "d", "Landroidx/compose/foundation/layout/g8;", "T0", "()Landroidx/compose/foundation/layout/g8;", "DatePickerModeTogglePadding", "e", "DatePickerTitlePadding", "f", "DatePickerHeadlinePadding", "g", "YearsVerticalPadding", "h", "MaxCalendarRows", "i", "YearsInRow", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 11 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 16 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n1282#2,6:2318\n1282#2,6:2324\n1282#2,6:2330\n1282#2,6:2380\n1282#2,6:2386\n1282#2,6:2392\n1282#2,3:2405\n1285#2,3:2409\n1282#2,6:2412\n1282#2,6:2456\n1282#2,6:2462\n1282#2,6:2468\n1282#2,6:2601\n1282#2,6:2607\n1282#2,6:2650\n1282#2,6:2703\n1282#2,6:2781\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n87#3:2336\n84#3,9:2337\n94#3:2376\n87#3:2418\n83#3,10:2419\n87#3:2512\n84#3,9:2513\n94#3:2552\n94#3:2560\n87#3:2561\n85#3,8:2562\n94#3:2600\n87#3:2710\n85#3,8:2711\n94#3:2806\n79#4,6:2346\n86#4,3:2361\n89#4,2:2370\n93#4:2375\n79#4,6:2429\n86#4,3:2444\n89#4,2:2453\n79#4,6:2485\n86#4,3:2500\n89#4,2:2509\n79#4,6:2522\n86#4,3:2537\n89#4,2:2546\n93#4:2551\n93#4:2555\n93#4:2559\n79#4,6:2570\n86#4,3:2585\n89#4,2:2594\n93#4:2599\n79#4,6:2619\n86#4,3:2634\n89#4,2:2643\n79#4,6:2667\n86#4,3:2682\n89#4,2:2691\n93#4:2696\n93#4:2701\n79#4,6:2719\n86#4,3:2734\n89#4,2:2743\n79#4,6:2752\n86#4,3:2767\n89#4,2:2776\n93#4:2801\n93#4:2805\n79#4,6:2835\n86#4,3:2850\n89#4,2:2859\n93#4:2864\n347#5,9:2352\n356#5,3:2372\n347#5,9:2435\n356#5:2455\n347#5,9:2491\n356#5:2511\n347#5,9:2528\n356#5,3:2548\n357#5,2:2553\n357#5,2:2557\n347#5,9:2576\n356#5,3:2596\n347#5,9:2625\n356#5:2645\n347#5,9:2673\n356#5,3:2693\n357#5,2:2699\n347#5,9:2725\n356#5:2745\n347#5,9:2758\n356#5:2778\n357#5,2:2799\n357#5,2:2803\n347#5,9:2841\n356#5,3:2861\n4206#6,6:2364\n4206#6,6:2447\n4206#6,6:2503\n4206#6,6:2540\n4206#6,6:2588\n4206#6,6:2637\n4206#6,6:2685\n4206#6,6:2737\n4206#6,6:2770\n4206#6,6:2853\n75#7:2377\n75#7:2656\n75#7:2657\n75#7:2779\n75#7:2780\n75#7:2866\n1#8:2378\n113#9:2379\n113#9:2870\n113#9:2871\n113#9:2872\n113#9:2873\n113#9:2874\n113#9:2875\n113#9:2876\n607#10:2398\n604#10,6:2399\n605#11:2408\n70#12:2474\n66#12,10:2475\n77#12:2556\n70#12:2658\n68#12,8:2659\n77#12:2697\n99#13,6:2613\n106#13:2702\n99#13,6:2746\n106#13:2802\n99#13,6:2829\n106#13:2865\n34#14,4:2646\n39#14:2698\n68#15:2709\n159#16:2807\n162#16:2808\n171#16:2809\n117#16:2810\n85#17:2867\n117#17,2:2868\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n*L\n171#1:2306,6\n190#1:2312,6\n193#1:2318,6\n376#1:2324,6\n1357#1:2330,6\n1460#1:2380,6\n1466#1:2386,6\n1544#1:2392,6\n1556#1:2405,3\n1556#1:2409,3\n1557#1:2412,6\n1569#1:2456,6\n1581#1:2462,6\n1593#1:2468,6\n1715#1:2601,6\n1753#1:2607,6\n1805#1:2650,6\n1848#1:2703,6\n1900#1:2781,6\n1929#1:2787,6\n1935#1:2793,6\n2013#1:2811,6\n2131#1:2817,6\n2149#1:2823,6\n1353#1:2336\n1353#1:2337,9\n1353#1:2376\n1558#1:2418\n1558#1:2419,10\n1598#1:2512\n1598#1:2513,9\n1598#1:2552\n1558#1:2560\n1686#1:2561\n1686#1:2562,8\n1686#1:2600\n1857#1:2710\n1857#1:2711,8\n1857#1:2806\n1353#1:2346,6\n1353#1:2361,3\n1353#1:2370,2\n1353#1:2375\n1558#1:2429,6\n1558#1:2444,3\n1558#1:2453,2\n1597#1:2485,6\n1597#1:2500,3\n1597#1:2509,2\n1598#1:2522,6\n1598#1:2537,3\n1598#1:2546,2\n1598#1:2551\n1597#1:2555\n1558#1:2559\n1686#1:2570,6\n1686#1:2585,3\n1686#1:2594,2\n1686#1:2599\n1796#1:2619,6\n1796#1:2634,3\n1796#1:2643,2\n1803#1:2667,6\n1803#1:2682,3\n1803#1:2691,2\n1803#1:2696\n1796#1:2701\n1857#1:2719,6\n1857#1:2734,3\n1857#1:2743,2\n1864#1:2752,6\n1864#1:2767,3\n1864#1:2776,2\n1864#1:2801\n1857#1:2805\n2193#1:2835,6\n2193#1:2850,3\n2193#1:2859,2\n2193#1:2864\n1353#1:2352,9\n1353#1:2372,3\n1558#1:2435,9\n1558#1:2455\n1597#1:2491,9\n1597#1:2511\n1598#1:2528,9\n1598#1:2548,3\n1597#1:2553,2\n1558#1:2557,2\n1686#1:2576,9\n1686#1:2596,3\n1796#1:2625,9\n1796#1:2645\n1803#1:2673,9\n1803#1:2693,3\n1796#1:2699,2\n1857#1:2725,9\n1857#1:2745\n1864#1:2758,9\n1864#1:2778\n1864#1:2799,2\n1857#1:2803,2\n2193#1:2841,9\n2193#1:2861,3\n1353#1:2364,6\n1558#1:2447,6\n1597#1:2503,6\n1598#1:2540,6\n1686#1:2588,6\n1796#1:2637,6\n1803#1:2685,6\n1857#1:2737,6\n1864#1:2770,6\n2193#1:2853,6\n1447#1:2377\n1815#1:2656\n1816#1:2657\n1887#1:2779\n1888#1:2780\n2253#1:2866\n1447#1:2379\n2293#1:2870\n2294#1:2871\n2295#1:2872\n2296#1:2873\n2298#1:2874\n2299#1:2875\n2301#1:2876\n1556#1:2398\n1556#1:2399,6\n1556#1:2408\n1597#1:2474\n1597#1:2475,10\n1597#1:2556\n1803#1:2658\n1803#1:2659,8\n1803#1:2697\n1796#1:2613,6\n1796#1:2702\n1864#1:2746,6\n1864#1:2802\n2193#1:2829,6\n2193#1:2865\n1802#1:2646,4\n1802#1:2698\n1859#1:2709\n1978#1:2807\n1980#1:2808\n1982#1:2809\n1987#1:2810\n1557#1:2867\n1557#1:2868,2\n*E\n"})
public final class l9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f24550a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24551b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f24553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f24554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f24555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f24556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f24557h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f24558i = 3;

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2305:1\n87#2:2306\n84#2,9:2307\n94#2:2383\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n79#3,6:2349\n86#3,3:2364\n89#3,2:2373\n93#3:2378\n93#3:2382\n347#4,9:2322\n356#4:2342\n347#4,9:2355\n356#4,3:2375\n357#4,2:2380\n4206#5,6:2334\n4206#5,6:2367\n99#6,6:2343\n106#6:2379\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n*L\n1372#1:2306\n1372#1:2307,9\n1372#1:2383\n1372#1:2316,6\n1372#1:2331,3\n1372#1:2340,2\n1379#1:2349,6\n1379#1:2364,3\n1379#1:2373,2\n1379#1:2378\n1372#1:2382\n1372#1:2322,9\n1372#1:2342\n1379#1:2355,9\n1379#1:2375,3\n1372#1:2380,2\n1372#1:2334,6\n1379#1:2367,6\n1379#1:2343,6\n1379#1:2379\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u7 f24562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f24563e;

        /* JADX INFO: renamed from: androidx.compose.material3.l9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n*L\n1386#1:2306\n1386#1:2307,9\n1386#1:2346\n1386#1:2316,6\n1386#1:2331,3\n1386#1:2340,2\n1386#1:2345\n1386#1:2322,9\n1386#1:2342,3\n1386#1:2334,6\n*E\n"})
        static final class C0190a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.f9 f24564a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24565b;

            /* JADX WARN: Multi-variable type inference failed */
            C0190a(androidx.compose.foundation.layout.f9 f9Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f24564a = f9Var;
                this.f24565b = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-738208900, i10, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1385)");
                }
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(this.f24564a, androidx.compose.ui.g0.O, 1.0f, false, 2, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24565b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, u7 u7Var, androidx.compose.ui.text.v4 v4Var) {
            this.f24559a = function2;
            this.f24560b = function22;
            this.f24561c = function23;
            this.f24562d = u7Var;
            this.f24563e = v4Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1658370654, i10, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous> (DatePicker.kt:1371)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(aVar, 0.0f, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24559a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f24560b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f24561c;
            u7 u7Var = this.f24562d;
            androidx.compose.ui.text.v4 v4Var = this.f24563e;
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            t.n nVarY = tVar.y();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar2.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            t.e eVarW = (function2 == null || function22 == null) ? function2 != null ? tVar.w() : tVar.o() : tVar.s();
            androidx.compose.ui.g0 g0VarH2 = androidx.compose.foundation.layout.u9.h(aVar, 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar2.q(), h0Var, 48);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarH2);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            if (function2 != null) {
                h0Var.N(-516028300);
                q50.o(v4Var, androidx.compose.runtime.internal.a0.e(-738208900, true, new C0190a(h9Var, function2), h0Var, 54), h0Var, 48);
                h0Var.J();
            } else {
                h0Var.N(-515838022);
                h0Var.J();
            }
            if (function22 == null) {
                h0Var.N(-515799087);
            } else {
                h0Var.N(260455984);
                function22.invoke(h0Var, 0);
            }
            h0Var.J();
            h0Var.y();
            if (function23 == null && function2 == null && function22 == null) {
                h0Var.N(-250277930);
                h0Var.J();
            } else {
                h0Var.N(-250360576);
                od.h(null, 0.0f, u7Var.s(), h0Var, 0, 3);
                h0Var.J();
            }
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ba f24566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f24567b;

        b(ba baVar, u7 u7Var) {
            this.f24566a = baVar;
            this.f24567b = u7Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1655706771, i10, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
            }
            y7.f29124a.g(this.f24566a.e(), androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, l9.f24554e), this.f24567b.A(), h0Var, 3120, 0);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ba f24568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b8 f24569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u7 f24570c;

        c(ba baVar, b8 b8Var, u7 u7Var) {
            this.f24568a = baVar;
            this.f24569b = b8Var;
            this.f24570c = u7Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1439279037, i10, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:180)");
            }
            y7.f29124a.d(this.f24568a.j(), this.f24568a.e(), this.f24569b, androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, l9.f24555f), this.f24570c.t(), h0Var, 199680, 0);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n*L\n210#1:2306,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ba f24571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f24572b;

        d(ba baVar, u7 u7Var) {
            this.f24571a = baVar;
            this.f24572b = u7Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(ba baVar, hd hdVar) {
            baVar.d(hdVar.i());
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
                androidx.compose.runtime.j0.Q(-1483431603, i10, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:206)");
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, l9.T0());
            int iE = this.f24571a.e();
            boolean zM = h0Var.M(this.f24571a);
            final ba baVar = this.f24571a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.m9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.d.h(baVar, (hd) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            l9.c0(g0VarQ, iE, (Function1) objR0, this.f24572b, h0Var, 6);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n*L\n225#1:2306,6\n226#1:2312,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ba f24573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b8 f24575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u7 f24576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f24577e;

        e(ba baVar, androidx.compose.material3.internal.h1 h1Var, b8 b8Var, u7 u7Var, androidx.compose.ui.focus.k0 k0Var) {
            this.f24573a = baVar;
            this.f24574b = h1Var;
            this.f24575c = b8Var;
            this.f24576d = u7Var;
            this.f24577e = k0Var;
        }

        public static Unit d(ba baVar, long j10) {
            baVar.a(j10);
            return Unit.f107790a;
        }

        public static Unit e(ba baVar, Long l10) {
            baVar.g(l10);
            return Unit.f107790a;
        }

        private static final Unit i(ba baVar, Long l10) {
            baVar.g(l10);
            return Unit.f107790a;
        }

        private static final Unit j(ba baVar, long j10) {
            baVar.a(j10);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1346903698, i10, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:220)");
            }
            Long lJ = this.f24573a.j();
            long jF = this.f24573a.f();
            int iE = this.f24573a.e();
            boolean zM = h0Var.M(this.f24573a);
            final ba baVar = this.f24573a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.n9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        baVar.g((Long) obj);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            Function1 function1 = (Function1) objR0;
            boolean zM2 = h0Var.M(this.f24573a);
            final ba baVar2 = this.f24573a;
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.o9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        baVar2.a(((Long) obj).longValue());
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR02);
            }
            l9.o0(lJ, jF, iE, function1, (Function1) objR02, this.f24574b, this.f24573a.c(), this.f24575c, this.f24573a.b(), this.f24576d, this.f24577e, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            h(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1", f = "DatePicker.kt", i = {}, l = {1552}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24580c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.foundation.lazy.o1 o1Var, int i10, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f24579b = o1Var;
            this.f24580c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f24579b, this.f24580c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24578a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!this.f24579b.a()) {
                    int I = this.f24579b.I();
                    int i11 = this.f24580c;
                    if (I != i11) {
                        androidx.compose.foundation.lazy.o1 o1Var = this.f24579b;
                        this.f24578a = 1;
                        if (androidx.compose.foundation.lazy.o1.k0(o1Var, i11, 0, this, 2, null) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$1$1$1", f = "DatePicker.kt", i = {}, l = {1572}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24582b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.compose.foundation.lazy.o1 o1Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f24582b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f24582b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24581a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.lazy.o1 o1Var = this.f24582b;
                    int I = o1Var.I() + 1;
                    this.f24581a = 1;
                    if (androidx.compose.foundation.lazy.o1.A(o1Var, I, 0, this, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
            } catch (IllegalArgumentException unused) {
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$2$1$1", f = "DatePicker.kt", i = {}, l = {1584}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24584b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(androidx.compose.foundation.lazy.o1 o1Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f24584b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f24584b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24583a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.lazy.o1 o1Var = this.f24584b;
                    int I = o1Var.I() - 1;
                    this.f24583a = 1;
                    if (androidx.compose.foundation.lazy.o1.A(o1Var, I, 0, this, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
            } catch (IllegalArgumentException unused) {
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerContent$2$4$2\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,2305:1\n93#2:2306\n1282#3,6:2307\n1282#3,6:2352\n87#4:2313\n84#4,9:2314\n94#4:2361\n79#5,6:2323\n86#5,3:2338\n89#5,2:2347\n93#5:2360\n347#6,9:2329\n356#6:2349\n357#6,2:2358\n4206#7,6:2341\n68#8:2350\n52#8:2351\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerContent$2$4$2\n*L\n1633#1:2306\n1634#1:2307,6\n1646#1:2352,6\n1634#1:2313\n1634#1:2314,9\n1634#1:2361\n1634#1:2323,6\n1634#1:2338,3\n1634#1:2347,2\n1634#1:2360\n1634#1:2329,9\n1634#1:2349\n1634#1:2358,2\n1634#1:2341,6\n1641#1:2350\n1641#1:2351\n*E\n"})
    static final class i implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f24585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f24586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f24587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f24589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.l1 f24590f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ xw f24591g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24592h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ u7 f24593i;

        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$4$2$2$1$1$1", f = "DatePicker.kt", i = {}, l = {1653}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24594a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.lazy.o1 f24595b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f24596c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ IntRange f24597d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.l1 f24598e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.foundation.lazy.o1 o1Var, int i10, IntRange intRange, androidx.compose.material3.internal.l1 l1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f24595b = o1Var;
                this.f24596c = i10;
                this.f24597d = intRange;
                this.f24598e = l1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f24595b, this.f24596c, this.f24597d, this.f24598e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f24594a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.lazy.o1 o1Var = this.f24595b;
                    int iK = (this.f24598e.k() + ((this.f24596c - this.f24597d.j()) * 12)) - 1;
                    this.f24594a = 1;
                    if (androidx.compose.foundation.lazy.o1.k0(o1Var, iK, 0, this, 2, null) == coroutineSingletons) {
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

        i(long j10, androidx.compose.runtime.e5<Boolean> e5Var, kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.lazy.o1 o1Var, IntRange intRange, androidx.compose.material3.internal.l1 l1Var, xw xwVar, androidx.compose.material3.internal.h1 h1Var, u7 u7Var) {
            this.f24585a = j10;
            this.f24586b = e5Var;
            this.f24587c = r0Var;
            this.f24588d = o1Var;
            this.f24589e = intRange;
            this.f24590f = l1Var;
            this.f24591g = xwVar;
            this.f24592h = h1Var;
            this.f24593i = u7Var;
        }

        public static Unit e(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        private static final Unit i(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.lazy.o1 o1Var, IntRange intRange, androidx.compose.material3.internal.l1 l1Var, int i10) {
            l9.Q(e5Var, !l9.P(e5Var));
            kotlinx.coroutines.k.f(r0Var, null, null, new a(o1Var, i10, intRange, l1Var, null), 3, null);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1193716082, i10, -1, "androidx.compose.material3.DatePickerContent.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1632)");
            }
            final String strB = androidx.compose.material3.internal.m3.b(qs.b.B, h0Var, 0);
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(strB);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.p9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.h0.Q1((androidx.compose.ui.semantics.k0) obj, strB);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            long j10 = this.f24585a;
            final androidx.compose.runtime.e5<Boolean> e5Var = this.f24586b;
            final kotlinx.coroutines.r0 r0Var = this.f24587c;
            final androidx.compose.foundation.lazy.o1 o1Var = this.f24588d;
            final IntRange intRange = this.f24589e;
            final androidx.compose.material3.internal.l1 l1Var = this.f24590f;
            xw xwVar = this.f24591g;
            androidx.compose.material3.internal.h1 h1Var = this.f24592h;
            u7 u7Var = this.f24593i;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.layout.u9.l(aVar, (l9.V0() * 7) - id.f22922a.b()), l9.S0(), 0.0f, 2, null);
            boolean zM2 = h0Var.M(e5Var) | h0Var.t0(r0Var) | h0Var.M(o1Var) | h0Var.t0(intRange) | h0Var.M(l1Var);
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                Object obj = new Function1() { // from class: androidx.compose.material3.q9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return l9.i.j(r0Var, e5Var, o1Var, intRange, l1Var, ((Integer) obj2).intValue());
                    }
                };
                h0Var.h0(obj);
                objR02 = obj;
            }
            l9.D0(g0VarU, j10, (Function1) objR02, xwVar, h1Var, intRange, u7Var, h0Var, 6);
            od.h(null, 0.0f, u7Var.s(), h0Var, 0, 3);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            h(qVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n66#2,10:2307\n77#2:2347\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2346\n347#4,9:2323\n356#4,3:2343\n4206#5,6:2335\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n*L\n1693#1:2306\n1693#1:2307,10\n1693#1:2347\n1693#1:2317,6\n1693#1:2332,3\n1693#1:2341,2\n1693#1:2346\n1693#1:2323,9\n1693#1:2343,3\n1693#1:2335,6\n*E\n"})
    static final class j implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24599a;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f24599a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1344395458, i10, -1, "androidx.compose.material3.DatePickerHeader.<anonymous>.<anonymous> (DatePicker.kt:1692)");
            }
            androidx.compose.ui.e eVarG = androidx.compose.ui.e.f31990a.g();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f24599a;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarG, false);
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
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n*L\n2033#1:2306\n2033#1:2307,8\n2033#1:2351\n2033#1:2315,6\n2033#1:2330,3\n2033#1:2339,2\n2033#1:2350\n2033#1:2321,9\n2033#1:2341\n2033#1:2348,2\n2033#1:2333,6\n2044#1:2342,6\n*E\n"})
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f24601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f24603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f24605f;

        k(String str, u7 u7Var, boolean z10, boolean z11, boolean z12, boolean z13) {
            this.f24600a = str;
            this.f24601b = u7Var;
            this.f24602c = z10;
            this.f24603d = z11;
            this.f24604e = z12;
            this.f24605f = z13;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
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
                androidx.compose.runtime.j0.Q(1126347158, i10, -1, "androidx.compose.material3.Day.<anonymous> (DatePicker.kt:2032)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            c0.x xVar = c0.x.f68207a;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.u9.q(aVar, xVar.h(), xVar.f());
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            String str = this.f24600a;
            u7 u7Var = this.f24601b;
            boolean z10 = this.f24602c;
            boolean z11 = this.f24603d;
            boolean z12 = this.f24604e;
            boolean z13 = this.f24605f;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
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
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new r9();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0);
            long jM = u7Var.f(z10, z11, z12, z13, h0Var, 0).getValue().M();
            androidx.compose.ui.text.style.l.f37047b.getClass();
            q50.t(str, g0VarC, jM, null, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.l.h(androidx.compose.ui.text.style.l.f37050e), 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 261112);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n153#2:2306\n150#2:2313\n1282#3,6:2307\n1282#3,6:2314\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n*L\n1414#1:2306\n1421#1:2313\n1411#1:2307,6\n1418#1:2314,6\n*E\n"})
    static final class l implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<hd, Unit> f24607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f24608c;

        /* JADX WARN: Multi-variable type inference failed */
        l(int i10, Function1<? super hd, Unit> function1, androidx.compose.ui.g0 g0Var) {
            this.f24606a = i10;
            this.f24607b = function1;
            this.f24608c = g0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(Function1 function1) {
            hd.f22490b.getClass();
            function1.invoke(hd.c(hd.f22492d));
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(Function1 function1) {
            hd.f22490b.getClass();
            function1.invoke(hd.c(hd.f22491c));
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1734512197, i10, -1, "androidx.compose.material3.DisplayModeToggleButton.<anonymous> (DatePicker.kt:1408)");
            }
            int i11 = this.f24606a;
            hd.f22490b.getClass();
            if (i11 == hd.f22491c) {
                h0Var.N(-101264927);
                androidx.compose.ui.graphics.vector.d dVarE = p2.b.f23388a.e();
                String strB = androidx.compose.material3.internal.m3.b(qs.b.f26550v, h0Var, 0);
                boolean zM = h0Var.M(this.f24607b);
                final Function1<hd, Unit> function1 = this.f24607b;
                Object objR0 = h0Var.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.material3.s9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return l9.l.i(function1);
                        }
                    };
                    h0Var.h0(objR0);
                }
                l9.g0((Function0) objR0, dVarE, strB, this.f24608c, false, h0Var, 0, 16);
                h0Var.J();
            } else {
                h0Var.N(-100967048);
                androidx.compose.ui.graphics.vector.d dVarD = p2.b.f23388a.d();
                String strB2 = androidx.compose.material3.internal.m3.b(qs.b.f26548t, h0Var, 0);
                boolean zM2 = h0Var.M(this.f24607b);
                final Function1<hd, Unit> function12 = this.f24607b;
                Object objR02 = h0Var.r0();
                if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function0() { // from class: androidx.compose.material3.t9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return l9.l.j(function12);
                        }
                    };
                    h0Var.h0(objR02);
                }
                l9.g0((Function0) objR02, dVarD, strB2, this.f24608c, false, h0Var, 0, 16);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            h(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n*L\n1727#1:2306,6\n1732#1:2312,6\n*E\n"})
    static final class m implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IntRange f24610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.l1 f24612d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f24613e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.g1 f24614f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Long f24615g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b8 f24616h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ xw f24617i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ u7 f24618j;

        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n*L\n1735#1:2306\n1735#1:2307,9\n1735#1:2346\n1735#1:2316,6\n1735#1:2331,3\n1735#1:2340,2\n1735#1:2345\n1735#1:2322,9\n1735#1:2342,3\n1735#1:2334,6\n*E\n"})
        static final class a implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.h1 f24619a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.l1 f24620b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<Long, Unit> f24621c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.g1 f24622d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Long f24623e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b8 f24624f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ xw f24625g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ u7 f24626h;

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.g1 g1Var, Long l10, b8 b8Var, xw xwVar, u7 u7Var) {
                this.f24619a = h1Var;
                this.f24620b = l1Var;
                this.f24621c = function1;
                this.f24622d = g1Var;
                this.f24623e = l10;
                this.f24624f = b8Var;
                this.f24625g = xwVar;
                this.f24626h = u7Var;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
                d(iVar, num.intValue(), h0Var, num2.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
                int i12;
                if ((i11 & 6) == 0) {
                    i12 = i11 | (h0Var.M(iVar) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= h0Var.T(i10) ? 32 : 16;
                }
                if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(72599078, i12, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1733)");
                }
                androidx.compose.material3.internal.l1 l1VarT = this.f24619a.t(this.f24620b, i10);
                androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.lazy.i.d(iVar, androidx.compose.ui.g0.O, 0.0f, 1, null);
                Function1<Long, Unit> function1 = this.f24621c;
                androidx.compose.material3.internal.g1 g1Var = this.f24622d;
                Long l10 = this.f24623e;
                b8 b8Var = this.f24624f;
                xw xwVar = this.f24625g;
                u7 u7Var = this.f24626h;
                androidx.compose.material3.internal.h1 h1Var = this.f24619a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarD);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
                l9.i0(l1VarT, function1, g1Var.k(), l10, null, null, b8Var, xwVar, u7Var, h1Var.l(), h0Var, 221184);
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        m(androidx.compose.foundation.lazy.o1 o1Var, IntRange intRange, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.g1 g1Var, Long l10, b8 b8Var, xw xwVar, u7 u7Var) {
            this.f24609a = o1Var;
            this.f24610b = intRange;
            this.f24611c = h1Var;
            this.f24612d = l1Var;
            this.f24613e = function1;
            this.f24614f = g1Var;
            this.f24615g = l10;
            this.f24616h = b8Var;
            this.f24617i = xwVar;
            this.f24618j = u7Var;
        }

        public static /* synthetic */ float e() {
            return 0.0f;
        }

        public static /* synthetic */ float h() {
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.K1(k0Var, new androidx.compose.ui.semantics.p(new w9(), new w9(), false, 4, null));
            return Unit.f107790a;
        }

        private static final float n() {
            return 0.0f;
        }

        private static final float o() {
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(IntRange intRange, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, Function1 function1, androidx.compose.material3.internal.g1 g1Var, Long l10, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.foundation.lazy.b1 b1Var) {
            androidx.compose.foundation.lazy.b1.h(b1Var, l9.W0(intRange), null, null, new androidx.compose.runtime.internal.z(72599078, true, new a(h1Var, l1Var, function1, g1Var, l10, b8Var, xwVar, u7Var)), 6, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            j(h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void j(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1504086906, i10, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous> (DatePicker.kt:1721)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar2.a()) {
                objR0 = new u9();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            androidx.compose.foundation.lazy.o1 o1Var = this.f24609a;
            androidx.compose.foundation.gestures.y2 y2VarR = y7.f29124a.r(o1Var, null, h0Var, androidx.media3.exoplayer.i5.R0, 2);
            boolean zT0 = h0Var.t0(this.f24610b) | h0Var.t0(this.f24611c) | h0Var.M(this.f24612d) | h0Var.M(this.f24613e) | h0Var.M(this.f24614f) | h0Var.M(this.f24615g) | h0Var.t0(this.f24616h) | h0Var.M(this.f24617i) | h0Var.M(this.f24618j);
            final IntRange intRange = this.f24610b;
            final androidx.compose.material3.internal.h1 h1Var = this.f24611c;
            final androidx.compose.material3.internal.l1 l1Var = this.f24612d;
            final Function1<Long, Unit> function1 = this.f24613e;
            final androidx.compose.material3.internal.g1 g1Var = this.f24614f;
            final Long l10 = this.f24615g;
            final b8 b8Var = this.f24616h;
            final xw xwVar = this.f24617i;
            final u7 u7Var = this.f24618j;
            Object objR02 = h0Var.r0();
            if (zT0 || objR02 == aVar2.a()) {
                Function1 function12 = new Function1() { // from class: androidx.compose.material3.v9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.m.q(intRange, h1Var, l1Var, function1, g1Var, l10, b8Var, xwVar, u7Var, (androidx.compose.foundation.lazy.b1) obj);
                    }
                };
                h0Var.h0(function12);
                objR02 = function12;
            }
            androidx.compose.foundation.lazy.h.n(g0VarF, o1Var, null, false, null, null, y2VarR, false, null, (Function1) objR02, h0Var, 0, 444);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$HorizontalMonthsList$2$1", f = "DatePicker.kt", i = {}, l = {1754}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f24629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f24631e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(androidx.compose.foundation.lazy.o1 o1Var, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f24628b = o1Var;
            this.f24629c = function1;
            this.f24630d = h1Var;
            this.f24631e = intRange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f24628b, this.f24629c, this.f24630d, this.f24631e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24627a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.lazy.o1 o1Var = this.f24628b;
                Function1<Long, Unit> function1 = this.f24629c;
                androidx.compose.material3.internal.h1 h1Var = this.f24630d;
                IntRange intRange = this.f24631e;
                this.f24627a = 1;
                if (l9.Z0(o1Var, function1, h1Var, intRange, this) == coroutineSingletons) {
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
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o implements Function3<l90, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24632a;

        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24633a;

            a(String str) {
                this.f24633a = str;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1905952188, i10, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2283)");
                }
                q50.t(this.f24633a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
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

        o(String str) {
            this.f24632a = str;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(l90 l90Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | ((i10 & 8) == 0 ? h0Var.M(l90Var) : h0Var.t0(l90Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-456272562, i11, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2283)");
            }
            i90.m(l90Var, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, androidx.compose.runtime.internal.a0.e(1905952188, true, new a(this.f24632a), h0Var, 54), h0Var, (i11 & 14) | 805306368, 255);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(l90 l90Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(l90Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f24634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f24635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.vector.d f24637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f24638e;

        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.vector.d f24639a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f24640b;

            a(androidx.compose.ui.graphics.vector.d dVar, String str) {
                this.f24639a = dVar;
                this.f24640b = str;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1301085432, i10, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2287)");
                }
                ni.p(this.f24639a, this.f24640b, null, 0L, h0Var, 0, 12);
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

        p(Function0<Unit> function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.vector.d dVar, String str) {
            this.f24634a = function0;
            this.f24635b = g0Var;
            this.f24636c = z10;
            this.f24637d = dVar;
            this.f24638e = str;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1124908186, i10, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2286)");
            }
            ei.D(this.f24634a, this.f24635b, this.f24636c, null, null, null, androidx.compose.runtime.internal.a0.e(-1301085432, true, new a(this.f24637d, this.f24638e), h0Var, 54), h0Var, 1572864, 56);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n*L\n2208#1:2306,6\n*E\n"})
    static final class q implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f24642b;

        q(String str, u7 u7Var) {
            this.f24641a = str;
            this.f24642b = u7Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.k.f35977b.getClass();
            androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35978c);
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
                androidx.compose.runtime.j0.Q(619076006, i10, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2204)");
            }
            String str = this.f24641a;
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(str);
            final String str2 = this.f24641a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.x9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.q.h(str2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), this.f24642b.u(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262136);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n95#2,10:2307\n106#2:2349\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2348\n347#4,9:2323\n356#4:2343\n357#4,2:2346\n4206#5,6:2335\n105#6:2344\n102#6:2345\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n*L\n2221#1:2306\n2221#1:2307,10\n2221#1:2349\n2221#1:2317,6\n2221#1:2332,3\n2221#1:2341,2\n2221#1:2348\n2221#1:2323,9\n2221#1:2343\n2221#1:2346,2\n2221#1:2335,6\n2226#1:2344\n2233#1:2345\n*E\n"})
    static final class r implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f24643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f24644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f24645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f24646d;

        r(Function0<Unit> function0, boolean z10, Function0<Unit> function02, boolean z11) {
            this.f24643a = function0;
            this.f24644b = z10;
            this.f24645c = function02;
            this.f24646d = z11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-128317193, i10, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2220)");
            }
            Function0<Unit> function0 = this.f24643a;
            boolean z10 = this.f24644b;
            Function0<Unit> function02 = this.f24645c;
            boolean z11 = this.f24646d;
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
            p2.a.C0178a c0178a = p2.a.C0178a.f23384a;
            l9.g0(function0, c0178a.a(), androidx.compose.material3.internal.m3.b(qs.b.f26552x, h0Var, 0), null, z10, h0Var, 0, 8);
            l9.g0(function02, c0178a.b(), androidx.compose.material3.internal.m3.b(qs.b.f26551w, h0Var, 0), null, z11, h0Var, 0, 8);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements Function4<androidx.compose.animation.k, hd, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f24647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f24648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f24649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f24650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ IntRange f24652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b8 f24653g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ xw f24654h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ u7 f24655i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f24656j;

        /* JADX WARN: Multi-variable type inference failed */
        s(Long l10, long j10, Function1<? super Long, Unit> function1, Function1<? super Long, Unit> function12, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var) {
            this.f24647a = l10;
            this.f24648b = j10;
            this.f24649c = function1;
            this.f24650d = function12;
            this.f24651e = h1Var;
            this.f24652f = intRange;
            this.f24653g = b8Var;
            this.f24654h = xwVar;
            this.f24655i = u7Var;
            this.f24656j = k0Var;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.animation.k kVar, hd hdVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(kVar, hdVar.i(), h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.animation.k kVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1838500091, i11, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DatePicker.kt:1498)");
            }
            hd.f22490b.getClass();
            if (i10 == hd.f22491c) {
                h0Var.N(1567031954);
                l9.N(this.f24647a, this.f24648b, this.f24649c, this.f24650d, this.f24651e, this.f24652f, this.f24653g, this.f24654h, this.f24655i, h0Var, 0);
                h0Var.J();
            } else if (i10 == hd.f22492d) {
                h0Var.N(1567050592);
                q7.g(this.f24647a, this.f24649c, this.f24651e, this.f24652f, this.f24653g, this.f24654h, this.f24655i, this.f24656j, h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(1334373351);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n*L\n2158#1:2306\n2158#1:2307,8\n2158#1:2351\n2158#1:2315,6\n2158#1:2330,3\n2158#1:2339,2\n2158#1:2350\n2158#1:2321,9\n2158#1:2341\n2158#1:2348,2\n2158#1:2333,6\n2162#1:2342,6\n*E\n"})
    static final class t implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f24658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f24660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24661e;

        t(String str, u7 u7Var, boolean z10, boolean z11, boolean z12) {
            this.f24657a = str;
            this.f24658b = u7Var;
            this.f24659c = z10;
            this.f24660d = z11;
            this.f24661e = z12;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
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
                androidx.compose.runtime.j0.Q(-564400443, i10, -1, "androidx.compose.material3.Year.<anonymous> (DatePicker.kt:2157)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(aVar, 0.0f, 1, null);
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            String str = this.f24657a;
            u7 u7Var = this.f24658b;
            boolean z10 = this.f24659c;
            boolean z11 = this.f24660d;
            boolean z12 = this.f24661e;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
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
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new y9();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0);
            long jM = u7Var.H(z10, z11, z12, h0Var, 0).getValue().M();
            androidx.compose.ui.text.style.l.f37047b.getClass();
            q50.t(str, g0VarC, jM, null, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.l.h(androidx.compose.ui.text.style.l.f37050e), 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 261112);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n*L\n2087#1:2306,6\n*E\n"})
    static final class u implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f24663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ IntRange f24664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f24665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u7 f24666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f24667f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ xw f24668g;

        /* JADX INFO: compiled from: DatePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n*L\n1#1,2305:1\n1282#2,6:2306\n108#3:2312\n29#4:2313\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n*L\n2100#1:2306,6\n2104#1:2312\n2103#1:2313\n*E\n"})
        static final class a implements Function4<androidx.compose.foundation.lazy.grid.g0, Integer, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IntRange f24669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.h1 f24670b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f24671c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f24672d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<Integer, Unit> f24673e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ xw f24674f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ u7 f24675g;

            /* JADX WARN: Multi-variable type inference failed */
            a(IntRange intRange, androidx.compose.material3.internal.h1 h1Var, int i10, int i11, Function1<? super Integer, Unit> function1, xw xwVar, u7 u7Var) {
                this.f24669a = intRange;
                this.f24670b = h1Var;
                this.f24671c = i10;
                this.f24672d = i11;
                this.f24673e = function1;
                this.f24674f = xwVar;
                this.f24675g = u7Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit h(Function1 function1, int i10) {
                function1.invoke(Integer.valueOf(i10));
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.grid.g0 g0Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
                e(g0Var, num.intValue(), h0Var, num2.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void e(androidx.compose.foundation.lazy.grid.g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
                int i12;
                if ((i11 & 48) == 0) {
                    i12 = i11 | (h0Var.T(i10) ? 32 : 16);
                } else {
                    i12 = i11;
                }
                if (!h0Var.r((i12 & org.objectweb.asm.w.F2) != 144, i12 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(674613074, i12, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2088)");
                }
                final int iJ = this.f24669a.j() + i10;
                String strC = d4.c(iJ, 0, 0, false, this.f24670b.l(), 7, null);
                g0.a aVar = androidx.compose.ui.g0.O;
                c0.x xVar = c0.x.f68207a;
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.u9.q(aVar, xVar.J(), xVar.I());
                boolean z10 = iJ == this.f24671c;
                boolean z11 = iJ == this.f24672d;
                boolean zM = h0Var.M(this.f24673e) | h0Var.T(iJ);
                final Function1<Integer, Unit> function1 = this.f24673e;
                Object objR0 = h0Var.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.material3.aa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return l9.u.a.h(function1, iJ);
                        }
                    };
                    h0Var.h0(objR0);
                }
                this.f24674f.getClass();
                l9.A0(strC, g0VarQ, z10, z11, (Function0) objR0, true, String.format(androidx.compose.material3.internal.m3.b(qs.b.f26544p, h0Var, 0), Arrays.copyOf(new Object[]{strC}, 1)), this.f24675g, h0Var, 48);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        u(androidx.compose.material3.internal.h1 h1Var, long j10, IntRange intRange, androidx.compose.ui.g0 g0Var, u7 u7Var, Function1<? super Integer, Unit> function1, xw xwVar) {
            this.f24662a = h1Var;
            this.f24663b = j10;
            this.f24664c = intRange;
            this.f24665d = g0Var;
            this.f24666e = u7Var;
            this.f24667f = function1;
            this.f24668g = xwVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(IntRange intRange, androidx.compose.material3.internal.h1 h1Var, int i10, int i11, Function1 function1, xw xwVar, u7 u7Var, androidx.compose.foundation.lazy.grid.g1 g1Var) {
            androidx.compose.foundation.lazy.grid.g1.k(g1Var, CollectionsKt.b2(intRange), null, null, null, new androidx.compose.runtime.internal.z(674613074, true, new a(intRange, h1Var, i10, i11, function1, xwVar, u7Var)), 14, null);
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
                androidx.compose.runtime.j0.Q(1301915789, i10, -1, "androidx.compose.material3.YearPicker.<anonymous> (DatePicker.kt:2070)");
            }
            androidx.compose.material3.internal.h1 h1Var = this.f24662a;
            final int iN = h1Var.o(h1Var.p()).n();
            final int iN2 = this.f24662a.n(this.f24663b).n();
            androidx.compose.foundation.lazy.grid.y1 y1VarJ = androidx.compose.foundation.lazy.grid.f2.j(Math.max(0, (iN2 - this.f24664c.j()) - 3), 0, h0Var, 0, 2);
            b.C0077b c0077b = new b.C0077b(3);
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.y.d(this.f24665d, this.f24666e.g(), null, 2, null);
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            t.f fVarU = tVar.u();
            t.f fVarG = tVar.G(l9.f24556g);
            boolean zT0 = h0Var.t0(this.f24664c) | h0Var.t0(this.f24662a) | h0Var.T(iN2) | h0Var.T(iN) | h0Var.M(this.f24667f) | h0Var.M(this.f24668g) | h0Var.M(this.f24666e);
            final IntRange intRange = this.f24664c;
            final androidx.compose.material3.internal.h1 h1Var2 = this.f24662a;
            final Function1<Integer, Unit> function1 = this.f24667f;
            final xw xwVar = this.f24668g;
            final u7 u7Var = this.f24666e;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.z9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.u.h(intRange, h1Var2, iN2, iN, function1, xwVar, u7Var, (androidx.compose.foundation.lazy.grid.g1) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.lazy.grid.p.k(c0077b, g0VarD, y1VarJ, null, false, fVarG, fVarU, null, false, null, (Function1) objR0, h0Var, 1769472, 0, 920);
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

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n96#2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n*L\n2263#1:2306\n2265#1:2307\n*E\n"})
    static final class v implements Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f24677b;

        /* JADX WARN: Multi-variable type inference failed */
        v(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10) {
            this.f24676a = function2;
            this.f24677b = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
            String strB;
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1899489890, i10, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2256)");
            }
            this.f24676a.invoke(h0Var, 0);
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.w(aVar, t3.f27369a.t()), h0Var, 6);
            androidx.compose.ui.graphics.vector.d dVarA = p2.b.f23388a.a();
            if (this.f24677b) {
                h0Var.N(1509384391);
                strB = androidx.compose.material3.internal.m3.b(qs.b.f26549u, h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(1509478662);
                strB = androidx.compose.material3.internal.m3.b(qs.b.f26553y, h0Var, 0);
                h0Var.J();
            }
            ni.p(dVarA, strB, androidx.compose.ui.draw.b0.a(aVar, this.f24677b ? 180.0f : 0.0f), 0L, h0Var, 0, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(f9Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class w<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f24678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f24679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f24680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ IntRange f24681d;

        /* JADX WARN: Multi-variable type inference failed */
        w(androidx.compose.foundation.lazy.o1 o1Var, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange) {
            this.f24678a = o1Var;
            this.f24679b = function1;
            this.f24680c = h1Var;
            this.f24681d = intRange;
        }

        public final Object a(int i10, Continuation<? super Unit> continuation) {
            int I = this.f24678a.I() / 12;
            this.f24679b.invoke(new Long(this.f24680c.m(this.f24681d.j() + I, (this.f24678a.I() % 12) + 1).m()));
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Number) obj).intValue(), continuation);
        }
    }

    static {
        float f10 = 12;
        f24552c = f10;
        f24553d = androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, f10, f10, 3, null);
        float f11 = 24;
        float f12 = 16;
        f24554e = androidx.compose.foundation.layout.d8.j(f11, f12, f10, 0.0f, 8, null);
        f24555f = androidx.compose.foundation.layout.d8.j(f11, 0.0f, f10, f10, 2, null);
        f24556g = f12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void A0(final String str, final androidx.compose.ui.g0 g0Var, final boolean z10, final boolean z11, final Function0<Unit> function0, final boolean z12, final String str2, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        String str3;
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1153850597);
        if ((i10 & 6) == 0) {
            str3 = str;
            i11 = (h0VarA0.M(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function0) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.P(z12) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1153850597, i11, -1, "androidx.compose.material3.Year (DatePicker.kt:2128)");
            }
            boolean z13 = ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objR0 = h0VarA0.r0();
            if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = (!z11 || z10) ? null : androidx.compose.foundation.m1.a(c0.x.f68207a.p(), u7Var.C());
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.l1 l1Var = (androidx.compose.foundation.l1) objR0;
            boolean z14 = (3670016 & i11) == 1048576;
            Object objR02 = h0VarA0.r0();
            if (z14 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.u8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.B0(str2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0Var, true, (Function1) objR02);
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.x.f68207a.O(), h0VarA0, 6);
            int i12 = i11 >> 6;
            int i13 = i12 & 14;
            long jM = u7Var.G(z10, z12, h0VarA0, ((i11 >> 15) & 896) | i13 | ((i11 >> 12) & org.objectweb.asm.w.Y1)).getValue().M();
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-564400443, true, new t(str3, u7Var, z11, z10, z12), h0VarA0, 54);
            int i14 = i13 | ((i11 >> 9) & org.objectweb.asm.w.Y1) | (i12 & 7168);
            h0Var2 = h0VarA0;
            t10.d(z10, function0, g0VarE, z12, j5VarI, jM, 0L, 0.0f, 0.0f, l1Var, null, gVarE, h0Var2, i14, 48, 1472);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.C0(str, g0Var, z10, z11, function0, z12, str2, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.d2(k0Var, new androidx.compose.ui.text.f(str, null, 2, null));
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(String str, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, Function0 function0, boolean z12, String str2, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        A0(str, g0Var, z10, z11, function0, z12, str2, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void D0(final androidx.compose.ui.g0 g0Var, final long j10, final Function1<? super Integer, Unit> function1, final xw xwVar, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1286899812);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(xwVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1286899812, i11, -1, "androidx.compose.material3.YearPicker (DatePicker.kt:2068)");
            }
            q50.o(ma0.e(c0.x.f68207a.K(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(1301915789, true, new u(h1Var, j10, intRange, g0Var, u7Var, function1, xwVar), h0VarA0, 54), h0VarA0, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.E0(g0Var, j10, function1, xwVar, h1Var, intRange, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(androidx.compose.ui.g0 g0Var, long j10, Function1 function1, xw xwVar, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        D0(g0Var, j10, function1, xwVar, h1Var, intRange, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void F0(final Function0<Unit> function0, final boolean z10, androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-709923073);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i11 & 8) == 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
            } else {
                androidx.compose.ui.g0 g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-709923073, i12, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2247)");
                }
                g0Var2 = g0Var3;
                b4.p(function02, g0Var2, false, androidx.compose.foundation.shape.o.k(), t3.f27369a.G(0L, ((androidx.compose.ui.graphics.h2) h0VarA0.f0(f7.a())).M(), 0L, 0L, h0VarA0, 24576, 13), null, null, null, null, androidx.compose.runtime.internal.a0.e(1899489890, true, new v(function2, z10), h0VarA0, 54), h0VarA0, (i12 & 14) | 807075840 | ((i12 >> 3) & org.objectweb.asm.w.Y1), 388);
                h0VarA0 = h0VarA0;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            final androidx.compose.ui.g0 g0Var4 = g0Var2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return l9.G0(function0, z10, g0Var4, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= androidx.media3.exoplayer.i5.R0;
        g0Var2 = g0Var;
        if ((i11 & 8) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var42 = g0Var2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(Function0 function0, boolean z10, androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        F0(function0, z10, g0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void I(@qd.l final androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.l final u7 u7Var, @qd.l final androidx.compose.ui.text.v4 v4Var, final float f10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        u7 u7Var2;
        androidx.compose.ui.text.v4 v4Var2;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1539132883);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            function25 = function2;
            i11 |= h0VarA0.t0(function25) ? 32 : 16;
        } else {
            function25 = function2;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            function26 = function22;
            i11 |= h0VarA0.t0(function26) ? 256 : 128;
        } else {
            function26 = function22;
        }
        if ((i10 & 3072) == 0) {
            function27 = function23;
            i11 |= h0VarA0.t0(function27) ? 2048 : 1024;
        } else {
            function27 = function23;
        }
        if ((i10 & 24576) == 0) {
            u7Var2 = u7Var;
            i11 |= h0VarA0.M(u7Var2) ? 16384 : 8192;
        } else {
            u7Var2 = u7Var;
        }
        if ((196608 & i10) == 0) {
            v4Var2 = v4Var;
            i11 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
        } else {
            v4Var2 = v4Var;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1539132883, i11, -1, "androidx.compose.material3.DateEntryContainer (DatePicker.kt:1351)");
            }
            int i12 = i11;
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(g0Var, c0.x.f68207a.e(), 0.0f, 0.0f, 0.0f, 14, null);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new g9();
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.y.d(androidx.compose.ui.semantics.y.f(g0VarA, false, (Function1) objR0, 1, null), u7Var2.g(), null, 2, null);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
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
            V(androidx.compose.ui.g0.O, function2, u7Var2.A(), u7Var2.t(), f10, androidx.compose.runtime.internal.a0.e(-1658370654, true, new a(function26, function27, function25, u7Var2, v4Var2), h0VarA0, 54), h0VarA0, (i12 & org.objectweb.asm.w.Y1) | 196614 | (57344 & (i12 >> 6)));
            h0Var2 = h0VarA0;
            if (androidx.compose.foundation.r0.a((i12 >> 21) & 14, function24, h0Var2)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.J(g0Var, function2, function22, function23, u7Var, v4Var, f10, function24, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function2 function23, u7 u7Var, androidx.compose.ui.text.v4 v4Var, float f10, Function2 function24, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        I(g0Var, function2, function22, function23, u7Var, v4Var, f10, function24, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.B1(k0Var, true);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(@qd.l final ba baVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m b8 b8Var, @qd.m u7 u7Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z10, @qd.m androidx.compose.ui.focus.k0 k0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        u7 u7Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        boolean z11;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final b8 b8Var2;
        final androidx.compose.ui.focus.k0 k0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final u7 u7Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        b8 b8Var3;
        u7 u7VarI;
        int i17;
        boolean z13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        boolean z14;
        u7 u7Var4;
        androidx.compose.ui.g0 g0Var4;
        int i18;
        androidx.compose.ui.focus.k0 k0Var3;
        b8 b8Var4;
        androidx.compose.runtime.internal.g gVarE;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1105472031);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(baVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                if ((i11 & 4) != 0) {
                    i19 = 128;
                    i12 |= i19;
                } else {
                    if ((i10 & 512) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var)) {
                        i19 = 256;
                    }
                    i12 |= i19;
                }
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    u7Var2 = u7Var;
                    int i21 = h0VarA0.M(u7Var2) ? 2048 : 1024;
                    i12 |= i21;
                } else {
                    u7Var2 = u7Var;
                }
                i12 |= i21;
            } else {
                u7Var2 = u7Var;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    function2E = function2;
                    i12 |= h0VarA0.t0(function2E) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        function23 = function22;
                        i12 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            z11 = z10;
                            i12 |= h0VarA0.P(z11) ? 1048576 : 524288;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.M(k0Var) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i20 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i11 & 4) != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = y7.l(y7.f29124a, null, null, null, 7, null);
                                        h0VarA0.h0(objR0);
                                    }
                                    b8Var3 = (b8) objR0;
                                    i12 &= -897;
                                } else {
                                    b8Var3 = b8Var;
                                }
                                if ((i11 & 8) != 0) {
                                    u7VarI = y7.f29124a.i(h0VarA0, 6);
                                    i12 &= -7169;
                                } else {
                                    u7VarI = u7Var2;
                                }
                                if (i13 != 0) {
                                    i17 = 54;
                                    function2E = androidx.compose.runtime.internal.a0.e(1655706771, true, new b(baVar, u7VarI), h0VarA0, 54);
                                    z13 = true;
                                } else {
                                    i17 = 54;
                                    z13 = true;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E2 = i14 != 0 ? androidx.compose.runtime.internal.a0.e(1439279037, z13, new c(baVar, b8Var3, u7VarI), h0VarA0, i17) : function23;
                                if (i15 != 0) {
                                    z11 = true;
                                }
                                if (i16 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new androidx.compose.ui.focus.k0();
                                        h0VarA0.h0(objR02);
                                    }
                                    int i22 = i12;
                                    k0Var3 = (androidx.compose.ui.focus.k0) objR02;
                                    z14 = z11;
                                    u7Var4 = u7VarI;
                                    i18 = i22;
                                    function23 = function2E2;
                                    function25 = function2E;
                                    g0Var4 = g0Var2;
                                } else {
                                    function23 = function2E2;
                                    function25 = function2E;
                                    z14 = z11;
                                    u7Var4 = u7VarI;
                                    g0Var4 = g0Var2;
                                    i18 = i12;
                                    k0Var3 = k0Var;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 4) != 0) {
                                    i12 &= -897;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                b8Var3 = b8Var;
                                i18 = i12;
                                function25 = function2E;
                                z14 = z11;
                                k0Var3 = k0Var;
                                g0Var4 = g0Var2;
                                u7Var4 = u7Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                            }
                            boolean zM = h0VarA0.M(baVar.getLocale());
                            Object objR03 = h0VarA0.r0();
                            if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR03 = baVar instanceof m2 ? ((m2) baVar).l() : new androidx.compose.material3.internal.i1(baVar.getLocale());
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.material3.internal.h1 h1Var = (androidx.compose.material3.internal.h1) objR03;
                            if (z14) {
                                h0VarA0.N(-690551113);
                                b8Var4 = b8Var3;
                                gVarE = androidx.compose.runtime.internal.a0.e(-1483431603, true, new d(baVar, u7Var4), h0VarA0, 54);
                                h0VarA0.J();
                            } else {
                                b8Var4 = b8Var3;
                                h0VarA0.N(-690163489);
                                h0VarA0.J();
                                gVarE = null;
                            }
                            androidx.compose.runtime.internal.g gVar = gVarE;
                            c0.x xVar = c0.x.f68207a;
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(xVar.v(), h0VarA0, 6);
                            float fS = xVar.s();
                            androidx.compose.ui.focus.k0 k0Var4 = k0Var3;
                            b8 b8Var5 = b8Var4;
                            int i23 = i18 >> 9;
                            h0Var2 = h0VarA0;
                            I(g0Var4, function25, function23, gVar, u7Var4, v4VarE, fS, androidx.compose.runtime.internal.a0.e(-1346903698, true, new e(baVar, h1Var, b8Var4, u7Var4, k0Var4), h0VarA0, 54), h0Var2, ((i18 >> 3) & 14) | 14155776 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | ((i18 << 3) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            b8Var2 = b8Var5;
                            k0Var2 = k0Var4;
                            z12 = z14;
                            g0Var3 = g0Var4;
                            function24 = function25;
                            u7Var3 = u7Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            b8Var2 = b8Var;
                            k0Var2 = k0Var;
                            g0Var3 = g0Var2;
                            u7Var3 = u7Var2;
                            function24 = function2E;
                            z12 = z11;
                        }
                        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26 = function23;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.d8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return l9.M(baVar, g0Var3, b8Var2, u7Var3, function24, function26, z12, k0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    z11 = z10;
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    }
                    final Function2 function262 = function23;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function22;
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                z11 = z10;
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                }
                final Function2 function2622 = function23;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2E = function2;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            function23 = function22;
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            z11 = z10;
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            final Function2 function26222 = function23;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        function2E = function2;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        function23 = function22;
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        z11 = z10;
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        final Function2 function262222 = function23;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(ba baVar, androidx.compose.ui.g0 g0Var, b8 b8Var, u7 u7Var, Function2 function2, Function2 function22, boolean z10, androidx.compose.ui.focus.k0 k0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        L(baVar, g0Var, b8Var, u7Var, function2, function22, z10, k0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void N(final Long l10, final long j10, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function12, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-434467002);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(l10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function12) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(xwVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-434467002, i11, -1, "androidx.compose.material3.DatePickerContent (DatePicker.kt:1537)");
            }
            androidx.compose.material3.internal.l1 l1VarN = h1Var.n(j10);
            int iO = l1VarN.o(intRange);
            if (iO < 0) {
                iO = 0;
            }
            final androidx.compose.foundation.lazy.o1 o1VarF = androidx.compose.foundation.lazy.t1.f(iO, 0, h0VarA0, 0, 2);
            Integer numValueOf = Integer.valueOf(iO);
            boolean zM = h0VarA0.M(o1VarF) | h0VarA0.T(iO);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new f(o1VarF, iO, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.i(numValueOf, (Function2) objR0, h0VarA0, 0);
            Object objR02 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR02);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
            Object[] objArr = new Object[0];
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = new x8();
                h0VarA0.h0(objR03);
            }
            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR03, h0VarA0, 48);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            t.n nVarY = tVar.y();
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar3.u(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar2);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            int i12 = i11;
            Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar4.g());
            float f10 = f24552c;
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(aVar2, f10, 0.0f, 2, null);
            boolean zG = o1VarF.g();
            boolean zL = o1VarF.l();
            boolean zP = P(e5Var);
            String strA = b8Var.a(Long.valueOf(j10), h1Var.l());
            if (strA == null) {
                strA = "-";
            }
            boolean zT0 = h0VarA0.t0(r0Var) | h0VarA0.M(o1VarF);
            String str = strA;
            Object objR04 = h0VarA0.r0();
            if (zT0 || objR04 == aVar.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material3.y8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return l9.R(r0Var, o1VarF);
                    }
                };
                h0VarA0.h0(objR04);
            }
            Function0 function0 = (Function0) objR04;
            boolean zT02 = h0VarA0.t0(r0Var) | h0VarA0.M(o1VarF);
            Object objR05 = h0VarA0.r0();
            if (zT02 || objR05 == aVar.a()) {
                objR05 = new Function0() { // from class: androidx.compose.material3.a9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return l9.S(r0Var, o1VarF);
                    }
                };
                h0VarA0.h0(objR05);
            }
            Function0 function02 = (Function0) objR05;
            boolean zM2 = h0VarA0.M(e5Var);
            Object objR06 = h0VarA0.r0();
            if (zM2 || objR06 == aVar.a()) {
                objR06 = new Function0() { // from class: androidx.compose.material3.b9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return l9.T(e5Var);
                    }
                };
                h0VarA0.h0(objR06);
            }
            Function0 function03 = (Function0) objR06;
            int i13 = i12 & 234881024;
            m0(g0VarU, zG, zL, zP, str, function0, function02, function03, u7Var, h0VarA0, i13 | 6);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, aVar2);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar4.b();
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar4.g());
            androidx.compose.ui.g0 g0VarU2 = androidx.compose.foundation.layout.d8.u(aVar2, f10, 0.0f, 2, null);
            androidx.compose.ui.layout.f1 f1VarB2 = androidx.compose.foundation.layout.p0.b(tVar.y(), aVar3.u(), h0VarA0, 0);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarU2);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar4.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B3);
            } else {
                h0VarA0.v();
            }
            Function2 function2A3 = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarB2, h0VarA0, z0VarU3);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar4.g());
            x0(u7Var, h1Var, h0VarA0, ((i12 >> 24) & 14) | ((i12 >> 9) & org.objectweb.asm.w.Y1));
            e0(o1VarF, l10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, h0VarA0, ((i12 << 3) & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128) | i13);
            h0VarA0.y();
            c0.h1 h1Var2 = c0.h1.DefaultEffects;
            androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var2, h0VarA0, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
            androidx.compose.animation.core.z0 z0VarB3 = jm.b(h1Var2, h0VarA0, 6);
            androidx.compose.animation.p.j(((Boolean) e5Var.getValue()).booleanValue(), androidx.compose.ui.draw.l.b(aVar2), androidx.compose.animation.l0.n(z0VarB3, null, false, null, 14, null).c(androidx.compose.animation.l0.o(z0VarB, 0.6f)), androidx.compose.animation.l0.D(z0VarB3, null, false, null, 14, null).d(androidx.compose.animation.l0.r(z0VarB2, 0.0f, 2, null)), null, androidx.compose.runtime.internal.a0.e(1193716082, true, new i(j10, e5Var, r0Var, o1VarF, intRange, l1VarN, xwVar, h1Var, u7Var), h0VarA0, 54), h0VarA0, 196656, 16);
            h0VarA0 = h0VarA0;
            if (androidx.compose.material3.h.a(h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.U(l10, j10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.e5 O() {
        return androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.lazy.o1 o1Var) {
        kotlinx.coroutines.k.f(r0Var, null, null, new g(o1Var, null), 3, null);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    private static final String R0(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(502032503, i10, -1, "androidx.compose.material3.dayContentDescription (DatePicker.kt:1972)");
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            h0Var.N(974450583);
            if (z12) {
                h0Var.N(1416909399);
                sb2.append(androidx.compose.material3.internal.m3.b(qs.b.I, h0Var, 0));
                h0Var.J();
            } else if (z13) {
                h0Var.N(1416913397);
                sb2.append(androidx.compose.material3.internal.m3.b(qs.b.F, h0Var, 0));
                h0Var.J();
            } else if (z14) {
                h0Var.N(1416917332);
                sb2.append(androidx.compose.material3.internal.m3.b(qs.b.E, h0Var, 0));
                h0Var.J();
            } else {
                h0Var.N(974832875);
                h0Var.J();
            }
            h0Var.J();
        } else {
            h0Var.N(974838827);
            h0Var.J();
        }
        if (z11) {
            h0Var.N(1416920485);
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append(androidx.compose.material3.internal.m3.b(qs.b.A, h0Var, 0));
            h0Var.J();
        } else {
            h0Var.N(975029291);
            h0Var.J();
        }
        String string = sb2.length() == 0 ? null : sb2.toString();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.lazy.o1 o1Var) {
        kotlinx.coroutines.k.f(r0Var, null, null, new h(o1Var, null), 3, null);
        return Unit.f107790a;
    }

    public static final float S0() {
        return f24552c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.runtime.e5 e5Var) {
        e5Var.setValue(Boolean.valueOf(!P(e5Var)));
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.foundation.layout.g8 T0() {
        return f24553d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Long l10, long j10, Function1 function1, Function1 function12, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        N(l10, j10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final float U0() {
        return f24551b;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void V(@qd.l final androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final long j10, final long j11, final float f10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2020490761);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.U(j11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.R(f10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2020490761, i11, -1, "androidx.compose.material3.DatePickerHeader (DatePicker.kt:1677)");
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null).w3(function2 != null ? androidx.compose.foundation.layout.u9.b(androidx.compose.ui.g0.O, 0.0f, f10, 1, null) : androidx.compose.ui.g0.O);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.s(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 6);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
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
            if (function2 != null) {
                h0VarA0.N(396894187);
                androidx.compose.material3.internal.k3.b(j10, ma0.e(c0.x.f68207a.x(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(1344395458, true, new j(function2), h0VarA0, 54), h0VarA0, ((i11 >> 6) & 14) | androidx.media3.exoplayer.i5.R0);
                h0VarA0.J();
            } else {
                h0VarA0.N(397163267);
                h0VarA0.J();
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j11)), function22, h0VarA0, androidx.compose.runtime.h6.f30453i | ((i11 >> 12) & org.objectweb.asm.w.Y1));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.W(g0Var, function2, j10, j11, f10, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float V0() {
        return f24550a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(androidx.compose.ui.g0 g0Var, Function2 function2, long j10, long j11, float f10, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        V(g0Var, function2, j10, j11, f10, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final int W0(@qd.l IntRange intRange) {
        return ((intRange.l() - intRange.j()) + 1) * 12;
    }

    @qd.l
    public static final ba X(@qd.l Locale locale, @qd.m Long l10, @qd.m Long l11, @qd.l IntRange intRange, int i10, @qd.l xw xwVar) {
        return new ea(l10, l11, intRange, i10, xwVar, locale, null);
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final ba X0(@qd.m Long l10, @qd.m Long l11, @qd.m IntRange intRange, int i10, @qd.m xw xwVar, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 1) != 0) {
            l10 = null;
        }
        final Long l12 = l10;
        final Long l13 = (i12 & 2) != 0 ? l12 : l11;
        if ((i12 & 4) != 0) {
            intRange = y7.f29124a.q();
        }
        final IntRange intRange2 = intRange;
        if ((i12 & 8) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        final int i13 = i10;
        if ((i12 & 16) != 0) {
            xwVar = y7.f29124a.m();
        }
        final xw xwVar2 = xwVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2065763010, i11, -1, "androidx.compose.material3.rememberDatePickerState (DatePicker.kt:373)");
        }
        final Locale localeA = c4.a(h0Var, 0);
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<ea, Object> d0VarC = ea.f21672i.c(xwVar2, localeA);
        boolean z10 = true;
        boolean zT0 = ((((i11 & 14) ^ 6) > 4 && h0Var.M(l12)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(l13)) || (i11 & 48) == 32) | h0Var.t0(intRange2) | ((((i11 & 7168) ^ 3072) > 2048 && h0Var.T(i13)) || (i11 & 3072) == 2048);
        if ((((57344 & i11) ^ 24576) <= 16384 || !h0Var.M(xwVar2)) && (i11 & 24576) != 16384) {
            z10 = false;
        }
        boolean zT02 = zT0 | z10 | h0Var.t0(localeA);
        Object objR0 = h0Var.r0();
        if (zT02 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Object obj = new Function0() { // from class: androidx.compose.material3.e8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return l9.Y0(l12, l13, intRange2, i13, xwVar2, localeA);
                }
            };
            h0Var.h0(obj);
            objR0 = obj;
        }
        ea eaVar = (ea) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        eaVar.m(xwVar2);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eaVar;
    }

    public static ba Y(Locale locale, Long l10, Long l11, IntRange intRange, int i10, xw xwVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            l10 = null;
        }
        if ((i11 & 4) != 0) {
            l11 = l10;
        }
        if ((i11 & 8) != 0) {
            intRange = y7.f29124a.q();
        }
        if ((i11 & 16) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        if ((i11 & 32) != 0) {
            xwVar = y7.f29124a.m();
        }
        xw xwVar2 = xwVar;
        IntRange intRange2 = intRange;
        return X(locale, l10, l11, intRange2, i10, xwVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ea Y0(Long l10, Long l11, IntRange intRange, int i10, xw xwVar, Locale locale) {
        return new ea(l10, l11, intRange, i10, xwVar, locale, null);
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void Z(final String str, final androidx.compose.ui.g0 g0Var, final boolean z10, final Function0<Unit> function0, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str2, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        boolean z15;
        boolean z16;
        boolean z17;
        u7 u7Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-945355136);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function0) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            z15 = z11;
            i11 |= h0VarA0.P(z15) ? 16384 : 8192;
        } else {
            z15 = z11;
        }
        if ((196608 & i10) == 0) {
            z16 = z12;
            i11 |= h0VarA0.P(z16) ? 131072 : 65536;
        } else {
            z16 = z12;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.P(z13) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            z17 = z14;
            i11 |= h0VarA0.P(z17) ? 8388608 : 4194304;
        } else {
            z17 = z14;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.M(str2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((805306368 & i10) == 0) {
            u7Var2 = u7Var;
            i11 |= h0VarA0.M(u7Var2) ? 536870912 : 268435456;
        } else {
            u7Var2 = u7Var;
        }
        if (h0VarA0.r((306783379 & i11) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-945355136, i11, -1, "androidx.compose.material3.Day (DatePicker.kt:2003)");
            }
            boolean z18 = (234881024 & i11) == 67108864;
            Object objR0 = h0VarA0.r0();
            if (z18 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.h8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.a0(str2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0Var, true, (Function1) objR0);
            c0.x xVar = c0.x.f68207a;
            int i12 = i11 >> 6;
            t10.d(z10, function0, g0VarE, z12, dx.i(xVar.g(), h0VarA0, 6), u7Var2.e(z10, z16, z15, h0VarA0, (i12 & 14) | ((i11 >> 12) & org.objectweb.asm.w.Y1) | (i12 & 896) | ((i11 >> 18) & 7168)).getValue().M(), 0L, 0.0f, 0.0f, (!z13 || z10) ? null : androidx.compose.foundation.m1.a(xVar.p(), u7Var.C()), null, androidx.compose.runtime.internal.a0.e(1126347158, true, new k(str, u7Var, z13, z10, z17, z12), h0VarA0, 54), h0VarA0, i12 & 7294, 48, 1472);
            h0VarA0 = h0VarA0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.b0(str, g0Var, z10, function0, z11, z12, z13, z14, str2, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @qd.m
    public static final Object Z0(@qd.l final androidx.compose.foundation.lazy.o1 o1Var, @qd.l Function1<? super Long, Unit> function1, @qd.l androidx.compose.material3.internal.h1 h1Var, @qd.l IntRange intRange, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        Object objCollect = ((kotlinx.coroutines.flow.a) androidx.compose.runtime.t8.z(new Function0() { // from class: androidx.compose.material3.d9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(l9.f(o1Var));
            }
        })).collect(new w(o1Var, function1, h1Var, intRange), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.d2(k0Var, new androidx.compose.ui.text.f(str, null, 2, null));
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    private static final int a1(androidx.compose.foundation.lazy.o1 o1Var) {
        return o1Var.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(String str, androidx.compose.ui.g0 g0Var, boolean z10, Function0 function0, boolean z11, boolean z12, boolean z13, boolean z14, String str2, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        Z(str, g0Var, z10, function0, z11, z12, z13, z14, str2, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void c0(@qd.l final androidx.compose.ui.g0 g0Var, final int i10, @qd.l final Function1<? super hd, Unit> function1, @qd.l final u7 u7Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1461252485);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.M(u7Var) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1461252485, i12, -1, "androidx.compose.material3.DisplayModeToggleButton (DatePicker.kt:1406)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(u7Var.t())), androidx.compose.runtime.internal.a0.e(-1734512197, true, new l(i10, function1, g0Var), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.d0(g0Var, i10, function1, u7Var, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(androidx.compose.ui.g0 g0Var, int i10, Function1 function1, u7 u7Var, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c0(g0Var, i10, function1, u7Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void e0(androidx.compose.foundation.lazy.o1 o1Var, final Long l10, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function12, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Long l11;
        Function1<? super Long, Unit> function13;
        xw xwVar2;
        u7 u7Var2;
        Object nVar;
        final androidx.compose.foundation.lazy.o1 o1Var2 = o1Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1994757941);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(o1Var2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            l11 = l10;
            i11 |= h0VarA0.M(l11) ? 32 : 16;
        } else {
            l11 = l10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            function13 = function1;
            i11 |= h0VarA0.t0(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function12) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            xwVar2 = xwVar;
            i11 |= h0VarA0.M(xwVar2) ? 8388608 : 4194304;
        } else {
            xwVar2 = xwVar;
        }
        if ((100663296 & i10) == 0) {
            u7Var2 = u7Var;
            i11 |= h0VarA0.M(u7Var2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        } else {
            u7Var2 = u7Var;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1994757941, i11, -1, "androidx.compose.material3.HorizontalMonthsList (DatePicker.kt:1711)");
            }
            androidx.compose.material3.internal.g1 g1VarP = h1Var.p();
            boolean zM = h0VarA0.M(intRange);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = h1Var.m(intRange.j(), 1);
                h0VarA0.h0(objR0);
            }
            int i12 = i11;
            q50.o(ma0.e(c0.x.f68207a.i(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(1504086906, true, new m(o1Var2, intRange, h1Var, (androidx.compose.material3.internal.l1) objR0, function13, g1VarP, l11, b8Var, xwVar2, u7Var2), h0VarA0, 54), h0VarA0, 48);
            int i13 = i12 & 14;
            boolean zT0 = (i13 == 4) | ((i12 & 7168) == 2048) | h0VarA0.t0(h1Var) | h0VarA0.t0(intRange);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                o1Var2 = o1Var;
                nVar = new n(o1Var2, function12, h1Var, intRange, null);
                h0VarA0.h0(nVar);
            } else {
                nVar = objR02;
                o1Var2 = o1Var;
            }
            androidx.compose.runtime.y1.i(o1Var2, (Function2) nVar, h0VarA0, i13);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.f0(o1Var2, l10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static int f(androidx.compose.foundation.lazy.o1 o1Var) {
        return o1Var.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.foundation.lazy.o1 o1Var, Long l10, Function1 function1, Function1 function12, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        e0(o1Var, l10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g0(final Function0<Unit> function0, final androidx.compose.ui.graphics.vector.d dVar, final String str, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.graphics.vector.d dVar2;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-368059805);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                dVar2 = dVar;
                i12 |= h0VarA0.M(dVar2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.M(str) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                    } else {
                        androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z13 = i14 != 0 ? true : z11;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-368059805, i12, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                        }
                        v80 v80Var = v80.f28161a;
                        t80.f27559b.getClass();
                        androidx.compose.ui.g0 g0Var5 = g0Var4;
                        boolean z14 = z13;
                        i90.x(v80Var.o(t80.f27560c, 0.0f, h0VarA0, 390, 2), androidx.compose.runtime.internal.a0.e(-456272562, true, new o(str), h0VarA0, 54), i90.S(false, false, null, h0VarA0, 0, 7), null, null, false, false, false, androidx.compose.runtime.internal.a0.e(-1124908186, true, new p(function02, g0Var5, z14, dVar2, str), h0VarA0, 54), h0VarA0, 100663344, 248);
                        h0VarA0 = h0VarA0;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var5;
                        z12 = z14;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return l9.h0(function0, dVar, str, g0Var3, z12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                z11 = z10;
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            z11 = z10;
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        dVar2 = dVar;
        if ((i11 & 4) == 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        z11 = z10;
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(Function0 function0, androidx.compose.ui.graphics.vector.d dVar, String str, androidx.compose.ui.g0 g0Var, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g0(function0, dVar, str, g0Var, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e3  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i0(@qd.l final androidx.compose.material3.internal.l1 l1Var, @qd.l final Function1<? super Long, Unit> function1, final long j10, @qd.m final Long l10, @qd.m final Long l11, @qd.m final yw ywVar, @qd.l final b8 b8Var, @qd.l final xw xwVar, @qd.l final u7 u7Var, @qd.l final Locale locale, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.material3.internal.l1 l1Var2;
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        int i12;
        androidx.compose.ui.g0 g0VarD;
        int i13;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var3;
        int i16;
        boolean z10;
        int i17;
        boolean z11;
        boolean z12;
        Locale locale2 = locale;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-333300603);
        if ((i10 & 6) == 0) {
            l1Var2 = l1Var;
            i11 = (h0VarA0.M(l1Var2) ? 4 : 2) | i10;
        } else {
            l1Var2 = l1Var;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(l10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(l11) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(ywVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(xwVar) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.t0(locale2) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-333300603, i11, -1, "androidx.compose.material3.Month (DatePicker.kt:1844)");
            }
            if (ywVar != null) {
                h0VarA0.N(606579709);
                g0.a aVar = androidx.compose.ui.g0.O;
                i12 = 458752;
                boolean z13 = ((i11 & org.objectweb.asm.w.f117652d) == 131072) | ((234881024 & i11) == 67108864);
                Object objR0 = h0VarA0.r0();
                if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.o8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return l9.j0(ywVar, u7Var, (androidx.compose.ui.graphics.drawscope.c) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                g0VarD = androidx.compose.ui.draw.q.d(aVar, (Function1) objR0);
                h0VarA0.J();
            } else {
                i12 = 458752;
                h0VarA0.N(606771165);
                h0VarA0.J();
                g0VarD = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.l(androidx.compose.ui.g0.O, f24550a * 6).w3(g0VarD);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.u(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 6);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            Object obj = null;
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            h0VarA0.N(-680088486);
            int i18 = 0;
            int i19 = 0;
            while (i19 < 6) {
                androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, obj);
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.u(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 54);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarH);
                g.a aVar3 = androidx.compose.ui.node.g.S;
                int i20 = i18;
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
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarE, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                h0VarA0.N(1542622325);
                int i21 = i20;
                int i22 = 0;
                while (i22 < 7) {
                    if (i21 >= l1Var2.i()) {
                        if (i21 >= l1Var2.l() + l1Var2.i()) {
                            i13 = i21;
                            i14 = i22;
                            i15 = i19;
                            h0Var3 = h0VarA0;
                            i16 = i11;
                            h0Var3.N(576825328);
                            g0.a aVar4 = androidx.compose.ui.g0.O;
                            c0.x xVar = c0.x.f68207a;
                            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.layout.u9.A(aVar4, xVar.h(), xVar.f(), 0.0f, 0.0f, 12, null), ((androidx.compose.ui.unit.i) h0Var3.f0(xi.g())).u(), ((androidx.compose.ui.unit.i) h0Var3.f0(xi.g())).u()), h0Var3, 0);
                            h0Var3.J();
                        } else {
                            h0VarA0.N(577914947);
                            int i23 = i21 - l1Var2.i();
                            i13 = i21;
                            i14 = i22;
                            final long jM = (((long) i23) * androidx.compose.material3.internal.j1.f23309b) + l1Var2.m();
                            boolean z14 = jM == j10;
                            if (l10 != null && jM == l10.longValue()) {
                                i16 = i11;
                                z10 = true;
                            } else {
                                i16 = i11;
                                z10 = false;
                            }
                            boolean z15 = l11 != null && jM == l11.longValue();
                            if (ywVar != null) {
                                h0VarA0.N(578361347);
                                i17 = i23;
                                boolean zU = ((i16 & i12) == 131072) | h0VarA0.U(jM);
                                Object objR02 = h0VarA0.r0();
                                if (zU || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    if (jM < (l10 != null ? l10.longValue() : Long.MAX_VALUE)) {
                                        z12 = false;
                                        i15 = i19;
                                        objR02 = androidx.compose.runtime.y8.g(Boolean.valueOf(z12), null, 2, null);
                                        h0VarA0.h0(objR02);
                                    } else {
                                        if (jM <= (l11 != null ? l11.longValue() : Long.MIN_VALUE)) {
                                            z12 = true;
                                        }
                                        i15 = i19;
                                        objR02 = androidx.compose.runtime.y8.g(Boolean.valueOf(z12), null, 2, null);
                                        h0VarA0.h0(objR02);
                                    }
                                } else {
                                    i15 = i19;
                                }
                                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.e5) objR02).getValue()).booleanValue();
                                h0VarA0.J();
                                z11 = zBooleanValue;
                            } else {
                                i17 = i23;
                                i15 = i19;
                                h0VarA0.N(578890300);
                                h0VarA0.J();
                                z11 = false;
                            }
                            androidx.compose.runtime.h0 h0Var4 = h0VarA0;
                            String strR0 = R0(ywVar != null, z14, z10, z15, z11, h0Var4, 0);
                            boolean z16 = z14;
                            boolean z17 = z10;
                            boolean z18 = z15;
                            boolean z19 = z11;
                            String strC = b8Var.c(Long.valueOf(jM), locale2, true);
                            if (strC == null) {
                                strC = "";
                            }
                            String str = strC;
                            h0Var3 = h0Var4;
                            String strC2 = d4.c(i17 + 1, 0, 0, false, locale, 7, null);
                            g0.a aVar5 = androidx.compose.ui.g0.O;
                            boolean z20 = z17 || z18;
                            boolean zU2 = ((i16 & org.objectweb.asm.w.Y1) == 32) | h0Var3.U(jM);
                            Object objR03 = h0Var3.r0();
                            if (zU2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR03 = new Function0() { // from class: androidx.compose.material3.z8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return l9.k0(function1, jM);
                                    }
                                };
                                h0Var3.h0(objR03);
                            }
                            Function0 function0 = (Function0) objR03;
                            boolean zU3 = h0Var3.U(jM) | ((29360128 & i16) == 8388608);
                            Object objR04 = h0Var3.r0();
                            if (zU3 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                xwVar.getClass();
                                objR04 = true;
                                h0Var3.h0(objR04);
                            }
                            Z(strC2, aVar5, z20, function0, z17, ((Boolean) objR04).booleanValue(), z16, z19, strR0 != null ? androidx.camera.core.impl.utils.i.a(strR0, ", ", str) : str, u7Var, h0Var3, ((i16 << 3) & androidx.media3.common.z.J) | 48);
                            h0Var3.J();
                        }
                    }
                    i21 = i13 + 1;
                    l1Var2 = l1Var;
                    locale2 = locale;
                    i19 = i15;
                    i22 = i14 + 1;
                    i11 = i16;
                    h0VarA0 = h0Var3;
                }
                androidx.compose.runtime.h0 h0Var5 = h0VarA0;
                h0Var5.J();
                h0Var5.y();
                l1Var2 = l1Var;
                locale2 = locale;
                i19++;
                i18 = i21;
                obj = null;
            }
            h0Var2 = h0VarA0;
            h0Var2.J();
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return l9.l0(l1Var, function1, j10, l10, l11, ywVar, b8Var, xwVar, u7Var, locale, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static androidx.compose.animation.core.z0 j(androidx.compose.animation.core.z0 z0Var, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.v vVar2) {
        return z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(yw ywVar, u7 u7Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cb.C(cVar, ywVar, u7Var.k());
        cVar.d6();
        return Unit.f107790a;
    }

    public static int k(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(Function1 function1, long j10) {
        function1.invoke(Long.valueOf(j10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(androidx.compose.material3.internal.l1 l1Var, Function1 function1, long j10, Long l10, Long l11, yw ywVar, b8 b8Var, xw xwVar, u7 u7Var, Locale locale, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        i0(l1Var, function1, j10, l10, l11, ywVar, b8Var, xwVar, u7Var, locale, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void m0(final androidx.compose.ui.g0 g0Var, final boolean z10, final boolean z11, final boolean z12, final String str, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Function0<Unit> function04;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-773929258);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z12) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(str) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function0) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function02) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            function04 = function03;
            i11 |= h0VarA0.t0(function04) ? 8388608 : 4194304;
        } else {
            function04 = function03;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-773929258, i11, -1, "androidx.compose.material3.MonthsNavigation (DatePicker.kt:2191)");
            }
            androidx.compose.ui.g0 g0VarL = androidx.compose.foundation.layout.u9.l(androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null), f24551b);
            int i12 = i11;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(z12 ? androidx.compose.foundation.layout.t.f10416a.w() : androidx.compose.foundation.layout.t.f10416a.s(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarL);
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
            F0(function04, z12, null, androidx.compose.runtime.internal.a0.e(619076006, true, new q(str, u7Var), h0VarA0, 54), h0VarA0, ((i12 >> 21) & 14) | 3072 | ((i12 >> 6) & org.objectweb.asm.w.Y1), 4);
            if (z12) {
                h0VarA0.N(282432080);
                h0VarA0.J();
            } else {
                h0VarA0.N(281624840);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(u7Var.u())), androidx.compose.runtime.internal.a0.e(-128317193, true, new r(function02, z11, function0, z10), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.n0(g0Var, z10, z11, z12, str, function0, function02, function03, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, String str, Function0 function0, Function0 function02, Function0 function03, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        m0(g0Var, z10, z11, z12, str, function0, function02, function03, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void o0(final Long l10, final long j10, final int i10, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function12, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, final androidx.compose.ui.focus.k0 k0Var, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        Function1<? super Long, Unit> function13;
        androidx.compose.material3.internal.h1 h1Var2;
        IntRange intRange2;
        xw xwVar2;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2053685029);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(l10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.T(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.t0(function1) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            function13 = function12;
            i13 |= h0VarA0.t0(function13) ? 16384 : 8192;
        } else {
            function13 = function12;
        }
        if ((196608 & i11) == 0) {
            h1Var2 = h1Var;
            i13 |= h0VarA0.t0(h1Var2) ? 131072 : 65536;
        } else {
            h1Var2 = h1Var;
        }
        if ((1572864 & i11) == 0) {
            intRange2 = intRange;
            i13 |= h0VarA0.t0(intRange2) ? 1048576 : 524288;
        } else {
            intRange2 = intRange;
        }
        if ((12582912 & i11) == 0) {
            i13 |= (16777216 & i11) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            xwVar2 = xwVar;
            i13 |= h0VarA0.M(xwVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        } else {
            xwVar2 = xwVar;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.M(u7Var) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.M(k0Var) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 3) == 2) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2053685029, i13, i14, "androidx.compose.material3.SwitchableDateEntryContent (DatePicker.kt:1443)");
            }
            final int i15 = -((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).f8(48);
            final androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultEffects, h0VarA0, 6);
            final androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
            c0.h1 h1Var3 = c0.h1.DefaultSpatial;
            int i16 = i13;
            final androidx.compose.animation.core.z0 z0VarB3 = jm.b(h1Var3, h0VarA0, 6);
            final androidx.compose.animation.core.z0 z0VarB4 = jm.b(h1Var3, h0VarA0, 6);
            hd hdVarC = hd.c(i10);
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0VarA0.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar2.a()) {
                objR0 = new q8();
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            boolean zT0 = h0VarA0.t0(z0VarB3) | h0VarA0.t0(z0VarB) | h0VarA0.t0(z0VarB2) | h0VarA0.T(i15) | h0VarA0.t0(z0VarB4);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == aVar2.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.r8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return l9.q0(z0VarB3, z0VarB, z0VarB2, i15, z0VarB4, (androidx.compose.animation.m) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            h0Var2 = h0VarA0;
            androidx.compose.animation.i.b(hdVarC, g0VarF, (Function1) objR02, null, "DatePickerDisplayModeAnimation", null, androidx.compose.runtime.internal.a0.e(1838500091, true, new s(l10, j10, function1, function13, h1Var2, intRange2, b8Var, xwVar2, u7Var, k0Var), h0VarA0, 54), h0Var2, ((i16 >> 6) & 14) | 1597440, 40);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.w0(l10, j10, i10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.B1(k0Var, true);
        return Unit.f107790a;
    }

    public static int q(int i10, int i11) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.f0 q0(androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3, final int i10, final androidx.compose.animation.core.z0 z0Var4, androidx.compose.animation.m mVar) {
        int i11 = ((hd) mVar.j()).i();
        hd.f22490b.getClass();
        return mVar.k(i11 == hd.f22492d ? androidx.compose.animation.i.f(androidx.compose.animation.l0.I(z0Var, new k8()).c(androidx.compose.animation.l0.p(z0Var2, 0.0f, 2, null)), androidx.compose.animation.l0.r(z0Var3, 0.0f, 2, null).d(androidx.compose.animation.l0.O(z0Var, new Function1() { // from class: androidx.compose.material3.l8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i12 = i10;
                l9.q(i12, ((Integer) obj).intValue());
                return Integer.valueOf(i12);
            }
        }))) : androidx.compose.animation.i.f(androidx.compose.animation.l0.I(z0Var, new Function1() { // from class: androidx.compose.material3.m8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i12 = i10;
                l9.u(i12, ((Integer) obj).intValue());
                return Integer.valueOf(i12);
            }
        }).c(androidx.compose.animation.l0.p(z0Var2, 0.0f, 2, null)), androidx.compose.animation.l0.O(z0Var, new n8()).d(androidx.compose.animation.l0.r(z0Var3, 0.0f, 2, null))), androidx.compose.animation.i.c(true, new Function2() { // from class: androidx.compose.material3.p8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                androidx.compose.animation.core.z0 z0Var5 = z0Var4;
                l9.j(z0Var5, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.v) obj2);
                return z0Var5;
            }
        }));
    }

    private static final int r0(int i10) {
        return i10;
    }

    private static final int s0(int i10, int i11) {
        return i10;
    }

    private static final int t0(int i10, int i11) {
        return i10;
    }

    public static int u(int i10, int i11) {
        return i10;
    }

    private static final int u0(int i10) {
        return i10;
    }

    private static final androidx.compose.animation.core.z0 v0(androidx.compose.animation.core.z0 z0Var, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.v vVar2) {
        return z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(Long l10, long j10, int i10, Function1 function1, Function1 function12, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        o0(l10, j10, i10, function1, function12, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void x0(@qd.l final u7 u7Var, @qd.l final androidx.compose.material3.internal.h1 h1Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1849465391);
        int i11 = (i10 & 6) == 0 ? (h0VarA0.M(u7Var) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 32 : 16;
        }
        ?? r92 = 0;
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1849465391, i11, -1, "androidx.compose.material3.WeekDays (DatePicker.kt:1782)");
            }
            int iJ = h1Var.j();
            List<Pair<String, String>> listQ = h1Var.q();
            ArrayList arrayList = new ArrayList();
            int i12 = iJ - 1;
            int size = listQ.size();
            for (int i13 = i12; i13 < size; i13++) {
                arrayList.add(listQ.get(i13));
            }
            for (int i14 = 0; i14 < i12; i14++) {
                arrayList.add(listQ.get(i14));
            }
            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.x.f68207a.S(), h0VarA0, 6);
            androidx.compose.ui.e eVar = null;
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.b(androidx.compose.ui.g0.O, 0.0f, f24550a, 1, null), 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.u(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 54);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarH);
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
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            h0VarA0.N(24563235);
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                final Pair pair = (Pair) arrayList.get(i15);
                g0.a aVar2 = androidx.compose.ui.g0.O;
                boolean zM = h0VarA0.M(pair);
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.i9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return l9.y0(pair, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(aVar2, (Function1) objR0);
                c0.x xVar = c0.x.f68207a;
                androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.layout.u9.A(g0VarC, xVar.h(), xVar.f(), 0.0f, 0.0f, 12, null), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u(), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u());
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), r92);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, r92);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarY);
                g.a aVar3 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    ?? r32 = eVar;
                    androidx.compose.runtime.a0.r();
                    throw r32;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                String str = (String) pair.f();
                androidx.compose.ui.g0 g0VarH2 = androidx.compose.foundation.layout.u9.H(aVar2, eVar, false, 3, eVar);
                androidx.compose.runtime.h0 h0Var3 = h0VarA0;
                ArrayList arrayList2 = arrayList;
                long jD = u7Var.D();
                androidx.compose.ui.text.style.l.f37047b.getClass();
                q50.t(str, g0VarH2, jD, null, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.l.h(androidx.compose.ui.text.style.l.f37050e), 0L, 0, false, 0, 0, null, v4VarE, h0Var3, 48, 0, 130040);
                h0Var3.y();
                i15++;
                h0VarA0 = h0Var3;
                r92 = 0;
                arrayList = arrayList2;
                eVar = eVar;
            }
            h0Var2 = h0VarA0;
            h0Var2.J();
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l9.z0(u7Var, h1Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(Pair pair, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, (String) pair.e());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(u7 u7Var, androidx.compose.material3.internal.h1 h1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        x0(u7Var, h1Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}