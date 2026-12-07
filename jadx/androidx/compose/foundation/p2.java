package androidx.compose.foundation;

import android.view.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: EdgeEffectCompat.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0007\"\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/unit/e;", "density", "", "velocity", "b", "(Landroidx/compose/ui/unit/e;F)F", "a", "F", "Inflection", "PlatformFlingScrollFriction", "c", "GravityEarth", "d", "InchesPerMeter", "", "e", "D", "DecelerationRate", "f", "DecelMinusOne", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12313a = 0.35f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f12314b = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f12315c = 9.80665f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f12316d = 39.37f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f12317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f12318f;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f12317e = dLog;
        f12318f = dLog - 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(androidx.compose.ui.unit.e eVar, float f10) {
        double dA = eVar.a() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f10) * f12313a;
        float f11 = f12314b;
        return (float) (Math.exp((f12317e / f12318f) * Math.log(dAbs / (((double) f11) * dA))) * ((double) f11) * dA);
    }
}