package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aí\u0003\u00102\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020\u0000¢\u0006\u0004\b2\u00103\u001aí\u0003\u00104\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020\u0000¢\u0006\u0004\b4\u00103\u001a\u001b\u00106\u001a\u00020\u0000*\u0002012\u0006\u00105\u001a\u00020\u0000H\u0007¢\u0006\u0004\b6\u00107\u001a\u0017\u00108\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0000H\u0007¢\u0006\u0004\b8\u00109\u001a\u001b\u0010<\u001a\u00020\u0000*\u0002012\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b<\u0010=\u001a\u000f\u0010>\u001a\u000201H\u0000¢\u0006\u0004\b>\u0010?\u001a÷\u0002\u0010@\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000H\u0007¢\u0006\u0004\b@\u0010A\u001a±\u0002\u0010B\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u0000H\u0007¢\u0006\u0004\bB\u0010C\u001a÷\u0002\u0010D\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000H\u0007¢\u0006\u0004\bD\u0010A\u001a±\u0002\u0010E\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u0000H\u0007¢\u0006\u0004\bE\u0010C\u001a\u001b\u0010H\u001a\u00020\u0000*\u0002012\u0006\u0010G\u001a\u00020FH\u0001¢\u0006\u0004\bH\u0010I\u001a#\u0010J\u001a\u00020\u0000*\u0002012\u0006\u00105\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:H\u0001¢\u0006\u0004\bJ\u0010K\" \u0010Q\u001a\b\u0012\u0004\u0012\u0002010L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0014\u0010U\u001a\u00020R8\u0000X\u0080T¢\u0006\u0006\n\u0004\bS\u0010T\"\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020V0L8\u0006¢\u0006\f\n\u0004\bW\u0010N\u001a\u0004\bX\u0010P\"\u0018\u0010G\u001a\u00020\u0000*\u00020F8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "Landroidx/compose/material3/o6;", "w", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o6;", "l", "backgroundColor", "f", "(Landroidx/compose/material3/o6;J)J", "g", "(JLandroidx/compose/runtime/h0;I)J", "Landroidx/compose/ui/unit/i;", "elevation", "y", "(Landroidx/compose/material3/o6;F)J", "n", "()Landroidx/compose/material3/o6;", "s", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o6;", "u", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o6;", "h", "j", "Lc0/u;", "value", "o", "(Landroidx/compose/material3/o6;Lc0/u;)J", "e", "(Landroidx/compose/material3/o6;JFLandroidx/compose/runtime/h0;I)J", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "p", "()Landroidx/compose/runtime/g6;", "LocalColorScheme", "", "b", "F", "DisabledAlpha", "", "c", "q", "LocalTonalElevationEnabled", "r", "(Lc0/u;Landroidx/compose/runtime/h0;I)J", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorScheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorScheme.kt\nandroidx/compose/material3/ColorSchemeKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1557:1\n646#2:1558\n635#2:1559\n75#3:1560\n75#3:1562\n113#4:1561\n*S KotlinDebug\n*F\n+ 1 ColorScheme.kt\nandroidx/compose/material3/ColorSchemeKt\n*L\n1113#1:1558\n1113#1:1559\n1114#1:1560\n1541#1:1562\n1126#1:1561\n*E\n"})
public final class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<o6> f26664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f26665b = 0.38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Boolean> f26666c;

    /* JADX INFO: compiled from: ColorScheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26667a;

        static {
            int[] iArr = new int[c0.u.values().length];
            try {
                iArr[c0.u.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c0.u.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c0.u.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c0.u.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c0.u.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c0.u.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c0.u.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[c0.u.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[c0.u.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[c0.u.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[c0.u.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[c0.u.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[c0.u.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[c0.u.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[c0.u.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[c0.u.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[c0.u.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[c0.u.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[c0.u.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[c0.u.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[c0.u.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[c0.u.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[c0.u.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[c0.u.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[c0.u.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[c0.u.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[c0.u.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[c0.u.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[c0.u.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[c0.u.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[c0.u.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[c0.u.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[c0.u.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[c0.u.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[c0.u.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[c0.u.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[c0.u.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[c0.u.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[c0.u.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[c0.u.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[c0.u.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[c0.u.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[c0.u.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[c0.u.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[c0.u.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[c0.u.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[c0.u.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[c0.u.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f26667a = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f26664a = new androidx.compose.runtime.e9(new p6(), defaultConstructorMarker);
        f26666c = new androidx.compose.runtime.e9(new q6(), defaultConstructorMarker);
    }

    public static /* synthetic */ boolean a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o6 c() {
        return x(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535, null);
    }

    private static final boolean d() {
        return true;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final long e(@qd.l o6 o6Var, long j10, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1610977682, i10, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1539)");
        }
        boolean zBooleanValue = ((Boolean) h0Var.f0(f26666c)).booleanValue();
        if (androidx.compose.ui.graphics.h2.y(j10, o6Var.M0()) && zBooleanValue) {
            j10 = y(o6Var, f10);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j10;
    }

    @androidx.compose.runtime.a9
    public static final long f(@qd.l o6 o6Var, long j10) {
        if (androidx.compose.ui.graphics.h2.y(j10, o6Var.D0())) {
            return o6Var.n0();
        }
        if (ULong.o(j10, o6Var.I0())) {
            return o6Var.r0();
        }
        if (ULong.o(j10, o6Var.W0())) {
            return o6Var.x0();
        }
        if (ULong.o(j10, o6Var.g())) {
            return o6Var.k0();
        }
        if (ULong.o(j10, o6Var.f0())) {
            return o6Var.l0();
        }
        if (ULong.o(j10, o6Var.E0())) {
            return o6Var.o0();
        }
        if (ULong.o(j10, o6Var.J0())) {
            return o6Var.s0();
        }
        if (ULong.o(j10, o6Var.X0())) {
            return o6Var.y0();
        }
        if (ULong.o(j10, o6Var.g0())) {
            return o6Var.m0();
        }
        if (ULong.o(j10, o6Var.j0())) {
            return o6Var.h0();
        }
        if (ULong.o(j10, o6Var.M0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.V0())) {
            return o6Var.w0();
        }
        if (ULong.o(j10, o6Var.N0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.O0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.P0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.Q0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.R0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.S0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.T0())) {
            return o6Var.v0();
        }
        if (ULong.o(j10, o6Var.F0())) {
            return o6Var.p0();
        }
        if (ULong.o(j10, o6Var.G0())) {
            return o6Var.p0();
        }
        if (ULong.o(j10, o6Var.K0())) {
            return o6Var.t0();
        }
        if (ULong.o(j10, o6Var.L0())) {
            return o6Var.t0();
        }
        if (ULong.o(j10, o6Var.Y0())) {
            return o6Var.z0();
        }
        if (ULong.o(j10, o6Var.Z0())) {
            return o6Var.z0();
        }
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        return androidx.compose.ui.graphics.h2.f32507o;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final long g(long j10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(509589638, i10, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:1112)");
        }
        h0Var.N(89374938);
        long jF = f(qj.f26453a.a(h0Var, 6), j10);
        if (jF == 16) {
            jF = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        }
        h0Var.J();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jF;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    public static final /* synthetic */ o6 h(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45) {
        return m(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 65520, null);
    }

    public static /* synthetic */ o6 i(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.s.f67821a.z() : j10;
        long j46 = (i10 & 2) != 0 ? c0.s.f67821a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.s.f67821a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.s.f67821a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.s.f67821a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.s.f67821a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.s.f67821a.n() : j16;
        long jF = (i10 & 128) != 0 ? c0.s.f67821a.F() : j17;
        long j47 = jZ;
        long jO = (i10 & 256) != 0 ? c0.s.f67821a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.s.f67821a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.s.f67821a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.s.f67821a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.s.f67821a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.s.f67821a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.s.f67821a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.s.f67821a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.s.f67821a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.s.f67821a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.s.f67821a.s() : j28;
        long j48 = (i10 & 524288) != 0 ? j47 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.s.f67821a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.s.f67821a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.s.f67821a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.s.f67821a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.s.f67821a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.s.f67821a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.s.f67821a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.s.f67821a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? c0.s.f67821a.D() : j38;
        long J = (i10 & 536870912) != 0 ? c0.s.f67821a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? c0.s.f67821a.K() : j40;
        long jL = (i10 & Integer.MIN_VALUE) != 0 ? c0.s.f67821a.L() : j41;
        long jM = (i11 & 1) != 0 ? c0.s.f67821a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? c0.s.f67821a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? c0.s.f67821a.O() : j44;
        if ((i11 & 8) != 0) {
            j45 = c0.s.f67821a.P();
        }
        return h(j47, j46, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j48, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, j45);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    public static final /* synthetic */ o6 j(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        return m(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 65535, null);
    }

    public static /* synthetic */ o6 k(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i10, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.s.f67821a.z() : j10;
        long j39 = (i10 & 2) != 0 ? c0.s.f67821a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.s.f67821a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.s.f67821a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.s.f67821a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.s.f67821a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.s.f67821a.n() : j16;
        long jF = (i10 & 128) != 0 ? c0.s.f67821a.F() : j17;
        long j40 = jZ;
        long jO = (i10 & 256) != 0 ? c0.s.f67821a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.s.f67821a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.s.f67821a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.s.f67821a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.s.f67821a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.s.f67821a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.s.f67821a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.s.f67821a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.s.f67821a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.s.f67821a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.s.f67821a.s() : j28;
        long j41 = (i10 & 524288) != 0 ? j40 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.s.f67821a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.s.f67821a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.s.f67821a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.s.f67821a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.s.f67821a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.s.f67821a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.s.f67821a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.s.f67821a.y() : j37;
        if ((i10 & 268435456) != 0) {
            j38 = c0.s.f67821a.D();
        }
        return j(j40, j39, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j41, jF2, jD, jB, jH, jC, jI2, jX, jY, j38);
    }

    @qd.l
    public static final o6 l(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57) {
        return new o6(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, null);
    }

    public static /* synthetic */ o6 m(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.s.f67821a.z() : j10;
        long j58 = (i10 & 2) != 0 ? c0.s.f67821a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.s.f67821a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.s.f67821a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.s.f67821a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.s.f67821a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.s.f67821a.n() : j16;
        long j59 = jZ;
        long jF = (i10 & 128) != 0 ? c0.s.f67821a.F() : j17;
        long jO = (i10 & 256) != 0 ? c0.s.f67821a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.s.f67821a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.s.f67821a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.s.f67821a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.s.f67821a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.s.f67821a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.s.f67821a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.s.f67821a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.s.f67821a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.s.f67821a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.s.f67821a.s() : j28;
        long j60 = (i10 & 524288) != 0 ? j59 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.s.f67821a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.s.f67821a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.s.f67821a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.s.f67821a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.s.f67821a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.s.f67821a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.s.f67821a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.s.f67821a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? c0.s.f67821a.D() : j38;
        long J = (i10 & 536870912) != 0 ? c0.s.f67821a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? c0.s.f67821a.K() : j40;
        long jL = (i10 & Integer.MIN_VALUE) != 0 ? c0.s.f67821a.L() : j41;
        long jM = (i11 & 1) != 0 ? c0.s.f67821a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? c0.s.f67821a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? c0.s.f67821a.O() : j44;
        long jP = (i11 & 8) != 0 ? c0.s.f67821a.P() : j45;
        long jB2 = (i11 & 16) != 0 ? c0.s.f67821a.B() : j46;
        long jC2 = (i11 & 32) != 0 ? c0.s.f67821a.C() : j47;
        long jL2 = (i11 & 64) != 0 ? c0.s.f67821a.l() : j48;
        long jM2 = (i11 & 128) != 0 ? c0.s.f67821a.m() : j49;
        long jG2 = (i11 & 256) != 0 ? c0.s.f67821a.G() : j50;
        long jH2 = (i11 & 512) != 0 ? c0.s.f67821a.H() : j51;
        long jP2 = (i11 & 1024) != 0 ? c0.s.f67821a.p() : j52;
        long jQ = (i11 & 2048) != 0 ? c0.s.f67821a.q() : j53;
        long jU2 = (i11 & 4096) != 0 ? c0.s.f67821a.U() : j54;
        long jV = (i11 & 8192) != 0 ? c0.s.f67821a.V() : j55;
        long jV2 = (i11 & 16384) != 0 ? c0.s.f67821a.v() : j56;
        if ((i11 & 32768) != 0) {
            j57 = c0.s.f67821a.w();
        }
        return l(j59, j58, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j60, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ, jU2, jV, jV2, j57);
    }

    @qd.l
    public static final o6 n() {
        c0.z1 z1Var = c0.z1.f68458a;
        return x(0L, 0L, 0L, z1Var.d0(), 0L, 0L, 0L, 0L, z1Var.q0(), 0L, 0L, 0L, z1Var.D0(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, z1Var.f(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -33558793, 65535, null);
    }

    @androidx.compose.runtime.a9
    public static final long o(@qd.l o6 o6Var, @qd.l c0.u uVar) {
        switch (a.f26667a[uVar.ordinal()]) {
            case 1:
                return o6Var.g();
            case 2:
                return o6Var.f0();
            case 3:
                return o6Var.g0();
            case 4:
                return o6Var.h0();
            case 5:
                return o6Var.i0();
            case 6:
                return o6Var.j0();
            case 7:
                return o6Var.k0();
            case 8:
                return o6Var.l0();
            case 9:
                return o6Var.m0();
            case 10:
                return o6Var.n0();
            case 11:
                return o6Var.o0();
            case 12:
                return o6Var.r0();
            case 13:
                return o6Var.s0();
            case 14:
                return o6Var.v0();
            case 15:
                return o6Var.w0();
            case 16:
                return o6Var.U0();
            case 17:
                return o6Var.x0();
            case 18:
                return o6Var.y0();
            case 19:
                return o6Var.B0();
            case 20:
                return o6Var.C0();
            case 21:
                return o6Var.D0();
            case 22:
                return o6Var.E0();
            case 23:
                return o6Var.H0();
            case 24:
                return o6Var.I0();
            case 25:
                return o6Var.J0();
            case 26:
                return o6Var.M0();
            case 27:
                return o6Var.V0();
            case 28:
                return o6Var.N0();
            case 29:
                return o6Var.O0();
            case 30:
                return o6Var.P0();
            case 31:
                return o6Var.Q0();
            case 32:
                return o6Var.R0();
            case 33:
                return o6Var.S0();
            case 34:
                return o6Var.T0();
            case 35:
                return o6Var.W0();
            case 36:
                return o6Var.X0();
            case 37:
                return o6Var.F0();
            case 38:
                return o6Var.G0();
            case 39:
                return o6Var.p0();
            case 40:
                return o6Var.q0();
            case 41:
                return o6Var.K0();
            case 42:
                return o6Var.L0();
            case 43:
                return o6Var.t0();
            case 44:
                return o6Var.u0();
            case 45:
                return o6Var.Y0();
            case 46:
                return o6Var.Z0();
            case 47:
                return o6Var.z0();
            case 48:
                return o6Var.A0();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<o6> p() {
        return f26664a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Boolean> q() {
        return f26666c;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    @JvmName(name = "getValue")
    public static final long r(@qd.l c0.u uVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-810780884, i10, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1524)");
        }
        long jO = o(qj.f26453a.a(h0Var, 6), uVar);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jO;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional Fixed roles instead")
    public static final /* synthetic */ o6 s(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45) {
        return x(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 65520, null);
    }

    public static /* synthetic */ o6 t(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.t.f67895a.z() : j10;
        long j46 = (i10 & 2) != 0 ? c0.t.f67895a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.t.f67895a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.t.f67895a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.t.f67895a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.t.f67895a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.t.f67895a.n() : j16;
        long jF = (i10 & 128) != 0 ? c0.t.f67895a.F() : j17;
        long j47 = jZ;
        long jO = (i10 & 256) != 0 ? c0.t.f67895a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.t.f67895a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.t.f67895a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.t.f67895a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.t.f67895a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.t.f67895a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.t.f67895a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.t.f67895a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.t.f67895a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.t.f67895a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.t.f67895a.s() : j28;
        long j48 = (i10 & 524288) != 0 ? j47 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.t.f67895a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.t.f67895a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.t.f67895a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.t.f67895a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.t.f67895a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.t.f67895a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.t.f67895a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.t.f67895a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? c0.t.f67895a.D() : j38;
        long J = (i10 & 536870912) != 0 ? c0.t.f67895a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? c0.t.f67895a.K() : j40;
        long jL = (i10 & Integer.MIN_VALUE) != 0 ? c0.t.f67895a.L() : j41;
        long jM = (i11 & 1) != 0 ? c0.t.f67895a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? c0.t.f67895a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? c0.t.f67895a.O() : j44;
        if ((i11 & 8) != 0) {
            j45 = c0.t.f67895a.P();
        }
        return s(j47, j46, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j48, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, j45);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    public static final /* synthetic */ o6 u(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        return x(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 65535, null);
    }

    public static /* synthetic */ o6 v(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i10, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.t.f67895a.z() : j10;
        long j39 = (i10 & 2) != 0 ? c0.t.f67895a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.t.f67895a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.t.f67895a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.t.f67895a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.t.f67895a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.t.f67895a.n() : j16;
        long jF = (i10 & 128) != 0 ? c0.t.f67895a.F() : j17;
        long j40 = jZ;
        long jO = (i10 & 256) != 0 ? c0.t.f67895a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.t.f67895a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.t.f67895a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.t.f67895a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.t.f67895a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.t.f67895a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.t.f67895a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.t.f67895a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.t.f67895a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.t.f67895a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.t.f67895a.s() : j28;
        long j41 = (i10 & 524288) != 0 ? j40 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.t.f67895a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.t.f67895a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.t.f67895a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.t.f67895a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.t.f67895a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.t.f67895a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.t.f67895a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.t.f67895a.y() : j37;
        if ((i10 & 268435456) != 0) {
            j38 = c0.t.f67895a.D();
        }
        return u(j40, j39, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j41, jF2, jD, jB, jH, jC, jI2, jX, jY, j38);
    }

    @qd.l
    public static final o6 w(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57) {
        return new o6(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, null);
    }

    public static /* synthetic */ o6 x(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? c0.t.f67895a.z() : j10;
        long j58 = (i10 & 2) != 0 ? c0.t.f67895a.j() : j11;
        long jA = (i10 & 4) != 0 ? c0.t.f67895a.A() : j12;
        long jK = (i10 & 8) != 0 ? c0.t.f67895a.k() : j13;
        long jE = (i10 & 16) != 0 ? c0.t.f67895a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? c0.t.f67895a.E() : j15;
        long jN = (i10 & 64) != 0 ? c0.t.f67895a.n() : j16;
        long j59 = jZ;
        long jF = (i10 & 128) != 0 ? c0.t.f67895a.F() : j17;
        long jO = (i10 & 256) != 0 ? c0.t.f67895a.o() : j18;
        long jS = (i10 & 512) != 0 ? c0.t.f67895a.S() : j19;
        long jT = (i10 & 1024) != 0 ? c0.t.f67895a.t() : j20;
        long jT2 = (i10 & 2048) != 0 ? c0.t.f67895a.T() : j21;
        long jU = (i10 & 4096) != 0 ? c0.t.f67895a.u() : j22;
        long jA2 = (i10 & 8192) != 0 ? c0.t.f67895a.a() : j23;
        long jG = (i10 & 16384) != 0 ? c0.t.f67895a.g() : j24;
        long jI = (i10 & 32768) != 0 ? c0.t.f67895a.I() : j25;
        long jR = (i10 & 65536) != 0 ? c0.t.f67895a.r() : j26;
        long jR2 = (i10 & 131072) != 0 ? c0.t.f67895a.R() : j27;
        long jS2 = (i10 & 262144) != 0 ? c0.t.f67895a.s() : j28;
        long j60 = (i10 & 524288) != 0 ? j59 : j29;
        long jF2 = (i10 & 1048576) != 0 ? c0.t.f67895a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? c0.t.f67895a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? c0.t.f67895a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? c0.t.f67895a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? c0.t.f67895a.c() : j34;
        long jI2 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.t.f67895a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? c0.t.f67895a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? c0.t.f67895a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? c0.t.f67895a.D() : j38;
        long J = (i10 & 536870912) != 0 ? c0.t.f67895a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? c0.t.f67895a.K() : j40;
        long jL = (i10 & Integer.MIN_VALUE) != 0 ? c0.t.f67895a.L() : j41;
        long jM = (i11 & 1) != 0 ? c0.t.f67895a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? c0.t.f67895a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? c0.t.f67895a.O() : j44;
        long jP = (i11 & 8) != 0 ? c0.t.f67895a.P() : j45;
        long jB2 = (i11 & 16) != 0 ? c0.t.f67895a.B() : j46;
        long jC2 = (i11 & 32) != 0 ? c0.t.f67895a.C() : j47;
        long jL2 = (i11 & 64) != 0 ? c0.t.f67895a.l() : j48;
        long jM2 = (i11 & 128) != 0 ? c0.t.f67895a.m() : j49;
        long jG2 = (i11 & 256) != 0 ? c0.t.f67895a.G() : j50;
        long jH2 = (i11 & 512) != 0 ? c0.t.f67895a.H() : j51;
        long jP2 = (i11 & 1024) != 0 ? c0.t.f67895a.p() : j52;
        long jQ = (i11 & 2048) != 0 ? c0.t.f67895a.q() : j53;
        long jU2 = (i11 & 4096) != 0 ? c0.t.f67895a.U() : j54;
        long jV = (i11 & 8192) != 0 ? c0.t.f67895a.V() : j55;
        long jV2 = (i11 & 16384) != 0 ? c0.t.f67895a.v() : j56;
        if ((i11 & 32768) != 0) {
            j57 = c0.t.f67895a.w();
        }
        return w(j59, j58, jA, jK, jE, jE2, jN, jF, jO, jS, jT, jT2, jU, jA2, jG, jI, jR, jR2, jS2, j60, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ, jU2, jV, jV2, j57);
    }

    @androidx.compose.runtime.a9
    public static final long y(@qd.l o6 o6Var, float f10) {
        if (androidx.compose.ui.unit.i.l(f10, 0)) {
            return o6Var.M0();
        }
        return androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(o6Var.U0(), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), o6Var.M0());
    }
}