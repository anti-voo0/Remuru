package kotlin.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: InstantJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlin/time/InstantSerialized;", "Ljava/io/Externalizable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "()V", "", "c", "()Ljava/lang/Object;", "Ljava/io/ObjectOutput;", "output", "", "writeExternal", "(Ljava/io/ObjectOutput;)V", "Ljava/io/ObjectInput;", "input", "readExternal", "(Ljava/io/ObjectInput;)V", "a", "J", "()J", "d", "(J)V", "b", "I", "()I", "e", "(I)V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalTime
final class InstantSerialized implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final Companion f108893c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f108894d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f108895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f108896b;

    /* JADX INFO: compiled from: InstantJvm.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/time/InstantSerialized$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InstantSerialized(long j10, int i10) {
        this.f108895a = j10;
        this.f108896b = i10;
    }

    private final Object c() {
        return Instant.f108866c.c(this.f108895a, this.f108896b);
    }

    public final long a() {
        return this.f108895a;
    }

    public final int b() {
        return this.f108896b;
    }

    public final void d(long j10) {
        this.f108895a = j10;
    }

    public final void e(int i10) {
        this.f108896b = i10;
    }

    @Override // java.io.Externalizable
    public void readExternal(@l ObjectInput input) {
        Intrinsics.p(input, "input");
        this.f108895a = input.readLong();
        this.f108896b = input.readInt();
    }

    @Override // java.io.Externalizable
    public void writeExternal(@l ObjectOutput output) throws IOException {
        Intrinsics.p(output, "output");
        output.writeLong(this.f108895a);
        output.writeInt(this.f108896b);
    }

    public InstantSerialized() {
        this(0L, 0);
    }
}