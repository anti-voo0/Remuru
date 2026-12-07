package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.camera.camera2.internal.compat.f0;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.b0;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.encoding.h;

/* JADX INFO: compiled from: SavedStateEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0&H\u0002¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0002¢\u0006\u0004\b+\u0010,J+\u00101\u001a\u000200\"\u0004\b\u0000\u0010-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u0002002\u0006\u0010*\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0002002\u0006\u0010*\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u000200H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bU\u0010VJ+\u0010W\u001a\u00020\u000b\"\u0004\b\u0000\u0010-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\bW\u0010XR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010]R$\u0010a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b-\u0010`R\u001a\u0010e\u001a\u00020b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010c\u001a\u0004\bY\u0010d¨\u0006f"}, d2 = {"Landroidx/savedstate/serialization/m;", "Lkotlinx/serialization/encoding/b;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "Landroidx/savedstate/serialization/h;", "configuration", "<init>", "(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V", "", "elementName", "", "I", "(Landroid/os/Bundle;Ljava/lang/String;)V", "", "", "value", "P", "(Ljava/util/List;)V", "S", "", "J", "([Z)V", "", "K", "([C)V", "", "L", "([D)V", "", "M", "([F)V", "", "O", "([I)V", "", "Q", "([J)V", "", "R", "([Ljava/lang/String;)V", "Lkotlinx/serialization/descriptors/f;", "descriptor", "V", "(Landroidx/savedstate/serialization/h;Lkotlinx/serialization/descriptors/f;Landroid/os/Bundle;)V", "T", "Lkotlinx/serialization/b0;", "serializer", "", "N", "(Lkotlinx/serialization/b0;Ljava/lang/Object;)Z", "index", "p", "(Lkotlinx/serialization/descriptors/f;I)Z", "G", "k", "(Z)V", "", "e", "(B)V", "", "j", "(S)V", "q", "(I)V", "", "z", "(J)V", "", "l", "(F)V", "", "v", "(D)V", "", "C", "(C)V", "t", "(Ljava/lang/String;)V", "enumDescriptor", "f", "(Lkotlinx/serialization/descriptors/f;I)V", "A", "()V", "Lkotlinx/serialization/encoding/e;", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;", "d", "(Lkotlinx/serialization/b0;Ljava/lang/Object;)V", "a", "Landroid/os/Bundle;", "U", "()Landroid/os/Bundle;", "Landroidx/savedstate/serialization/h;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "key", "Lkotlinx/serialization/modules/f;", "Lkotlinx/serialization/modules/f;", "()Lkotlinx/serialization/modules/f;", "serializersModule", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,281:1\n90#2:282\n90#2:283\n106#2:284\n106#2:285\n106#2:286\n106#2:287\n106#2:288\n106#2:289\n106#2:290\n106#2:291\n106#2:292\n106#2:293\n106#2:294\n106#2:295\n106#2:296\n106#2:297\n106#2:298\n106#2:299\n106#2:300\n106#2:301\n106#2:302\n106#2:303\n106#2:324\n106#2:326\n90#2:327\n106#2:328\n27#3:304\n46#3:305\n32#3,4:306\n31#3,7:316\n126#4:310\n153#4,3:311\n37#5,2:314\n1#6:323\n46#7:325\n*S KotlinDebug\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n*L\n108#1:282\n111#1:283\n122#1:284\n126#1:285\n130#1:286\n134#1:287\n138#1:288\n142#1:289\n146#1:290\n150#1:291\n154#1:292\n158#1:293\n162#1:294\n166#1:295\n170#1:296\n174#1:297\n178#1:298\n182#1:299\n186#1:300\n190#1:301\n194#1:302\n198#1:303\n211#1:324\n212#1:326\n229#1:327\n234#1:328\n211#1:304\n211#1:305\n211#1:306,4\n211#1:316,7\n211#1:310\n211#1:311,3\n211#1:314,2\n211#1:323\n211#1:325\n*E\n"})
public final class m extends kotlinx.serialization.encoding.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Bundle f63107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h f63108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private String f63109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.modules.f f63110d;

    public m(@qd.l Bundle savedState, @qd.l h configuration) {
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(configuration, "configuration");
        this.f63107a = savedState;
        this.f63108b = configuration;
        this.f63109c = "";
        this.f63110d = configuration.c();
    }

    private final void I(Bundle source, String str) {
        if (this.f63108b.a() == 1) {
            Intrinsics.p(source, "source");
            boolean zContainsKey = source.containsKey("type");
            boolean zG = Intrinsics.g(str, "type");
            if (zContainsKey && zG) {
                throw new IllegalArgumentException(f0.a("SavedStateEncoder for ", androidx.savedstate.f.u0(source, "type"), " has property '", str, "' that conflicts with the class discriminator. You can rename a property with @SerialName annotation."));
            }
        }
    }

    private final void J(boolean[] zArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.j(source, this.f63109c, zArr);
    }

    private final void K(char[] cArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.l(source, this.f63109c, cArr);
    }

    private final void L(double[] dArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.q(source, this.f63109c, dArr);
    }

    private final void M(float[] fArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.s(source, this.f63109c, fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> boolean N(b0<? super T> b0Var, T t10) {
        if (o.a(this, b0Var, t10)) {
            return true;
        }
        kotlinx.serialization.descriptors.f fVarA = b0Var.a();
        if (Intrinsics.g(fVarA, d.f())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            P((List) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.j())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            S((List) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.a())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.BooleanArray");
            J((boolean[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.b())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.CharArray");
            K((char[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.c())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.DoubleArray");
            L((double[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.d())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.FloatArray");
            M((float[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.e())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.IntArray");
            O((int[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, d.g())) {
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.LongArray");
            Q((long[]) t10);
            return true;
        }
        if (!Intrinsics.g(fVarA, d.h())) {
            return false;
        }
        Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        R((String[]) t10);
        return true;
    }

    private final void O(int[] iArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.u(source, this.f63109c, iArr);
    }

    private final void P(List<Integer> list) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.v(source, this.f63109c, list);
    }

    private final void Q(long[] jArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.y(source, this.f63109c, jArr);
    }

    private final void R(String[] strArr) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.K(source, this.f63109c, strArr);
    }

    private final void S(List<String> list) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.L(source, this.f63109c, list);
    }

    private final void V(h hVar, kotlinx.serialization.descriptors.f fVar, Bundle source) {
        if (hVar.a() != 1) {
            return;
        }
        Intrinsics.p(source, "source");
        if (source.containsKey("type")) {
            return;
        }
        if (Intrinsics.g(fVar.U(), o.a.f110910a) || Intrinsics.g(fVar.U(), o.d.f110913a)) {
            androidx.savedstate.n.J(source, "type", fVar.h());
        }
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void A() {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.z(source, this.f63109c);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void C(char c10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.k(source, this.f63109c, c10);
    }

    @Override // kotlinx.serialization.encoding.b
    public boolean G(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        String strF = descriptor.f(i10);
        this.f63109c = strF;
        I(this.f63107a, strF);
        return true;
    }

    @qd.l
    public final String T() {
        return this.f63109c;
    }

    @qd.l
    public final Bundle U() {
        return this.f63107a;
    }

    @Override // kotlinx.serialization.encoding.h, kotlinx.serialization.encoding.e
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return this.f63110d;
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    @qd.l
    public kotlinx.serialization.encoding.e b(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        if (Intrinsics.g(this.f63109c, "")) {
            V(this.f63108b, descriptor, this.f63107a);
            return this;
        }
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.D(source, this.f63109c, bundleB);
        V(this.f63108b, descriptor, bundleB);
        return new m(bundleB, this.f63108b);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public <T> void d(@qd.l b0<? super T> serializer, T t10) {
        Intrinsics.p(serializer, "serializer");
        if (N(serializer, t10)) {
            return;
        }
        h.a.d(this, serializer, t10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void e(byte b10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.t(source, this.f63109c, b10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void f(@qd.l kotlinx.serialization.descriptors.f enumDescriptor, int i10) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.t(source, this.f63109c, i10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void j(short s10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.t(source, this.f63109c, s10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void k(boolean z10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.i(source, this.f63109c, z10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void l(float f10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.r(source, this.f63109c, f10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.e
    public boolean p(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return this.f63108b.b();
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void q(int i10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.t(source, this.f63109c, i10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void t(@qd.l String value) {
        Intrinsics.p(value, "value");
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.J(source, this.f63109c, value);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void v(double d10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.p(source, this.f63109c, d10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void z(long j10) {
        Bundle source = this.f63107a;
        Intrinsics.p(source, "source");
        androidx.savedstate.n.x(source, this.f63109c, j10);
    }
}