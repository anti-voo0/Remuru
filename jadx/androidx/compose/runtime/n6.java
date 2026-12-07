package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.PublishedApi;

/* JADX INFO: compiled from: RecomposeScopeImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b \u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0002\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004\"\u0014\u0010\t\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004\"\u0014\u0010\u000b\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004\"\u0014\u0010\u000f\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004\"\u0014\u0010\u0011\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004\"\u0014\u0010\u0013\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004\"\u0014\u0010\u0015\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004\"\u0014\u0010\u0017\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004\"\u0014\u0010\u0019\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004\"\u0014\u0010\u001d\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004\"\u0014\u0010\u001f\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004¨\u0006 "}, d2 = {"", "flags", "a", "(I)I", "I", "changedLowBitMask", "b", "changedHighBitMask", "c", "changedMask", "d", "UsedFlag", "e", "DefaultsInScopeFlag", "f", "DefaultsInvalidFlag", "g", "RequiresRecomposeFlag", "h", "SkippedFlag", "i", "RereadingFlag", "j", "ForcedRecomposeFlag", "k", "ForceReusing", "l", "Paused", "m", "Resuming", "n", "ResetReusing", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f30936a = 306783378;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f30937b = 613566756;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f30938c = -920350135;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f30939d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f30940e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f30941f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f30942g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f30943h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f30944i = 32;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f30945j = 64;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f30946k = 128;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f30947l = 256;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f30948m = 512;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f30949n = 1024;

    @PublishedApi
    public static final int a(int i10) {
        int i11 = f30936a & i10;
        int i12 = f30937b & i10;
        return (i10 & f30938c) | (i12 >> 1) | i11 | ((i11 << 1) & i12);
    }
}