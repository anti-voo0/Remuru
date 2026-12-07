package kotlin.jvm.internal;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import qd.l;

/* JADX INFO: compiled from: PrimitiveCompanionObjects.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u000b\u0010\f\u0012\u0004\b\r\u0010\u0003R\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u0005\u0010\f\u0012\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0011\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\r\u0010\f\u0012\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0013\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\t\u0010\f\u0012\u0004\b\u0012\u0010\u0003R\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u0012\u0010\f\u0012\u0004\b\u0014\u0010\u0003R\u001a\u0010\u0019\u001a\u00020\u00168\u0006X\u0087T¢\u0006\f\n\u0004\b\n\u0010\u0017\u0012\u0004\b\u0018\u0010\u0003R\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0087T¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u0012\u0004\b\u001a\u0010\u0003¨\u0006\u001c"}, d2 = {"Lkotlin/jvm/internal/FloatCompanionObject;", "", "<init>", "()V", "", "c", "()F", "a", "i", "e", "g", "b", "F", "d", "MIN_VALUE", "MAX_VALUE", "j", "POSITIVE_INFINITY", "f", "NEGATIVE_INFINITY", "h", "NaN", "", "I", "l", "SIZE_BYTES", "k", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatCompanionObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final FloatCompanionObject f108300a = new FloatCompanionObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f108301b = Float.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f108302c = Float.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f108303d = Float.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f108304e = Float.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f108305f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f108306g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f108307h = 32;

    private FloatCompanionObject() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void b() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void d() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void f() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void h() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void j() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void k() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void l() {
    }

    public final float a() {
        return Float.MAX_VALUE;
    }

    public final float c() {
        return Float.MIN_VALUE;
    }

    public final float e() {
        return Float.NEGATIVE_INFINITY;
    }

    public final float g() {
        return Float.NaN;
    }

    public final float i() {
        return Float.POSITIVE_INFINITY;
    }
}