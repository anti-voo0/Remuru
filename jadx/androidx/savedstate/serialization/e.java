package androidx.savedstate.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.u2;

/* JADX INFO: compiled from: SavedStateCodecUtils.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b&\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\" \u0010\u0012\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0002\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\u0004\" \u0010\u0015\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0002\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u0004\"\u001a\u0010\u0017\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u001a\u0010\u001a\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\" \u0010\u001c\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0002\u0012\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0001\u0010\u0004\" \u0010\u001d\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0002\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0018\u0010\u0004\"\u001a\u0010\u001f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010 \u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u001e\u0010\u0004\"\u001a\u0010\"\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b!\u0010\u0004\"\u001a\u0010$\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0002\u001a\u0004\b#\u0010\u0004\"\u001a\u0010%\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0002\u001a\u0004\b\f\u0010\u0004¨\u0006&"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "a", "Lkotlinx/serialization/descriptors/f;", "j", "()Lkotlinx/serialization/descriptors/f;", "polymorphicCharSequenceDescriptor", "b", "p", "polymorphicParcelableDescriptor", "c", "m", "polymorphicJavaSerializableDescriptor", "d", "l", "polymorphicIBinderDescriptor", "e", "f", "()V", "parcelableArrayDescriptor", "n", "o", "polymorphicParcelableArrayDescriptor", "g", "parcelableListDescriptor", "h", "q", "polymorphicParcelableListDescriptor", "i", "charSequenceArrayDescriptor", "polymorphicCharSequenceArrayDescriptor", "k", "charSequenceListDescriptor", "polymorphicCharSequenceListDescriptor", "s", "sparseParcelableArrayDescriptor", "r", "polymorphicSparseParcelableArrayDescriptor", "nullablePolymorphicSparseParcelableArrayDescriptor", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateCodecUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateCodecUtils.android.kt\nandroidx/savedstate/serialization/SavedStateCodecUtils_androidKt\n+ 2 BuiltinSerializers.kt\nkotlinx/serialization/builtins/BuiltinSerializersKt\n*L\n1#1,67:1\n194#2:68\n194#2:69\n194#2:70\n194#2:71\n*S KotlinDebug\n*F\n+ 1 SavedStateCodecUtils.android.kt\nandroidx/savedstate/serialization/SavedStateCodecUtils_androidKt\n*L\n42#1:68\n45#1:69\n52#1:70\n55#1:71\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63078a = new kotlinx.serialization.p(Reflection.d(CharSequence.class)).a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63079b = new kotlinx.serialization.p(Reflection.d(Parcelable.class)).a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63080c = new kotlinx.serialization.p(Reflection.d(Serializable.class)).a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63081d = new kotlinx.serialization.p(Reflection.d(IBinder.class)).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63091n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63092o;

    static {
        androidx.savedstate.serialization.serializers.f fVar = androidx.savedstate.serialization.serializers.f.f63125b;
        f63082e = ((u2) cc.a.a(Reflection.d(Parcelable.class), fVar)).a();
        f63083f = ((u2) cc.a.a(Reflection.d(Parcelable.class), new kotlinx.serialization.p(Reflection.d(Parcelable.class)))).a();
        f63084g = ((kotlinx.serialization.internal.f) cc.a.i(fVar)).a();
        f63085h = ((kotlinx.serialization.internal.f) cc.a.i(new kotlinx.serialization.p(Reflection.d(Parcelable.class)))).a();
        androidx.savedstate.serialization.serializers.d dVar = androidx.savedstate.serialization.serializers.d.f63122a;
        f63086i = ((u2) cc.a.a(Reflection.d(CharSequence.class), dVar)).a();
        f63087j = ((u2) cc.a.a(Reflection.d(CharSequence.class), new kotlinx.serialization.p(Reflection.d(CharSequence.class)))).a();
        f63088k = ((kotlinx.serialization.internal.f) cc.a.i(dVar)).a();
        f63089l = ((kotlinx.serialization.internal.f) cc.a.i(new kotlinx.serialization.p(Reflection.d(CharSequence.class)))).a();
        f63090m = new androidx.savedstate.serialization.serializers.r(fVar).a();
        f63091n = new androidx.savedstate.serialization.serializers.r(new kotlinx.serialization.p(Reflection.d(Parcelable.class))).a();
        f63092o = new androidx.savedstate.serialization.serializers.r(cc.a.v(new kotlinx.serialization.p(Reflection.d(Parcelable.class)))).a();
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f a() {
        return f63086i;
    }

    public static /* synthetic */ void b() {
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f c() {
        return f63088k;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f d() {
        return f63092o;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f e() {
        return f63082e;
    }

    public static /* synthetic */ void f() {
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f g() {
        return f63084g;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f h() {
        return f63087j;
    }

    public static /* synthetic */ void i() {
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f j() {
        return f63078a;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f k() {
        return f63089l;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f l() {
        return f63081d;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f m() {
        return f63080c;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f n() {
        return f63083f;
    }

    public static /* synthetic */ void o() {
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f p() {
        return f63079b;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f q() {
        return f63085h;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f r() {
        return f63091n;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f s() {
        return f63090m;
    }
}