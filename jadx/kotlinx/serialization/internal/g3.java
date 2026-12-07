package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.f;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00028\u0000*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u00102\u001a\u00020\rH\u0014¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u00105\u001a\u00020\rH\u0014¢\u0006\u0004\b6\u00107J3\u0010;\u001a\u00028\u0001\"\n\b\u0001\u00106*\u0004\u0018\u00010\u00012\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u0001082\b\u0010:\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0014H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0014¢\u0006\u0004\bD\u0010AJ\r\u0010E\u001a\u00020\u001b¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u001e¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020#¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020&¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020)¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020,¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020/¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\r¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\bZ\u0010[J\u001d\u0010\\\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\\\u0010]J\u001d\u0010^\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bb\u0010cJ\u001d\u0010d\u001a\u00020#2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bd\u0010eJ\u001d\u0010f\u001a\u00020&2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020)2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bh\u0010iJ\u001d\u0010j\u001a\u00020,2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bj\u0010kJ\u001d\u0010l\u001a\u00020/2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bl\u0010mJ\u001d\u0010n\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bn\u0010oJA\u0010p\u001a\u00028\u0001\"\n\b\u0001\u00106*\u0004\u0018\u00010\u00012\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u0001082\b\u0010:\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bp\u0010qJC\u0010r\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u00106*\u00020\u00012\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001082\b\u0010:\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\br\u0010qJ\u0017\u0010t\u001a\u00020Y2\u0006\u0010s\u001a\u00028\u0000H\u0004¢\u0006\u0004\bt\u0010uJ\u001d\u0010w\u001a\u00020Y2\f\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00028\u0000H\u0004¢\u0006\u0004\by\u0010zR+\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u00000{j\b\u0012\u0004\u0012\u00028\u0000`|8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010}\u001a\u0004\b~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00100R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0087\u0001\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010zR\u0018\u0010\u0089\u0001\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010z¨\u0006\u008a\u0001"}, d2 = {"Lkotlinx/serialization/internal/g3;", "", "Tag", "Lkotlinx/serialization/encoding/f;", "Lkotlinx/serialization/encoding/d;", "<init>", "()V", "E", "tag", "Lkotlin/Function0;", "block", "h0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "", "index", "d0", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/Object;", "a0", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "W", "(Ljava/lang/Object;)Z", "", "X", "(Ljava/lang/Object;)Ljava/lang/Void;", "N", "", "O", "(Ljava/lang/Object;)B", "", "Y", "(Ljava/lang/Object;)S", "U", "(Ljava/lang/Object;)I", "", "V", "(Ljava/lang/Object;)J", "", "S", "(Ljava/lang/Object;)F", "", "Q", "(Ljava/lang/Object;)D", "", "P", "(Ljava/lang/Object;)C", "", "Z", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", "R", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)I", "inlineDescriptor", "T", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;", "Lkotlinx/serialization/e;", "deserializer", "previousValue", "M", "(Lkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", "v", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;", "B", "()Z", "f", "()Ljava/lang/Void;", "y", "F", "()B", "l", "()S", "s", "()I", "g", "()J", "w", "()F", "m", "()D", "n", "()C", "p", "()Ljava/lang/String;", "r", "(Lkotlinx/serialization/descriptors/f;)I", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;", "", "c", "(Lkotlinx/serialization/descriptors/f;)V", "A", "(Lkotlinx/serialization/descriptors/f;I)Z", "z", "(Lkotlinx/serialization/descriptors/f;I)B", "C", "(Lkotlinx/serialization/descriptors/f;I)S", "e", "(Lkotlinx/serialization/descriptors/f;I)I", "d", "(Lkotlinx/serialization/descriptors/f;I)J", "x", "(Lkotlinx/serialization/descriptors/f;I)F", "D", "(Lkotlinx/serialization/descriptors/f;I)D", "q", "(Lkotlinx/serialization/descriptors/f;I)C", "h", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;", "k", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;", "o", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;", "i", "name", "g0", "(Ljava/lang/Object;)V", "other", "J", "(Lkotlinx/serialization/internal/g3;)V", "f0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "e0", "()Ljava/util/ArrayList;", "tagStack", "flag", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "b0", "currentTag", "c0", "currentTagOrNull", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.i
@SourceDebugExtension({"SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,342:1\n1#2:343\n270#3,2:344\n*S KotlinDebug\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n*L\n287#1:344,2\n*E\n"})
public abstract class g3<Tag> implements kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ArrayList<Tag> f110963d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f110964e;

    public static Object I(g3 g3Var, kotlinx.serialization.e eVar, Object obj) {
        return g3Var.M(eVar, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K(g3 g3Var, kotlinx.serialization.e eVar, Object obj) {
        if (eVar.a().b() || g3Var.B()) {
            return g3Var.M(eVar, obj);
        }
        return null;
    }

    private static final Object L(g3 g3Var, kotlinx.serialization.e eVar, Object obj) {
        return g3Var.M(eVar, obj);
    }

    private final <E> E h0(Tag tag, Function0<? extends E> function0) {
        g0(tag);
        E e10 = (E) function0.invoke();
        if (!this.f110964e) {
            f0();
        }
        this.f110964e = false;
        return e10;
    }

    @Override // kotlinx.serialization.encoding.d
    public final boolean A(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return N(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public boolean B() {
        return CollectionsKt.A3(this.f110963d) != null;
    }

    @Override // kotlinx.serialization.encoding.d
    public final short C(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return Y(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.d
    public final double D(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return Q(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public <T> T E(@qd.l kotlinx.serialization.e<? extends T> eVar) {
        return (T) f.a.b(this, eVar);
    }

    @Override // kotlinx.serialization.encoding.f
    public final byte F() {
        return O(f0());
    }

    @Override // kotlinx.serialization.encoding.f
    @qd.m
    @kotlinx.serialization.g
    public <T> T G(@qd.l kotlinx.serialization.e<? extends T> eVar) {
        return (T) f.a.a(this, eVar);
    }

    protected final void J(@qd.l g3<Tag> other) {
        Intrinsics.p(other, "other");
        other.f110963d.addAll(this.f110963d);
    }

    protected <T> T M(@qd.l kotlinx.serialization.e<? extends T> deserializer, @qd.m T t10) {
        Intrinsics.p(deserializer, "deserializer");
        return (T) E(deserializer);
    }

    protected boolean N(Tag tag) {
        a0(tag);
        throw null;
    }

    protected byte O(Tag tag) {
        a0(tag);
        throw null;
    }

    protected char P(Tag tag) {
        a0(tag);
        throw null;
    }

    protected double Q(Tag tag) {
        a0(tag);
        throw null;
    }

    protected int R(Tag tag, @qd.l kotlinx.serialization.descriptors.f enumDescriptor) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        a0(tag);
        throw null;
    }

    protected float S(Tag tag) {
        a0(tag);
        throw null;
    }

    @qd.l
    protected kotlinx.serialization.encoding.f T(Tag tag, @qd.l kotlinx.serialization.descriptors.f inlineDescriptor) {
        Intrinsics.p(inlineDescriptor, "inlineDescriptor");
        g0(tag);
        return this;
    }

    protected int U(Tag tag) {
        a0(tag);
        throw null;
    }

    protected long V(Tag tag) {
        a0(tag);
        throw null;
    }

    protected boolean W(Tag tag) {
        return true;
    }

    @qd.m
    protected Void X(Tag tag) {
        return null;
    }

    protected short Y(Tag tag) {
        a0(tag);
        throw null;
    }

    @qd.l
    protected String Z(Tag tag) {
        a0(tag);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return kotlinx.serialization.modules.k.a();
    }

    @qd.l
    protected Object a0(Tag tag) {
        throw new SerializationException(Reflection.d(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.f
    @qd.l
    public kotlinx.serialization.encoding.d b(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    protected final Tag b0() {
        return (Tag) CollectionsKt.u3(this.f110963d);
    }

    @Override // kotlinx.serialization.encoding.d
    public void c(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
    }

    @qd.m
    protected final Tag c0() {
        return (Tag) CollectionsKt.A3(this.f110963d);
    }

    @Override // kotlinx.serialization.encoding.d
    public final long d(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return V(d0(descriptor, i10));
    }

    protected abstract Tag d0(@qd.l kotlinx.serialization.descriptors.f fVar, int i10);

    @Override // kotlinx.serialization.encoding.d
    public final int e(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return U(d0(descriptor, i10));
    }

    @qd.l
    public final ArrayList<Tag> e0() {
        return this.f110963d;
    }

    @Override // kotlinx.serialization.encoding.f
    @qd.m
    public final Void f() {
        return null;
    }

    protected final Tag f0() {
        ArrayList<Tag> arrayList = this.f110963d;
        Tag tagRemove = arrayList.remove(CollectionsKt.L(arrayList));
        this.f110964e = true;
        return tagRemove;
    }

    @Override // kotlinx.serialization.encoding.f
    public final long g() {
        return V(f0());
    }

    protected final void g0(Tag tag) {
        this.f110963d.add(tag);
    }

    @Override // kotlinx.serialization.encoding.d
    @qd.l
    public final String h(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return Z(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.d
    @qd.m
    public final <T> T i(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, @qd.l final kotlinx.serialization.e<? extends T> deserializer, @qd.m final T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(deserializer, "deserializer");
        return (T) h0(d0(descriptor, i10), new Function0() { // from class: kotlinx.serialization.internal.f3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g3.K(this.f110951a, deserializer, t10);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.d
    @kotlinx.serialization.g
    public boolean j() {
        return false;
    }

    @Override // kotlinx.serialization.encoding.d
    @qd.l
    public final kotlinx.serialization.encoding.f k(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return T(d0(descriptor, i10), descriptor.d(i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public final short l() {
        return Y(f0());
    }

    @Override // kotlinx.serialization.encoding.f
    public final double m() {
        return Q(f0());
    }

    @Override // kotlinx.serialization.encoding.f
    public final char n() {
        return P(f0());
    }

    @Override // kotlinx.serialization.encoding.d
    public final <T> T o(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10, @qd.l final kotlinx.serialization.e<? extends T> deserializer, @qd.m final T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(deserializer, "deserializer");
        return (T) h0(d0(descriptor, i10), new Function0() { // from class: kotlinx.serialization.internal.e3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f110944a.M(deserializer, t10);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.f
    @qd.l
    public final String p() {
        return Z(f0());
    }

    @Override // kotlinx.serialization.encoding.d
    public final char q(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return P(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public final int r(@qd.l kotlinx.serialization.descriptors.f enumDescriptor) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        return R(f0(), enumDescriptor);
    }

    @Override // kotlinx.serialization.encoding.f
    public final int s() {
        return U(f0());
    }

    @Override // kotlinx.serialization.encoding.d
    public int t(@qd.l kotlinx.serialization.descriptors.f fVar) {
        d.b.a(this, fVar);
        return -1;
    }

    @Override // kotlinx.serialization.encoding.f
    @qd.l
    public kotlinx.serialization.encoding.f v(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return T(f0(), descriptor);
    }

    @Override // kotlinx.serialization.encoding.f
    public final float w() {
        return S(f0());
    }

    @Override // kotlinx.serialization.encoding.d
    public final float x(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return S(d0(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public final boolean y() {
        return N(f0());
    }

    @Override // kotlinx.serialization.encoding.d
    public final byte z(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return O(d0(descriptor, i10));
    }
}