package androidx.savedstate.serialization;

import android.os.Bundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.encoding.f;

/* JADX INFO: compiled from: SavedStateDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0!H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010+J\u0017\u0010H\u001a\u00020G2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020,H\u0016¢\u0006\u0004\bJ\u0010.J#\u0010K\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0016¢\u0006\u0004\bK\u0010'R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR$\u0010V\u001a\u00020\r2\u0006\u0010R\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010DR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010WR\u001a\u0010^\u001a\u00020Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Landroidx/savedstate/serialization/j;", "Lkotlinx/serialization/encoding/a;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "Landroidx/savedstate/serialization/h;", "configuration", "<init>", "(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V", "", "", "S", "()Ljava/util/List;", "", "V", "", "K", "()[Z", "", "L", "()[C", "", "M", "()[D", "", "P", "()[F", "", "R", "()[I", "", "T", "()[J", "", "U", "()[Ljava/lang/String;", "Lkotlinx/serialization/e;", "deserializer", "Q", "(Lkotlinx/serialization/e;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "u", "(Lkotlinx/serialization/descriptors/f;)I", "", "y", "()Z", "", "F", "()B", "", "l", "()S", "s", "()I", "", "g", "()J", "", "w", "()F", "", "m", "()D", "", "n", "()C", "p", "()Ljava/lang/String;", "enumDescriptor", "r", "Lkotlinx/serialization/encoding/d;", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;", "B", "E", "d", "Landroid/os/Bundle;", "X", "()Landroid/os/Bundle;", "e", "Landroidx/savedstate/serialization/h;", "value", "f", "Ljava/lang/String;", "W", "key", "I", "index", "Lkotlinx/serialization/modules/f;", "h", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,215:1\n90#2:216\n90#2:217\n90#2:218\n90#2:219\n90#2:220\n90#2:221\n90#2:222\n90#2:223\n90#2:224\n90#2:225\n90#2:226\n90#2:227\n90#2:228\n90#2:229\n90#2:230\n90#2:231\n90#2:232\n90#2:233\n90#2:234\n90#2:235\n90#2:236\n90#2:237\n90#2:238\n*S KotlinDebug\n*F\n+ 1 SavedStateDecoder.kt\nandroidx/savedstate/serialization/SavedStateDecoder\n*L\n92#1:216\n116#1:217\n118#1:218\n120#1:219\n122#1:220\n124#1:221\n126#1:222\n128#1:223\n130#1:224\n132#1:225\n134#1:226\n137#1:227\n141#1:228\n145#1:229\n149#1:230\n153#1:231\n157#1:232\n161#1:233\n165#1:234\n169#1:235\n177#1:236\n184#1:237\n100#1:238\n*E\n"})
public final class j extends kotlinx.serialization.encoding.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Bundle f63102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final h f63103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private String f63104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.modules.f f63106h;

    public j(@qd.l Bundle savedState, @qd.l h configuration) {
        Intrinsics.p(savedState, "savedState");
        Intrinsics.p(configuration, "configuration");
        this.f63102d = savedState;
        this.f63103e = configuration;
        this.f63104f = "";
        this.f63106h = configuration.c();
    }

    private final boolean[] K() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.l(source, this.f63104f);
    }

    private final char[] L() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.p(source, this.f63104f);
    }

    private final double[] M() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.z(source, this.f63104f);
    }

    private static final boolean N(kotlinx.serialization.descriptors.f fVar, int i10) {
        return fVar.i(i10);
    }

    private static final boolean O(j jVar, kotlinx.serialization.descriptors.f fVar, int i10) {
        Bundle source = jVar.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.c(source, fVar.f(i10));
    }

    private final float[] P() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.D(source, this.f63104f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T Q(kotlinx.serialization.e<? extends T> eVar) {
        T t10 = (T) l.a(this, eVar);
        if (t10 != null) {
            return t10;
        }
        kotlinx.serialization.descriptors.f fVarA = eVar.a();
        if (Intrinsics.g(fVarA, d.f())) {
            return (T) S();
        }
        if (Intrinsics.g(fVarA, d.j())) {
            return (T) V();
        }
        if (Intrinsics.g(fVarA, d.a())) {
            return (T) K();
        }
        if (Intrinsics.g(fVarA, d.b())) {
            return (T) L();
        }
        if (Intrinsics.g(fVarA, d.c())) {
            return (T) M();
        }
        if (Intrinsics.g(fVarA, d.d())) {
            return (T) P();
        }
        if (Intrinsics.g(fVarA, d.e())) {
            return (T) R();
        }
        if (Intrinsics.g(fVarA, d.g())) {
            return (T) T();
        }
        if (Intrinsics.g(fVarA, d.h())) {
            return (T) U();
        }
        return null;
    }

    private final int[] R() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.H(source, this.f63104f);
    }

    private final List<Integer> S() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.J(source, this.f63104f);
    }

    private final long[] T() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.R(source, this.f63104f);
    }

    private final String[] U() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.v0(source, this.f63104f);
    }

    private final List<String> V() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.x0(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public boolean B() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return !androidx.savedstate.f.C0(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public <T> T E(@qd.l kotlinx.serialization.e<? extends T> deserializer) {
        Intrinsics.p(deserializer, "deserializer");
        T t10 = (T) Q(deserializer);
        return t10 == null ? (T) f.a.b(this, deserializer) : t10;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public byte F() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return (byte) androidx.savedstate.f.G(source, this.f63104f);
    }

    @qd.l
    public final String W() {
        return this.f63104f;
    }

    @qd.l
    public final Bundle X() {
        return this.f63102d;
    }

    @Override // kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return this.f63106h;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    @qd.l
    public kotlinx.serialization.encoding.d b(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        if (Intrinsics.g(this.f63104f, "")) {
            return this;
        }
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return new j(androidx.savedstate.f.g0(source, this.f63104f), this.f63103e);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public long g() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.Q(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public short l() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return (short) androidx.savedstate.f.G(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public double m() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.y(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public char n() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.o(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    @qd.l
    public String p() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.u0(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public int r(@qd.l kotlinx.serialization.descriptors.f enumDescriptor) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.G(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public int s() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.G(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.d
    public int u(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        int size;
        Intrinsics.p(descriptor, "descriptor");
        if (Intrinsics.g(descriptor.U(), o.b.f110911a) || Intrinsics.g(descriptor.U(), o.c.f110912a)) {
            Bundle source = this.f63102d;
            Intrinsics.p(source, "source");
            size = source.size();
        } else {
            size = descriptor.e();
        }
        while (true) {
            int i10 = this.f63105g;
            if (i10 >= size || !descriptor.i(i10) || O(this, descriptor, this.f63105g)) {
                break;
            }
            this.f63105g++;
        }
        int i11 = this.f63105g;
        if (i11 >= size) {
            return -1;
        }
        this.f63104f = descriptor.f(i11);
        int i12 = this.f63105g;
        this.f63105g = i12 + 1;
        return i12;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public float w() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.C(source, this.f63104f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public boolean y() {
        Bundle source = this.f63102d;
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.k(source, this.f63104f);
    }
}