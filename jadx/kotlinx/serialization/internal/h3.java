package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.encoding.h;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00028\u0000*\u00020\u00072\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\tH\u0014¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0007H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u0010\u0006J\u0015\u0010=\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007H\u0014¢\u0006\u0004\bU\u0010TJ%\u0010V\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\bV\u0010WJ%\u0010X\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\bX\u0010YJ%\u0010Z\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bZ\u0010[J%\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\\\u0010]J%\u0010^\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\b^\u0010_J%\u0010`\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\b`\u0010aJ%\u0010b\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bb\u0010cJ%\u0010d\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bh\u0010iJA\u0010l\u001a\u00020\u0012\"\n\b\u0001\u0010/*\u0004\u0018\u00010\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\bl\u0010mJA\u0010n\u001a\u00020\u0012\"\b\b\u0001\u0010/*\u00020\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\bn\u0010mJ\u0017\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00028\u0000H\u0004¢\u0006\u0004\bp\u0010\u0016J\u000f\u0010q\u001a\u00028\u0000H\u0004¢\u0006\u0004\bq\u0010rR$\u0010w\u001a\u0012\u0012\u0004\u0012\u00028\u00000sj\b\u0012\u0004\u0012\u00028\u0000`t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010z\u001a\u00020x8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010yR\u0014\u0010|\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b{\u0010rR\u0016\u0010~\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b}\u0010r¨\u0006\u007f"}, d2 = {"Lkotlinx/serialization/internal/h3;", "", "Tag", "Lkotlinx/serialization/encoding/h;", "Lkotlinx/serialization/encoding/e;", "<init>", "()V", "Lkotlinx/serialization/descriptors/f;", "desc", "", "index", "", "G", "(Lkotlinx/serialization/descriptors/f;I)Z", "Y", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/Object;", "tag", "value", "", "U", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Q", "(Ljava/lang/Object;)V", "R", "O", "(Ljava/lang/Object;I)V", "", "I", "(Ljava/lang/Object;B)V", "", "S", "(Ljava/lang/Object;S)V", "", "P", "(Ljava/lang/Object;J)V", "", "M", "(Ljava/lang/Object;F)V", "", "K", "(Ljava/lang/Object;D)V", "H", "(Ljava/lang/Object;Z)V", "", "J", "(Ljava/lang/Object;C)V", "", "T", "(Ljava/lang/Object;Ljava/lang/String;)V", "enumDescriptor", "ordinal", "L", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;I)V", "inlineDescriptor", "N", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/h;", "descriptor", "g", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/h;", "D", "A", "k", "(Z)V", "e", "(B)V", "j", "(S)V", "q", "(I)V", "z", "(J)V", "l", "(F)V", "v", "(D)V", "C", "(C)V", "t", "(Ljava/lang/String;)V", "f", "(Lkotlinx/serialization/descriptors/f;I)V", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;", "c", "(Lkotlinx/serialization/descriptors/f;)V", "V", "n", "(Lkotlinx/serialization/descriptors/f;IZ)V", "i", "(Lkotlinx/serialization/descriptors/f;IB)V", "r", "(Lkotlinx/serialization/descriptors/f;IS)V", "m", "(Lkotlinx/serialization/descriptors/f;II)V", "s", "(Lkotlinx/serialization/descriptors/f;IJ)V", "B", "(Lkotlinx/serialization/descriptors/f;IF)V", "F", "(Lkotlinx/serialization/descriptors/f;ID)V", "h", "(Lkotlinx/serialization/descriptors/f;IC)V", "o", "(Lkotlinx/serialization/descriptors/f;ILjava/lang/String;)V", "u", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/h;", "Lkotlinx/serialization/b0;", "serializer", "E", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V", "w", "name", "a0", "Z", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "tagStack", "Lkotlinx/serialization/modules/f;", "()Lkotlinx/serialization/modules/f;", "serializersModule", "W", "currentTag", "X", "currentTagOrNull", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.i
@SourceDebugExtension({"SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n1#2:343\n*E\n"})
public abstract class h3<Tag> implements kotlinx.serialization.encoding.h, kotlinx.serialization.encoding.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ArrayList<Tag> f110972a = new ArrayList<>();

    private final boolean G(kotlinx.serialization.descriptors.f fVar, int i10) {
        a0(Y(fVar, i10));
        return true;
    }

    @Override // kotlinx.serialization.encoding.h
    public void A() {
        R(Z());
        throw null;
    }

    @Override // kotlinx.serialization.encoding.e
    public final void B(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, float f10) {
        Intrinsics.p(descriptor, "descriptor");
        M(Y(descriptor, i10), f10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void C(char c10) {
        J(Z(), c10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void D() {
        CollectionsKt.u3(this.f110972a);
    }

    @Override // kotlinx.serialization.encoding.e
    public <T> void E(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, @qd.l kotlinx.serialization.b0<? super T> serializer, T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(serializer, "serializer");
        a0(Y(descriptor, i10));
        d(serializer, t10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void F(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, double d10) {
        Intrinsics.p(descriptor, "descriptor");
        K(Y(descriptor, i10), d10);
    }

    protected void H(Tag tag, boolean z10) {
        U(tag, Boolean.valueOf(z10));
        throw null;
    }

    protected void I(Tag tag, byte b10) {
        U(tag, Byte.valueOf(b10));
        throw null;
    }

    protected void J(Tag tag, char c10) {
        U(tag, Character.valueOf(c10));
        throw null;
    }

    protected void K(Tag tag, double d10) {
        U(tag, Double.valueOf(d10));
        throw null;
    }

    protected void L(Tag tag, @qd.l kotlinx.serialization.descriptors.f enumDescriptor, int i10) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        U(tag, Integer.valueOf(i10));
        throw null;
    }

    protected void M(Tag tag, float f10) {
        U(tag, Float.valueOf(f10));
        throw null;
    }

    @qd.l
    protected kotlinx.serialization.encoding.h N(Tag tag, @qd.l kotlinx.serialization.descriptors.f inlineDescriptor) {
        Intrinsics.p(inlineDescriptor, "inlineDescriptor");
        a0(tag);
        return this;
    }

    protected void O(Tag tag, int i10) {
        U(tag, Integer.valueOf(i10));
        throw null;
    }

    protected void P(Tag tag, long j10) {
        U(tag, Long.valueOf(j10));
        throw null;
    }

    protected void Q(Tag tag) {
    }

    protected void R(Tag tag) {
        throw new SerializationException("null is not supported");
    }

    protected void S(Tag tag, short s10) {
        U(tag, Short.valueOf(s10));
        throw null;
    }

    protected void T(Tag tag, @qd.l String value) {
        Intrinsics.p(value, "value");
        U(tag, value);
        throw null;
    }

    protected void U(Tag tag, @qd.l Object value) {
        Intrinsics.p(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.d(value.getClass()) + " is not supported by " + Reflection.d(getClass()) + " encoder");
    }

    protected void V(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
    }

    protected final Tag W() {
        return (Tag) CollectionsKt.u3(this.f110972a);
    }

    @qd.m
    protected final Tag X() {
        return (Tag) CollectionsKt.A3(this.f110972a);
    }

    protected abstract Tag Y(@qd.l kotlinx.serialization.descriptors.f fVar, int i10);

    protected final Tag Z() {
        if (this.f110972a.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList<Tag> arrayList = this.f110972a;
        return arrayList.remove(CollectionsKt.L(arrayList));
    }

    @Override // kotlinx.serialization.encoding.h, kotlinx.serialization.encoding.e
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return kotlinx.serialization.modules.k.a();
    }

    protected final void a0(Tag tag) {
        this.f110972a.add(tag);
    }

    @Override // kotlinx.serialization.encoding.h
    @qd.l
    public kotlinx.serialization.encoding.e b(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.e
    public final void c(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        if (!this.f110972a.isEmpty()) {
            Z();
        }
        V(descriptor);
    }

    @Override // kotlinx.serialization.encoding.h
    public <T> void d(@qd.l kotlinx.serialization.b0<? super T> b0Var, T t10) {
        h.a.d(this, b0Var, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void e(byte b10) {
        I(Z(), b10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void f(@qd.l kotlinx.serialization.descriptors.f enumDescriptor, int i10) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        L(Z(), enumDescriptor, i10);
    }

    @Override // kotlinx.serialization.encoding.h
    @qd.l
    public kotlinx.serialization.encoding.h g(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return N(Z(), descriptor);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void h(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, char c10) {
        Intrinsics.p(descriptor, "descriptor");
        J(Y(descriptor, i10), c10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void i(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, byte b10) {
        Intrinsics.p(descriptor, "descriptor");
        I(Y(descriptor, i10), b10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void j(short s10) {
        S(Z(), s10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void k(boolean z10) {
        H(Z(), z10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void l(float f10) {
        M(Z(), f10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void m(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, int i11) {
        Intrinsics.p(descriptor, "descriptor");
        O(Y(descriptor, i10), i11);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void n(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, boolean z10) {
        Intrinsics.p(descriptor, "descriptor");
        H(Y(descriptor, i10), z10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void o(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, @qd.l String value) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(value, "value");
        T(Y(descriptor, i10), value);
    }

    @Override // kotlinx.serialization.encoding.e
    @kotlinx.serialization.g
    public boolean p(@qd.l kotlinx.serialization.descriptors.f fVar, int i10) {
        e.a.a(this, fVar, i10);
        return true;
    }

    @Override // kotlinx.serialization.encoding.h
    public final void q(int i10) {
        O(Z(), i10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void r(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, short s10) {
        Intrinsics.p(descriptor, "descriptor");
        S(Y(descriptor, i10), s10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void s(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, long j10) {
        Intrinsics.p(descriptor, "descriptor");
        P(Y(descriptor, i10), j10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void t(@qd.l String value) {
        Intrinsics.p(value, "value");
        T(Z(), value);
    }

    @Override // kotlinx.serialization.encoding.e
    @qd.l
    public final kotlinx.serialization.encoding.h u(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return N(Y(descriptor, i10), descriptor.d(i10));
    }

    @Override // kotlinx.serialization.encoding.h
    public final void v(double d10) {
        K(Z(), d10);
    }

    @Override // kotlinx.serialization.encoding.e
    public <T> void w(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, @qd.l kotlinx.serialization.b0<? super T> serializer, @qd.m T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(serializer, "serializer");
        a0(Y(descriptor, i10));
        y(serializer, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    @qd.l
    public kotlinx.serialization.encoding.e x(@qd.l kotlinx.serialization.descriptors.f fVar, int i10) {
        return h.a.a(this, fVar, i10);
    }

    @Override // kotlinx.serialization.encoding.h
    @kotlinx.serialization.g
    public <T> void y(@qd.l kotlinx.serialization.b0<? super T> b0Var, @qd.m T t10) {
        h.a.c(this, b0Var, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    public final void z(long j10) {
        P(Z(), j10);
    }
}