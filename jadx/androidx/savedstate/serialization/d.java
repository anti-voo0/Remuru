package androidx.savedstate.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.internal.c3;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.n0;
import kotlinx.serialization.internal.u2;
import kotlinx.serialization.internal.x0;

/* JADX INFO: compiled from: SavedStateCodecUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0017\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004\"\u001a\u0010\f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u000b\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u001a\u0010\u0013\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\" \u0010\u0016\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0002\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "a", "Lkotlinx/serialization/descriptors/f;", "f", "()Lkotlinx/serialization/descriptors/f;", "intListDescriptor", "b", "j", "stringListDescriptor", "c", "booleanArrayDescriptor", "d", "charArrayDescriptor", "e", "doubleArrayDescriptor", "floatArrayDescriptor", "g", "intArrayDescriptor", "h", "longArrayDescriptor", "i", "()V", "stringArrayDescriptor", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateCodecUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateCodecUtils.kt\nandroidx/savedstate/serialization/SavedStateCodecUtilsKt\n+ 2 BuiltinSerializers.kt\nkotlinx/serialization/builtins/BuiltinSerializersKt\n*L\n1#1,41:1\n194#2:42\n*S KotlinDebug\n*F\n+ 1 SavedStateCodecUtils.kt\nandroidx/savedstate/serialization/SavedStateCodecUtilsKt\n*L\n40#1:42\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63069a = ((kotlinx.serialization.internal.f) cc.a.i(cc.a.H(IntCompanionObject.f108310a))).a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63070b = ((kotlinx.serialization.internal.f) cc.a.i(cc.a.K(StringCompanionObject.f108349a))).a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63071c = kotlinx.serialization.internal.h.f110965c.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63072d = kotlinx.serialization.internal.q.f111045c.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63073e = d0.f110940c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63074f = n0.f111025c.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63075g = x0.f111099c.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63076h = j1.f110985c.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63077i = ((u2) cc.a.a(Reflection.d(String.class), c3.f110938a)).a();

    @qd.l
    public static final kotlinx.serialization.descriptors.f a() {
        return f63071c;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f b() {
        return f63072d;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f c() {
        return f63073e;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f d() {
        return f63074f;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f e() {
        return f63075g;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f f() {
        return f63069a;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f g() {
        return f63076h;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f h() {
        return f63077i;
    }

    public static /* synthetic */ void i() {
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f j() {
        return f63070b;
    }
}