package androidx.compose.ui.text;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.h5;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bI\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001mB%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB×\u0001\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b\b\u0010,Bï\u0001\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b\b\u0010/B\u0087\u0002\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b\b\u00104B\u009f\u0002\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b\b\u00109B\u0097\u0002\b\u0016\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b\b\u0010:B¡\u0002\b\u0016\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010>\u001a\u00020=\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b\b\u0010?B©\u0002\b\u0017\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010>\u001a\u00020=\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b\b\u0010@J\u000f\u0010A\u001a\u00020\u0002H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u00020\u00002\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\bF\u0010GJ\u009d\u0002\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\bH\u0010IJ¥\u0002\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0002H\u0007¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0004H\u0007¢\u0006\u0004\bN\u0010OJ\u0018\u0010P\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\bP\u0010GJ\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0004\bQ\u0010OJ\u0018\u0010R\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0002H\u0087\u0002¢\u0006\u0004\bR\u0010MJÝ\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\bS\u0010TJõ\u0001\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\bU\u0010VJ\u008d\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\bW\u0010XJ¥\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\bY\u0010ZJ\u009b\u0002\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b[\u0010\\J¯\u0002\u0010]\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b]\u0010^J¥\u0002\u0010_\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b_\u0010`J\u001a\u0010b\u001a\u00020a2\b\u0010E\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bb\u0010cJ\u0015\u0010d\u001a\u00020a2\u0006\u0010E\u001a\u00020\u0000¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020a2\u0006\u0010E\u001a\u00020\u0000¢\u0006\u0004\bf\u0010eJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020gH\u0000¢\u0006\u0004\bj\u0010iJ\u000f\u0010k\u001a\u00020\u0017H\u0016¢\u0006\u0004\bk\u0010lR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010p\u001a\u0004\bq\u0010DR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001c\u0010z\u001a\u0004\u0018\u00010%8GX\u0087\u0004¢\u0006\f\u0012\u0004\bx\u0010y\u001a\u0004\bv\u0010wR\u001c\u0010~\u001a\u0004\u0018\u00010'8GX\u0087\u0004¢\u0006\f\u0012\u0004\b}\u0010y\u001a\u0004\b{\u0010|R\u001f\u0010\u0082\u0001\u001a\u0004\u0018\u0001028GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010y\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0086\u0001\u001a\u0004\u0018\u0001008GX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0085\u0001\u0010y\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010<\u001a\u0004\u0018\u00010;8F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0013\u0010\f\u001a\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0013\u0010>\u001a\u00020=8F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0013\u0010\u000e\u001a\u00020\r8F¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008a\u0001R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00118F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u00138F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u00158F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010lR\u0013\u0010\u0019\u001a\u00020\r8F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u008a\u0001R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0013\u0010 \u001a\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u008a\u0001R\u0015\u0010\"\u001a\u0004\u0018\u00010!8F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0015\u0010$\u001a\u0004\u0018\u00010#8F¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0015\u00106\u001a\u0004\u0018\u0001058F¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0012\u0010&\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010iR\u0012\u0010(\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010iR\u0013\u0010)\u001a\u00020\r8F¢\u0006\b\u001a\u0006\b§\u0001\u0010\u008a\u0001R\u0015\u0010+\u001a\u0004\u0018\u00010*8F¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010.\u001a\u0004\u0018\u00010-8F¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u0012\u00103\u001a\u0002028F¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010iR\u0012\u00101\u001a\u0002008F¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010iR\u0015\u00108\u001a\u0004\u0018\u0001078F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001¨\u0006°\u0001"}, d2 = {"Landroidx/compose/ui/text/v4;", "", "Landroidx/compose/ui/text/z3;", "spanStyle", "Landroidx/compose/ui/text/u0;", "paragraphStyle", "Landroidx/compose/ui/text/b1;", "platformStyle", "<init>", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/b1;)V", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/u0;)V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/a;", "baselineShift", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "La1/e;", "localeList", "background", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/l;", "textAlign", "Landroidx/compose/ui/text/style/o;", "textDirection", "lineHeight", "Landroidx/compose/ui/text/style/w;", "textIndent", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/style/j;", "lineHeightStyle", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/style/g;", "lineBreak", "Landroidx/compose/ui/text/style/e;", "hyphens", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/text/style/y;", "textMotion", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "o0", "()Landroidx/compose/ui/text/z3;", "n0", "()Landroidx/compose/ui/text/u0;", "other", "e0", "(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;", "i0", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "g0", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "d0", "(Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/v4;", "c0", "(Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/v4;", "m0", "k0", "l0", "d", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;)Landroidx/compose/ui/text/v4;", "f", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;)Landroidx/compose/ui/text/v4;", "b", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;)Landroidx/compose/ui/text/v4;", "n", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "l", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "j", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "h", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/v4;", "", "equals", "(Ljava/lang/Object;)Z", "a0", "(Landroidx/compose/ui/text/v4;)Z", "Z", "", "hashCode", "()I", "b0", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/z3;", "O", "Landroidx/compose/ui/text/u0;", "L", "c", "Landroidx/compose/ui/text/b1;", "M", "()Landroidx/compose/ui/text/b1;", "P", "()Landroidx/compose/ui/text/style/l;", "Q", "()V", "deprecated_boxing_textAlign", "T", "()Landroidx/compose/ui/text/style/o;", "U", "deprecated_boxing_textDirection", "B", "()Landroidx/compose/ui/text/style/e;", "C", "deprecated_boxing_hyphens", "F", "()Landroidx/compose/ui/text/style/g;", "G", "deprecated_boxing_lineBreak", "s", "()Landroidx/compose/ui/graphics/x1;", "t", "()J", "p", "()F", "x", "A", "()Landroidx/compose/ui/text/font/v0;", "y", "()Landroidx/compose/ui/text/font/q0;", "z", "()Landroidx/compose/ui/text/font/r0;", "v", "()Landroidx/compose/ui/text/font/y;", "w", "E", "r", "()Landroidx/compose/ui/text/style/a;", "W", "()Landroidx/compose/ui/text/style/u;", "K", "()La1/e;", "q", "S", "()Landroidx/compose/ui/text/style/n;", "N", "()Landroidx/compose/ui/graphics/h5;", "u", "()Landroidx/compose/ui/graphics/drawscope/i;", "R", "V", "I", "X", "()Landroidx/compose/ui/text/style/w;", "J", "()Landroidx/compose/ui/text/style/j;", "D", "H", "Y", "()Landroidx/compose/ui/text/style/y;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f37128e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z3 f37130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u0 f37131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final b1 f37132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f37127d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final v4 f37129f = new v4(0, 0, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0, (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0, (androidx.compose.ui.text.style.w) null, (b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, androidx.core.view.y1.f44346x, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: TextStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/v4$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/v4;", "Default", "Landroidx/compose/ui/text/v4;", "a", "()Landroidx/compose/ui/text/v4;", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final v4 a() {
            return v4.f37129f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, iVar, i10, i11, j14, wVar, b1Var, jVar, i12, i13, yVar2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void C() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void G() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void Q() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void U() {
    }

    public static /* synthetic */ v4 c(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, int i10, Object obj) {
        androidx.compose.ui.text.style.e eVarD;
        androidx.compose.ui.text.style.g gVar2;
        long jM = (i10 & 1) != 0 ? v4Var.f37130a.m() : j10;
        long jQ = (i10 & 2) != 0 ? v4Var.f37130a.q() : j11;
        androidx.compose.ui.text.font.v0 v0VarT = (i10 & 4) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i10 & 8) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i10 & 16) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i10 & 32) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i10 & 64) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i10 & 128) != 0 ? v4Var.f37130a.u() : j12;
        androidx.compose.ui.text.style.a aVarK = (i10 & 256) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i10 & 512) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i10 & 1024) != 0 ? v4Var.f37130a.v() : eVar;
        long j15 = jM;
        long j16 = (i10 & 2048) != 0 ? v4Var.f37130a.j() : j13;
        androidx.compose.ui.text.style.n nVarY = (i10 & 4096) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i10 & 8192) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.text.style.n nVar2 = nVarY;
        androidx.compose.ui.text.style.l lVarH = (i10 & 16384) != 0 ? androidx.compose.ui.text.style.l.h(v4Var.f37131b.v()) : lVar;
        androidx.compose.ui.text.style.o oVarG = (i10 & 32768) != 0 ? androidx.compose.ui.text.style.o.g(v4Var.f37131b.y()) : oVar;
        long jQ2 = (i10 & 65536) != 0 ? v4Var.f37131b.q() : j14;
        androidx.compose.ui.text.style.w wVarZ = (i10 & 131072) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var2 = (i10 & 262144) != 0 ? v4Var.f37132c : b1Var;
        androidx.compose.ui.text.style.j jVarR = (i10 & 524288) != 0 ? v4Var.f37131b.r() : jVar;
        androidx.compose.ui.text.style.g gVarE = (i10 & 1048576) != 0 ? androidx.compose.ui.text.style.g.e(v4Var.f37131b.p()) : gVar;
        if ((i10 & 2097152) != 0) {
            gVar2 = gVarE;
            eVarD = androidx.compose.ui.text.style.e.d(v4Var.f37131b.m());
        } else {
            eVarD = eVar2;
            gVar2 = gVarE;
        }
        return v4Var.b(j15, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j16, nVar2, h5VarX, lVarH, oVarG, jQ2, wVarZ, b1Var2, jVarR, gVar2, eVarD);
    }

    public static /* synthetic */ v4 e(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, int i10, Object obj) {
        long jM = (i10 & 1) != 0 ? v4Var.f37130a.m() : j10;
        return v4Var.d(jM, (i10 & 2) != 0 ? v4Var.f37130a.q() : j11, (i10 & 4) != 0 ? v4Var.f37130a.t() : v0Var, (i10 & 8) != 0 ? v4Var.f37130a.r() : q0Var, (i10 & 16) != 0 ? v4Var.f37130a.s() : r0Var, (i10 & 32) != 0 ? v4Var.f37130a.o() : yVar, (i10 & 64) != 0 ? v4Var.f37130a.p() : str, (i10 & 128) != 0 ? v4Var.f37130a.u() : j12, (i10 & 256) != 0 ? v4Var.f37130a.k() : aVar, (i10 & 512) != 0 ? v4Var.f37130a.A() : uVar, (i10 & 1024) != 0 ? v4Var.f37130a.v() : eVar, (i10 & 2048) != 0 ? v4Var.f37130a.j() : j13, (i10 & 4096) != 0 ? v4Var.f37130a.y() : nVar, (i10 & 8192) != 0 ? v4Var.f37130a.x() : h5Var, (i10 & 16384) != 0 ? androidx.compose.ui.text.style.l.h(v4Var.f37131b.v()) : lVar, (i10 & 32768) != 0 ? androidx.compose.ui.text.style.o.g(v4Var.f37131b.y()) : oVar, (i10 & 65536) != 0 ? v4Var.f37131b.q() : j14, (i10 & 131072) != 0 ? v4Var.f37131b.z() : wVar);
    }

    public static /* synthetic */ v4 f0(v4 v4Var, v4 v4Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            v4Var2 = null;
        }
        return v4Var.e0(v4Var2);
    }

    public static /* synthetic */ v4 g(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i10, Object obj) {
        androidx.compose.ui.text.style.j jVarR;
        b1 b1Var2;
        long jM = (i10 & 1) != 0 ? v4Var.f37130a.m() : j10;
        long jQ = (i10 & 2) != 0 ? v4Var.f37130a.q() : j11;
        androidx.compose.ui.text.font.v0 v0VarT = (i10 & 4) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i10 & 8) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i10 & 16) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i10 & 32) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i10 & 64) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i10 & 128) != 0 ? v4Var.f37130a.u() : j12;
        androidx.compose.ui.text.style.a aVarK = (i10 & 256) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i10 & 512) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i10 & 1024) != 0 ? v4Var.f37130a.v() : eVar;
        long j15 = jM;
        long j16 = (i10 & 2048) != 0 ? v4Var.f37130a.j() : j13;
        androidx.compose.ui.text.style.n nVarY = (i10 & 4096) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i10 & 8192) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.text.style.n nVar2 = nVarY;
        androidx.compose.ui.text.style.l lVarH = (i10 & 16384) != 0 ? androidx.compose.ui.text.style.l.h(v4Var.f37131b.v()) : lVar;
        androidx.compose.ui.text.style.o oVarG = (i10 & 32768) != 0 ? androidx.compose.ui.text.style.o.g(v4Var.f37131b.y()) : oVar;
        long jQ2 = (i10 & 65536) != 0 ? v4Var.f37131b.q() : j14;
        androidx.compose.ui.text.style.w wVarZ = (i10 & 131072) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var3 = (i10 & 262144) != 0 ? v4Var.f37132c : b1Var;
        if ((i10 & 524288) != 0) {
            b1Var2 = b1Var3;
            jVarR = v4Var.f37131b.r();
        } else {
            jVarR = jVar;
            b1Var2 = b1Var3;
        }
        return v4Var.f(j15, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j16, nVar2, h5VarX, lVarH, oVarG, jQ2, wVarZ, b1Var2, jVarR);
    }

    public static v4 h0(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, b1 b1Var, androidx.compose.ui.text.style.y yVar2, int i10, Object obj) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar3 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar3 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i10 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i10 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i10 & 16384) != 0 ? null : iVar;
        androidx.compose.ui.text.style.l lVar2 = (i10 & 32768) != 0 ? null : lVar;
        androidx.compose.ui.text.style.o oVar2 = (i10 & 65536) != 0 ? null : oVar;
        if ((i10 & 131072) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        return v4Var.g0(j20, j16, v0Var2, q0Var2, r0Var2, yVar3, str2, j17, aVar2, uVar2, eVar3, j18, nVar2, h5Var2, iVar2, lVar2, oVar2, j19, (i10 & 262144) != 0 ? null : wVar, (i10 & 524288) != 0 ? null : jVar, (i10 & 1048576) != 0 ? null : gVar, (i10 & 2097152) != 0 ? null : eVar2, (i10 & 4194304) != 0 ? null : b1Var, (i10 & 8388608) != 0 ? null : yVar2);
    }

    public static /* synthetic */ v4 i(v4 v4Var, androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2, int i14, Object obj) {
        androidx.compose.ui.text.style.y yVarA;
        int i15;
        androidx.compose.ui.text.style.n nVar2;
        androidx.compose.ui.graphics.drawscope.i iVar2;
        int i16;
        int i17;
        androidx.compose.ui.text.style.w wVar2;
        b1 b1Var2;
        androidx.compose.ui.text.style.j jVar2;
        h5 h5Var2;
        long j14;
        androidx.compose.ui.text.font.v0 v0Var2;
        androidx.compose.ui.text.font.q0 q0Var2;
        androidx.compose.ui.text.font.r0 r0Var2;
        String str2;
        long j15;
        androidx.compose.ui.text.style.a aVar2;
        androidx.compose.ui.text.style.u uVar2;
        a1.e eVar2;
        long j16;
        long j17;
        androidx.compose.ui.graphics.x1 x1Var2;
        float f11;
        int i18;
        v4 v4Var2;
        androidx.compose.ui.text.font.y yVar3;
        float fI = (i14 & 2) != 0 ? v4Var.f37130a.i() : f10;
        long jQ = (i14 & 4) != 0 ? v4Var.f37130a.q() : j10;
        androidx.compose.ui.text.font.v0 v0VarT = (i14 & 8) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i14 & 16) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i14 & 32) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i14 & 64) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i14 & 128) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i14 & 256) != 0 ? v4Var.f37130a.u() : j11;
        androidx.compose.ui.text.style.a aVarK = (i14 & 512) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i14 & 1024) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i14 & 2048) != 0 ? v4Var.f37130a.v() : eVar;
        long j18 = (i14 & 4096) != 0 ? v4Var.f37130a.j() : j12;
        float f12 = fI;
        androidx.compose.ui.text.style.n nVarY = (i14 & 8192) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i14 & 16384) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVarN = (i14 & 32768) != 0 ? v4Var.f37130a.n() : iVar;
        int iV = (i14 & 65536) != 0 ? v4Var.f37131b.v() : i10;
        int iY = (i14 & 131072) != 0 ? v4Var.f37131b.y() : i11;
        long jQ2 = (i14 & 262144) != 0 ? v4Var.f37131b.q() : j13;
        androidx.compose.ui.text.style.w wVarZ = (i14 & 524288) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var3 = (i14 & 1048576) != 0 ? v4Var.f37132c : b1Var;
        androidx.compose.ui.text.style.j jVarR = (i14 & 2097152) != 0 ? v4Var.f37131b.r() : jVar;
        int iP = (i14 & 4194304) != 0 ? v4Var.f37131b.p() : i12;
        int iM = (i14 & 8388608) != 0 ? v4Var.f37131b.m() : i13;
        if ((i14 & 16777216) != 0) {
            i15 = iM;
            yVarA = v4Var.f37131b.A();
            nVar2 = nVarY;
            iVar2 = iVarN;
            i16 = iV;
            i17 = iY;
            wVar2 = wVarZ;
            b1Var2 = b1Var3;
            jVar2 = jVarR;
            i18 = iP;
            h5Var2 = h5VarX;
            j14 = jQ;
            v0Var2 = v0VarT;
            q0Var2 = q0VarR;
            r0Var2 = r0VarS;
            yVar3 = yVarO;
            str2 = strP;
            j15 = jU;
            aVar2 = aVarK;
            uVar2 = uVarA;
            eVar2 = eVarV;
            j16 = j18;
            j17 = jQ2;
            x1Var2 = x1Var;
            f11 = f12;
            v4Var2 = v4Var;
        } else {
            yVarA = yVar2;
            i15 = iM;
            nVar2 = nVarY;
            iVar2 = iVarN;
            i16 = iV;
            i17 = iY;
            wVar2 = wVarZ;
            b1Var2 = b1Var3;
            jVar2 = jVarR;
            h5Var2 = h5VarX;
            j14 = jQ;
            v0Var2 = v0VarT;
            q0Var2 = q0VarR;
            r0Var2 = r0VarS;
            str2 = strP;
            j15 = jU;
            aVar2 = aVarK;
            uVar2 = uVarA;
            eVar2 = eVarV;
            j16 = j18;
            j17 = jQ2;
            x1Var2 = x1Var;
            f11 = f12;
            i18 = iP;
            v4Var2 = v4Var;
            yVar3 = yVarO;
        }
        return v4Var2.h(x1Var2, f11, j14, v0Var2, q0Var2, r0Var2, yVar3, str2, j15, aVar2, uVar2, eVar2, j16, nVar2, h5Var2, iVar2, i16, i17, j17, wVar2, b1Var2, jVar2, i18, i15, yVarA);
    }

    public static v4 j0(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, androidx.compose.ui.text.style.w wVar, androidx.compose.ui.text.style.j jVar, int i12, int i13, b1 b1Var, androidx.compose.ui.text.style.y yVar2, int i14, Object obj) {
        long j15;
        long j16;
        long j17;
        long j18;
        int i15;
        int i16;
        long j19;
        int i17;
        int i18;
        if ((i14 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i14 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i14 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i14 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i14 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar3 = (i14 & 32) != 0 ? null : yVar;
        String str2 = (i14 & 64) != 0 ? null : str;
        if ((i14 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i14 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i14 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i14 & 1024) != 0 ? null : eVar;
        if ((i14 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i14 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i14 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i14 & 16384) != 0 ? null : iVar;
        if ((i14 & 32768) != 0) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            i15 = androidx.compose.ui.text.style.l.f37054i;
        } else {
            i15 = i10;
        }
        if ((i14 & 65536) != 0) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            i16 = androidx.compose.ui.text.style.o.f37068h;
        } else {
            i16 = i11;
        }
        if ((i14 & 131072) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        androidx.compose.ui.text.style.w wVar2 = (i14 & 262144) != 0 ? null : wVar;
        androidx.compose.ui.text.style.j jVar2 = (i14 & 524288) != 0 ? null : jVar;
        if ((i14 & 1048576) != 0) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            i17 = androidx.compose.ui.text.style.g.f37002f;
        } else {
            i17 = i12;
        }
        if ((i14 & 2097152) != 0) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            i18 = androidx.compose.ui.text.style.e.f36996e;
        } else {
            i18 = i13;
        }
        return v4Var.i0(j20, j16, v0Var2, q0Var2, r0Var2, yVar3, str2, j17, aVar2, uVar2, eVar2, j18, nVar2, h5Var2, iVar2, i15, i16, j19, wVar2, jVar2, i17, i18, (i14 & 4194304) != 0 ? null : b1Var, (i14 & 8388608) != 0 ? null : yVar2);
    }

    public static /* synthetic */ v4 k(v4 v4Var, androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2, int i10, Object obj) {
        androidx.compose.ui.text.style.y yVarA;
        androidx.compose.ui.text.style.e eVar3;
        androidx.compose.ui.text.style.n nVar2;
        androidx.compose.ui.graphics.drawscope.i iVar2;
        androidx.compose.ui.text.style.l lVar2;
        androidx.compose.ui.text.style.o oVar2;
        androidx.compose.ui.text.style.w wVar2;
        b1 b1Var2;
        androidx.compose.ui.text.style.j jVar2;
        h5 h5Var2;
        long j14;
        androidx.compose.ui.text.font.v0 v0Var2;
        androidx.compose.ui.text.font.q0 q0Var2;
        androidx.compose.ui.text.font.r0 r0Var2;
        String str2;
        long j15;
        androidx.compose.ui.text.style.a aVar2;
        androidx.compose.ui.text.style.u uVar2;
        a1.e eVar4;
        long j16;
        long j17;
        androidx.compose.ui.graphics.x1 x1Var2;
        float f11;
        androidx.compose.ui.text.style.g gVar2;
        v4 v4Var2;
        androidx.compose.ui.text.font.y yVar3;
        float fI = (i10 & 2) != 0 ? v4Var.f37130a.i() : f10;
        long jQ = (i10 & 4) != 0 ? v4Var.f37130a.q() : j10;
        androidx.compose.ui.text.font.v0 v0VarT = (i10 & 8) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i10 & 16) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i10 & 32) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i10 & 64) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i10 & 128) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i10 & 256) != 0 ? v4Var.f37130a.u() : j11;
        androidx.compose.ui.text.style.a aVarK = (i10 & 512) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i10 & 1024) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i10 & 2048) != 0 ? v4Var.f37130a.v() : eVar;
        long j18 = (i10 & 4096) != 0 ? v4Var.f37130a.j() : j12;
        float f12 = fI;
        androidx.compose.ui.text.style.n nVarY = (i10 & 8192) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i10 & 16384) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVarN = (i10 & 32768) != 0 ? v4Var.f37130a.n() : iVar;
        androidx.compose.ui.text.style.l lVarH = (i10 & 65536) != 0 ? androidx.compose.ui.text.style.l.h(v4Var.f37131b.v()) : lVar;
        androidx.compose.ui.text.style.o oVarG = (i10 & 131072) != 0 ? androidx.compose.ui.text.style.o.g(v4Var.f37131b.y()) : oVar;
        long jQ2 = (i10 & 262144) != 0 ? v4Var.f37131b.q() : j13;
        androidx.compose.ui.text.style.w wVarZ = (i10 & 524288) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var3 = (i10 & 1048576) != 0 ? v4Var.f37132c : b1Var;
        androidx.compose.ui.text.style.j jVarR = (i10 & 2097152) != 0 ? v4Var.f37131b.r() : jVar;
        androidx.compose.ui.text.style.g gVarE = (i10 & 4194304) != 0 ? androidx.compose.ui.text.style.g.e(v4Var.f37131b.p()) : gVar;
        androidx.compose.ui.text.style.e eVarD = (i10 & 8388608) != 0 ? androidx.compose.ui.text.style.e.d(v4Var.f37131b.m()) : eVar2;
        if ((i10 & 16777216) != 0) {
            eVar3 = eVarD;
            yVarA = v4Var.f37131b.A();
            nVar2 = nVarY;
            iVar2 = iVarN;
            lVar2 = lVarH;
            oVar2 = oVarG;
            wVar2 = wVarZ;
            b1Var2 = b1Var3;
            jVar2 = jVarR;
            gVar2 = gVarE;
            h5Var2 = h5VarX;
            j14 = jQ;
            v0Var2 = v0VarT;
            q0Var2 = q0VarR;
            r0Var2 = r0VarS;
            yVar3 = yVarO;
            str2 = strP;
            j15 = jU;
            aVar2 = aVarK;
            uVar2 = uVarA;
            eVar4 = eVarV;
            j16 = j18;
            j17 = jQ2;
            x1Var2 = x1Var;
            f11 = f12;
            v4Var2 = v4Var;
        } else {
            yVarA = yVar2;
            eVar3 = eVarD;
            nVar2 = nVarY;
            iVar2 = iVarN;
            lVar2 = lVarH;
            oVar2 = oVarG;
            wVar2 = wVarZ;
            b1Var2 = b1Var3;
            jVar2 = jVarR;
            h5Var2 = h5VarX;
            j14 = jQ;
            v0Var2 = v0VarT;
            q0Var2 = q0VarR;
            r0Var2 = r0VarS;
            str2 = strP;
            j15 = jU;
            aVar2 = aVarK;
            uVar2 = uVarA;
            eVar4 = eVarV;
            j16 = j18;
            j17 = jQ2;
            x1Var2 = x1Var;
            f11 = f12;
            gVar2 = gVarE;
            v4Var2 = v4Var;
            yVar3 = yVarO;
        }
        return v4Var2.j(x1Var2, f11, j14, v0Var2, q0Var2, r0Var2, yVar3, str2, j15, aVar2, uVar2, eVar4, j16, nVar2, h5Var2, iVar2, lVar2, oVar2, j17, wVar2, b1Var2, jVar2, gVar2, eVar3, yVarA);
    }

    public static /* synthetic */ v4 m(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2, int i14, Object obj) {
        androidx.compose.ui.text.style.y yVarA;
        int i15;
        long jM = (i14 & 1) != 0 ? v4Var.f37130a.m() : j10;
        long jQ = (i14 & 2) != 0 ? v4Var.f37130a.q() : j11;
        androidx.compose.ui.text.font.v0 v0VarT = (i14 & 4) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i14 & 8) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i14 & 16) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i14 & 32) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i14 & 64) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i14 & 128) != 0 ? v4Var.f37130a.u() : j12;
        androidx.compose.ui.text.style.a aVarK = (i14 & 256) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i14 & 512) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i14 & 1024) != 0 ? v4Var.f37130a.v() : eVar;
        long j15 = jM;
        long j16 = (i14 & 2048) != 0 ? v4Var.f37130a.j() : j13;
        androidx.compose.ui.text.style.n nVarY = (i14 & 4096) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i14 & 8192) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.text.style.n nVar2 = nVarY;
        androidx.compose.ui.graphics.drawscope.i iVarN = (i14 & 16384) != 0 ? v4Var.f37130a.n() : iVar;
        int iV = (i14 & 32768) != 0 ? v4Var.f37131b.v() : i10;
        int iY = (i14 & 65536) != 0 ? v4Var.f37131b.y() : i11;
        long jQ2 = (i14 & 131072) != 0 ? v4Var.f37131b.q() : j14;
        androidx.compose.ui.text.style.w wVarZ = (i14 & 262144) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var2 = (i14 & 524288) != 0 ? v4Var.f37132c : b1Var;
        androidx.compose.ui.text.style.j jVarR = (i14 & 1048576) != 0 ? v4Var.f37131b.r() : jVar;
        int iP = (i14 & 2097152) != 0 ? v4Var.f37131b.p() : i12;
        int iM = (i14 & 4194304) != 0 ? v4Var.f37131b.m() : i13;
        if ((i14 & 8388608) != 0) {
            i15 = iM;
            yVarA = v4Var.f37131b.A();
        } else {
            yVarA = yVar2;
            i15 = iM;
        }
        return v4Var.l(j15, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j16, nVar2, h5VarX, iVarN, iV, iY, jQ2, wVarZ, b1Var2, jVarR, iP, i15, yVarA);
    }

    public static /* synthetic */ v4 o(v4 v4Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2, int i10, Object obj) {
        androidx.compose.ui.text.style.y yVarA;
        androidx.compose.ui.text.style.e eVar3;
        long jM = (i10 & 1) != 0 ? v4Var.f37130a.m() : j10;
        long jQ = (i10 & 2) != 0 ? v4Var.f37130a.q() : j11;
        androidx.compose.ui.text.font.v0 v0VarT = (i10 & 4) != 0 ? v4Var.f37130a.t() : v0Var;
        androidx.compose.ui.text.font.q0 q0VarR = (i10 & 8) != 0 ? v4Var.f37130a.r() : q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = (i10 & 16) != 0 ? v4Var.f37130a.s() : r0Var;
        androidx.compose.ui.text.font.y yVarO = (i10 & 32) != 0 ? v4Var.f37130a.o() : yVar;
        String strP = (i10 & 64) != 0 ? v4Var.f37130a.p() : str;
        long jU = (i10 & 128) != 0 ? v4Var.f37130a.u() : j12;
        androidx.compose.ui.text.style.a aVarK = (i10 & 256) != 0 ? v4Var.f37130a.k() : aVar;
        androidx.compose.ui.text.style.u uVarA = (i10 & 512) != 0 ? v4Var.f37130a.A() : uVar;
        a1.e eVarV = (i10 & 1024) != 0 ? v4Var.f37130a.v() : eVar;
        long j15 = jM;
        long j16 = (i10 & 2048) != 0 ? v4Var.f37130a.j() : j13;
        androidx.compose.ui.text.style.n nVarY = (i10 & 4096) != 0 ? v4Var.f37130a.y() : nVar;
        h5 h5VarX = (i10 & 8192) != 0 ? v4Var.f37130a.x() : h5Var;
        androidx.compose.ui.text.style.n nVar2 = nVarY;
        androidx.compose.ui.graphics.drawscope.i iVarN = (i10 & 16384) != 0 ? v4Var.f37130a.n() : iVar;
        androidx.compose.ui.text.style.l lVarH = (i10 & 32768) != 0 ? androidx.compose.ui.text.style.l.h(v4Var.f37131b.v()) : lVar;
        androidx.compose.ui.text.style.o oVarG = (i10 & 65536) != 0 ? androidx.compose.ui.text.style.o.g(v4Var.f37131b.y()) : oVar;
        long jQ2 = (i10 & 131072) != 0 ? v4Var.f37131b.q() : j14;
        androidx.compose.ui.text.style.w wVarZ = (i10 & 262144) != 0 ? v4Var.f37131b.z() : wVar;
        b1 b1Var2 = (i10 & 524288) != 0 ? v4Var.f37132c : b1Var;
        androidx.compose.ui.text.style.j jVarR = (i10 & 1048576) != 0 ? v4Var.f37131b.r() : jVar;
        androidx.compose.ui.text.style.g gVarE = (i10 & 2097152) != 0 ? androidx.compose.ui.text.style.g.e(v4Var.f37131b.p()) : gVar;
        androidx.compose.ui.text.style.e eVarD = (i10 & 4194304) != 0 ? androidx.compose.ui.text.style.e.d(v4Var.f37131b.m()) : eVar2;
        if ((i10 & 8388608) != 0) {
            eVar3 = eVarD;
            yVarA = v4Var.f37131b.A();
        } else {
            yVarA = yVar2;
            eVar3 = eVarD;
        }
        return v4Var.n(j15, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j16, nVar2, h5VarX, iVarN, lVarH, oVarG, jQ2, wVarZ, b1Var2, jVarR, gVarE, eVar3, yVarA);
    }

    @qd.m
    public final androidx.compose.ui.text.font.v0 A() {
        return this.f37130a.t();
    }

    @qd.m
    @JvmName(name = "getHyphens-EaSxIns")
    public final androidx.compose.ui.text.style.e B() {
        return androidx.compose.ui.text.style.e.d(this.f37131b.m());
    }

    public final int D() {
        return this.f37131b.m();
    }

    public final long E() {
        return this.f37130a.u();
    }

    @qd.m
    @JvmName(name = "getLineBreak-LgCVezo")
    public final androidx.compose.ui.text.style.g F() {
        return androidx.compose.ui.text.style.g.e(this.f37131b.p());
    }

    public final int H() {
        return this.f37131b.p();
    }

    public final long I() {
        return this.f37131b.q();
    }

    @qd.m
    public final androidx.compose.ui.text.style.j J() {
        return this.f37131b.r();
    }

    @qd.m
    public final a1.e K() {
        return this.f37130a.v();
    }

    @qd.l
    public final u0 L() {
        return this.f37131b;
    }

    @qd.m
    public final b1 M() {
        return this.f37132c;
    }

    @qd.m
    public final h5 N() {
        return this.f37130a.x();
    }

    @qd.l
    public final z3 O() {
        return this.f37130a;
    }

    @qd.m
    @JvmName(name = "getTextAlign-buA522U")
    public final androidx.compose.ui.text.style.l P() {
        return androidx.compose.ui.text.style.l.h(this.f37131b.v());
    }

    public final int R() {
        return this.f37131b.v();
    }

    @qd.m
    public final androidx.compose.ui.text.style.n S() {
        return this.f37130a.y();
    }

    @qd.m
    @JvmName(name = "getTextDirection-mmuk1to")
    public final androidx.compose.ui.text.style.o T() {
        return androidx.compose.ui.text.style.o.g(this.f37131b.y());
    }

    public final int V() {
        return this.f37131b.y();
    }

    @qd.m
    public final androidx.compose.ui.text.style.u W() {
        return this.f37130a.A();
    }

    @qd.m
    public final androidx.compose.ui.text.style.w X() {
        return this.f37131b.z();
    }

    @qd.m
    public final androidx.compose.ui.text.style.y Y() {
        return this.f37131b.A();
    }

    public final boolean Z(@qd.l v4 v4Var) {
        return this == v4Var || this.f37130a.C(v4Var.f37130a);
    }

    public final boolean a0(@qd.l v4 v4Var) {
        if (this != v4Var) {
            return Intrinsics.g(this.f37131b, v4Var.f37131b) && this.f37130a.B(v4Var.f37130a);
        }
        return true;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, and TextMotion are deprecated. Please use the new stable copy constructor.")
    public final v4 b(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37130a.m()) ? this.f37130a.z() : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, this.f37130a.n(), (DefaultConstructorMarker) null);
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        if (eVar2 != null) {
            iK = eVar2.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        return new v4(z3Var, new u0(iO, iN, j14, wVar, y0VarA, jVar, iQ, iK, this.f37131b.A(), (DefaultConstructorMarker) null), b1Var);
    }

    public final int b0() {
        int iHashCode = (this.f37131b.hashCode() + (this.f37130a.D() * 31)) * 31;
        b1 b1Var = this.f37132c;
        return iHashCode + (b1Var != null ? b1Var.hashCode() : 0);
    }

    @a9
    @qd.l
    public final v4 c0(@qd.l u0 u0Var) {
        return new v4(this.f37130a, this.f37131b.B(u0Var));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    public final v4 d(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar) {
        int iO;
        int iN;
        z3 z3Var = new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37130a.m()) ? this.f37130a.z() : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, this.f37130a.w(), this.f37130a.n(), (DefaultConstructorMarker) null);
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        return new v4(z3Var, new u0(iO, iN, j14, wVar, this.f37131b.s(), this.f37131b.r(), this.f37131b.p(), this.f37131b.m(), this.f37131b.A(), (DefaultConstructorMarker) null), this.f37132c);
    }

    @a9
    @qd.l
    public final v4 d0(@qd.l z3 z3Var) {
        return new v4(this.f37130a.E(z3Var), this.f37131b);
    }

    @a9
    @qd.l
    public final v4 e0(@qd.m v4 v4Var) {
        return (v4Var == null || v4Var.equals(f37129f)) ? this : new v4(this.f37130a.E(v4Var.f37130a), this.f37131b.B(v4Var.f37131b));
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) obj;
        return Intrinsics.g(this.f37130a, v4Var.f37130a) && Intrinsics.g(this.f37131b, v4Var.f37131b) && Intrinsics.g(this.f37132c, v4Var.f37132c);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    public final v4 f(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar) {
        int iO;
        int iN;
        z3 z3Var = new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37130a.m()) ? this.f37130a.z() : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, this.f37130a.n(), (DefaultConstructorMarker) null);
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        return new v4(z3Var, new u0(iO, iN, j14, wVar, b1Var != null ? b1Var.a() : null, jVar, this.f37131b.p(), this.f37131b.m(), this.f37131b.A(), (DefaultConstructorMarker) null), b1Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "merge that takes nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    @a9
    public final v4 g0(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, b1 b1Var, androidx.compose.ui.text.style.y yVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3VarC = b4.c(this.f37130a, j10, null, Float.NaN, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar);
        u0 u0Var = this.f37131b;
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        if (eVar2 != null) {
            iK = eVar2.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        u0 u0VarA = v0.a(u0Var, iO, iN, j14, wVar, y0VarA, jVar, iQ, iK, yVar2);
        return (this.f37130a == z3VarC && this.f37131b == u0VarA) ? this : new v4(z3VarC, u0VarA);
    }

    @qd.l
    public final v4 h(@qd.m androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j11, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j13, @qd.m androidx.compose.ui.text.style.w wVar, @qd.m b1 b1Var, @qd.m androidx.compose.ui.text.style.j jVar, int i12, int i13, @qd.m androidx.compose.ui.text.style.y yVar2) {
        return new v4(new z3(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null), new u0(i10, i11, j13, wVar, b1Var != null ? b1Var.a() : null, jVar, i12, i13, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    public int hashCode() {
        int iHashCode = (this.f37131b.hashCode() + (this.f37130a.hashCode() * 31)) * 31;
        b1 b1Var = this.f37132c;
        return iHashCode + (b1Var != null ? b1Var.hashCode() : 0);
    }

    @a9
    @qd.l
    public final v4 i0(long j10, long j11, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j12, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j13, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, @qd.m androidx.compose.ui.text.style.w wVar, @qd.m androidx.compose.ui.text.style.j jVar, int i12, int i13, @qd.m b1 b1Var, @qd.m androidx.compose.ui.text.style.y yVar2) {
        z3 z3VarC = b4.c(this.f37130a, j10, null, Float.NaN, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar);
        u0 u0VarA = v0.a(this.f37131b, i10, i11, j14, wVar, b1Var != null ? b1Var.a() : null, jVar, i12, i13, yVar2);
        return (this.f37130a == z3VarC && this.f37131b == u0VarA) ? this : new v4(z3VarC, u0VarA);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public final v4 j(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null);
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        if (eVar2 != null) {
            iK = eVar2.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        return new v4(z3Var, new u0(iO, iN, j13, wVar, y0VarA, jVar, iQ, iK, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    @a9
    @qd.l
    public final v4 k0(@qd.l u0 u0Var) {
        return c0(u0Var);
    }

    @qd.l
    public final v4 l(long j10, long j11, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j12, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j13, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, @qd.m androidx.compose.ui.text.style.w wVar, @qd.m b1 b1Var, @qd.m androidx.compose.ui.text.style.j jVar, int i12, int i13, @qd.m androidx.compose.ui.text.style.y yVar2) {
        return new v4(new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37130a.m()) ? this.f37130a.z() : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null), new u0(i10, i11, j14, wVar, b1Var != null ? b1Var.a() : null, jVar, i12, i13, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    @a9
    @qd.l
    public final v4 l0(@qd.l z3 z3Var) {
        return d0(z3Var);
    }

    @a9
    @qd.l
    public final v4 m0(@qd.l v4 v4Var) {
        return e0(v4Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public final v4 n(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37130a.m()) ? this.f37130a.z() : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null);
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        if (eVar2 != null) {
            iK = eVar2.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        return new v4(z3Var, new u0(iO, iN, j14, wVar, y0VarA, jVar, iQ, iK, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    @a9
    @qd.l
    public final u0 n0() {
        return this.f37131b;
    }

    @a9
    @qd.l
    public final z3 o0() {
        return this.f37130a;
    }

    public final float p() {
        return this.f37130a.i();
    }

    public final long q() {
        return this.f37130a.j();
    }

    @qd.m
    public final androidx.compose.ui.text.style.a r() {
        return this.f37130a.k();
    }

    @qd.m
    public final androidx.compose.ui.graphics.x1 s() {
        return this.f37130a.l();
    }

    public final long t() {
        return this.f37130a.m();
    }

    @qd.l
    public String toString() {
        return "TextStyle(color=" + ((Object) androidx.compose.ui.graphics.h2.L(this.f37130a.m())) + ", brush=" + this.f37130a.l() + ", alpha=" + this.f37130a.i() + ", fontSize=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37130a.q())) + ", fontWeight=" + this.f37130a.t() + ", fontStyle=" + this.f37130a.r() + ", fontSynthesis=" + this.f37130a.s() + ", fontFamily=" + this.f37130a.o() + ", fontFeatureSettings=" + this.f37130a.p() + ", letterSpacing=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37130a.u())) + ", baselineShift=" + this.f37130a.k() + ", textGeometricTransform=" + this.f37130a.A() + ", localeList=" + this.f37130a.v() + ", background=" + ((Object) androidx.compose.ui.graphics.h2.L(this.f37130a.j())) + ", textDecoration=" + this.f37130a.y() + ", shadow=" + this.f37130a.x() + ", drawStyle=" + this.f37130a.n() + ", textAlign=" + ((Object) androidx.compose.ui.text.style.l.n(this.f37131b.v())) + ", textDirection=" + ((Object) androidx.compose.ui.text.style.o.m(this.f37131b.y())) + ", lineHeight=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37131b.q())) + ", textIndent=" + this.f37131b.z() + ", platformStyle=" + this.f37132c + ", lineHeightStyle=" + this.f37131b.r() + ", lineBreak=" + ((Object) androidx.compose.ui.text.style.g.p(this.f37131b.p())) + ", hyphens=" + ((Object) androidx.compose.ui.text.style.e.j(this.f37131b.m())) + ", textMotion=" + this.f37131b.A() + ')';
    }

    @qd.m
    public final androidx.compose.ui.graphics.drawscope.i u() {
        return this.f37130a.n();
    }

    @qd.m
    public final androidx.compose.ui.text.font.y v() {
        return this.f37130a.o();
    }

    @qd.m
    public final String w() {
        return this.f37130a.p();
    }

    public final long x() {
        return this.f37130a.q();
    }

    @qd.m
    public final androidx.compose.ui.text.font.q0 y() {
        return this.f37130a.r();
    }

    @qd.m
    public final androidx.compose.ui.text.font.r0 z() {
        return this.f37130a.s();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, iVar, lVar, oVar, j14, wVar, b1Var, jVar, gVar, eVar2, yVar2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like TextMotion are deprecated. Please use the new stable constructor.")
    public /* synthetic */ v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, lVar, oVar, j14, wVar, b1Var, jVar, gVar, eVar2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, lVar, oVar, j14, wVar, b1Var, jVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, lVar, oVar, j14, wVar);
    }

    public /* synthetic */ v4(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, iVar, i10, i11, j13, wVar, b1Var, jVar, i12, i13, yVar2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ v4(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, iVar, lVar, oVar, j13, wVar, b1Var, jVar, gVar, eVar2, yVar2);
    }

    public v4(@qd.l z3 z3Var, @qd.l u0 u0Var, @qd.m b1 b1Var) {
        this.f37130a = z3Var;
        this.f37131b = u0Var;
        this.f37132c = b1Var;
    }

    public /* synthetic */ v4(z3 z3Var, u0 u0Var, b1 b1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z3Var, u0Var, (i10 & 4) != 0 ? null : b1Var);
    }

    public v4(@qd.l z3 z3Var, @qd.l u0 u0Var) {
        this(z3Var, u0Var, w4.b(z3Var.w(), u0Var.s()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i10 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i10 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.text.style.l lVar2 = (i10 & 16384) != 0 ? null : lVar;
        androidx.compose.ui.text.style.o oVar2 = (i10 & 32768) != 0 ? null : oVar;
        if ((i10 & 65536) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        this(j20, j16, v0Var2, q0Var2, r0Var2, yVar2, str2, j17, aVar2, uVar2, eVar2, j18, nVar2, h5Var2, lVar2, oVar2, j19, (i10 & 131072) != 0 ? null : wVar);
    }

    private v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar) {
        int iO;
        int iN;
        z3 z3Var = new z3(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, (DefaultConstructorMarker) null);
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        androidx.compose.ui.text.style.g.f36998b.getClass();
        int i10 = androidx.compose.ui.text.style.g.f37002f;
        androidx.compose.ui.text.style.e.f36993b.getClass();
        int i11 = iO;
        int i12 = iN;
        this(z3Var, new u0(i11, i12, j14, wVar, (y0) null, (androidx.compose.ui.text.style.j) null, i10, androidx.compose.ui.text.style.e.f36996e, (androidx.compose.ui.text.style.y) null, (DefaultConstructorMarker) null), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i10 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i10 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.text.style.l lVar2 = (i10 & 16384) != 0 ? null : lVar;
        androidx.compose.ui.text.style.o oVar2 = (i10 & 32768) != 0 ? null : oVar;
        if ((i10 & 65536) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        this(j20, j16, v0Var2, q0Var2, r0Var2, yVar2, str2, j17, aVar2, uVar2, eVar2, j18, nVar2, h5Var2, lVar2, oVar2, j19, (i10 & 131072) != 0 ? null : wVar, (i10 & 262144) != 0 ? null : b1Var, (i10 & 524288) != 0 ? null : jVar);
    }

    private v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar) {
        int iO;
        int iN;
        z3 z3Var = new z3(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, (androidx.compose.ui.graphics.drawscope.i) null, (DefaultConstructorMarker) null);
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        int i10 = androidx.compose.ui.text.style.g.f37002f;
        androidx.compose.ui.text.style.e.f36993b.getClass();
        this(z3Var, new u0(iO, iN, j14, wVar, y0VarA, jVar, i10, androidx.compose.ui.text.style.e.f36996e, (androidx.compose.ui.text.style.y) null, (DefaultConstructorMarker) null), b1Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar3 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i10 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i10 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.text.style.l lVar2 = (i10 & 16384) != 0 ? null : lVar;
        androidx.compose.ui.text.style.o oVar2 = (i10 & 32768) != 0 ? null : oVar;
        if ((i10 & 65536) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        this(j20, j16, v0Var2, q0Var2, r0Var2, yVar2, str2, j17, aVar2, uVar2, eVar3, j18, nVar2, h5Var2, lVar2, oVar2, j19, (i10 & 131072) != 0 ? null : wVar, (i10 & 262144) != 0 ? null : b1Var, (i10 & 524288) != 0 ? null : jVar, (i10 & 1048576) != 0 ? null : gVar, (i10 & 2097152) != 0 ? null : eVar2);
    }

    private v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, (androidx.compose.ui.graphics.drawscope.i) null, 32768, (DefaultConstructorMarker) null);
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar == null) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        } else {
            iQ = gVar.q();
        }
        if (eVar2 == null) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        } else {
            iK = eVar2.k();
        }
        this(z3Var, new u0(iO, iN, j14, wVar, y0VarA, jVar, iQ, iK, (androidx.compose.ui.text.style.y) null, 256, (DefaultConstructorMarker) null), b1Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar3 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar3 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i10 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i10 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i10 & 16384) != 0 ? null : iVar;
        androidx.compose.ui.text.style.l lVar2 = (i10 & 32768) != 0 ? null : lVar;
        androidx.compose.ui.text.style.o oVar2 = (i10 & 65536) != 0 ? null : oVar;
        if ((i10 & 131072) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        this(j20, j16, v0Var2, q0Var2, r0Var2, yVar3, str2, j17, aVar2, uVar2, eVar3, j18, nVar2, h5Var2, iVar2, lVar2, oVar2, j19, (i10 & 262144) != 0 ? null : wVar, (i10 & 524288) != 0 ? null : b1Var, (i10 & 1048576) != 0 ? null : jVar, (i10 & 2097152) != 0 ? null : gVar, (i10 & 4194304) != 0 ? null : eVar2, (i10 & 8388608) != 0 ? null : yVar2);
    }

    private v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null);
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar == null) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        } else {
            iQ = gVar.q();
        }
        if (eVar2 == null) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        } else {
            iK = eVar2.k();
        }
        this(z3Var, new u0(iO, iN, j14, wVar, y0VarA, jVar, iQ, iK, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long j15;
        long j16;
        long j17;
        long j18;
        int i15;
        int i16;
        long j19;
        int i17;
        int i18;
        if ((i14 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j10;
        }
        if ((i14 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i14 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i14 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i14 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar3 = (i14 & 32) != 0 ? null : yVar;
        String str2 = (i14 & 64) != 0 ? null : str;
        if ((i14 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j17 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j17 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i14 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i14 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i14 & 1024) != 0 ? null : eVar;
        if ((i14 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        androidx.compose.ui.text.style.n nVar2 = (i14 & 4096) != 0 ? null : nVar;
        long j20 = j15;
        h5 h5Var2 = (i14 & 8192) != 0 ? null : h5Var;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i14 & 16384) != 0 ? null : iVar;
        if ((i14 & 32768) != 0) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            i15 = androidx.compose.ui.text.style.l.f37054i;
        } else {
            i15 = i10;
        }
        if ((i14 & 65536) != 0) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            i16 = androidx.compose.ui.text.style.o.f37068h;
        } else {
            i16 = i11;
        }
        if ((i14 & 131072) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j19 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j19 = j14;
        }
        androidx.compose.ui.text.style.w wVar2 = (i14 & 262144) != 0 ? null : wVar;
        b1 b1Var2 = (i14 & 524288) != 0 ? null : b1Var;
        androidx.compose.ui.text.style.j jVar2 = (i14 & 1048576) != 0 ? null : jVar;
        if ((i14 & 2097152) != 0) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            i17 = androidx.compose.ui.text.style.g.f37002f;
        } else {
            i17 = i12;
        }
        if ((i14 & 4194304) != 0) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            i18 = androidx.compose.ui.text.style.e.f36996e;
        } else {
            i18 = i13;
        }
        this(j20, j16, v0Var2, q0Var2, r0Var2, yVar3, str2, j17, aVar2, uVar2, eVar2, j18, nVar2, h5Var2, iVar2, i15, i16, j19, wVar2, b1Var2, jVar2, i17, i18, (i14 & 8388608) != 0 ? null : yVar2);
    }

    private v4(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j14, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2) {
        this(new z3(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null), new u0(i10, i11, j14, wVar, b1Var != null ? b1Var.a() : null, jVar, i12, i13, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public v4(androidx.compose.ui.graphics.x1 r29, float r30, long r31, androidx.compose.ui.text.font.v0 r33, androidx.compose.ui.text.font.q0 r34, androidx.compose.ui.text.font.r0 r35, androidx.compose.ui.text.font.y r36, java.lang.String r37, long r38, androidx.compose.ui.text.style.a r40, androidx.compose.ui.text.style.u r41, a1.e r42, long r43, androidx.compose.ui.text.style.n r45, androidx.compose.ui.graphics.h5 r46, androidx.compose.ui.graphics.drawscope.i r47, int r48, int r49, long r50, androidx.compose.ui.text.style.w r52, androidx.compose.ui.text.b1 r53, androidx.compose.ui.text.style.j r54, int r55, int r56, androidx.compose.ui.text.style.y r57, int r58, kotlin.jvm.internal.DefaultConstructorMarker r59) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.v4.<init>(androidx.compose.ui.graphics.x1, float, long, androidx.compose.ui.text.font.v0, androidx.compose.ui.text.font.q0, androidx.compose.ui.text.font.r0, androidx.compose.ui.text.font.y, java.lang.String, long, androidx.compose.ui.text.style.a, androidx.compose.ui.text.style.u, a1.e, long, androidx.compose.ui.text.style.n, androidx.compose.ui.graphics.h5, androidx.compose.ui.graphics.drawscope.i, int, int, long, androidx.compose.ui.text.style.w, androidx.compose.ui.text.b1, androidx.compose.ui.text.style.j, int, int, androidx.compose.ui.text.style.y, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private v4(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar2) {
        this(new z3(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null), new u0(i10, i11, j13, wVar, b1Var != null ? b1Var.a() : null, jVar, i12, i13, yVar2, (DefaultConstructorMarker) null), b1Var);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public v4(androidx.compose.ui.graphics.x1 r29, float r30, long r31, androidx.compose.ui.text.font.v0 r33, androidx.compose.ui.text.font.q0 r34, androidx.compose.ui.text.font.r0 r35, androidx.compose.ui.text.font.y r36, java.lang.String r37, long r38, androidx.compose.ui.text.style.a r40, androidx.compose.ui.text.style.u r41, a1.e r42, long r43, androidx.compose.ui.text.style.n r45, androidx.compose.ui.graphics.h5 r46, androidx.compose.ui.graphics.drawscope.i r47, androidx.compose.ui.text.style.l r48, androidx.compose.ui.text.style.o r49, long r50, androidx.compose.ui.text.style.w r52, androidx.compose.ui.text.b1 r53, androidx.compose.ui.text.style.j r54, androidx.compose.ui.text.style.g r55, androidx.compose.ui.text.style.e r56, androidx.compose.ui.text.style.y r57, int r58, kotlin.jvm.internal.DefaultConstructorMarker r59) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.v4.<init>(androidx.compose.ui.graphics.x1, float, long, androidx.compose.ui.text.font.v0, androidx.compose.ui.text.font.q0, androidx.compose.ui.text.font.r0, androidx.compose.ui.text.font.y, java.lang.String, long, androidx.compose.ui.text.style.a, androidx.compose.ui.text.style.u, a1.e, long, androidx.compose.ui.text.style.n, androidx.compose.ui.graphics.h5, androidx.compose.ui.graphics.drawscope.i, androidx.compose.ui.text.style.l, androidx.compose.ui.text.style.o, long, androidx.compose.ui.text.style.w, androidx.compose.ui.text.b1, androidx.compose.ui.text.style.j, androidx.compose.ui.text.style.g, androidx.compose.ui.text.style.e, androidx.compose.ui.text.style.y, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private v4(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j13, androidx.compose.ui.text.style.w wVar, b1 b1Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar2, androidx.compose.ui.text.style.y yVar2) {
        int iO;
        int iN;
        int iQ;
        int iK;
        z3 z3Var = new z3(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, b1Var != null ? b1Var.b() : null, iVar, (DefaultConstructorMarker) null);
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        y0 y0VarA = b1Var != null ? b1Var.a() : null;
        if (gVar == null) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        } else {
            iQ = gVar.q();
        }
        if (eVar2 == null) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        } else {
            iK = eVar2.k();
        }
        this(z3Var, new u0(iO, iN, j13, wVar, y0VarA, jVar, iQ, iK, yVar2, (DefaultConstructorMarker) null), b1Var);
    }
}