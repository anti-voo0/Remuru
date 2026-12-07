package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: Easing.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u0017\u0010\f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u000b\u0010\u0004\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/core/l0;", "a", "Landroidx/compose/animation/core/l0;", "d", "()Landroidx/compose/animation/core/l0;", "FastOutSlowInEasing", "b", "f", "LinearOutSlowInEasing", "c", "FastOutLinearInEasing", "e", "LinearEasing", "", "F", "OneUlpAt1", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l0 f6970a = new e0(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l0 f6971b = new e0(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l0 f6972c = new e0(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l0 f6973d = new u0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f6974e = 1.1920929E-7f;

    public static float a(float f10) {
        return f10;
    }

    private static final float b(float f10) {
        return f10;
    }

    @qd.l
    public static final l0 c() {
        return f6972c;
    }

    @qd.l
    public static final l0 d() {
        return f6970a;
    }

    @qd.l
    public static final l0 e() {
        return f6973d;
    }

    @qd.l
    public static final l0 f() {
        return f6971b;
    }
}