package u7;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: NtpPackets.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001:\u0001\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lu7/c;", "", "Ljava/nio/ByteBuffer;", "packetBuffer", "Lu7/b;", "b", "(Ljava/nio/ByteBuffer;)Lu7/b;", "packet", "a", "(Lu7/b;)Ljava/nio/ByteBuffer;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: NtpPackets.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ#\u0010\f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lu7/c$a;", "Lu7/c;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "", "position", "", "c", "(Ljava/nio/ByteBuffer;I)D", "d", "seconds", "e", "(Ljava/nio/ByteBuffer;ID)Ljava/nio/ByteBuffer;", "f", "packetBuffer", "Lu7/b;", "b", "(Ljava/nio/ByteBuffer;)Lu7/b;", "packet", "a", "(Lu7/b;)Ljava/nio/ByteBuffer;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final C1319a f118933a = new C1319a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f118934b = 48;

        /* JADX INFO: renamed from: u7.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NtpPackets.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu7/c$a$a;", "", "<init>", "()V", "", "NTP_PACKET_SIZE_BYTES", "I", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C1319a {
            private C1319a() {
            }

            public C1319a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private final double c(ByteBuffer byteBuffer, int i10) {
            return ((double) u7.a.a(byteBuffer, i10)) + u7.a.b(byteBuffer, i10 + 2);
        }

        private final double d(ByteBuffer byteBuffer, int i10) {
            return u7.a.c(byteBuffer, i10) + u7.a.d(byteBuffer, i10 + 4);
        }

        private final ByteBuffer e(ByteBuffer byteBuffer, int i10, double d10) {
            int i11 = (int) d10;
            return u7.a.f(u7.a.e(byteBuffer, i10, i11), i10 + 2, d10 - ((double) i11));
        }

        private final ByteBuffer f(ByteBuffer byteBuffer, int i10, double d10) {
            long j10 = (long) d10;
            return u7.a.h(u7.a.g(byteBuffer, i10, j10), i10 + 4, d10 - j10);
        }

        @Override // u7.c
        @l
        public ByteBuffer a(@l b packet) {
            Intrinsics.p(packet, "packet");
            ByteBuffer byteBufferPut = ByteBuffer.allocate(48).put(0, (byte) ((packet.z() << 6) | (packet.s() << 3) | packet.r())).put(1, packet.x()).put(2, packet.o()).put(3, packet.q());
            Intrinsics.o(byteBufferPut, "put(...)");
            return f(f(f(f(e(e(byteBufferPut, 4, packet.v()), 8, packet.w()), 16, packet.u()), 24, packet.p()), 32, packet.t()), 40, packet.y());
        }

        @Override // u7.c
        @l
        public b b(@l ByteBuffer packetBuffer) {
            Intrinsics.p(packetBuffer, "packetBuffer");
            return new b((byte) ((packetBuffer.get(0) >> 6) & 3), (byte) ((packetBuffer.get(0) >> 3) & 7), (byte) (packetBuffer.get(0) & 7), packetBuffer.get(1), packetBuffer.get(2), packetBuffer.get(3), c(packetBuffer, 4), c(packetBuffer, 8), d(packetBuffer, 16), d(packetBuffer, 24), d(packetBuffer, 32), d(packetBuffer, 40));
        }
    }

    @l
    ByteBuffer a(@l b bVar);

    @l
    b b(@l ByteBuffer byteBuffer);
}