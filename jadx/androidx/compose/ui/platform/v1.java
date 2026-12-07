package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceRenderNode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000e\n\u0002\b=\b\u0081\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0017\u001a\u00020\u000b\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010*J\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010*J\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010*J\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010*J\u0010\u00100\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b2\u00101J\u0010\u00103\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b3\u00101J\u0010\u00104\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b4\u00101J\u0010\u00105\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b5\u00101J\u0010\u00106\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b6\u0010*J\u0010\u00107\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b7\u0010*J\u0010\u00108\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b8\u00101J\u0010\u00109\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b9\u00101J\u0010\u0010:\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b:\u00101J\u0010\u0010;\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b;\u00101J\u0010\u0010<\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b<\u00101J\u0010\u0010=\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b=\u00101J\u0010\u0010>\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\b@\u0010?J\u0010\u0010A\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bA\u00101J\u0012\u0010B\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\bD\u0010*J\u0012\u0010E\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020#HÆ\u0003¢\u0006\u0004\bG\u0010*J¢\u0002\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#HÆ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010K\u001a\u00020JHÖ\u0001¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bM\u0010*J\u001a\u0010O\u001a\u00020\u00192\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bO\u0010PR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010Q\u001a\u0004\bR\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010S\u001a\u0004\bT\u0010*R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010S\u001a\u0004\bU\u0010*R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010S\u001a\u0004\bV\u0010*R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010S\u001a\u0004\bW\u0010*R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010S\u001a\u0004\bX\u0010*R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010S\u001a\u0004\bY\u0010*R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010Z\u001a\u0004\b[\u00101\"\u0004\b\\\u0010]R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010Z\u001a\u0004\b^\u00101\"\u0004\b_\u0010]R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010Z\u001a\u0004\b`\u00101\"\u0004\ba\u0010]R\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010Z\u001a\u0004\bb\u00101\"\u0004\bc\u0010]R\"\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010Z\u001a\u0004\bd\u00101\"\u0004\be\u0010]R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010S\u001a\u0004\bf\u0010*\"\u0004\bg\u0010hR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010S\u001a\u0004\bi\u0010*\"\u0004\bj\u0010hR\"\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010Z\u001a\u0004\bk\u00101\"\u0004\bl\u0010]R\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010Z\u001a\u0004\bm\u00101\"\u0004\bn\u0010]R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010Z\u001a\u0004\bo\u00101\"\u0004\bp\u0010]R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010Z\u001a\u0004\bq\u00101\"\u0004\br\u0010]R\"\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010Z\u001a\u0004\bs\u00101\"\u0004\bt\u0010]R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010Z\u001a\u0004\bu\u00101\"\u0004\bv\u0010]R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010U\u001a\u0004\bQ\u0010?\"\u0004\bw\u0010xR\"\u0010\u001b\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010U\u001a\u0004\bS\u0010?\"\u0004\by\u0010xR\"\u0010\u001c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010Z\u001a\u0004\bz\u00101\"\u0004\b{\u0010]R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010|\u001a\u0004\b}\u0010C\"\u0004\b~\u0010\u007fR#\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b/\u0010S\u001a\u0004\bZ\u0010*\"\u0005\b\u0080\u0001\u0010hR(\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b0\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010F\"\u0006\b\u0083\u0001\u0010\u0084\u0001R$\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b2\u0010S\u001a\u0005\b\u0085\u0001\u0010*\"\u0005\b\u0086\u0001\u0010h¨\u0006\u0087\u0001"}, d2 = {"Landroidx/compose/ui/platform/v1;", "", "", "uniqueId", "", "left", "top", "right", "bottom", "width", "height", "", "scaleX", "scaleY", "translationX", "translationY", "elevation", "ambientShadowColor", "spotShadowColor", "rotationZ", "rotationX", "rotationY", "cameraDistance", "pivotX", "pivotY", "", "clipToOutline", "clipToBounds", "alpha", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "<init>", "(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/x4;ILandroidx/compose/ui/graphics/i2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "l", "()I", "u", "v", "w", "x", "y", "z", "()F", "A", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "m", "n", "()Z", "o", "p", "q", "()Landroidx/compose/ui/graphics/x4;", "r", "s", "()Landroidx/compose/ui/graphics/i2;", "t", "B", "(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/x4;ILandroidx/compose/ui/graphics/i2;I)Landroidx/compose/ui/platform/v1;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "J", "c0", "I", "O", "Z", "S", "G", "d0", "N", "F", "W", "t0", "(F)V", "X", "u0", "a0", "w0", "b0", "x0", "M", "m0", "E", "f0", "(I)V", "Y", "v0", "V", "s0", "T", "q0", "U", "r0", "H", "h0", "P", "n0", "Q", "o0", "j0", "(Z)V", "i0", "D", "e0", "Landroidx/compose/ui/graphics/x4;", "R", "p0", "(Landroidx/compose/ui/graphics/x4;)V", "g0", "Landroidx/compose/ui/graphics/i2;", "K", "k0", "(Landroidx/compose/ui/graphics/i2;)V", "L", "l0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class v1 {
    public static final int B = 8;
    private int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f35709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f35710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f35711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f35712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f35713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f35714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f35716n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f35717o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f35718p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f35719q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f35720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f35721s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f35722t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f35723u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f35724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f35725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.x4 f35726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f35727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.i2 f35728z;

    public /* synthetic */ v1(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.x4 x4Var, int i18, androidx.compose.ui.graphics.i2 i2Var, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, i11, i12, i13, i14, i15, f10, f11, f12, f13, f14, i16, i17, f15, f16, f17, f18, f19, f20, z10, z11, f21, x4Var, i18, i2Var, i19);
    }

    public static v1 C(v1 v1Var, long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.x4 x4Var, int i18, androidx.compose.ui.graphics.i2 i2Var, int i19, int i20, Object obj) {
        long j11 = (i20 & 1) != 0 ? v1Var.f35703a : j10;
        int i21 = (i20 & 2) != 0 ? v1Var.f35704b : i10;
        int i22 = (i20 & 4) != 0 ? v1Var.f35705c : i11;
        int i23 = (i20 & 8) != 0 ? v1Var.f35706d : i12;
        int i24 = (i20 & 16) != 0 ? v1Var.f35707e : i13;
        int i25 = (i20 & 32) != 0 ? v1Var.f35708f : i14;
        int i26 = (i20 & 64) != 0 ? v1Var.f35709g : i15;
        float f22 = (i20 & 128) != 0 ? v1Var.f35710h : f10;
        float f23 = (i20 & 256) != 0 ? v1Var.f35711i : f11;
        float f24 = (i20 & 512) != 0 ? v1Var.f35712j : f12;
        float f25 = (i20 & 1024) != 0 ? v1Var.f35713k : f13;
        float f26 = (i20 & 2048) != 0 ? v1Var.f35714l : f14;
        int i27 = (i20 & 4096) != 0 ? v1Var.f35715m : i16;
        long j12 = j11;
        int i28 = (i20 & 8192) != 0 ? v1Var.f35716n : i17;
        float f27 = (i20 & 16384) != 0 ? v1Var.f35717o : f15;
        float f28 = (i20 & 32768) != 0 ? v1Var.f35718p : f16;
        float f29 = (i20 & 65536) != 0 ? v1Var.f35719q : f17;
        float f30 = (i20 & 131072) != 0 ? v1Var.f35720r : f18;
        float f31 = (i20 & 262144) != 0 ? v1Var.f35721s : f19;
        float f32 = (i20 & 524288) != 0 ? v1Var.f35722t : f20;
        boolean z12 = (i20 & 1048576) != 0 ? v1Var.f35723u : z10;
        boolean z13 = (i20 & 2097152) != 0 ? v1Var.f35724v : z11;
        float f33 = (i20 & 4194304) != 0 ? v1Var.f35725w : f21;
        androidx.compose.ui.graphics.x4 x4Var2 = (i20 & 8388608) != 0 ? v1Var.f35726x : x4Var;
        int i29 = (i20 & 16777216) != 0 ? v1Var.f35727y : i18;
        androidx.compose.ui.graphics.i2 i2Var2 = (i20 & 33554432) != 0 ? v1Var.f35728z : i2Var;
        int i30 = (i20 & 67108864) != 0 ? v1Var.A : i19;
        v1Var.getClass();
        return new v1(j12, i21, i22, i23, i24, i25, i26, f22, f23, f24, f25, f26, i27, i28, f27, f28, f29, f30, f31, f32, z12, z13, f33, x4Var2, i29, i2Var2, i30);
    }

    public final float A() {
        return this.f35711i;
    }

    @qd.l
    public final v1 B(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, @qd.m androidx.compose.ui.graphics.x4 x4Var, int i18, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i19) {
        return new v1(j10, i10, i11, i12, i13, i14, i15, f10, f11, f12, f13, f14, i16, i17, f15, f16, f17, f18, f19, f20, z10, z11, f21, x4Var, i18, i2Var, i19);
    }

    public final float D() {
        return this.f35725w;
    }

    public final int E() {
        return this.f35715m;
    }

    public final int F() {
        return this.f35727y;
    }

    public final int G() {
        return this.f35707e;
    }

    public final float H() {
        return this.f35720r;
    }

    public final boolean I() {
        return this.f35724v;
    }

    public final boolean J() {
        return this.f35723u;
    }

    @qd.m
    public final androidx.compose.ui.graphics.i2 K() {
        return this.f35728z;
    }

    public final int L() {
        return this.A;
    }

    public final float M() {
        return this.f35714l;
    }

    public final int N() {
        return this.f35709g;
    }

    public final int O() {
        return this.f35704b;
    }

    public final float P() {
        return this.f35721s;
    }

    public final float Q() {
        return this.f35722t;
    }

    @qd.m
    public final androidx.compose.ui.graphics.x4 R() {
        return this.f35726x;
    }

    public final int S() {
        return this.f35706d;
    }

    public final float T() {
        return this.f35718p;
    }

    public final float U() {
        return this.f35719q;
    }

    public final float V() {
        return this.f35717o;
    }

    public final float W() {
        return this.f35710h;
    }

    public final float X() {
        return this.f35711i;
    }

    public final int Y() {
        return this.f35716n;
    }

    public final int Z() {
        return this.f35705c;
    }

    public final long a() {
        return this.f35703a;
    }

    public final float a0() {
        return this.f35712j;
    }

    public final float b() {
        return this.f35712j;
    }

    public final float b0() {
        return this.f35713k;
    }

    public final float c() {
        return this.f35713k;
    }

    public final long c0() {
        return this.f35703a;
    }

    public final float d() {
        return this.f35714l;
    }

    public final int d0() {
        return this.f35708f;
    }

    public final int e() {
        return this.f35715m;
    }

    public final void e0(float f10) {
        this.f35725w = f10;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f35703a == v1Var.f35703a && this.f35704b == v1Var.f35704b && this.f35705c == v1Var.f35705c && this.f35706d == v1Var.f35706d && this.f35707e == v1Var.f35707e && this.f35708f == v1Var.f35708f && this.f35709g == v1Var.f35709g && Float.compare(this.f35710h, v1Var.f35710h) == 0 && Float.compare(this.f35711i, v1Var.f35711i) == 0 && Float.compare(this.f35712j, v1Var.f35712j) == 0 && Float.compare(this.f35713k, v1Var.f35713k) == 0 && Float.compare(this.f35714l, v1Var.f35714l) == 0 && this.f35715m == v1Var.f35715m && this.f35716n == v1Var.f35716n && Float.compare(this.f35717o, v1Var.f35717o) == 0 && Float.compare(this.f35718p, v1Var.f35718p) == 0 && Float.compare(this.f35719q, v1Var.f35719q) == 0 && Float.compare(this.f35720r, v1Var.f35720r) == 0 && Float.compare(this.f35721s, v1Var.f35721s) == 0 && Float.compare(this.f35722t, v1Var.f35722t) == 0 && this.f35723u == v1Var.f35723u && this.f35724v == v1Var.f35724v && Float.compare(this.f35725w, v1Var.f35725w) == 0 && Intrinsics.g(this.f35726x, v1Var.f35726x) && this.f35727y == v1Var.f35727y && Intrinsics.g(this.f35728z, v1Var.f35728z) && this.A == v1Var.A;
    }

    public final int f() {
        return this.f35716n;
    }

    public final void f0(int i10) {
        this.f35715m = i10;
    }

    public final float g() {
        return this.f35717o;
    }

    public final void g0(int i10) {
        this.f35727y = i10;
    }

    public final float h() {
        return this.f35718p;
    }

    public final void h0(float f10) {
        this.f35720r = f10;
    }

    public int hashCode() {
        int iA = androidx.compose.animation.v0.a(this.f35725w, androidx.compose.animation.y2.a(this.f35724v, androidx.compose.animation.y2.a(this.f35723u, androidx.compose.animation.v0.a(this.f35722t, androidx.compose.animation.v0.a(this.f35721s, androidx.compose.animation.v0.a(this.f35720r, androidx.compose.animation.v0.a(this.f35719q, androidx.compose.animation.v0.a(this.f35718p, androidx.compose.animation.v0.a(this.f35717o, androidx.compose.animation.core.r1.a(this.f35716n, androidx.compose.animation.core.r1.a(this.f35715m, androidx.compose.animation.v0.a(this.f35714l, androidx.compose.animation.v0.a(this.f35713k, androidx.compose.animation.v0.a(this.f35712j, androidx.compose.animation.v0.a(this.f35711i, androidx.compose.animation.v0.a(this.f35710h, androidx.compose.animation.core.r1.a(this.f35709g, androidx.compose.animation.core.r1.a(this.f35708f, androidx.compose.animation.core.r1.a(this.f35707e, androidx.compose.animation.core.r1.a(this.f35706d, androidx.compose.animation.core.r1.a(this.f35705c, androidx.compose.animation.core.r1.a(this.f35704b, Long.hashCode(this.f35703a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        androidx.compose.ui.graphics.x4 x4Var = this.f35726x;
        int iA2 = androidx.compose.animation.core.r1.a(this.f35727y, (iA + (x4Var == null ? 0 : x4Var.hashCode())) * 31, 31);
        androidx.compose.ui.graphics.i2 i2Var = this.f35728z;
        return Integer.hashCode(this.A) + ((iA2 + (i2Var != null ? i2Var.hashCode() : 0)) * 31);
    }

    public final float i() {
        return this.f35719q;
    }

    public final void i0(boolean z10) {
        this.f35724v = z10;
    }

    public final float j() {
        return this.f35720r;
    }

    public final void j0(boolean z10) {
        this.f35723u = z10;
    }

    public final float k() {
        return this.f35721s;
    }

    public final void k0(@qd.m androidx.compose.ui.graphics.i2 i2Var) {
        this.f35728z = i2Var;
    }

    public final int l() {
        return this.f35704b;
    }

    public final void l0(int i10) {
        this.A = i10;
    }

    public final float m() {
        return this.f35722t;
    }

    public final void m0(float f10) {
        this.f35714l = f10;
    }

    public final boolean n() {
        return this.f35723u;
    }

    public final void n0(float f10) {
        this.f35721s = f10;
    }

    public final boolean o() {
        return this.f35724v;
    }

    public final void o0(float f10) {
        this.f35722t = f10;
    }

    public final float p() {
        return this.f35725w;
    }

    public final void p0(@qd.m androidx.compose.ui.graphics.x4 x4Var) {
        this.f35726x = x4Var;
    }

    @qd.m
    public final androidx.compose.ui.graphics.x4 q() {
        return this.f35726x;
    }

    public final void q0(float f10) {
        this.f35718p = f10;
    }

    public final int r() {
        return this.f35727y;
    }

    public final void r0(float f10) {
        this.f35719q = f10;
    }

    @qd.m
    public final androidx.compose.ui.graphics.i2 s() {
        return this.f35728z;
    }

    public final void s0(float f10) {
        this.f35717o = f10;
    }

    public final int t() {
        return this.A;
    }

    public final void t0(float f10) {
        this.f35710h = f10;
    }

    @qd.l
    public String toString() {
        return "DeviceRenderNodeData(uniqueId=" + this.f35703a + ", left=" + this.f35704b + ", top=" + this.f35705c + ", right=" + this.f35706d + ", bottom=" + this.f35707e + ", width=" + this.f35708f + ", height=" + this.f35709g + ", scaleX=" + this.f35710h + ", scaleY=" + this.f35711i + ", translationX=" + this.f35712j + ", translationY=" + this.f35713k + ", elevation=" + this.f35714l + ", ambientShadowColor=" + this.f35715m + ", spotShadowColor=" + this.f35716n + ", rotationZ=" + this.f35717o + ", rotationX=" + this.f35718p + ", rotationY=" + this.f35719q + ", cameraDistance=" + this.f35720r + ", pivotX=" + this.f35721s + ", pivotY=" + this.f35722t + ", clipToOutline=" + this.f35723u + ", clipToBounds=" + this.f35724v + ", alpha=" + this.f35725w + ", renderEffect=" + this.f35726x + ", blendMode=" + ((Object) androidx.compose.ui.graphics.n1.I(this.f35727y)) + ", colorFilter=" + this.f35728z + ", compositingStrategy=" + ((Object) androidx.compose.ui.graphics.y2.i(this.A)) + ')';
    }

    public final int u() {
        return this.f35705c;
    }

    public final void u0(float f10) {
        this.f35711i = f10;
    }

    public final int v() {
        return this.f35706d;
    }

    public final void v0(int i10) {
        this.f35716n = i10;
    }

    public final int w() {
        return this.f35707e;
    }

    public final void w0(float f10) {
        this.f35712j = f10;
    }

    public final int x() {
        return this.f35708f;
    }

    public final void x0(float f10) {
        this.f35713k = f10;
    }

    public final int y() {
        return this.f35709g;
    }

    public final float z() {
        return this.f35710h;
    }

    private v1(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.x4 x4Var, int i18, androidx.compose.ui.graphics.i2 i2Var, int i19) {
        this.f35703a = j10;
        this.f35704b = i10;
        this.f35705c = i11;
        this.f35706d = i12;
        this.f35707e = i13;
        this.f35708f = i14;
        this.f35709g = i15;
        this.f35710h = f10;
        this.f35711i = f11;
        this.f35712j = f12;
        this.f35713k = f13;
        this.f35714l = f14;
        this.f35715m = i16;
        this.f35716n = i17;
        this.f35717o = f15;
        this.f35718p = f16;
        this.f35719q = f17;
        this.f35720r = f18;
        this.f35721s = f19;
        this.f35722t = f20;
        this.f35723u = z10;
        this.f35724v = z11;
        this.f35725w = f21;
        this.f35726x = x4Var;
        this.f35727y = i18;
        this.f35728z = i2Var;
        this.A = i19;
    }
}