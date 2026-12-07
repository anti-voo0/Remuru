package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b0;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.encoding.h;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AbstractEncoder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u00103J%\u00104\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b4\u00105J%\u00106\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b6\u00107J%\u00108\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001b¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020 ¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020#¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020&¢\u0006\u0004\b@\u0010AJ%\u0010B\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020)¢\u0006\u0004\bB\u0010CJ%\u0010D\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020,¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bF\u0010GJA\u0010K\u001a\u00020\t\"\n\b\u0000\u0010H*\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\bK\u0010LJA\u0010M\u001a\u00020\t\"\b\b\u0000\u0010H*\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bM\u0010L¨\u0006N"}, d2 = {"Lkotlinx/serialization/encoding/b;", "Lkotlinx/serialization/encoding/h;", "Lkotlinx/serialization/encoding/e;", "<init>", "()V", "Lkotlinx/serialization/descriptors/f;", "descriptor", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;", "", "c", "(Lkotlinx/serialization/descriptors/f;)V", "", "index", "", "G", "(Lkotlinx/serialization/descriptors/f;I)Z", "", "value", "H", "(Ljava/lang/Object;)V", "A", "k", "(Z)V", "", "e", "(B)V", "", "j", "(S)V", "q", "(I)V", "", "z", "(J)V", "", "l", "(F)V", "", "v", "(D)V", "", "C", "(C)V", "", "t", "(Ljava/lang/String;)V", "enumDescriptor", "f", "(Lkotlinx/serialization/descriptors/f;I)V", "g", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/h;", "n", "(Lkotlinx/serialization/descriptors/f;IZ)V", "i", "(Lkotlinx/serialization/descriptors/f;IB)V", "r", "(Lkotlinx/serialization/descriptors/f;IS)V", "m", "(Lkotlinx/serialization/descriptors/f;II)V", "s", "(Lkotlinx/serialization/descriptors/f;IJ)V", "B", "(Lkotlinx/serialization/descriptors/f;IF)V", "F", "(Lkotlinx/serialization/descriptors/f;ID)V", "h", "(Lkotlinx/serialization/descriptors/f;IC)V", "o", "(Lkotlinx/serialization/descriptors/f;ILjava/lang/String;)V", "u", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/h;", "T", "Lkotlinx/serialization/b0;", "serializer", "E", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V", "w", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.g
public abstract class b implements h, e {
    @Override // kotlinx.serialization.encoding.h
    public void A() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.e
    public final void B(@l kotlinx.serialization.descriptors.f descriptor, int i10, float f10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        l(f10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void C(char c10) {
        H(Character.valueOf(c10));
    }

    @Override // kotlinx.serialization.encoding.h
    @kotlinx.serialization.g
    public void D() {
    }

    @Override // kotlinx.serialization.encoding.e
    public <T> void E(@l kotlinx.serialization.descriptors.f descriptor, int i10, @l b0<? super T> serializer, T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(serializer, "serializer");
        G(descriptor, i10);
        d(serializer, t10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void F(@l kotlinx.serialization.descriptors.f descriptor, int i10, double d10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        v(d10);
    }

    public boolean G(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return true;
    }

    public void H(@l Object value) {
        Intrinsics.p(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.d(value.getClass()) + " is not supported by " + Reflection.d(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.h
    @l
    public e b(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.e
    public void c(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.h
    public <T> void d(@l b0<? super T> b0Var, T t10) {
        h.a.d(this, b0Var, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void e(byte b10) {
        H(Byte.valueOf(b10));
    }

    @Override // kotlinx.serialization.encoding.h
    public void f(@l kotlinx.serialization.descriptors.f enumDescriptor, int i10) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        H(Integer.valueOf(i10));
    }

    @Override // kotlinx.serialization.encoding.h
    @l
    public h g(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.e
    public final void h(@l kotlinx.serialization.descriptors.f descriptor, int i10, char c10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        C(c10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void i(@l kotlinx.serialization.descriptors.f descriptor, int i10, byte b10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        e(b10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void j(short s10) {
        H(Short.valueOf(s10));
    }

    @Override // kotlinx.serialization.encoding.h
    public void k(boolean z10) {
        H(Boolean.valueOf(z10));
    }

    @Override // kotlinx.serialization.encoding.h
    public void l(float f10) {
        H(Float.valueOf(f10));
    }

    @Override // kotlinx.serialization.encoding.e
    public final void m(@l kotlinx.serialization.descriptors.f descriptor, int i10, int i11) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        q(i11);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void n(@l kotlinx.serialization.descriptors.f descriptor, int i10, boolean z10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        k(z10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void o(@l kotlinx.serialization.descriptors.f descriptor, int i10, @l String value) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(value, "value");
        G(descriptor, i10);
        t(value);
    }

    @kotlinx.serialization.g
    public boolean p(@l kotlinx.serialization.descriptors.f fVar, int i10) {
        e.a.a(this, fVar, i10);
        return true;
    }

    @Override // kotlinx.serialization.encoding.h
    public void q(int i10) {
        H(Integer.valueOf(i10));
    }

    @Override // kotlinx.serialization.encoding.e
    public final void r(@l kotlinx.serialization.descriptors.f descriptor, int i10, short s10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        j(s10);
    }

    @Override // kotlinx.serialization.encoding.e
    public final void s(@l kotlinx.serialization.descriptors.f descriptor, int i10, long j10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        z(j10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void t(@l String value) {
        Intrinsics.p(value, "value");
        H(value);
    }

    @Override // kotlinx.serialization.encoding.e
    @l
    public final h u(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        G(descriptor, i10);
        return g(descriptor.d(i10));
    }

    @Override // kotlinx.serialization.encoding.h
    public void v(double d10) {
        H(Double.valueOf(d10));
    }

    @Override // kotlinx.serialization.encoding.e
    public <T> void w(@l kotlinx.serialization.descriptors.f descriptor, int i10, @l b0<? super T> serializer, @m T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(serializer, "serializer");
        G(descriptor, i10);
        y(serializer, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    @l
    public e x(@l kotlinx.serialization.descriptors.f fVar, int i10) {
        return h.a.a(this, fVar, i10);
    }

    @Override // kotlinx.serialization.encoding.h
    @kotlinx.serialization.g
    public <T> void y(@l b0<? super T> b0Var, @m T t10) {
        h.a.c(this, b0Var, t10);
    }

    @Override // kotlinx.serialization.encoding.h
    public void z(long j10) {
        H(Long.valueOf(j10));
    }
}