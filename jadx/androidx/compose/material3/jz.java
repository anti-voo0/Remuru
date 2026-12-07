package androidx.compose.material3;

import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.layout.t2;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u009d\u0001\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u001f\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122#\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u008d\u0001\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u001f\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122#\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001f\u0010 Jï\u0001\u00101\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u001f\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122#\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\u0006\u0010.\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u00102JC\u00109\u001a\u00020\u0011*\u00020\u000f2\u0006\u00100\u001a\u00020/2\u0006\u00103\u001a\u00020\u00102\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020#H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\fH\u0007¢\u0006\u0004\b;\u0010<Js\u0010C\u001a\u00020\f2\b\b\u0002\u0010=\u001a\u00020\u00152\b\b\u0002\u0010'\u001a\u00020\u00152\b\b\u0002\u0010)\u001a\u00020\u00152\b\b\u0002\u0010&\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020\u00152\b\b\u0002\u0010>\u001a\u00020\u00152\b\b\u0002\u0010?\u001a\u00020\u00152\b\b\u0002\u0010@\u001a\u00020\u00152\b\b\u0002\u0010A\u001a\u00020\u00152\b\b\u0002\u0010B\u001a\u00020\u0015H\u0007¢\u0006\u0004\bC\u0010DJ?\u0010I\u001a\u00020\u00112\u0006\u0010F\u001a\u00020E2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJG\u0010K\u001a\u00020\u00112\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010H\u001a\u00020GH\u0001¢\u0006\u0004\bK\u0010LJ5\u0010O\u001a\u00020\u00112\u0006\u0010N\u001a\u00020M2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\bO\u0010PJ5\u0010Q\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\bQ\u0010RJ\u0093\u0001\u0010S\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\bS\u0010TJ\u009b\u0001\u0010U\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0001¢\u0006\u0004\bU\u0010VJ\u009d\u0001\u0010W\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\bW\u0010XJ5\u0010Y\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\bY\u0010ZJ\u0093\u0001\u0010[\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b[\u0010\\J\u009b\u0001\u0010]\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0001¢\u0006\u0004\b]\u0010^J)\u0010_\u001a\u00020\u0011*\u00020\u000f2\u0006\u00103\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0015¢\u0006\u0004\b_\u0010`R\u0017\u0010d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010cR\u0017\u0010g\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\be\u0010Y\u001a\u0004\bf\u0010cR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u00020\f*\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Landroidx/compose/material3/jz;", "", "<init>", "()V", "Landroidx/compose/material3/s00;", "sliderState", "Landroidx/compose/ui/unit/i;", "trackCornerSize", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/material3/jy;", "colors", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lo0/g;", "", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/h2;", "drawTick", "thumbTrackGapSize", "trackInsideCornerSize", "enableCornerShrinking", "isCentered", "Q", "(Landroidx/compose/material3/s00;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFZZLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/ct;", "rangeSliderState", "R", "(Landroidx/compose/material3/ct;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;I)V", "", "tickFractions", "", "activeRangeStart", "activeRangeEnd", "inactiveTrackColor", "activeTrackColor", "inactiveTickColor", "activeTickColor", "startThumbWidth", "startThumbHeight", "endThumbWidth", "endThumbHeight", "isRangeSlider", "Landroidx/compose/foundation/gestures/u3;", "orientation", "l0", "(Landroidx/compose/ui/graphics/drawscope/f;[FFFJJJJFFFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZZLandroidx/compose/foundation/gestures/u3;Z)V", "offset", "Lo0/n;", "size", "color", "startCornerRadius", "endCornerRadius", "n0", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/foundation/gestures/u3;JJJFF)V", "i0", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jy;", "thumbColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "j0", "(JJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/jy;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/unit/m;", "thumbSize", "B", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZJLandroidx/compose/runtime/h0;II)V", "C", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZJLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/n00;", "sliderPositions", "G", "(Landroidx/compose/material3/n00;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZLandroidx/compose/runtime/h0;II)V", "H", "(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZLandroidx/compose/runtime/h0;II)V", "N", "(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;II)V", "P", "(Landroidx/compose/material3/s00;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;II)V", "y", "(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFFLandroidx/compose/runtime/h0;II)V", "F", "(Landroidx/compose/material3/ct;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZLandroidx/compose/runtime/h0;II)V", "M", "(Landroidx/compose/material3/ct;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;II)V", "O", "(Landroidx/compose/material3/ct;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;II)V", "k0", "(Landroidx/compose/ui/graphics/drawscope/f;JFJ)V", "b", "q0", "()F", "TrackStopIndicatorSize", "c", "p0", "TickSize", "Landroidx/compose/ui/graphics/d4;", "d", "Landroidx/compose/ui/graphics/d4;", "trackPath", "Landroidx/compose/material3/o6;", "o0", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jy;", "defaultSliderColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 13 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 14 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 15 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 16 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n1#2:3224\n1282#3,6:3225\n1282#3,6:3231\n1282#3,6:3238\n1282#3,6:3244\n1282#3,6:3252\n1282#3,6:3258\n1282#3,6:3264\n1282#3,6:3270\n1282#3,6:3276\n1282#3,6:3282\n1282#3,6:3288\n1282#3,6:3294\n1282#3,6:3300\n1282#3,6:3306\n1282#3,6:3312\n1282#3,6:3318\n1282#3,6:3324\n1282#3,6:3330\n1282#3,6:3336\n60#4:3237\n60#4:3250\n60#4:3251\n61#5:3342\n57#5:3345\n57#5:3353\n57#5:3364\n61#5:3371\n57#5:3385\n57#5:3413\n57#5:3420\n61#5:3423\n61#5:3429\n57#5:3461\n57#5:3472\n61#5:3479\n61#5:3486\n57#5:3502\n57#5:3527\n61#5:3530\n57#5:3536\n61#5:3539\n57#5:3552\n57#5:3621\n61#5:3624\n61#5:3627\n70#6:3343\n60#6:3346\n70#6:3349\n60#6:3352\n60#6:3354\n53#6,3:3357\n53#6,3:3361\n60#6:3365\n53#6,3:3368\n70#6:3372\n53#6,3:3375\n60#6:3379\n53#6,3:3382\n60#6:3386\n70#6:3389\n53#6,3:3391\n70#6:3395\n53#6,3:3398\n53#6,3:3402\n53#6,3:3406\n53#6,3:3410\n60#6:3414\n53#6,3:3417\n60#6:3421\n70#6:3424\n53#6,3:3426\n70#6:3430\n53#6,3:3433\n60#6:3437\n53#6,3:3440\n70#6:3444\n53#6,3:3447\n70#6:3451\n53#6,3:3454\n53#6,3:3458\n60#6:3462\n53#6,3:3465\n53#6,3:3469\n60#6:3473\n53#6,3:3476\n70#6:3480\n53#6,3:3483\n70#6:3487\n53#6,3:3490\n60#6:3496\n53#6,3:3499\n60#6:3503\n70#6:3506\n53#6,3:3508\n70#6:3512\n53#6,3:3515\n53#6,3:3520\n53#6,3:3524\n60#6:3528\n70#6:3531\n53#6,3:3533\n60#6:3537\n70#6:3540\n53#6,3:3542\n70#6:3546\n53#6,3:3549\n60#6:3553\n70#6:3556\n53#6,3:3558\n60#6:3562\n60#6:3565\n70#6:3568\n53#6,3:3571\n60#6:3575\n60#6:3578\n70#6:3581\n53#6,3:3584\n60#6:3610\n70#6:3613\n53#6,3:3615\n60#6:3622\n70#6:3625\n70#6:3628\n22#7:3344\n22#7:3350\n22#7:3355\n22#7:3366\n22#7:3373\n22#7:3380\n22#7:3387\n22#7:3396\n22#7:3415\n22#7:3422\n22#7:3431\n22#7:3438\n22#7:3445\n22#7:3452\n22#7:3463\n22#7:3474\n22#7:3481\n22#7:3488\n22#7:3497\n22#7:3504\n22#7:3513\n22#7:3529\n22#7:3538\n22#7:3547\n22#7:3554\n22#7:3563\n22#7:3566\n22#7:3569\n22#7:3576\n22#7:3579\n22#7:3582\n22#7:3611\n22#7:3623\n22#7:3626\n22#7:3629\n113#8:3347\n69#9:3348\n65#9:3351\n65#9:3378\n69#9:3388\n69#9:3394\n65#9:3436\n69#9:3443\n69#9:3450\n65#9:3495\n69#9:3505\n69#9:3511\n69#9:3545\n69#9:3555\n65#9:3561\n65#9:3564\n69#9:3567\n65#9:3574\n65#9:3577\n69#9:3580\n65#9:3609\n69#9:3612\n30#10:3356\n30#10:3360\n30#10:3381\n30#10:3390\n30#10:3397\n30#10:3401\n30#10:3405\n30#10:3409\n30#10:3439\n30#10:3446\n30#10:3453\n30#10:3457\n30#10:3464\n30#10:3468\n30#10:3498\n30#10:3507\n30#10:3514\n30#10:3548\n30#10:3557\n30#10:3570\n30#10:3583\n30#10:3614\n33#11:3367\n33#11:3374\n33#11:3416\n33#11:3425\n33#11:3432\n33#11:3475\n33#11:3482\n33#11:3489\n33#11:3532\n33#11:3541\n13524#12,2:3493\n13526#12:3518\n10673#12:3587\n10923#12,3:3588\n10926#12,3:3598\n33#13:3519\n33#13:3523\n381#14,7:3591\n216#15:3601\n217#15:3620\n150#16,3:3602\n34#16,4:3605\n39#16:3618\n153#16:3619\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderDefaults\n*L\n1214#1:3225,6\n1215#1:3231,6\n1267#1:3238,6\n1268#1:3244,6\n1324#1:3252,6\n1435#1:3258,6\n1442#1:3264,6\n1491#1:3270,6\n1498#1:3276,6\n1545#1:3282,6\n1552#1:3288,6\n1602#1:3294,6\n1623#1:3300,6\n1723#1:3306,6\n1730#1:3312,6\n1774#1:3318,6\n1781#1:3324,6\n1818#1:3330,6\n1829#1:3336,6\n1230#1:3237\n1284#1:3250\n1286#1:3251\n1885#1:3342\n1885#1:3345\n1942#1:3353\n1948#1:3364\n1950#1:3371\n1964#1:3385\n1997#1:3413\n1999#1:3420\n1999#1:3423\n2001#1:3429\n2051#1:3461\n2058#1:3472\n2060#1:3479\n2062#1:3486\n2102#1:3502\n2127#1:3527\n2127#1:3530\n2135#1:3536\n2135#1:3539\n1327#1:3552\n1627#1:3621\n1629#1:3624\n1832#1:3627\n1885#1:3343\n1885#1:3346\n1922#1:3349\n1922#1:3352\n1942#1:3354\n1942#1:3357,3\n1944#1:3361,3\n1948#1:3365\n1948#1:3368,3\n1950#1:3372\n1950#1:3375,3\n1962#1:3379\n1962#1:3382,3\n1964#1:3386\n1964#1:3389\n1964#1:3391,3\n1966#1:3395\n1966#1:3398,3\n1989#1:3402,3\n1991#1:3406,3\n1993#1:3410,3\n1997#1:3414\n1997#1:3417,3\n1999#1:3421\n1999#1:3424\n1999#1:3426,3\n2001#1:3430\n2001#1:3433,3\n2013#1:3437\n2013#1:3440,3\n2015#1:3444\n2015#1:3447,3\n2017#1:3451\n2017#1:3454,3\n2049#1:3458,3\n2051#1:3462\n2051#1:3465,3\n2053#1:3469,3\n2058#1:3473\n2058#1:3476,3\n2060#1:3480\n2060#1:3483,3\n2062#1:3487\n2062#1:3490,3\n2100#1:3496\n2100#1:3499,3\n2102#1:3503\n2102#1:3506\n2102#1:3508,3\n2104#1:3512\n2104#1:3515,3\n2122#1:3520,3\n2123#1:3524,3\n2127#1:3528\n2127#1:3531\n2127#1:3533,3\n2135#1:3537\n2135#1:3540\n2135#1:3542,3\n1326#1:3546\n1326#1:3549,3\n1327#1:3553\n1327#1:3556\n1327#1:3558,3\n1335#1:3562\n1336#1:3565\n1337#1:3568\n1334#1:3571,3\n1342#1:3575\n1343#1:3578\n1344#1:3581\n1341#1:3584,3\n1361#1:3610\n1361#1:3613\n1361#1:3615,3\n1627#1:3622\n1629#1:3625\n1832#1:3628\n1885#1:3344\n1922#1:3350\n1942#1:3355\n1948#1:3366\n1950#1:3373\n1962#1:3380\n1964#1:3387\n1966#1:3396\n1997#1:3415\n1999#1:3422\n2001#1:3431\n2013#1:3438\n2015#1:3445\n2017#1:3452\n2051#1:3463\n2058#1:3474\n2060#1:3481\n2062#1:3488\n2100#1:3497\n2102#1:3504\n2104#1:3513\n2127#1:3529\n2135#1:3538\n1326#1:3547\n1327#1:3554\n1335#1:3563\n1336#1:3566\n1337#1:3569\n1342#1:3576\n1343#1:3579\n1344#1:3582\n1361#1:3611\n1627#1:3623\n1629#1:3626\n1832#1:3629\n1913#1:3347\n1922#1:3348\n1922#1:3351\n1962#1:3378\n1964#1:3388\n1966#1:3394\n2013#1:3436\n2015#1:3443\n2017#1:3450\n2100#1:3495\n2102#1:3505\n2104#1:3511\n1326#1:3545\n1327#1:3555\n1335#1:3561\n1336#1:3564\n1337#1:3567\n1342#1:3574\n1343#1:3577\n1344#1:3580\n1361#1:3609\n1361#1:3612\n1942#1:3356\n1944#1:3360\n1962#1:3381\n1964#1:3390\n1966#1:3397\n1989#1:3401\n1991#1:3405\n1993#1:3409\n2013#1:3439\n2015#1:3446\n2017#1:3453\n2049#1:3457\n2051#1:3464\n2053#1:3468\n2100#1:3498\n2102#1:3507\n2104#1:3514\n1326#1:3548\n1327#1:3557\n1334#1:3570\n1341#1:3583\n1361#1:3614\n1948#1:3367\n1950#1:3374\n1997#1:3416\n1999#1:3425\n2001#1:3432\n2058#1:3475\n2060#1:3482\n2062#1:3489\n2127#1:3532\n2135#1:3541\n2080#1:3493,2\n2080#1:3518\n1355#1:3587\n1355#1:3588,3\n1355#1:3598,3\n2122#1:3519\n2123#1:3523\n1355#1:3591,7\n1359#1:3601\n1359#1:3620\n1361#1:3602,3\n1361#1:3605,4\n1361#1:3618\n1361#1:3619\n*E\n"})
public final class jz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final jz f24009a = new jz();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.graphics.d4 f24012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f24013e = 0;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<androidx.compose.ui.graphics.drawscope.f, o0.g, androidx.compose.ui.graphics.h2, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24014a = new a();

        a() {
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
            jz jzVar = jz.f24009a;
            jzVar.k0(fVar, j10, jzVar.p0(), j11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar, androidx.compose.ui.graphics.h2 h2Var) {
            d(fVar, gVar.B(), h2Var.M());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", f = "Slider.kt", i = {}, l = {1216}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f24016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f24017c;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f24018a;

            a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f24018a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f24018a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f24018a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f24018a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f24018a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f24018a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f24018a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.interaction.j jVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f24016b = jVar;
            this.f24017c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f24016b, this.f24017c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24015a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f24016b.c();
                a aVar = new a(this.f24017c);
                this.f24015a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderDefaults$Thumb$3$1", f = "Slider.kt", i = {}, l = {1269}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f24020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f24021c;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f24022a;

            a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f24022a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f24022a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f24022a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f24022a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f24022a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f24022a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f24022a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.interaction.j jVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f24020b = jVar;
            this.f24021c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f24020b, this.f24021c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24019a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f24020b.c();
                a aVar = new a(this.f24021c);
                this.f24019a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<androidx.compose.ui.graphics.drawscope.f, o0.g, androidx.compose.ui.graphics.h2, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f24023a = new d();

        d() {
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
            jz jzVar = jz.f24009a;
            jzVar.k0(fVar, j10, jzVar.p0(), j11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar, androidx.compose.ui.graphics.h2 h2Var) {
            d(fVar, gVar.B(), h2Var.M());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<androidx.compose.ui.graphics.drawscope.f, o0.g, androidx.compose.ui.graphics.h2, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f24024a = new e();

        e() {
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
            jz jzVar = jz.f24009a;
            jzVar.k0(fVar, j10, jzVar.p0(), j11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar, androidx.compose.ui.graphics.h2 h2Var) {
            d(fVar, gVar.B(), h2Var.M());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function3<androidx.compose.ui.graphics.drawscope.f, o0.g, androidx.compose.ui.graphics.h2, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f24025a = new f();

        f() {
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
            jz jzVar = jz.f24009a;
            jzVar.k0(fVar, j10, jzVar.p0(), j11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar, androidx.compose.ui.graphics.h2 h2Var) {
            d(fVar, gVar.B(), h2Var.M());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function3<androidx.compose.ui.graphics.drawscope.f, o0.g, androidx.compose.ui.graphics.h2, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f24026a = new g();

        g() {
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
            jz jzVar = jz.f24009a;
            jzVar.k0(fVar, j10, jzVar.p0(), j11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar, androidx.compose.ui.graphics.h2 h2Var) {
            d(fVar, gVar.B(), h2Var.M());
            return Unit.f107790a;
        }
    }

    static {
        c0.m2 m2Var = c0.m2.f67505a;
        f24010b = m2Var.T();
        f24011c = m2Var.T();
        f24012d = androidx.compose.ui.graphics.c1.a();
    }

    private jz() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(jz jzVar, s00 s00Var, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f10, float f11, float f12, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.y(s00Var, g0Var, z10, jyVar, function2, function3, f10, f11, f12, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(jz jzVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.B(jVar, g0Var, jyVar, z10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(jz jzVar, androidx.compose.foundation.interaction.j jVar, s00 s00Var, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.C(jVar, s00Var, g0Var, jyVar, z10, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(long j10, n00 n00Var, long j11, long j12, long j13, androidx.compose.ui.graphics.drawscope.f fVar) {
        boolean z10 = fVar.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.e() >> 32)))) << 32);
        long j14 = jFloatToRawIntBits;
        long j15 = z10 ? jFloatToRawIntBits2 : j14;
        if (!z10) {
            j14 = jFloatToRawIntBits2;
        }
        float fVa = fVar.va(f24011c);
        float fVa2 = fVar.va(i00.o0());
        n5.a aVar = androidx.compose.ui.graphics.n5.f32807b;
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, j15, j14, fVa2, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
        int i10 = (int) (j15 >> 32);
        int i11 = (int) (j14 >> 32);
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((n00Var.a().e().floatValue() * (Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10))) + Float.intBitsToFloat(i10))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L);
        float fFloatValue = (n00Var.a().B().floatValue() * (Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10))) + Float.intBitsToFloat(i10);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.d0() & 4294967295L));
        long jFloatToRawIntBits4 = Float.floatToRawIntBits(fFloatValue);
        long jFloatToRawIntBits5 = ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
        aVar.getClass();
        long j16 = j15;
        long j17 = j14;
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j11, jFloatToRawIntBits5 | (jFloatToRawIntBits4 << 32), jFloatToRawIntBits3, fVa2, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
        float[] fArrB = n00Var.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = fArrB.length;
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrB[i12];
            Boolean boolValueOf = Boolean.valueOf(f10 > n00Var.a().e().floatValue() || f10 < n00Var.a().B().floatValue());
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f10));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
            List list = (List) entry.getValue();
            boolean z11 = zBooleanValue;
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            int i13 = 0;
            while (i13 < size) {
                long j18 = j16;
                long j19 = j17;
                arrayList2.add(o0.g.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (o0.h.h(j18, j19, ((Number) list.get(i13)).floatValue()) >> 32)))) << 32)));
                i13++;
                z11 = z11;
                size = size;
                j16 = j18;
                j17 = j19;
            }
            boolean z12 = z11;
            long j20 = j16;
            long j21 = j17;
            androidx.compose.ui.graphics.s4.f32897b.getClass();
            int i14 = androidx.compose.ui.graphics.s4.f32898c;
            long j22 = z12 ? j12 : j13;
            androidx.compose.ui.graphics.n5.f32807b.getClass();
            j16 = j20;
            j17 = j21;
            androidx.compose.ui.graphics.drawscope.f.P4(fVar, arrayList2, i14, j22, fVa, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(jz jzVar, n00 n00Var, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.G(n00Var, g0Var, jyVar, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(jz jzVar, s00 s00Var, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.H(s00Var, g0Var, jyVar, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(jz jzVar, ct ctVar, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.F(ctVar, g0Var, jyVar, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private final void Q(final s00 s00Var, final float f10, final androidx.compose.ui.g0 g0Var, final boolean z10, final jy jyVar, final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, final float f11, final float f12, final boolean z11, final boolean z12, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.ui.g0 g0VarI;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(133396521);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(s00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.M(jyVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.t0(function2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.P(z11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.P(z12) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(133396521, i12, i13, "androidx.compose.material3.SliderDefaults.TrackImpl (Slider.kt:1587)");
            }
            int i14 = i13;
            final long jO = jyVar.o(z10, false);
            int i15 = i12;
            final long jO2 = jyVar.o(z10, true);
            final long jN = jyVar.n(z10, false);
            final long jN2 = jyVar.n(z10, true);
            if (s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical) {
                g0VarI = androidx.compose.foundation.layout.u9.d(androidx.compose.foundation.layout.u9.B(g0Var, i00.o0()), 0.0f, 1, null);
                if (s00Var.q()) {
                    g0VarI = androidx.compose.ui.draw.c0.b(g0VarI, 1.0f, -1.0f);
                }
            } else {
                g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null), i00.o0());
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            int i16 = i15 & org.objectweb.asm.w.Y1;
            boolean zT0 = (i16 == 32) | h0VarA0.t0(s00Var);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function3() { // from class: androidx.compose.material3.vy
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return jz.S(f10, s00Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarW3 = g0VarI.w3(androidx.compose.ui.layout.v0.a(aVar, (Function3) objR0));
            boolean zT02 = (i16 == 32) | h0VarA0.t0(s00Var) | h0VarA0.U(jO) | h0VarA0.U(jO2) | h0VarA0.U(jN) | h0VarA0.U(jN2) | ((i15 & 29360128) == 8388608) | ((i15 & 234881024) == 67108864) | ((i15 & org.objectweb.asm.w.f117652d) == 131072) | ((i15 & 3670016) == 1048576) | ((i15 & androidx.media3.common.z.J) == 536870912) | ((i14 & 14) == 4);
            Object objR02 = h0VarA0.r0();
            if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                g0Var2 = g0VarW3;
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.xy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jz.U(f10, s00Var, jO, jO2, jN, jN2, f11, f12, function2, function3, z11, z12, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0Var2 = h0VarA0;
                h0Var2.h0(function1);
                objR02 = function1;
            } else {
                g0Var2 = g0VarW3;
                h0Var2 = h0VarA0;
            }
            androidx.compose.foundation.q1.e(g0Var2, (Function1) objR02, h0Var2, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jz.V(this.f29255a, s00Var, f10, g0Var, z10, jyVar, function2, function3, f11, f12, z11, z12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private final void R(final ct ctVar, final float f10, final androidx.compose.ui.g0 g0Var, final boolean z10, final jy jyVar, final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, final float f11, final float f12, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1719396904);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(ctVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(jyVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.R(f11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((i11 & 38347923) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1719396904, i11, -1, "androidx.compose.material3.SliderDefaults.TrackImpl (Slider.kt:1811)");
            }
            final long jO = jyVar.o(z10, false);
            int i12 = i11;
            final long jO2 = jyVar.o(z10, true);
            final long jN = jyVar.n(z10, false);
            final long jN2 = jyVar.n(z10, true);
            androidx.compose.ui.g0 g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var, 0.0f, 1, null), i00.o0());
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new fz();
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(g0VarI, (Function3) objR0);
            boolean zT0 = ((29360128 & i12) == 8388608) | ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(ctVar) | h0VarA0.U(jO) | h0VarA0.U(jO2) | h0VarA0.U(jN) | h0VarA0.U(jN2) | ((234881024 & i12) == 67108864) | ((458752 & i12) == 131072) | ((3670016 & i12) == 1048576);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == aVar.a()) {
                h0Var2 = h0VarA0;
                g0Var2 = g0VarA;
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.gz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jz.Y(f10, ctVar, jO, jO2, jN, jN2, f11, f12, function2, function3, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0Var2.h0(function1);
                objR02 = function1;
            } else {
                h0Var2 = h0VarA0;
                g0Var2 = g0VarA;
            }
            androidx.compose.foundation.q1.e(g0Var2, (Function1) objR02, h0Var2, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.hz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jz.Z(this.f22600a, ctVar, f10, g0Var, z10, jyVar, function2, function3, f11, f12, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 S(float f10, s00 s00Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        androidx.compose.ui.unit.i.f37235b.getClass();
        return h1Var.k9(t2VarZ0.w1(), t2VarZ0.t1(), MapsKt.k(new Pair(i00.m0(), Integer.valueOf(androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e) ? s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical ? t2VarZ0.w1() / 2 : t2VarZ0.t1() / 2 : h1Var.f8(f10)))), new Function1() { // from class: androidx.compose.material3.uy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jz.T(t2VarZ0, (t2.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(float f10, s00 s00Var, long j10, long j11, long j12, long j13, float f11, float f12, Function2 function2, Function3 function3, boolean z10, boolean z11, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fVa;
        androidx.compose.ui.unit.i.f37235b.getClass();
        if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e)) {
            fVa = (s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical ? Float.intBitsToFloat((int) (fVar.e() >> 32)) : Float.intBitsToFloat((int) (fVar.e() & 4294967295L))) / 2;
        } else {
            fVa = fVar.va(f10);
        }
        f24009a.l0(fVar, s00Var.u(), 0.0f, s00Var.j(), j10, j11, j12, j13, fVar.I4(0), fVar.I4(0), fVar.I4(s00Var.t()), fVar.I4(s00Var.s()), f11, f12, fVar.K4(fVa), function2, function3, false, z10, s00Var.n(), z11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(jz jzVar, s00 s00Var, float f10, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f11, float f12, boolean z11, boolean z12, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.Q(s00Var, f10, g0Var, z10, jyVar, function2, function3, f11, f12, z11, z12, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 W(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return h1Var.k9(t2VarZ0.w1(), t2VarZ0.t1(), MapsKt.k(new Pair(i00.m0(), Integer.valueOf(t2VarZ0.t1() / 2))), new Function1() { // from class: androidx.compose.material3.ny
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jz.X(t2VarZ0, (t2.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(float f10, ct ctVar, long j10, long j11, long j12, long j13, float f11, float f12, Function2 function2, Function3 function3, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.unit.i.f37235b.getClass();
        m0(f24009a, fVar, ctVar.w(), ctVar.h(), ctVar.g(), j10, j11, j12, j13, fVar.K4(ctVar.u()), fVar.K4(ctVar.t()), fVar.K4(ctVar.k()), fVar.K4(ctVar.j()), f11, f12, fVar.K4(androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e) ? Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) / 2 : fVar.va(f10)), function2, function3, true, false, null, false, 917504, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(jz jzVar, ct ctVar, float f10, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f11, float f12, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        jzVar.R(ctVar, f10, g0Var, z10, jyVar, function2, function3, f11, f12, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(jy jyVar, boolean z10, androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar) {
        jz jzVar = f24009a;
        long jO = jyVar.o(z10, true);
        jzVar.k0(fVar, gVar.B(), f24010b, jO);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(jz jzVar, s00 s00Var, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.N(s00Var, g0Var, z10, jyVar, function2, function3, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(jy jyVar, boolean z10, androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar) {
        jz jzVar = f24009a;
        long jO = jyVar.o(z10, true);
        jzVar.k0(fVar, gVar.B(), f24010b, jO);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(jz jzVar, ct ctVar, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.M(ctVar, g0Var, z10, jyVar, function2, function3, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(jy jyVar, boolean z10, androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar) {
        jz jzVar = f24009a;
        long jO = jyVar.o(z10, true);
        jzVar.k0(fVar, gVar.B(), f24010b, jO);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(jz jzVar, s00 s00Var, float f10, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f11, float f12, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.P(s00Var, f10, g0Var, z10, jyVar, function2, function3, f11, f12, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(jy jyVar, boolean z10, androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar) {
        jz jzVar = f24009a;
        long jO = jyVar.o(z10, true);
        jzVar.k0(fVar, gVar.B(), f24010b, jO);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(jz jzVar, ct ctVar, float f10, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, Function2 function2, Function3 function3, float f11, float f12, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        jzVar.O(ctVar, f10, g0Var, z10, jyVar, function2, function3, f11, f12, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l0(androidx.compose.ui.graphics.drawscope.f fVar, float[] fArr, float f10, float f11, long j10, long j11, long j12, long j13, float f12, float f13, float f14, float f15, float f16, float f17, float f18, Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, boolean z10, boolean z11, androidx.compose.foundation.gestures.u3 u3Var, boolean z12) {
        float f19;
        float f20;
        float f21;
        boolean z13;
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        float f22;
        long jFloatToRawIntBits2;
        long jFloatToRawIntBits3;
        float f23;
        float f24;
        float f25;
        long jFloatToRawIntBits4;
        int iFloatToRawIntBits2;
        long j14;
        long j15;
        float f26;
        float f27;
        float f28;
        float f29;
        float f30;
        float f31;
        ClosedFloatingPointRange closedFloatingPointRange;
        ClosedFloatingPointRange closedFloatingPointRange2;
        long jFloatToRawIntBits5;
        int iFloatToRawIntBits3;
        long jFloatToRawIntBits6;
        int iFloatToRawIntBits4;
        long jFloatToRawIntBits7;
        int iFloatToRawIntBits5;
        long jFloatToRawIntBits8;
        int iFloatToRawIntBits6;
        long jFloatToRawIntBits9;
        int iFloatToRawIntBits7;
        long j16;
        long j17;
        long jFloatToRawIntBits10;
        int iFloatToRawIntBits8;
        float fVa;
        float fVa2;
        float fVa3;
        androidx.compose.ui.graphics.drawscope.f fVar2 = fVar;
        boolean z14 = u3Var == androidx.compose.foundation.gestures.u3.Vertical;
        boolean z15 = fVar2.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
        boolean z16 = z15 && !z14;
        float fVa4 = fVar2.va(f18);
        long jE = fVar2.e();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (z14 ? jE & 4294967295L : jE >> 32));
        boolean z17 = Intrinsics.b(f10, ArraysKt.zc(fArr)) || Intrinsics.b(f10, ArraysKt.pi(fArr));
        float fA = ((fArr.length == 0) || (Intrinsics.b(f11, ArraysKt.zc(fArr)) || Intrinsics.b(f11, ArraysKt.pi(fArr)))) ? androidx.appcompat.graphics.drawable.d.a(fIntBitsToFloat, 0.0f, f11, 0.0f) : (((fIntBitsToFloat - 0.0f) - (2 * fVa4)) * f11) + 0.0f + fVa4;
        float fA2 = ((fArr.length == 0) || z17) ? androidx.appcompat.graphics.drawable.d.a(fIntBitsToFloat, 0.0f, f10, 0.0f) : (((fIntBitsToFloat - 0.0f) - (2 * fVa4)) * f10) + 0.0f + fVa4;
        float fVa5 = fVar2.va(f17);
        if (androidx.compose.ui.unit.i.f(f16, 0) > 0) {
            if (z14) {
                float f32 = 2;
                fVa = fVar2.va(f16) + (fVar2.va(f13) / f32);
                fVa2 = fVar2.va(f15) / f32;
                fVa3 = fVar2.va(f16);
            } else {
                float f33 = 2;
                fVa = fVar2.va(f16) + (fVar2.va(f12) / f33);
                fVa2 = fVar2.va(f14) / f33;
                fVa3 = fVar2.va(f16);
            }
            f19 = fVa3 + fVa2;
            f20 = fVa;
        } else {
            f19 = 0.0f;
            f20 = 0.0f;
        }
        long jD0 = fVar2.d0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (z14 ? jD0 & 4294967295L : jD0 >> 32));
        float f34 = f20 + 0.0f;
        if (z11) {
            if (!(fArr.length == 0)) {
            }
        } else {
            f34 += fVa4;
        }
        float fMin = z12 ? Math.min(fA, fIntBitsToFloat2) : fA2;
        if ((z12 || z10) && fMin > f34) {
            float f35 = z16 ? fVa5 : fVa4;
            float f36 = z16 ? fVa4 : fVa5;
            float f37 = fMin - f20;
            if (z16) {
                jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.e() >> 32)) - f37);
                f21 = 0.0f;
                iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                z13 = true;
            } else {
                f21 = 0.0f;
                z13 = true;
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            }
            long j18 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
            if (z14) {
                jFloatToRawIntBits2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.e() >> 32)));
                f22 = fIntBitsToFloat2;
                jFloatToRawIntBits3 = Float.floatToRawIntBits(f37 - f21);
            } else {
                f22 = fIntBitsToFloat2;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
                jFloatToRawIntBits2 = Float.floatToRawIntBits(f37 - f21);
                jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat3);
            }
            long j19 = (jFloatToRawIntBits3 & 4294967295L) | (jFloatToRawIntBits2 << 32);
            f23 = f22;
            f24 = fA;
            f25 = fIntBitsToFloat;
            fVar2 = fVar;
            n0(fVar2, u3Var, j18, j19, j10, f35, f36);
            if (z14) {
                jFloatToRawIntBits4 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.d0() >> 32)));
                iFloatToRawIntBits2 = Float.floatToRawIntBits(fVa4 + f21);
            } else if (z15) {
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (fVar2.e() >> 32)) - f21) - fVa4;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                long jFloatToRawIntBits11 = Float.floatToRawIntBits(fIntBitsToFloat4);
                long jFloatToRawIntBits12 = Float.floatToRawIntBits(fIntBitsToFloat5);
                j14 = jFloatToRawIntBits11 << 32;
                j15 = jFloatToRawIntBits12 & 4294967295L;
                long j20 = j14 | j15;
                if (function2 != null) {
                    function2.invoke(fVar2, o0.g.d(j20));
                    Unit unit = Unit.f107790a;
                }
            } else {
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                jFloatToRawIntBits4 = Float.floatToRawIntBits(fVa4 + f21);
                iFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat6);
            }
            j14 = jFloatToRawIntBits4 << 32;
            j15 = ((long) iFloatToRawIntBits2) & 4294967295L;
            long j202 = j14 | j15;
            if (function2 != null) {
            }
        } else {
            f23 = fIntBitsToFloat2;
            f24 = fA;
            f25 = fIntBitsToFloat;
            f21 = 0.0f;
            z13 = true;
        }
        float f38 = f25 - f19;
        if (z11) {
            if (!(fArr.length == 0 ? z13 : false)) {
            }
        } else {
            f38 -= fVa4;
        }
        float fMax = z12 ? Math.max(f24, f23) : f24;
        if (fMax < f38) {
            float f39 = z16 ? fVa4 : fVa5;
            float f40 = z16 ? fVa5 : fVa4;
            float f41 = fMax + f19;
            float f42 = f25 - f41;
            if (z14) {
                jFloatToRawIntBits8 = Float.floatToRawIntBits(f21);
                iFloatToRawIntBits6 = Float.floatToRawIntBits(f41);
            } else if (z15) {
                jFloatToRawIntBits8 = Float.floatToRawIntBits(f21);
                iFloatToRawIntBits6 = Float.floatToRawIntBits(f21);
            } else {
                jFloatToRawIntBits8 = Float.floatToRawIntBits(f41);
                iFloatToRawIntBits6 = Float.floatToRawIntBits(f21);
            }
            long j21 = (jFloatToRawIntBits8 << 32) | (((long) iFloatToRawIntBits6) & 4294967295L);
            if (z14) {
                long jFloatToRawIntBits13 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.e() >> 32)));
                long jFloatToRawIntBits14 = Float.floatToRawIntBits(f42);
                j16 = jFloatToRawIntBits13 << 32;
                j17 = jFloatToRawIntBits14 & 4294967295L;
            } else {
                if (!z15 || z10) {
                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (fVar2.e() & 4294967295L));
                    jFloatToRawIntBits9 = Float.floatToRawIntBits(f42);
                    iFloatToRawIntBits7 = Float.floatToRawIntBits(fIntBitsToFloat7);
                } else {
                    float fIntBitsToFloat8 = Float.intBitsToFloat((int) (fVar2.e() >> 32)) - f41;
                    float fIntBitsToFloat9 = Float.intBitsToFloat((int) (fVar2.e() & 4294967295L));
                    jFloatToRawIntBits9 = Float.floatToRawIntBits(fIntBitsToFloat8);
                    iFloatToRawIntBits7 = Float.floatToRawIntBits(fIntBitsToFloat9);
                }
                j16 = jFloatToRawIntBits9 << 32;
                j17 = ((long) iFloatToRawIntBits7) & 4294967295L;
            }
            n0(fVar2, u3Var, j21, j16 | j17, j10, f39, f40);
            if (z14) {
                jFloatToRawIntBits10 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.d0() >> 32)));
                iFloatToRawIntBits8 = Float.floatToRawIntBits(f25 - fVa4);
            } else if (z15) {
                float fIntBitsToFloat10 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                jFloatToRawIntBits10 = Float.floatToRawIntBits(fVa4);
                iFloatToRawIntBits8 = Float.floatToRawIntBits(fIntBitsToFloat10);
            } else {
                float fIntBitsToFloat11 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                jFloatToRawIntBits10 = Float.floatToRawIntBits(f25 - fVa4);
                iFloatToRawIntBits8 = Float.floatToRawIntBits(fIntBitsToFloat11);
            }
            long j22 = (jFloatToRawIntBits10 << 32) | (((long) iFloatToRawIntBits8) & 4294967295L);
            if (function2 != null) {
                function2.invoke(fVar2, o0.g.d(j22));
                Unit unit2 = Unit.f107790a;
            }
        }
        if (z12) {
            f26 = fMin + (fMin < f23 ? f20 : f21);
        } else {
            f26 = z10 ? fA2 + f20 : f21;
        }
        if (z12) {
            f27 = fMax - (fMax > f23 ? f19 : f21);
        } else {
            f27 = f24 - f19;
        }
        float f43 = (z16 || z12 || z10) ? fVa5 : fVa4;
        if (z16 && !z12 && !z10) {
            fVa5 = fVa4;
        }
        float f44 = (!z16 || z12 || z10) ? f27 - f26 : f27;
        if (z11) {
            if (fArr.length == 0 ? z13 : false) {
                f28 = f21;
            }
        } else {
            f28 = f43;
        }
        if (f44 > f28) {
            if (z14) {
                jFloatToRawIntBits6 = Float.floatToRawIntBits(f21);
                iFloatToRawIntBits4 = Float.floatToRawIntBits(f26);
            } else if (z15) {
                jFloatToRawIntBits6 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.e() >> 32)) - f27);
                iFloatToRawIntBits4 = Float.floatToRawIntBits(f21);
            } else {
                jFloatToRawIntBits6 = Float.floatToRawIntBits(f26);
                iFloatToRawIntBits4 = Float.floatToRawIntBits(f21);
            }
            long j23 = (jFloatToRawIntBits6 << 32) | (((long) iFloatToRawIntBits4) & 4294967295L);
            if (z14) {
                jFloatToRawIntBits7 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.e() >> 32)));
                iFloatToRawIntBits5 = Float.floatToRawIntBits(f44);
            } else if (!z15 || z12 || z10) {
                float fIntBitsToFloat12 = Float.intBitsToFloat((int) (fVar2.e() & 4294967295L));
                jFloatToRawIntBits7 = Float.floatToRawIntBits(f44);
                iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat12);
            } else {
                float fIntBitsToFloat13 = Float.intBitsToFloat((int) (fVar2.e() & 4294967295L));
                jFloatToRawIntBits7 = Float.floatToRawIntBits(f27);
                iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat13);
            }
            f29 = f26;
            f30 = f24;
            f31 = f27;
            n0(fVar2, u3Var, j23, (jFloatToRawIntBits7 << 32) | (((long) iFloatToRawIntBits5) & 4294967295L), j11, f43, fVa5);
        } else {
            f29 = f26;
            f30 = f24;
            f31 = f27;
        }
        float f45 = f21 + fVa4;
        float f46 = f25 - fVa4;
        ClosedFloatingPointRange closedFloatingPointRangeE = RangesKt.e(f29, f31);
        ClosedFloatingPointRange closedFloatingPointRangeE2 = RangesKt.e(f23 - f19, f23 + f19);
        ClosedFloatingPointRange closedFloatingPointRangeE3 = RangesKt.e(fA2 - f20, fA2 + f20);
        ClosedFloatingPointRange closedFloatingPointRangeE4 = RangesKt.e(f30 - f19, f30 + f19);
        int length = fArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            float f47 = fArr[i11];
            int i12 = i10 + 1;
            if (function2 == null || (((!z12 && !z10) || i10 != 0) && i10 != fArr.length - 1)) {
                float fR = androidx.compose.ui.util.f.r(f45, f46, f47);
                if ((z12 && closedFloatingPointRangeE2.b(Float.valueOf(fR))) || ((z10 && closedFloatingPointRangeE3.b(Float.valueOf(fR))) || closedFloatingPointRangeE4.b(Float.valueOf(fR)))) {
                    closedFloatingPointRange = closedFloatingPointRangeE2;
                    closedFloatingPointRange2 = closedFloatingPointRangeE3;
                } else {
                    if (z14) {
                        closedFloatingPointRange = closedFloatingPointRangeE2;
                        closedFloatingPointRange2 = closedFloatingPointRangeE3;
                        jFloatToRawIntBits5 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.d0() >> 32)));
                        iFloatToRawIntBits3 = Float.floatToRawIntBits(fR);
                    } else {
                        closedFloatingPointRange = closedFloatingPointRangeE2;
                        closedFloatingPointRange2 = closedFloatingPointRangeE3;
                        if (z15) {
                            float fIntBitsToFloat14 = Float.intBitsToFloat((int) (fVar2.e() >> 32)) - fR;
                            float fIntBitsToFloat15 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                            jFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat14);
                            iFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat15);
                        } else {
                            float fIntBitsToFloat16 = Float.intBitsToFloat((int) (fVar2.d0() & 4294967295L));
                            jFloatToRawIntBits5 = Float.floatToRawIntBits(fR);
                            iFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat16);
                        }
                    }
                    function3.r(fVar2, o0.g.d((jFloatToRawIntBits5 << 32) | (((long) iFloatToRawIntBits3) & 4294967295L)), androidx.compose.ui.graphics.h2.n(closedFloatingPointRangeE.b(Float.valueOf(fR)) ? j13 : j12));
                }
            }
            i11++;
            closedFloatingPointRangeE2 = closedFloatingPointRange;
            closedFloatingPointRangeE3 = closedFloatingPointRange2;
            i10 = i12;
        }
    }

    static /* synthetic */ void m0(jz jzVar, androidx.compose.ui.graphics.drawscope.f fVar, float[] fArr, float f10, float f11, long j10, long j11, long j12, long j13, float f12, float f13, float f14, float f15, float f16, float f17, float f18, Function2 function2, Function3 function3, boolean z10, boolean z11, androidx.compose.foundation.gestures.u3 u3Var, boolean z12, int i10, Object obj) {
        jzVar.l0(fVar, fArr, f10, f11, j10, j11, j12, j13, f12, f13, f14, f15, f16, f17, f18, function2, function3, z10, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? androidx.compose.foundation.gestures.u3.Horizontal : u3Var, (i10 & 524288) != 0 ? false : z12);
    }

    private final void n0(androidx.compose.ui.graphics.drawscope.f fVar, androidx.compose.foundation.gestures.u3 u3Var, long j10, long j11, long j12, float f10, float f11) {
        o0.l lVarC;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
        if (u3Var == androidx.compose.foundation.gestures.u3.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
            lVarC = o0.m.c(o0.k.c(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 >> 32));
            lVarC = o0.m.c(o0.k.c(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        androidx.compose.ui.graphics.d4 d4Var = f24012d;
        androidx.compose.ui.graphics.d4.A(d4Var, lVarC, null, 2, null);
        androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4Var, j12, 0.0f, null, null, 0, 60, null);
        d4Var.rewind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(jy jyVar, boolean z10, androidx.compose.ui.graphics.drawscope.f fVar, o0.g gVar) {
        jz jzVar = f24009a;
        long jO = jyVar.o(z10, true);
        jzVar.k0(fVar, gVar.B(), f24010b, jO);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(@qd.l final androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m jy jyVar, boolean z10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        jy jyVar2;
        int i13;
        boolean z11;
        int i14;
        long j11;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long j13;
        Object objR0;
        h0.a aVar;
        SnapshotStateList snapshotStateList;
        boolean z12;
        Object objR02;
        int i15;
        long jH;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-290277409);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(jVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jyVar2 = jyVar;
                    int i17 = h0VarA0.M(jyVar2) ? 256 : 128;
                    i12 |= i17;
                } else {
                    jyVar2 = jyVar;
                }
                i12 |= i17;
            } else {
                jyVar2 = jyVar;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        j11 = j10;
                        i12 |= h0VarA0.U(j11) ? 16384 : 8192;
                    }
                    if ((i11 & 32) == 0) {
                        i12 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i12 |= h0VarA0.M(this) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((i12 & 74899) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        j12 = j11;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i16 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i11 & 4) != 0) {
                                jy jyVarI0 = i0(h0VarA0, (i12 >> 15) & 14);
                                i12 &= -897;
                                jyVar2 = jyVarI0;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j13 = i00.f22656d;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-290277409, i12, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                            }
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = new SnapshotStateList();
                                h0VarA0.h0(objR0);
                            }
                            snapshotStateList = (SnapshotStateList) objR0;
                            int i18 = i12 & 14;
                            z12 = i18 == 4;
                            objR02 = h0VarA0.r0();
                            if (!z12 || objR02 == aVar.a()) {
                                objR02 = new b(jVar, snapshotStateList, null);
                                h0VarA0.h0(objR02);
                            }
                            androidx.compose.runtime.y1.i(jVar, (Function2) objR02, h0VarA0, i18);
                            if (snapshotStateList.isEmpty()) {
                                i15 = 2;
                                jH = androidx.compose.ui.unit.m.h(j13, androidx.compose.ui.unit.m.p(j13) / 2, 0.0f, 2, null);
                            } else {
                                i15 = 2;
                                jH = j13;
                            }
                            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.foundation.q3.b(androidx.compose.foundation.layout.u9.x(g0Var2, jH), jVar, false, i15, null), jyVar2.m(z11), dx.i(c0.m2.f67505a.z(), h0VarA0, 6)), h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j12 = j13;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                        }
                        j13 = j11;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                        }
                        snapshotStateList = (SnapshotStateList) objR0;
                        int i182 = i12 & 14;
                        if (i182 == 4) {
                        }
                        objR02 = h0VarA0.r0();
                        if (!z12) {
                            objR02 = new b(jVar, snapshotStateList, null);
                            h0VarA0.h0(objR02);
                            androidx.compose.runtime.y1.i(jVar, (Function2) objR02, h0VarA0, i182);
                            if (snapshotStateList.isEmpty()) {
                            }
                            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.foundation.q3.b(androidx.compose.foundation.layout.u9.x(g0Var2, jH), jVar, false, i15, null), jyVar2.m(z11), dx.i(c0.m2.f67505a.z(), h0VarA0, 6)), h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            j12 = j13;
                        }
                    }
                    final jy jyVar3 = jyVar2;
                    final boolean z13 = z11;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.py
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return jz.D(this.f26256a, jVar, g0Var3, jyVar3, z13, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                j11 = j10;
                if ((i11 & 32) == 0) {
                }
                if (h0VarA0.r((i12 & 74899) == 74898, i12 & 1)) {
                }
                final jy jyVar32 = jyVar2;
                final boolean z132 = z11;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            j11 = j10;
            if ((i11 & 32) == 0) {
            }
            if (h0VarA0.r((i12 & 74899) == 74898, i12 & 1)) {
            }
            final jy jyVar322 = jyVar2;
            final boolean z1322 = z11;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        j11 = j10;
        if ((i11 & 32) == 0) {
        }
        if (h0VarA0.r((i12 & 74899) == 74898, i12 & 1)) {
        }
        final jy jyVar3222 = jyVar2;
        final boolean z13222 = z11;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(@qd.l final androidx.compose.foundation.interaction.j jVar, @qd.l final s00 s00Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m jy jyVar, boolean z10, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        jy jyVar2;
        int i14;
        boolean z11;
        int i15;
        long j11;
        final long j12;
        final androidx.compose.ui.g0 g0Var3;
        final jy jyVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        jy jyVarI0;
        long j13;
        int i16;
        long jH;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-889714565);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(jVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(s00Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVar2 = jyVar;
                        int i17 = h0VarA0.M(jyVar2) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        jyVar2 = jyVar;
                    }
                    i12 |= i17;
                } else {
                    jyVar2 = jyVar;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                        j11 = j10;
                    } else {
                        j11 = j10;
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.U(j11) ? 131072 : 65536;
                        }
                    }
                    if ((i11 & 64) == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.M(this) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        h0VarA0.E();
                        j12 = j11;
                        g0Var3 = g0Var2;
                        jyVar3 = jyVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 8) != 0) {
                                jyVarI0 = i0(h0VarA0, (i12 >> 18) & 14);
                                i12 &= -7169;
                            } else {
                                jyVarI0 = jyVar2;
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if (i15 != 0) {
                                j11 = i00.f22656d;
                            }
                            j13 = j11;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            j13 = j11;
                            g0Var4 = g0Var2;
                            jyVarI0 = jyVar2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-889714565, i12, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1265)");
                        }
                        Object objR0 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new SnapshotStateList();
                            h0VarA0.h0(objR0);
                        }
                        SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
                        int i18 = i12 & 14;
                        boolean z12 = i18 == 4;
                        Object objR02 = h0VarA0.r0();
                        if (z12 || objR02 == aVar.a()) {
                            objR02 = new c(jVar, snapshotStateList, null);
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.runtime.y1.i(jVar, (Function2) objR02, h0VarA0, i18);
                        if (snapshotStateList.isEmpty()) {
                            i16 = 2;
                            jH = j13;
                        } else if (s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical) {
                            i16 = 2;
                            jH = androidx.compose.ui.unit.m.h(j13, 0.0f, androidx.compose.ui.unit.m.m(j13) / 2, 1, null);
                        } else {
                            i16 = 2;
                            jH = androidx.compose.ui.unit.m.h(j13, androidx.compose.ui.unit.m.p(j13) / 2, 0.0f, 2, null);
                        }
                        androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.foundation.q3.b(androidx.compose.foundation.layout.u9.x(g0Var4, jH), jVar, false, i16, null), jyVarI0.m(z11), dx.i(c0.m2.f67505a.z(), h0VarA0, 6)), h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        jyVar3 = jyVarI0;
                        j12 = j13;
                    }
                    final boolean z13 = z11;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.oy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return jz.E(this.f25731a, jVar, s00Var, g0Var3, jyVar3, z13, j12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                z11 = z10;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                if ((i11 & 64) == 0) {
                }
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                final boolean z132 = z11;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            z11 = z10;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            final boolean z1322 = z11;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        z11 = z10;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        final boolean z13222 = z11;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacyRangeSliderSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "Track(rangeSliderState, modifier, colors, enabled, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void F(final ct ctVar, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        jy jyVar2;
        int i13;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final jy jyVar3;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        jy jyVarI0;
        int i14;
        boolean z13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1617869097);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(ctVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jyVar2 = jyVar;
                    int i16 = h0VarA0.M(jyVar2) ? 256 : 128;
                    i12 |= i16;
                } else {
                    jyVar2 = jyVar;
                }
                i12 |= i16;
            } else {
                jyVar2 = jyVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.M(this) ? 16384 : 8192;
                }
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            jyVarI0 = i0(h0VarA0, (i12 >> 12) & 14);
                            i12 &= -897;
                        } else {
                            jyVarI0 = jyVar2;
                        }
                        i14 = i12;
                        if (i13 != 0) {
                            z13 = true;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1617869097, i14, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1688)");
                        }
                        androidx.compose.ui.g0 g0Var5 = g0Var4;
                        jyVar3 = jyVarI0;
                        M(ctVar, g0Var5, z13, jyVar3, null, null, i00.f22658f, i00.f22659g, h0VarA0, (i14 & 14) | 14155776 | (i14 & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896) | ((i14 << 3) & 7168) | ((i14 << 12) & 234881024), 48);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z12 = z13;
                        g0Var3 = g0Var5;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        g0Var4 = g0Var2;
                        jyVarI0 = jyVar2;
                        i14 = i12;
                    }
                    z13 = z11;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    androidx.compose.ui.g0 g0Var52 = g0Var4;
                    jyVar3 = jyVarI0;
                    M(ctVar, g0Var52, z13, jyVar3, null, null, i00.f22658f, i00.f22659g, h0VarA0, (i14 & 14) | 14155776 | (i14 & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896) | ((i14 << 3) & 7168) | ((i14 << 12) & 234881024), 48);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    z12 = z13;
                    g0Var3 = g0Var52;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    jyVar3 = jyVar2;
                    z12 = z11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jz.L(this.f28687a, ctVar, g0Var3, jyVar3, z12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
            }
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i11 & 16) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0164  */
    @Deprecated(message = "Use version that supports slider state")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(@qd.l final n00 n00Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m jy jyVar, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        final n00 n00Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        jy jyVar2;
        int i13;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final jy jyVar3;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        int i14;
        jy jyVar4;
        boolean z13;
        final long jO;
        final long jO2;
        final long jN;
        final long jN2;
        androidx.compose.ui.g0 g0VarI;
        boolean zU;
        Object objR0;
        boolean z14;
        androidx.compose.ui.g0 g0Var5;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1546713545);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            n00Var2 = n00Var;
        } else {
            n00Var2 = n00Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.M(n00Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jyVar2 = jyVar;
                    int i17 = h0VarA0.M(jyVar2) ? 256 : 128;
                    i12 |= i17;
                } else {
                    jyVar2 = jyVar;
                }
                i12 |= i17;
            } else {
                jyVar2 = jyVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.M(this) ? 16384 : 8192;
                }
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            jy jyVarI0 = i0(h0VarA0, (i12 >> 12) & 14);
                            i12 &= -897;
                            jyVar2 = jyVarI0;
                        }
                        jy jyVar5 = jyVar2;
                        i14 = i12;
                        jyVar4 = jyVar5;
                        if (i13 != 0) {
                            z13 = true;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1546713545, i14, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1318)");
                        }
                        int i18 = i14;
                        jO = jyVar4.o(z13, false);
                        jO2 = jyVar4.o(z13, true);
                        androidx.compose.ui.g0 g0Var6 = g0Var4;
                        jN = jyVar4.n(z13, false);
                        jN2 = jyVar4.n(z13, true);
                        jy jyVar6 = jyVar4;
                        g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var6, 0.0f, 1, null), i00.o0());
                        zU = h0VarA0.U(jO) | ((i18 & 14) != 4) | h0VarA0.U(jO2) | h0VarA0.U(jN) | h0VarA0.U(jN2);
                        objR0 = h0VarA0.r0();
                        if (!zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            z14 = z13;
                            g0Var5 = g0VarI;
                            i15 = 0;
                            Function1 function1 = new Function1() { // from class: androidx.compose.material3.iz
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return jz.I(jO, n00Var2, jO2, jN, jN2, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(function1);
                            objR0 = function1;
                        } else {
                            z14 = z13;
                            g0Var5 = g0VarI;
                            i15 = 0;
                        }
                        androidx.compose.foundation.q1.e(g0Var5, (Function1) objR0, h0VarA0, i15);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var6;
                        jyVar3 = jyVar6;
                        z12 = z14;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        jy jyVar7 = jyVar2;
                        i14 = i12;
                        jyVar4 = jyVar7;
                        g0Var4 = g0Var2;
                    }
                    z13 = z11;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    int i182 = i14;
                    jO = jyVar4.o(z13, false);
                    jO2 = jyVar4.o(z13, true);
                    androidx.compose.ui.g0 g0Var62 = g0Var4;
                    jN = jyVar4.n(z13, false);
                    jN2 = jyVar4.n(z13, true);
                    jy jyVar62 = jyVar4;
                    g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.u9.h(g0Var62, 0.0f, 1, null), i00.o0());
                    zU = h0VarA0.U(jO) | ((i182 & 14) != 4) | h0VarA0.U(jO2) | h0VarA0.U(jN) | h0VarA0.U(jN2);
                    objR0 = h0VarA0.r0();
                    if (zU) {
                        z14 = z13;
                        g0Var5 = g0VarI;
                        i15 = 0;
                        Function1 function12 = new Function1() { // from class: androidx.compose.material3.iz
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return jz.I(jO, n00Var2, jO2, jN, jN2, (androidx.compose.ui.graphics.drawscope.f) obj);
                            }
                        };
                        h0VarA0.h0(function12);
                        objR0 = function12;
                        androidx.compose.foundation.q1.e(g0Var5, (Function1) objR0, h0VarA0, i15);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var62;
                        jyVar3 = jyVar62;
                        z12 = z14;
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    jyVar3 = jyVar2;
                    z12 = z11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.my
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jz.J(this.f25050a, n00Var, g0Var3, jyVar3, z12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
            }
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i11 & 16) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacySliderSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "Track(sliderState, modifier, enabled, colors, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void H(final s00 s00Var, androidx.compose.ui.g0 g0Var, jy jyVar, boolean z10, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        jy jyVar2;
        int i13;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final jy jyVar3;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        jy jyVarI0;
        int i14;
        boolean z13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(593554206);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(s00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jyVar2 = jyVar;
                    int i16 = h0VarA0.M(jyVar2) ? 256 : 128;
                    i12 |= i16;
                } else {
                    jyVar2 = jyVar;
                }
                i12 |= i16;
            } else {
                jyVar2 = jyVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.M(this) ? 16384 : 8192;
                }
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            jyVarI0 = i0(h0VarA0, (i12 >> 12) & 14);
                            i12 &= -897;
                        } else {
                            jyVarI0 = jyVar2;
                        }
                        i14 = i12;
                        if (i13 != 0) {
                            z13 = true;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(593554206, i14, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1400)");
                        }
                        androidx.compose.ui.g0 g0Var5 = g0Var4;
                        jyVar3 = jyVarI0;
                        N(s00Var, g0Var5, z13, jyVar3, null, null, i00.f22658f, i00.f22659g, h0VarA0, (i14 & 14) | 14155776 | (i14 & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896) | ((i14 << 3) & 7168) | ((i14 << 12) & 234881024), 48);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z12 = z13;
                        g0Var3 = g0Var5;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        g0Var4 = g0Var2;
                        jyVarI0 = jyVar2;
                        i14 = i12;
                    }
                    z13 = z11;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    androidx.compose.ui.g0 g0Var52 = g0Var4;
                    jyVar3 = jyVarI0;
                    N(s00Var, g0Var52, z13, jyVar3, null, null, i00.f22658f, i00.f22659g, h0VarA0, (i14 & 14) | 14155776 | (i14 & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896) | ((i14 << 3) & 7168) | ((i14 << 12) & 234881024), 48);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    z12 = z13;
                    g0Var3 = g0Var52;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    jyVar3 = jyVar2;
                    z12 = z11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ly
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jz.K(this.f24790a, s00Var, g0Var3, jyVar3, z12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
            }
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i11 & 16) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(@qd.l final ct ctVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, @qd.m Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final boolean z11;
        final jy jyVar2;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function22;
        int i14;
        int i15;
        float f12;
        int i16;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jy jyVar3;
        final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function23;
        final float f13;
        final float f14;
        final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function32;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function33;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-541824132);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(ctVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVar2 = jyVar;
                        int i19 = h0VarA0.M(jyVar2) ? 2048 : 1024;
                        i12 |= i19;
                    } else {
                        jyVar2 = jyVar;
                    }
                    i12 |= i19;
                } else {
                    jyVar2 = jyVar;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        function22 = function2;
                        int i20 = h0VarA0.t0(function22) ? 16384 : 8192;
                        i12 |= i20;
                    } else {
                        function22 = function2;
                    }
                    i12 |= i20;
                } else {
                    function22 = function2;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i12 |= 1572864;
                    f12 = f10;
                } else {
                    f12 = f10;
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.R(f12) ? 1048576 : 524288;
                    }
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                if ((i11 & 256) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i12 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i18 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 8) != 0) {
                            jy jyVarI0 = i0(h0VarA0, (i12 >> 24) & 14);
                            i12 &= -7169;
                            jyVar2 = jyVarI0;
                        }
                        if ((i11 & 16) != 0) {
                            boolean z13 = ((((i12 & 7168) ^ 3072) > 2048 && h0VarA0.M(jyVar2)) || (i12 & 3072) == 2048) | ((i12 & 896) == 256);
                            Object objR0 = h0VarA0.r0();
                            if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function2() { // from class: androidx.compose.material3.sy
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return jz.c0(jyVar2, z11, (androidx.compose.ui.graphics.drawscope.f) obj, (o0.g) obj2);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            function22 = (Function2) objR0;
                            i12 = (-57345) & i12;
                        }
                        if (i14 != 0) {
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = d.f24023a;
                                h0VarA0.h0(objR02);
                            }
                            function33 = (Function3) objR02;
                        } else {
                            function33 = function3;
                        }
                        if (i15 != 0) {
                            f12 = i00.f22658f;
                        }
                        if (i16 != 0) {
                            z12 = z11;
                            function23 = function22;
                            f14 = f12;
                            function32 = function33;
                            i17 = i12;
                            g0Var3 = g0Var2;
                            jyVar3 = jyVar2;
                            f13 = i00.f22659g;
                        } else {
                            z12 = z11;
                            function23 = function22;
                            f14 = f12;
                            function32 = function33;
                            i17 = i12;
                            g0Var3 = g0Var2;
                            jyVar3 = jyVar2;
                            f13 = f11;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        i17 = i12;
                        g0Var3 = g0Var2;
                        z12 = z11;
                        jyVar3 = jyVar2;
                        function23 = function22;
                        f13 = f11;
                        f14 = f12;
                        function32 = function3;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-541824132, i17, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1734)");
                    }
                    androidx.compose.ui.unit.i.f37235b.getClass();
                    int i21 = (i17 & 14) | 48;
                    int i22 = i17 << 3;
                    R(ctVar, androidx.compose.ui.unit.i.f37238e, g0Var3, z12, jyVar3, function23, function32, f14, f13, h0VarA0, i21 | (i22 & 896) | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22) | (i22 & androidx.media3.common.z.J));
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    z12 = z11;
                    jyVar3 = jyVar2;
                    function23 = function22;
                    f13 = f11;
                    f14 = f12;
                    function32 = function3;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ty
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jz.d0(this.f27653a, ctVar, g0Var3, z12, jyVar3, function23, function32, f14, f13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(@qd.l final s00 s00Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, @qd.m Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final boolean z11;
        final jy jyVar2;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function22;
        int i14;
        int i15;
        final float f12;
        int i16;
        final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jy jyVar3;
        final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function23;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function33;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(49984771);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(s00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVar2 = jyVar;
                        int i19 = h0VarA0.M(jyVar2) ? 2048 : 1024;
                        i12 |= i19;
                    } else {
                        jyVar2 = jyVar;
                    }
                    i12 |= i19;
                } else {
                    jyVar2 = jyVar;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        function22 = function2;
                        int i20 = h0VarA0.t0(function22) ? 16384 : 8192;
                        i12 |= i20;
                    } else {
                        function22 = function2;
                    }
                    i12 |= i20;
                } else {
                    function22 = function2;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i12 |= 1572864;
                    f12 = f10;
                } else {
                    f12 = f10;
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.R(f12) ? 1048576 : 524288;
                    }
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                if ((i11 & 256) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i12 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i18 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 8) != 0) {
                            jy jyVarI0 = i0(h0VarA0, (i12 >> 24) & 14);
                            i12 &= -7169;
                            jyVar2 = jyVarI0;
                        }
                        if ((i11 & 16) != 0) {
                            boolean z13 = ((((i12 & 7168) ^ 3072) > 2048 && h0VarA0.M(jyVar2)) || (i12 & 3072) == 2048) | ((i12 & 896) == 256);
                            Object objR0 = h0VarA0.r0();
                            if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function2() { // from class: androidx.compose.material3.bz
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return jz.a0(jyVar2, z11, (androidx.compose.ui.graphics.drawscope.f) obj, (o0.g) obj2);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            function22 = (Function2) objR0;
                            i12 = (-57345) & i12;
                        }
                        if (i14 != 0) {
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = f.f24025a;
                                h0VarA0.h0(objR02);
                            }
                            function33 = (Function3) objR02;
                        } else {
                            function33 = function3;
                        }
                        if (i15 != 0) {
                            f12 = i00.f22658f;
                        }
                        if (i16 != 0) {
                            function32 = function33;
                            i17 = i12;
                            z12 = z11;
                            jyVar3 = jyVar2;
                            f13 = i00.f22659g;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(49984771, i17, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
                            }
                            androidx.compose.ui.unit.i.f37235b.getClass();
                            int i21 = i17 << 3;
                            g0Var3 = g0Var2;
                            function23 = function22;
                            Q(s00Var, androidx.compose.ui.unit.i.f37238e, g0Var3, z12, jyVar3, function23, function32, f12, f13, false, false, h0VarA0, (i17 & 14) | 805306416 | (i21 & 896) | (i21 & 7168) | (57344 & i21) | (458752 & i21) | (3670016 & i21) | (29360128 & i21) | (i21 & 234881024), ((i17 >> 21) & org.objectweb.asm.w.Y1) | 6);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                        } else {
                            function32 = function33;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        function32 = function3;
                    }
                    i17 = i12;
                    z12 = z11;
                    jyVar3 = jyVar2;
                    f13 = f11;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    androidx.compose.ui.unit.i.f37235b.getClass();
                    int i212 = i17 << 3;
                    g0Var3 = g0Var2;
                    function23 = function22;
                    Q(s00Var, androidx.compose.ui.unit.i.f37238e, g0Var3, z12, jyVar3, function23, function32, f12, f13, false, false, h0VarA0, (i17 & 14) | 805306416 | (i212 & 896) | (i212 & 7168) | (57344 & i212) | (458752 & i212) | (3670016 & i212) | (29360128 & i212) | (i212 & 234881024), ((i17 >> 21) & org.objectweb.asm.w.Y1) | 6);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                } else {
                    h0VarA0.E();
                    function32 = function3;
                    g0Var3 = g0Var2;
                    z12 = z11;
                    jyVar3 = jyVar2;
                    function23 = function22;
                    f13 = f11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jz.b0(this.f21265a, s00Var, g0Var3, z12, jyVar3, function23, function32, f12, f13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(@qd.l final ct ctVar, final float f10, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, @qd.m Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, float f11, float f12, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        final boolean z11;
        final jy jyVar2;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function22;
        int i15;
        int i16;
        float f13;
        int i17;
        int i18;
        final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final jy jyVar3;
        final float f14;
        final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function23;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function33;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function34;
        int i19;
        androidx.compose.ui.g0 g0Var4;
        boolean z13;
        jy jyVar4;
        float f16;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function24;
        float f17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1952945688);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(ctVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.R(f10) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            jyVar2 = jyVar;
                            int i20 = h0VarA0.M(jyVar2) ? 16384 : 8192;
                            i12 |= i20;
                        } else {
                            jyVar2 = jyVar;
                        }
                        i12 |= i20;
                    } else {
                        jyVar2 = jyVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            function22 = function2;
                            int i21 = h0VarA0.t0(function22) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            function22 = function2;
                        }
                        i12 |= i21;
                    } else {
                        function22 = function2;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    i16 = i11 & 128;
                    if (i16 == 0) {
                        i12 |= 12582912;
                        f13 = f11;
                    } else {
                        f13 = f11;
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.R(f13) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) != 0) {
                            i12 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.M(this) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i14 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    jy jyVarI0 = i0(h0VarA0, (i12 >> 27) & 14);
                                    i12 &= -57345;
                                    jyVar2 = jyVarI0;
                                }
                                if ((i11 & 32) != 0) {
                                    boolean z14 = ((((57344 & i12) ^ 24576) > 16384 && h0VarA0.M(jyVar2)) || (i12 & 24576) == 16384) | ((i12 & 7168) == 2048);
                                    Object objR0 = h0VarA0.r0();
                                    if (z14 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new Function2() { // from class: androidx.compose.material3.dz
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return jz.g0(jyVar2, z11, (androidx.compose.ui.graphics.drawscope.f) obj, (o0.g) obj2);
                                            }
                                        };
                                        h0VarA0.h0(objR0);
                                    }
                                    function22 = (Function2) objR0;
                                    i12 = (-458753) & i12;
                                }
                                if (i15 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = e.f24024a;
                                        h0VarA0.h0(objR02);
                                    }
                                    function33 = (Function3) objR02;
                                } else {
                                    function33 = function3;
                                }
                                if (i16 != 0) {
                                    f13 = i00.f22658f;
                                }
                                if (i18 != 0) {
                                    function34 = function33;
                                    i19 = i12;
                                    g0Var4 = g0Var2;
                                    z13 = z11;
                                    jyVar4 = jyVar2;
                                    f16 = f13;
                                    function24 = function22;
                                    f17 = i00.f22659g;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1952945688, i19, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1785)");
                                    }
                                    R(ctVar, f10, g0Var4, z13, jyVar4, function24, function34, f16, f17, h0VarA0, i19 & 2147483646);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    h0Var2 = h0VarA0;
                                    f15 = f17;
                                    f14 = f16;
                                    function32 = function34;
                                    function23 = function24;
                                    jyVar3 = jyVar4;
                                    z12 = z13;
                                    g0Var3 = g0Var4;
                                } else {
                                    function34 = function33;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                function34 = function3;
                            }
                            i19 = i12;
                            g0Var4 = g0Var2;
                            z13 = z11;
                            jyVar4 = jyVar2;
                            f16 = f13;
                            function24 = function22;
                            f17 = f12;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            R(ctVar, f10, g0Var4, z13, jyVar4, function24, function34, f16, f17, h0VarA0, i19 & 2147483646);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            f15 = f17;
                            f14 = f16;
                            function32 = function34;
                            function23 = function24;
                            jyVar3 = jyVar4;
                            z12 = z13;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            function32 = function3;
                            g0Var3 = g0Var2;
                            z12 = z11;
                            h0Var2 = h0VarA0;
                            jyVar3 = jyVar2;
                            f14 = f13;
                            function23 = function22;
                            f15 = f12;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ez
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return jz.h0(this.f21836a, ctVar, f10, g0Var3, z12, jyVar3, function23, function32, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i18 = i17;
                    if ((i11 & 512) != 0) {
                    }
                    if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z11 = z10;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z11 = z10;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(@qd.l final s00 s00Var, final float f10, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, @qd.m Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, float f11, float f12, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        s00 s00Var2;
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        final boolean z11;
        final jy jyVar2;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function22;
        int i15;
        int i16;
        float f13;
        int i17;
        int i18;
        final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jy jyVar3;
        final float f14;
        final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function23;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function33;
        int i19;
        boolean z13;
        float f16;
        float f17;
        jy jyVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1691224881);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            s00Var2 = s00Var;
        } else if ((i10 & 6) == 0) {
            s00Var2 = s00Var;
            i12 = (h0VarA0.t0(s00Var2) ? 4 : 2) | i10;
        } else {
            s00Var2 = s00Var;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.R(f10) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            jyVar2 = jyVar;
                            int i20 = h0VarA0.M(jyVar2) ? 16384 : 8192;
                            i12 |= i20;
                        } else {
                            jyVar2 = jyVar;
                        }
                        i12 |= i20;
                    } else {
                        jyVar2 = jyVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            function22 = function2;
                            int i21 = h0VarA0.t0(function22) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            function22 = function2;
                        }
                        i12 |= i21;
                    } else {
                        function22 = function2;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    i16 = i11 & 128;
                    if (i16 == 0) {
                        i12 |= 12582912;
                        f13 = f11;
                    } else {
                        f13 = f11;
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.R(f13) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) != 0) {
                            i12 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.M(this) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i14 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    jy jyVarI0 = i0(h0VarA0, (i12 >> 27) & 14);
                                    i12 &= -57345;
                                    jyVar2 = jyVarI0;
                                }
                                if ((i11 & 32) != 0) {
                                    boolean z14 = ((((i12 & 57344) ^ 24576) > 16384 && h0VarA0.M(jyVar2)) || (i12 & 24576) == 16384) | ((i12 & 7168) == 2048);
                                    Object objR0 = h0VarA0.r0();
                                    if (z14 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new Function2() { // from class: androidx.compose.material3.qy
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return jz.e0(jyVar2, z11, (androidx.compose.ui.graphics.drawscope.f) obj, (o0.g) obj2);
                                            }
                                        };
                                        h0VarA0.h0(objR0);
                                    }
                                    i12 &= -458753;
                                    function22 = (Function2) objR0;
                                }
                                if (i15 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = g.f24026a;
                                        h0VarA0.h0(objR02);
                                    }
                                    function33 = (Function3) objR02;
                                } else {
                                    function33 = function3;
                                }
                                float f18 = i16 != 0 ? i00.f22658f : f13;
                                if (i18 != 0) {
                                    boolean z15 = z11;
                                    i19 = i12;
                                    z13 = z15;
                                    f16 = i00.f22659g;
                                    jyVar4 = jyVar2;
                                    f17 = f18;
                                } else {
                                    boolean z16 = z11;
                                    i19 = i12;
                                    z13 = z16;
                                    f16 = f12;
                                    f17 = f18;
                                    jyVar4 = jyVar2;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                boolean z17 = z11;
                                i19 = i12;
                                z13 = z17;
                                function33 = function3;
                                f16 = f12;
                                jyVar4 = jyVar2;
                                f17 = f13;
                            }
                            Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function24 = function22;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1691224881, i19, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1502)");
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function34 = function33;
                            Q(s00Var2, f10, g0Var4, z13, jyVar4, function24, function34, f17, f16, true, false, h0VarA0, (57344 & i19) | (i19 & 14) | 805306368 | (i19 & org.objectweb.asm.w.Y1) | (i19 & 896) | (i19 & 7168) | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19), ((i19 >> 24) & org.objectweb.asm.w.Y1) | 6);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f15 = f16;
                            f14 = f17;
                            function32 = function34;
                            function23 = function24;
                            jyVar3 = jyVar4;
                            z12 = z13;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            function32 = function3;
                            g0Var3 = g0Var2;
                            z12 = z11;
                            jyVar3 = jyVar2;
                            f14 = f13;
                            function23 = function22;
                            f15 = f12;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ry
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return jz.f0(this.f26876a, s00Var, f10, g0Var3, z12, jyVar3, function23, function32, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i18 = i17;
                    if ((i11 & 512) != 0) {
                    }
                    if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z11 = z10;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z11 = z10;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((306783379 & i12) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jy i0(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1376295968, i10, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1107)");
        }
        jy jyVarO0 = o0(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jyVarO0;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jy j0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j17;
        }
        long j32 = j20;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j18;
        }
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j19;
        }
        if (androidx.compose.runtime.j0.G()) {
            j30 = j28;
            j31 = j21;
            androidx.compose.runtime.j0.Q(885588574, i10, i11, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1149)");
        } else {
            j30 = j28;
            j31 = j21;
        }
        long j33 = j31;
        jy jyVarA = o0(qj.f26453a.a(h0Var, 6)).a(j32, j33, j22, j23, j24, j25, j26, j27, j30, j29);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jyVarA;
    }

    public final void k0(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, long j11) {
        androidx.compose.ui.graphics.drawscope.f.X5(fVar, j11, fVar.va(f10) / 2.0f, j10, 0.0f, null, null, 0, 120, null);
    }

    @qd.l
    public final jy o0(@qd.l o6 o6Var) {
        jy jyVarT = o6Var.T();
        if (jyVarT != null) {
            return jyVarT;
        }
        c0.m2 m2Var = c0.m2.f67505a;
        jy jyVar = new jy(r6.o(o6Var, m2Var.x()), r6.o(o6Var, m2Var.h()), r6.o(o6Var, m2Var.F()), r6.o(o6Var, m2Var.F()), r6.o(o6Var, m2Var.h()), androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(r6.o(o6Var, m2Var.n()), m2Var.o(), 0.0f, 0.0f, 0.0f, 14, null), o6Var.M0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, m2Var.l()), m2Var.m(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, m2Var.q()), m2Var.r(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, m2Var.q()), m2Var.r(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, m2Var.l()), m2Var.m(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.K1(jyVar);
        return jyVar;
    }

    public final float p0() {
        return f24011c;
    }

    public final float q0() {
        return f24010b;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(@qd.l final s00 s00Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function2, @qd.m Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function3, float f10, float f11, float f12, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final boolean z11;
        final jy jyVar2;
        Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function22;
        int i14;
        int i15;
        final float f13;
        int i16;
        int i17;
        int i18;
        final Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final jy jyVar3;
        final Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, Unit> function23;
        final float f14;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.g, ? super androidx.compose.ui.graphics.h2, Unit> function33;
        int i19;
        float f16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1199441071);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(s00Var) ? 4 : 2) | i10;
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
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVar2 = jyVar;
                        int i21 = h0VarA0.M(jyVar2) ? 2048 : 1024;
                        i12 |= i21;
                    } else {
                        jyVar2 = jyVar;
                    }
                    i12 |= i21;
                } else {
                    jyVar2 = jyVar;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        function22 = function2;
                        int i22 = h0VarA0.t0(function22) ? 16384 : 8192;
                        i12 |= i22;
                    } else {
                        function22 = function2;
                    }
                    i12 |= i22;
                } else {
                    function22 = function2;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i12 |= 1572864;
                    f13 = f10;
                } else {
                    f13 = f10;
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.R(f13) ? 1048576 : 524288;
                    }
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                i17 = i11 & 256;
                if (i17 == 0) {
                    if ((i10 & 100663296) == 0) {
                        i18 = i17;
                        i12 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i11 & 512) == 0) {
                        i12 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        i12 |= h0VarA0.M(this) ? 536870912 : 268435456;
                    }
                    if (h0VarA0.r((306783379 & i12) == 306783378, i12 & 1)) {
                        h0VarA0.E();
                        function32 = function3;
                        g0Var3 = g0Var2;
                        z12 = z11;
                        jyVar3 = jyVar2;
                        function23 = function22;
                        f14 = f11;
                        f15 = f12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i20 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 8) != 0) {
                                jy jyVarI0 = i0(h0VarA0, (i12 >> 27) & 14);
                                i12 &= -7169;
                                jyVar2 = jyVarI0;
                            }
                            if ((i11 & 16) != 0) {
                                boolean z13 = ((((i12 & 7168) ^ 3072) > 2048 && h0VarA0.M(jyVar2)) || (i12 & 3072) == 2048) | ((i12 & 896) == 256);
                                Object objR0 = h0VarA0.r0();
                                if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new Function2() { // from class: androidx.compose.material3.zy
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return jz.z(jyVar2, z11, (androidx.compose.ui.graphics.drawscope.f) obj, (o0.g) obj2);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                function22 = (Function2) objR0;
                                i12 = (-57345) & i12;
                            }
                            if (i14 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = a.f24014a;
                                    h0VarA0.h0(objR02);
                                }
                                function33 = (Function3) objR02;
                            } else {
                                function33 = function3;
                            }
                            if (i15 != 0) {
                                f13 = i00.f22658f;
                            }
                            float f17 = i16 != 0 ? i00.f22659g : f11;
                            if (i18 != 0) {
                                androidx.compose.ui.unit.i.f37235b.getClass();
                                function32 = function33;
                                i19 = i12;
                                z12 = z11;
                                f14 = f17;
                                f16 = androidx.compose.ui.unit.i.f37238e;
                                jyVar3 = jyVar2;
                            } else {
                                function32 = function33;
                                i19 = i12;
                                z12 = z11;
                                jyVar3 = jyVar2;
                                f14 = f17;
                                f16 = f12;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            function32 = function3;
                            f16 = f12;
                            i19 = i12;
                            z12 = z11;
                            jyVar3 = jyVar2;
                            f14 = f11;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1199441071, i19, -1, "androidx.compose.material3.SliderDefaults.CenteredTrack (Slider.kt:1557)");
                        }
                        int i23 = i19 << 3;
                        g0Var3 = g0Var2;
                        function23 = function22;
                        Q(s00Var, f16, g0Var3, z12, jyVar3, function23, function32, f13, f14, true, true, h0VarA0, (i19 & 14) | 805306368 | ((i19 >> 21) & org.objectweb.asm.w.Y1) | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), ((i19 >> 24) & org.objectweb.asm.w.Y1) | 6);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        f15 = f16;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.az
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return jz.A(this.f20392a, s00Var, g0Var3, z12, jyVar3, function23, function32, f13, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 100663296;
                i18 = i17;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((306783379 & i12) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            i17 = i11 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((306783379 & i12) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        i17 = i11 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((306783379 & i12) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }
}