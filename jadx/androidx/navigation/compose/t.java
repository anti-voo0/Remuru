package androidx.navigation.compose;

import androidx.compose.animation.l2;
import androidx.navigation.compose.d;
import androidx.navigation.compose.e;
import androidx.navigation.g2;
import androidx.navigation.g3;
import androidx.navigation.i2;
import androidx.navigation.q1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavGraphBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\u001aT\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0087\u0002\u0010\u001a\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a¯\u0002\u0010\u001e\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u001e\u0010\u001f\u001aÇ\u0002\u0010&\u001a\u00020\n\"\n\b\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\n\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122$\b\b\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0012H\u0086\b¢\u0006\u0004\b&\u0010'\u001aÎ\u0002\u0010)\u001a\u00020\n\"\b\b\u0000\u0010!*\u00020 *\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0012¢\u0006\u0004\b)\u0010*\u001a\\\u0010-\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b-\u0010.\u001að\u0001\u0010/\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032#\b\u0002\u0010\u0013\u001a\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u00122#\b\u0002\u0010\u0015\u001a\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u00122#\b\u0002\u0010\u0016\u001a\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u00122#\b\u0002\u0010\u0017\u001a\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b/\u00100\u001a¬\u0002\u00101\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122(\b\u0002\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012¢\u0006\u0004\b1\u00102\u001aÈ\u0002\u00103\u001a\u00020\n\"\n\b\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\n\u0010+\u001a\u0006\u0012\u0002\b\u00030(2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\n\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122\u0019\b\b\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012H\u0086\b¢\u0006\u0004\b3\u00104\u001aÏ\u0002\u00105\u001a\u00020\n\"\b\b\u0000\u0010!*\u00020 *\u00020\u00002\n\u0010+\u001a\u0006\u0012\u0002\b\u00030(2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012¢\u0006\u0004\b5\u00106\u001aÄ\u0002\u00107\u001a\u00020\n\"\n\b\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u0006\u0010+\u001a\u00020 2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\n\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\n\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122\u0019\b\b\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012H\u0086\b¢\u0006\u0004\b7\u00108\u001aË\u0002\u00109\u001a\u00020\n\"\b\b\u0000\u0010!*\u00020 *\u00020\u00002\u0006\u0010+\u001a\u00020 2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032(\b\u0002\u0010\u0013\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0015\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0016\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122(\b\u0002\u0010\u001d\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c¢\u0006\u0002\b\u0011\u0018\u00010\b¢\u0006\u0002\b\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u0012¢\u0006\u0004\b9\u0010:\u001a\\\u0010=\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010<\u001a\u00020;2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0004\b=\u0010>\u001at\u0010?\u001a\u00020\n\"\n\b\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010<\u001a\u00020;2\u0019\b\b\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\b¢\u0006\u0004\b?\u0010@\u001a{\u0010A\u001a\u00020\n\"\b\b\u0000\u0010!*\u00020 *\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u001d\b\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\b\u00030$¢\u0006\u0002\b\u00110\"2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010<\u001a\u00020;2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0004\bA\u0010B¨\u0006C"}, d2 = {"Landroidx/navigation/i2;", "", "route", "", "Landroidx/navigation/c0;", "arguments", "Landroidx/navigation/q1;", "deepLinks", "Lkotlin/Function1;", "Landroidx/navigation/p0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/animation/m;", "Landroidx/compose/animation/n0;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ExtensionFunctionType;", "enterTransition", "Landroidx/compose/animation/p0;", "exitTransition", "popEnterTransition", "popExitTransition", "Lkotlin/Function2;", "Landroidx/compose/animation/k;", "b", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/animation/l2;", "sizeTransform", "a", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "T", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "typeMap", "d", "(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/reflect/KClass;", "e", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "startDestination", "builder", "s", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "t", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "u", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "v", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "w", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "q", "(Landroidx/navigation/i2;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "r", "(Landroidx/navigation/i2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/window/l;", "dialogProperties", "k", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "l", "(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "m", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n115#2:734\n115#2:739\n115#2:744\n115#2:749\n115#2:760\n115#2:765\n1863#3,2:735\n1863#3,2:737\n1863#3,2:740\n1863#3,2:742\n1863#3,2:745\n1863#3,2:747\n1863#3,2:750\n1863#3,2:752\n1863#3,2:754\n1863#3,2:756\n1863#3,2:758\n1863#3,2:761\n1863#3,2:763\n1863#3,2:767\n1#4:766\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n*L\n56#1:734\n106#1:739\n159#1:744\n266#1:749\n666#1:760\n724#1:765\n59#1:735,2\n62#1:737,2\n108#1:740,2\n109#1:742,2\n161#1:745,2\n162#1:747,2\n272#1:750,2\n400#1:752,2\n401#1:754,2\n517#1:756,2\n632#1:758,2\n672#1:761,2\n673#1:763,2\n730#1:767,2\n*E\n"})
public final class t {

    /* JADX INFO: compiled from: NavGraphBuilder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58914a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f58914a = function3;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(kVar, p0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1516831465, i10, -1, "androidx.navigation.compose.composable.<anonymous> (NavGraphBuilder.kt:55)");
            }
            this.f58914a.r(p0Var, h0Var, Integer.valueOf((i10 >> 3) & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    public static void A(i2 i2Var, String str, String str2, List list, List list2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i10, Object obj) {
        List list3 = (i10 & 4) != 0 ? EmptyList.f107855a : list;
        List list4 = (i10 & 8) != 0 ? EmptyList.f107855a : list2;
        Function1 function16 = (i10 & 16) != 0 ? null : function1;
        Function1 function17 = (i10 & 32) != 0 ? null : function12;
        u(i2Var, str, str2, list3, list4, function16, function17, (i10 & 64) != 0 ? function16 : function13, (i10 & 128) != 0 ? function17 : function14, null, function15);
    }

    public static void B(i2 i2Var, String str, String str2, List list, List list2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, Object obj) {
        Function1 function17;
        i2 i2Var2;
        String str3;
        String str4;
        Function1 function18;
        List list3 = (i10 & 4) != 0 ? EmptyList.f107855a : list;
        List list4 = (i10 & 8) != 0 ? EmptyList.f107855a : list2;
        Function1 function19 = (i10 & 16) != 0 ? null : function1;
        Function1 function110 = (i10 & 32) != 0 ? null : function12;
        Function1 function111 = (i10 & 64) != 0 ? function19 : function13;
        Function1 function112 = (i10 & 128) != 0 ? function110 : function14;
        if ((i10 & 256) != 0) {
            function17 = null;
            str3 = str;
            str4 = str2;
            function18 = function16;
            i2Var2 = i2Var;
        } else {
            function17 = function15;
            i2Var2 = i2Var;
            str3 = str;
            str4 = str2;
            function18 = function16;
        }
        u(i2Var2, str3, str4, list3, list4, function19, function110, function111, function112, function17, function18);
    }

    public static void C(i2 i2Var, KClass kClass, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            MapsKt.z();
        }
        if ((i10 & 4) != 0) {
            EmptyList emptyList = EmptyList.f107855a;
        }
        Intrinsics.P();
        throw null;
    }

    public static void D(i2 i2Var, KClass kClass, KClass kClass2, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, Object obj) {
        Function1 function17;
        i2 i2Var2;
        KClass kClass3;
        KClass kClass4;
        Function1 function18;
        Map mapZ = (i10 & 4) != 0 ? MapsKt.z() : map;
        List list2 = (i10 & 8) != 0 ? EmptyList.f107855a : list;
        Function1 function19 = (i10 & 16) != 0 ? null : function1;
        Function1 function110 = (i10 & 32) != 0 ? null : function12;
        Function1 function111 = (i10 & 64) != 0 ? function19 : function13;
        Function1 function112 = (i10 & 128) != 0 ? function110 : function14;
        if ((i10 & 256) != 0) {
            function17 = null;
            kClass3 = kClass;
            kClass4 = kClass2;
            function18 = function16;
            i2Var2 = i2Var;
        } else {
            function17 = function15;
            i2Var2 = i2Var;
            kClass3 = kClass;
            kClass4 = kClass2;
            function18 = function16;
        }
        w(i2Var2, kClass3, kClass4, mapZ, list2, function19, function110, function111, function112, function17, function18);
    }

    public static final void a(@qd.l i2 i2Var, @qd.l String str, @qd.l List<androidx.navigation.c0> list, @qd.l List<q1> list2, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, @qd.l Function4<? super androidx.compose.animation.k, ? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        f fVar = new f((e) i2Var.v().e(e.class), str, function4);
        for (androidx.navigation.c0 c0Var : list) {
            fVar.b(c0Var.a(), c0Var.b());
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            fVar.e((q1) it.next());
        }
        fVar.x(function1);
        fVar.y(function12);
        fVar.z(function13);
        fVar.A(function14);
        fVar.B(function15);
        i2Var.u(fVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of composable builder that supports sizeTransform")
    public static final /* synthetic */ void b(i2 i2Var, String str, List list, List list2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function4 function4) {
        f fVar = new f((e) i2Var.v().e(e.class), str, function4);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.navigation.c0 c0Var = (androidx.navigation.c0) it.next();
            fVar.b(c0Var.a(), c0Var.b());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            fVar.e((q1) it2.next());
        }
        fVar.x(function1);
        fVar.y(function12);
        fVar.z(function13);
        fVar.A(function14);
        i2Var.u(fVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of composable builder that supports AnimatedContent")
    public static final void c(i2 i2Var, String str, List list, List list2, Function3 function3) {
        e.b bVar = new e.b((e) i2Var.v().e(e.class), (Function4) new androidx.compose.runtime.internal.z(-1516831465, true, new a(function3)));
        bVar.s0(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.navigation.c0 c0Var = (androidx.navigation.c0) it.next();
            bVar.c(c0Var.a(), c0Var.b());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            bVar.e((q1) it2.next());
        }
        i2Var.r(bVar);
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void d(i2 i2Var, Map<KType, g3<?>> map, List<q1> list, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, Function4<? super androidx.compose.animation.k, ? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        Intrinsics.P();
        throw null;
    }

    public static final <T> void e(@qd.l i2 i2Var, @qd.l KClass<T> kClass, @qd.l Map<KType, g3<?>> map, @qd.l List<q1> list, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, @qd.l Function4<? super androidx.compose.animation.k, ? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        f fVar = new f((e) i2Var.v().e(e.class), kClass, map, function4);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fVar.e((q1) it.next());
        }
        fVar.x(function1);
        fVar.y(function12);
        fVar.z(function13);
        fVar.A(function14);
        fVar.B(function15);
        i2Var.u(fVar);
    }

    public static void f(i2 i2Var, String str, List list, List list2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        List list4 = list2;
        Function1 function16 = (i10 & 8) != 0 ? null : function1;
        Function1 function17 = (i10 & 16) != 0 ? null : function12;
        a(i2Var, str, list3, list4, function16, function17, (i10 & 32) != 0 ? function16 : function13, (i10 & 64) != 0 ? function17 : function14, (i10 & 128) != 0 ? null : function15, function4);
    }

    public static void g(i2 i2Var, String str, List list, List list2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        List list4 = list2;
        Function1 function15 = (i10 & 8) != 0 ? null : function1;
        Function1 function16 = (i10 & 16) != 0 ? null : function12;
        b(i2Var, str, list3, list4, function15, function16, (i10 & 32) != 0 ? function15 : function13, (i10 & 64) != 0 ? function16 : function14, function4);
    }

    public static void h(i2 i2Var, String str, List list, List list2, Function3 function3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i10 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        c(i2Var, str, list, list2, function3);
    }

    public static void i(i2 i2Var, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function4 function4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            MapsKt.z();
        }
        if ((i10 & 2) != 0) {
            EmptyList emptyList = EmptyList.f107855a;
        }
        Intrinsics.P();
        throw null;
    }

    public static void j(i2 i2Var, KClass kClass, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = MapsKt.z();
        }
        Map map2 = map;
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        List list2 = list;
        Function1 function16 = (i10 & 8) != 0 ? null : function1;
        Function1 function17 = (i10 & 16) != 0 ? null : function12;
        e(i2Var, kClass, map2, list2, function16, function17, (i10 & 32) != 0 ? function16 : function13, (i10 & 64) != 0 ? function17 : function14, (i10 & 128) != 0 ? null : function15, function4);
    }

    public static final void k(@qd.l i2 i2Var, @qd.l String str, @qd.l List<androidx.navigation.c0> list, @qd.l List<q1> list2, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        o oVar = new o((n) i2Var.v().e(n.class), str, lVar, function3);
        for (androidx.navigation.c0 c0Var : list) {
            oVar.b(c0Var.a(), c0Var.b());
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            oVar.e((q1) it.next());
        }
        i2Var.u(oVar);
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void l(i2 i2Var, Map<KType, g3<?>> map, List<q1> list, androidx.compose.ui.window.l lVar, Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        Intrinsics.P();
        throw null;
    }

    public static final <T> void m(@qd.l i2 i2Var, @qd.l KClass<T> kClass, @qd.l Map<KType, g3<?>> map, @qd.l List<q1> list, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        o oVar = new o((n) i2Var.v().e(n.class), kClass, map, lVar, function3);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            oVar.e((q1) it.next());
        }
        i2Var.u(oVar);
    }

    public static void n(i2 i2Var, String str, List list, List list2, androidx.compose.ui.window.l lVar, Function3 function3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        k(i2Var, str, list3, list2, (i10 & 8) != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar, function3);
    }

    public static void o(i2 i2Var, Map map, List list, androidx.compose.ui.window.l lVar, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            MapsKt.z();
        }
        if ((i10 & 2) != 0) {
            EmptyList emptyList = EmptyList.f107855a;
        }
        if ((i10 & 4) != 0) {
            new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null);
        }
        Intrinsics.P();
        throw null;
    }

    public static void p(i2 i2Var, KClass kClass, Map map, List list, androidx.compose.ui.window.l lVar, Function3 function3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = MapsKt.z();
        }
        Map map2 = map;
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        m(i2Var, kClass, map2, list, (i10 & 8) != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar, function3);
    }

    public static final <T> void q(i2 i2Var, Object obj, Map<KType, g3<?>> map, List<q1> list, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, Function1<? super i2, Unit> function16) {
        Intrinsics.P();
        throw null;
    }

    public static final <T> void r(@qd.l i2 i2Var, @qd.l Object obj, @qd.l KClass<T> kClass, @qd.l Map<KType, g3<?>> map, @qd.l List<q1> list, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, @qd.l Function1<? super i2, Unit> function16) {
        i2 i2Var2 = new i2(i2Var.v(), obj, (KClass<?>) kClass, map);
        function16.invoke(i2Var2);
        g2 g2VarD = i2Var2.d();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            g2VarD.e((q1) it.next());
        }
        if (g2VarD instanceof d.a) {
            d.a aVar = (d.a) g2VarD;
            aVar.n1(function1);
            aVar.o1(function12);
            aVar.p1(function13);
            aVar.q1(function14);
            aVar.r1(function15);
        }
        i2Var.r(g2VarD);
    }

    public static final void u(@qd.l i2 i2Var, @qd.l String str, @qd.l String str2, @qd.l List<androidx.navigation.c0> list, @qd.l List<q1> list2, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, @qd.l Function1<? super i2, Unit> function16) {
        i2 i2Var2 = new i2(i2Var.v(), str, str2);
        function16.invoke(i2Var2);
        g2 g2VarD = i2Var2.d();
        for (androidx.navigation.c0 c0Var : list) {
            g2VarD.c(c0Var.a(), c0Var.b());
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            g2VarD.e((q1) it.next());
        }
        if (g2VarD instanceof d.a) {
            d.a aVar = (d.a) g2VarD;
            aVar.n1(function1);
            aVar.o1(function12);
            aVar.p1(function13);
            aVar.q1(function14);
            aVar.r1(function15);
        }
        i2Var.r(g2VarD);
    }

    public static final <T> void v(i2 i2Var, KClass<?> kClass, Map<KType, g3<?>> map, List<q1> list, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, Function1<? super i2, Unit> function16) {
        Intrinsics.P();
        throw null;
    }

    public static final <T> void w(@qd.l i2 i2Var, @qd.l KClass<?> kClass, @qd.l KClass<T> kClass2, @qd.l Map<KType, g3<?>> map, @qd.l List<q1> list, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<? super androidx.compose.animation.m<androidx.navigation.p0>, l2> function15, @qd.l Function1<? super i2, Unit> function16) {
        i2 i2Var2 = new i2(i2Var.v(), kClass, (KClass<?>) kClass2, map);
        function16.invoke(i2Var2);
        g2 g2VarD = i2Var2.d();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            g2VarD.e((q1) it.next());
        }
        if (g2VarD instanceof d.a) {
            d.a aVar = (d.a) g2VarD;
            aVar.n1(function1);
            aVar.o1(function12);
            aVar.p1(function13);
            aVar.q1(function14);
            aVar.r1(function15);
        }
        i2Var.r(g2VarD);
    }

    public static void x(i2 i2Var, Object obj, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            MapsKt.z();
        }
        if ((i10 & 4) != 0) {
            EmptyList emptyList = EmptyList.f107855a;
        }
        Intrinsics.P();
        throw null;
    }

    public static void y(i2 i2Var, Object obj, KClass kClass, Map map, List list, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, Object obj2) {
        Function1 function17;
        i2 i2Var2;
        Object obj3;
        KClass kClass2;
        Function1 function18;
        Map mapZ = (i10 & 4) != 0 ? MapsKt.z() : map;
        List list2 = (i10 & 8) != 0 ? EmptyList.f107855a : list;
        Function1 function19 = (i10 & 16) != 0 ? null : function1;
        Function1 function110 = (i10 & 32) != 0 ? null : function12;
        Function1 function111 = (i10 & 64) != 0 ? function19 : function13;
        Function1 function112 = (i10 & 128) != 0 ? function110 : function14;
        if ((i10 & 256) != 0) {
            function17 = null;
            obj3 = obj;
            kClass2 = kClass;
            function18 = function16;
            i2Var2 = i2Var;
        } else {
            function17 = function15;
            i2Var2 = i2Var;
            obj3 = obj;
            kClass2 = kClass;
            function18 = function16;
        }
        r(i2Var2, obj3, kClass2, mapZ, list2, function19, function110, function111, function112, function17, function18);
    }

    public static void z(i2 i2Var, String str, String str2, List list, List list2, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 8) != 0) {
            list2 = EmptyList.f107855a;
        }
        u(i2Var, str, str2, list3, list2, null, null, null, null, null, function1);
    }
}