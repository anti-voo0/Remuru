package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: ArcSpline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006\"\u0014\u0010\f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006\"\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u0006\"\u0014\u0010\u0010\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006\"\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006\"\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006\"\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006\"\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006\"\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006\"\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"", "value", "b", "(D)D", "", "a", "I", "ArcSplineArcStartLinear", "ArcSplineArcStartVertical", "c", "ArcSplineArcStartHorizontal", "d", "ArcSplineArcStartFlip", "e", "ArcSplineArcBelow", "f", "ArcSplineArcAbove", "g", "StartVertical", "h", "StartHorizontal", "i", "StartLinear", "j", "DownArc", "k", "UpArc", "l", "LutSize", "", "m", "F", "Epsilon", "n", "HalfPi", "", "o", "[F", "OurPercentCache", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6489a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6490b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6491c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6492d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6493e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6494f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f6495g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f6496h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f6497i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f6498j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f6499k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f6500l = 101;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f6501m = 0.001f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f6502n = 1.5707964f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final float[] f6503o = new float[91];

    public static final double b(double d10) {
        return d10 * 0.017453292519943295d;
    }
}