package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.e1;
import androidx.compose.material3.bb;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.colorspace.j0;
import androidx.compose.ui.graphics.j2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Rgb.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0007\u0018\u0000 v2\u00020\u0001:\u0001FB]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014BE\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0013\u0010\u0018B]\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0019B%\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u001bB-\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u001cB1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u001dB%\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u0013\u0010\u001fB-\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u0013\u0010 BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010!B!\b\u0010\u0012\u0006\u0010\"\u001a\u00020\u0000\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010%J\u0019\u0010(\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010)J\u0019\u0010,\u001a\u00020\u00042\b\b\u0001\u0010+\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010)J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010/J'\u00104\u001a\u00020\u00042\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0007¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00042\b\b\u0001\u00106\u001a\u00020\u0004H\u0007¢\u0006\u0004\b7\u0010)J'\u00108\u001a\u00020\u00042\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0007¢\u0006\u0004\b8\u00105J\u0019\u00109\u001a\u00020\u00042\b\b\u0001\u00106\u001a\u00020\u0004H\u0007¢\u0006\u0004\b9\u0010)J\u0017\u0010:\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010)J'\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\fH\u0010¢\u0006\u0004\b?\u0010@J'\u0010A\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\fH\u0010¢\u0006\u0004\bA\u0010BJ7\u0010H\u001a\u00020G2\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\f2\u0006\u0010F\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0001H\u0010¢\u0006\u0004\bH\u0010IJ\u0017\u00103\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010)J\u001a\u0010M\u001a\u00020L2\b\u0010K\u001a\u0004\u0018\u00010JH\u0096\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0011H\u0016¢\u0006\u0004\bO\u0010PR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010VR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010%R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010\\\u001a\u0004\b^\u0010%R\u001a\u0010+\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010\\\u001a\u0004\b_\u0010%R\u001a\u0010c\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010`\u001a\u0004\ba\u0010bR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010j\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010`\u001a\u0004\bi\u0010bR\u001a\u0010l\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010`\u001a\u0004\bk\u0010bR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\bm\u0010e\u001a\u0004\bn\u0010gR\u001a\u0010q\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010`\u001a\u0004\bp\u0010bR\u001a\u0010t\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010^\u001a\u0004\bW\u0010sR\u001a\u0010u\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010^\u001a\u0004\bU\u0010s¨\u0006w"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/j0;", "Landroidx/compose/ui/graphics/colorspace/c;", "", "name", "", "primaries", "Landroidx/compose/ui/graphics/colorspace/o0;", "whitePoint", "transform", "Landroidx/compose/ui/graphics/colorspace/n;", "oetf", "eotf", "", "min", "max", "Landroidx/compose/ui/graphics/colorspace/m0;", "transferParameters", "", "id", "<init>", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;[FLandroidx/compose/ui/graphics/colorspace/n;Landroidx/compose/ui/graphics/colorspace/n;FFLandroidx/compose/ui/graphics/colorspace/m0;I)V", "toXYZ", "Lkotlin/Function1;", "", "(Ljava/lang/String;[FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FF)V", "function", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/m0;)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/m0;)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/m0;I)V", "gamma", "(Ljava/lang/String;[FD)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;D)V", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;DFFI)V", "colorSpace", "(Landroidx/compose/ui/graphics/colorspace/j0;[FLandroidx/compose/ui/graphics/colorspace/o0;)V", "T", "()[F", "X", "N", "U", "([F)[F", "Y", "inverseTransform", "O", "component", "f", "(I)F", "e", "r", "g", "b", "c0", "(FFF)[F", "v", "d0", "I", "J", "m", "v0", "v1", "v2", "", "k", "(FFF)J", "n", "(FFF)F", "x", "y", "z", "a", "Landroidx/compose/ui/graphics/h2;", "o", "(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "h", "Landroidx/compose/ui/graphics/colorspace/o0;", "a0", "()Landroidx/compose/ui/graphics/colorspace/o0;", "i", "F", "j", "Landroidx/compose/ui/graphics/colorspace/m0;", "W", "()Landroidx/compose/ui/graphics/colorspace/m0;", "l", "[F", "V", "Z", "P", "Landroidx/compose/ui/graphics/colorspace/n;", "S", "()Landroidx/compose/ui/graphics/colorspace/n;", "oetfOrig", "p", "Lkotlin/jvm/functions/Function1;", "Q", "()Lkotlin/jvm/functions/Function1;", "q", "R", "oetfFunc", "M", "eotfOrig", "s", "K", "t", "L", "eotfFunc", "u", "()Z", "isWideGamut", "isSrgb", "w", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRgb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n+ 2 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1259:1\n638#2:1260\n653#2:1261\n668#2:1265\n638#2:1266\n653#2:1267\n668#2:1268\n53#3,3:1262\n*S KotlinDebug\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n*L\n788#1:1260\n789#1:1261\n799#1:1265\n811#1:1266\n812#1:1267\n813#1:1268\n791#1:1262,3\n*E\n"})
public final class j0 extends androidx.compose.ui.graphics.colorspace.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f32262x = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final o0 f32264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f32265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f32266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final m0 f32267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final float[] f32268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final float[] f32269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final float[] f32270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final n f32271o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final Function1<Double, Double> f32272p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final n f32273q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final n f32274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function1<Double, Double> f32275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final n f32276t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f32277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f32278v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    public static final a f32261w = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final n f32263y = new u();

    /* JADX INFO: compiled from: Rgb.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0082\b¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u0017\u00103\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0000¢\u0006\u0004\b3\u0010+R\u0014\u00104\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/j0$a;", "", "<init>", "()V", "", "primaries", "Landroidx/compose/ui/graphics/colorspace/o0;", "whitePoint", "Landroidx/compose/ui/graphics/colorspace/n;", "OETF", "EOTF", "", "min", "max", "", "id", "", "G", "([FLandroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/n;Landroidx/compose/ui/graphics/colorspace/n;FFI)Z", "", "point", "a", "b", "q", "(DLandroidx/compose/ui/graphics/colorspace/n;Landroidx/compose/ui/graphics/colorspace/n;)Z", "H", "([FFF)Z", "p", "([F)F", "ax", "ay", "bx", "by", "v", "(FFFF)F", "p1", "p2", "u", "([F[F)Z", "toXYZ", "s", "([F)Landroidx/compose/ui/graphics/colorspace/o0;", "I", "([F)[F", "t", "([FLandroidx/compose/ui/graphics/colorspace/o0;)[F", "Landroidx/compose/ui/graphics/colorspace/m0;", "function", "B", "(Landroidx/compose/ui/graphics/colorspace/m0;)Landroidx/compose/ui/graphics/colorspace/n;", "w", "r", "DoubleIdentity", "Landroidx/compose/ui/graphics/colorspace/n;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRgb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb$Companion\n*L\n1#1,1259:1\n977#1:1260\n977#1:1261\n977#1:1262\n977#1:1263\n977#1:1264\n977#1:1265\n*S KotlinDebug\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb$Companion\n*L\n1050#1:1260\n1051#1:1261\n1057#1:1262\n1058#1:1263\n1063#1:1264\n1064#1:1265\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double A(m0 m0Var, double d10) {
            return d.w(d10, m0Var.j(), m0Var.k(), m0Var.l(), m0Var.m(), m0Var.n(), m0Var.o(), m0Var.p());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n B(final m0 m0Var) {
            return m0Var.q() ? new n() { // from class: androidx.compose.ui.graphics.colorspace.f0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return k.f32281a.Q(m0Var, d10);
                }
            } : m0Var.r() ? new n() { // from class: androidx.compose.ui.graphics.colorspace.g0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return k.f32281a.S(m0Var, d10);
                }
            } : (m0Var.n() == 0.0d && m0Var.o() == 0.0d) ? new n() { // from class: androidx.compose.ui.graphics.colorspace.h0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return j0.a.E(m0Var, d10);
                }
            } : new n() { // from class: androidx.compose.ui.graphics.colorspace.i0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return j0.a.F(m0Var, d10);
                }
            };
        }

        private static final double C(m0 m0Var, double d10) {
            return k.f32281a.Q(m0Var, d10);
        }

        private static final double D(m0 m0Var, double d10) {
            return k.f32281a.S(m0Var, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double E(m0 m0Var, double d10) {
            return d.t(d10, m0Var.j(), m0Var.k(), m0Var.l(), m0Var.m(), m0Var.p());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double F(m0 m0Var, double d10) {
            return d.u(d10, m0Var.j(), m0Var.k(), m0Var.l(), m0Var.m(), m0Var.n(), m0Var.o(), m0Var.p());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean G(float[] fArr, o0 o0Var, n nVar, n nVar2, float f10, float f11, int i10) {
            if (i10 == 0) {
                return true;
            }
            k kVar = k.f32281a;
            if (!d.i(fArr, kVar.L()) || !d.h(o0Var, o.f32330a.h()) || f10 != 0.0f || f11 != 1.0f) {
                return false;
            }
            j0 j0VarK = kVar.K();
            for (double d10 = 0.0d; d10 <= 1.0d; d10 += 0.00392156862745098d) {
                if (!q(d10, nVar, j0VarK.S()) || !q(d10, nVar2, j0VarK.M())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean H(float[] fArr, float f10, float f11) {
            float fP = p(fArr);
            k kVar = k.f32281a;
            if (fP / p(kVar.G()) <= 0.9f || !u(fArr, kVar.L())) {
                return f10 < 0.0f && f11 > 1.0f;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] I(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length != 9) {
                ArraysKt.H0(fArr, fArr2, 0, 0, 6, 6, null);
                return fArr2;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = f10 + f11 + fArr[2];
            fArr2[0] = f10 / f12;
            fArr2[1] = f11 / f12;
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = f13 + f14 + fArr[5];
            fArr2[2] = f13 / f15;
            fArr2[3] = f14 / f15;
            float f16 = fArr[6];
            float f17 = fArr[7];
            float f18 = f16 + f17 + fArr[8];
            fArr2[4] = f16 / f18;
            fArr2[5] = f17 / f18;
            return fArr2;
        }

        public static double a(m0 m0Var, double d10) {
            return k.f32281a.P(m0Var, d10);
        }

        public static double d(m0 m0Var, double d10) {
            return k.f32281a.R(m0Var, d10);
        }

        public static double e(m0 m0Var, double d10) {
            return k.f32281a.S(m0Var, d10);
        }

        public static double f(m0 m0Var, double d10) {
            return k.f32281a.Q(m0Var, d10);
        }

        private final float p(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float fA = b0.c.a(f10, f15, (((f12 * f15) + ((f11 * f14) + (f10 * f13))) - (f13 * f14)) - (f11 * f12), 0.5f);
            return fA < 0.0f ? -fA : fA;
        }

        private final boolean q(double d10, n nVar, n nVar2) {
            return Math.abs(nVar.a(d10) - nVar2.a(d10)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final o0 s(float[] fArr) {
            float[] fArrP = d.p(fArr, new float[]{1.0f, 1.0f, 1.0f});
            float f10 = fArrP[0];
            float f11 = fArrP[1];
            float f12 = f10 + f11 + fArrP[2];
            return new o0(f10 / f12, f11 / f12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] t(float[] fArr, o0 o0Var) {
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float fE = o0Var.e();
            float f16 = o0Var.f();
            float f17 = 1;
            float f18 = (f17 - f10) / f11;
            float f19 = (f17 - f12) / f13;
            float f20 = (f17 - f14) / f15;
            float f21 = (f17 - fE) / f16;
            float f22 = f10 / f11;
            float f23 = fE / f16;
            float f24 = (f12 / f13) - f22;
            float f25 = f23 - f22;
            float f26 = f19 - f18;
            float f27 = ((f21 - f18) * f24) - (f25 * f26);
            float f28 = (f20 - f18) * f24;
            float f29 = (f14 / f15) - f22;
            float f30 = f27 / (f28 - (f26 * f29));
            float fA = bb.a(f30, f29, f25, f24);
            float f31 = (1.0f - fA) - f30;
            float f32 = f31 / f11;
            float f33 = fA / f13;
            float f34 = f30 / f15;
            return new float[]{f32 * f10, f31, ((1.0f - f10) - f11) * f32, f33 * f12, fA, ((1.0f - f12) - f13) * f33, f34 * f14, f30, ((1.0f - f14) - f15) * f34};
        }

        private final boolean u(float[] fArr, float[] fArr2) {
            float f10 = fArr[0];
            float f11 = fArr2[0];
            float f12 = fArr[1];
            float f13 = fArr2[1];
            float f14 = fArr[2];
            float f15 = fArr2[2];
            float f16 = fArr[3];
            float f17 = fArr2[3];
            float f18 = fArr[4];
            float f19 = fArr2[4];
            float f20 = fArr[5];
            float f21 = fArr2[5];
            float[] fArr3 = {f10 - f11, f12 - f13, f14 - f15, f16 - f17, f18 - f19, f20 - f21};
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            if (((f13 - f21) * f22) - ((f11 - f19) * f23) >= 0.0f && ((f11 - f15) * f23) - ((f13 - f17) * f22) >= 0.0f) {
                float f24 = fArr3[2];
                float f25 = fArr3[3];
                if (((f17 - f13) * f24) - ((f15 - f11) * f25) >= 0.0f && ((f15 - f19) * f25) - ((f17 - f21) * f24) >= 0.0f) {
                    float f26 = fArr3[4];
                    float f27 = fArr3[5];
                    if (((f21 - f17) * f26) - ((f19 - f15) * f27) >= 0.0f && ((f19 - f11) * f27) - ((f21 - f13) * f26) >= 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        private final float v(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n w(final m0 m0Var) {
            return m0Var.q() ? new n() { // from class: androidx.compose.ui.graphics.colorspace.b0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return k.f32281a.P(m0Var, d10);
                }
            } : m0Var.r() ? new n() { // from class: androidx.compose.ui.graphics.colorspace.c0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return k.f32281a.R(m0Var, d10);
                }
            } : (m0Var.n() == 0.0d && m0Var.o() == 0.0d) ? new n() { // from class: androidx.compose.ui.graphics.colorspace.d0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return j0.a.z(m0Var, d10);
                }
            } : new n() { // from class: androidx.compose.ui.graphics.colorspace.e0
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d10) {
                    return j0.a.A(m0Var, d10);
                }
            };
        }

        private static final double x(m0 m0Var, double d10) {
            return k.f32281a.P(m0Var, d10);
        }

        private static final double y(m0 m0Var, double d10) {
            return k.f32281a.R(m0Var, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double z(m0 m0Var, double d10) {
            return d.v(d10, m0Var.j(), m0Var.k(), m0Var.l(), m0Var.m(), m0Var.p());
        }

        @qd.l
        public final float[] r(@qd.l float[] fArr) {
            float[] fArrP = d.p(fArr, new float[]{1.0f, 0.0f, 0.0f});
            float[] fArrP2 = d.p(fArr, new float[]{0.0f, 1.0f, 0.0f});
            float[] fArrP3 = d.p(fArr, new float[]{0.0f, 0.0f, 1.0f});
            float f10 = fArrP[0];
            float f11 = fArrP[1];
            float f12 = f10 + f11 + fArrP[2];
            float f13 = fArrP2[0];
            float f14 = fArrP2[1];
            float f15 = f13 + f14 + fArrP2[2];
            float f16 = fArrP3[0];
            float f17 = fArrP3[1];
            float f18 = f16 + f17 + fArrP3[2];
            return new float[]{f10 / f12, f11 / f12, f13 / f15, f14 / f15, f16 / f18, f17 / f18};
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Rgb.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "x", "d", "(D)Ljava/lang/Double;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<Double, Double> {
        b() {
            super(1);
        }

        public final Double d(double d10) {
            return Double.valueOf(j0.this.M().a(RangesKt.G(d10, j0.this.f32265i, j0.this.f32266j)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Double invoke(Double d10) {
            return d(d10.doubleValue());
        }
    }

    /* JADX INFO: compiled from: Rgb.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "x", "d", "(D)Ljava/lang/Double;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<Double, Double> {
        c() {
            super(1);
        }

        public final Double d(double d10) {
            return Double.valueOf(RangesKt.G(j0.this.S().a(d10), j0.this.f32265i, j0.this.f32266j));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Double invoke(Double d10) {
            return d(d10.doubleValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(@qd.l String str, @qd.l float[] fArr, @qd.l o0 o0Var, @qd.m float[] fArr2, @qd.l n nVar, @qd.l n nVar2, float f10, float f11, @qd.m m0 m0Var, int i10) {
        super(str, androidx.compose.ui.graphics.colorspace.b.f32241c, i10, null);
        androidx.compose.ui.graphics.colorspace.b.f32240b.getClass();
        this.f32264h = o0Var;
        this.f32265i = f10;
        this.f32266j = f11;
        this.f32267k = m0Var;
        this.f32271o = nVar;
        this.f32272p = new c();
        this.f32273q = new n() { // from class: androidx.compose.ui.graphics.colorspace.s
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.b0(this.f32364a, d10);
            }
        };
        this.f32274r = nVar2;
        this.f32275s = new b();
        this.f32276t = new n() { // from class: androidx.compose.ui.graphics.colorspace.t
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.H(this.f32365a, d10);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 >= f11) {
            throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
        }
        a aVar = f32261w;
        float[] fArrI = aVar.I(fArr);
        this.f32268l = fArrI;
        if (fArr2 == null) {
            this.f32269m = aVar.t(fArrI, o0Var);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f32269m = fArr2;
        }
        this.f32270n = d.m(this.f32269m);
        this.f32277u = aVar.H(fArrI, f10, f11);
        this.f32278v = aVar.G(fArrI, o0Var, nVar, nVar2, f10, f11, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double A(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double B(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double C(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double D(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, 1.0d / d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double E(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double H(j0 j0Var, double d10) {
        return j0Var.f32274r.a(RangesKt.G(d10, j0Var.f32265i, j0Var.f32266j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double b0(j0 j0Var, double d10) {
        return RangesKt.G(j0Var.f32271o.a(d10), j0Var.f32265i, j0Var.f32266j);
    }

    public static double u(double d10) {
        return d10;
    }

    private static final double y(double d10) {
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double z(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    @e1(3)
    @qd.l
    public final float[] I(float f10, float f11, float f12) {
        float[] fArr = {f10, f11, f12};
        J(fArr);
        return fArr;
    }

    @e1(min = 3)
    @qd.l
    public final float[] J(@e1(min = 3) @qd.l float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.f32273q.a(fArr[0]);
        fArr[1] = (float) this.f32273q.a(fArr[1]);
        fArr[2] = (float) this.f32273q.a(fArr[2]);
        return fArr;
    }

    @qd.l
    public final Function1<Double, Double> K() {
        return this.f32275s;
    }

    @qd.l
    public final n L() {
        return this.f32276t;
    }

    @qd.l
    public final n M() {
        return this.f32274r;
    }

    @e1(9)
    @qd.l
    public final float[] N() {
        float[] fArr = this.f32270n;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.o(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @e1(min = 9)
    @qd.l
    public final float[] O(@e1(min = 9) @qd.l float[] fArr) {
        ArraysKt.H0(this.f32270n, fArr, 0, 0, 0, 14, null);
        return fArr;
    }

    @qd.l
    public final float[] P() {
        return this.f32270n;
    }

    @qd.l
    public final Function1<Double, Double> Q() {
        return this.f32272p;
    }

    @qd.l
    public final n R() {
        return this.f32273q;
    }

    @qd.l
    public final n S() {
        return this.f32271o;
    }

    @e1(6)
    @qd.l
    public final float[] T() {
        float[] fArr = this.f32268l;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.o(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @e1(min = 6)
    @qd.l
    public final float[] U(@e1(min = 6) @qd.l float[] fArr) {
        ArraysKt.H0(this.f32268l, fArr, 0, 0, 0, 14, null);
        return fArr;
    }

    @qd.l
    public final float[] V() {
        return this.f32268l;
    }

    @qd.m
    public final m0 W() {
        return this.f32267k;
    }

    @e1(9)
    @qd.l
    public final float[] X() {
        float[] fArr = this.f32269m;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.o(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @e1(min = 9)
    @qd.l
    public final float[] Y(@e1(min = 9) @qd.l float[] fArr) {
        ArraysKt.H0(this.f32269m, fArr, 0, 0, 0, 14, null);
        return fArr;
    }

    @qd.l
    public final float[] Z() {
        return this.f32269m;
    }

    @qd.l
    public final o0 a0() {
        return this.f32264h;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @qd.l
    public float[] b(@qd.l float[] fArr) {
        d.p(this.f32270n, fArr);
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.f32273q.a(fArr[0]);
        fArr[1] = (float) this.f32273q.a(fArr[1]);
        fArr[2] = (float) this.f32273q.a(fArr[2]);
        return fArr;
    }

    @e1(3)
    @qd.l
    public final float[] c0(float f10, float f11, float f12) {
        float[] fArr = {f10, f11, f12};
        d0(fArr);
        return fArr;
    }

    @e1(min = 3)
    @qd.l
    public final float[] d0(@e1(min = 3) @qd.l float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.f32276t.a(fArr[0]);
        fArr[1] = (float) this.f32276t.a(fArr[1]);
        fArr[2] = (float) this.f32276t.a(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float e(int i10) {
        return this.f32266j;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (Float.compare(j0Var.f32265i, this.f32265i) != 0 || Float.compare(j0Var.f32266j, this.f32266j) != 0 || !Intrinsics.g(this.f32264h, j0Var.f32264h) || !Arrays.equals(this.f32268l, j0Var.f32268l)) {
            return false;
        }
        m0 m0Var = this.f32267k;
        if (m0Var != null) {
            return Intrinsics.g(m0Var, j0Var.f32267k);
        }
        if (j0Var.f32267k == null) {
            return true;
        }
        if (Intrinsics.g(this.f32271o, j0Var.f32271o)) {
            return Intrinsics.g(this.f32274r, j0Var.f32274r);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float f(int i10) {
        return this.f32265i;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f32268l) + ((this.f32264h.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.f32265i;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f32266j;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        m0 m0Var = this.f32267k;
        int iHashCode2 = iFloatToIntBits2 + (m0Var != null ? m0Var.hashCode() : 0);
        if (this.f32267k == null) {
            return this.f32274r.hashCode() + ((this.f32271o.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean i() {
        return this.f32278v;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean j() {
        return this.f32277u;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public long k(float f10, float f11, float f12) {
        float fA = (float) this.f32276t.a(f10);
        float fA2 = (float) this.f32276t.a(f11);
        float fA3 = (float) this.f32276t.a(f12);
        float[] fArr = this.f32269m;
        if (fArr.length < 9) {
            return 0L;
        }
        float f13 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        return (((long) Float.floatToRawIntBits((fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA))) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @qd.l
    public float[] m(@qd.l float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.f32276t.a(fArr[0]);
        fArr[1] = (float) this.f32276t.a(fArr[1]);
        fArr[2] = (float) this.f32276t.a(fArr[2]);
        return d.p(this.f32269m, fArr);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float n(float f10, float f11, float f12) {
        float fA = (float) this.f32276t.a(f10);
        float fA2 = (float) this.f32276t.a(f11);
        float fA3 = (float) this.f32276t.a(f12);
        float[] fArr = this.f32269m;
        return (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public long o(float f10, float f11, float f12, float f13, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        float[] fArr = this.f32270n;
        return j2.a((float) this.f32273q.a((fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10)), (float) this.f32273q.a((fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10)), (float) this.f32273q.a((fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10)), f13, cVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@e1(min = 1) @qd.l String str, @e1(9) @qd.l float[] fArr, @qd.l final Function1<? super Double, Double> function1, @qd.l final Function1<? super Double, Double> function12) {
        a aVar = f32261w;
        this(str, aVar.r(fArr), aVar.s(fArr), null, new n() { // from class: androidx.compose.ui.graphics.colorspace.v
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.z(function1, d10);
            }
        }, new n() { // from class: androidx.compose.ui.graphics.colorspace.w
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.A(function12, d10);
            }
        }, 0.0f, 1.0f, null, -1);
    }

    public j0(@e1(min = 1) @qd.l String str, @e1(max = 9, min = 6) @qd.l float[] fArr, @qd.l o0 o0Var, @qd.l final Function1<? super Double, Double> function1, @qd.l final Function1<? super Double, Double> function12, float f10, float f11) {
        this(str, fArr, o0Var, null, new n() { // from class: androidx.compose.ui.graphics.colorspace.z
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.B(function1, d10);
            }
        }, new n() { // from class: androidx.compose.ui.graphics.colorspace.a0
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return j0.C(function12, d10);
            }
        }, f10, f11, null, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@e1(min = 1) @qd.l String str, @e1(9) @qd.l float[] fArr, @qd.l m0 m0Var) {
        a aVar = f32261w;
        this(str, aVar.r(fArr), aVar.s(fArr), m0Var, -1);
    }

    public j0(@e1(min = 1) @qd.l String str, @e1(max = 9, min = 6) @qd.l float[] fArr, @qd.l o0 o0Var, @qd.l m0 m0Var) {
        this(str, fArr, o0Var, m0Var, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@qd.l String str, @qd.l float[] fArr, @qd.l o0 o0Var, @qd.l m0 m0Var, int i10) {
        a aVar = f32261w;
        this(str, fArr, o0Var, null, aVar.B(m0Var), aVar.w(m0Var), 0.0f, 1.0f, m0Var, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@e1(min = 1) @qd.l String str, @e1(9) @qd.l float[] fArr, double d10) {
        a aVar = f32261w;
        this(str, aVar.r(fArr), aVar.s(fArr), d10, 0.0f, 1.0f, -1);
    }

    public j0(@e1(min = 1) @qd.l String str, @e1(max = 9, min = 6) @qd.l float[] fArr, @qd.l o0 o0Var, double d10) {
        this(str, fArr, o0Var, d10, 0.0f, 1.0f, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(@qd.l String str, @qd.l float[] fArr, @qd.l o0 o0Var, final double d10, float f10, float f11, int i10) {
        n nVar;
        n nVar2;
        if (d10 == 1.0d) {
            nVar = f32263y;
        } else {
            nVar = new n() { // from class: androidx.compose.ui.graphics.colorspace.x
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d11) {
                    return j0.D(d10, d11);
                }
            };
        }
        n nVar3 = nVar;
        if (d10 == 1.0d) {
            nVar2 = f32263y;
        } else {
            nVar2 = new n() { // from class: androidx.compose.ui.graphics.colorspace.y
                @Override // androidx.compose.ui.graphics.colorspace.n
                public final double a(double d11) {
                    return j0.E(d10, d11);
                }
            };
        }
        this(str, fArr, o0Var, null, nVar3, nVar2, f10, f11, new m0(d10, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i10);
    }

    public j0(@qd.l j0 j0Var, @qd.l float[] fArr, @qd.l o0 o0Var) {
        this(j0Var.h(), j0Var.f32268l, o0Var, fArr, j0Var.f32271o, j0Var.f32274r, j0Var.f32265i, j0Var.f32266j, j0Var.f32267k, -1);
    }
}