package kotlin.random;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0016\u0010&\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lkotlin/random/a;", "Ljava/util/Random;", "Lkotlin/random/Random;", "impl", "<init>", "(Lkotlin/random/Random;)V", "", "bits", "next", "(I)I", "nextInt", "()I", "bound", "", "nextBoolean", "()Z", "", "nextLong", "()J", "", "nextFloat", "()F", "", "nextDouble", "()D", "", "bytes", "", "nextBytes", "([B)V", "seed", "setSeed", "(J)V", "a", "Lkotlin/random/Random;", "()Lkotlin/random/Random;", "b", "Z", "seedInitialized", "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class a extends java.util.Random {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final C1158a f108415c = new C1158a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f108416d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Random f108417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f108418b;

    /* JADX INFO: renamed from: kotlin.random.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlatformRandom.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/random/a$a;", "", "<init>", "()V", "", "serialVersionUID", "J", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class C1158a {
        private C1158a() {
        }

        public C1158a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l Random impl) {
        Intrinsics.p(impl, "impl");
        this.f108417a = impl;
    }

    @l
    public final Random a() {
        return this.f108417a;
    }

    @Override // java.util.Random
    protected int next(int i10) {
        return this.f108417a.b(i10);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.f108417a.c();
    }

    @Override // java.util.Random
    public void nextBytes(@l byte[] bytes) {
        Intrinsics.p(bytes, "bytes");
        this.f108417a.e(bytes);
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.f108417a.h();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.f108417a.k();
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.f108417a.l();
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.f108417a.o();
    }

    @Override // java.util.Random
    public void setSeed(long j10) {
        if (this.f108418b) {
            throw new UnsupportedOperationException("Setting seed is not supported.");
        }
        this.f108418b = true;
    }

    @Override // java.util.Random
    public int nextInt(int i10) {
        return this.f108417a.m(i10);
    }
}