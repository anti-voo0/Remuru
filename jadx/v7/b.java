package v7;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Udp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0002\n\bJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lv7/b;", "", "Ljava/net/SocketAddress;", "address", "Ljava/nio/ByteBuffer;", "request", "response", "Lv7/b$b;", "a", "(Ljava/net/SocketAddress;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Lv7/b$b;", "b", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: Udp.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lv7/b$a;", "Lv7/b;", "<init>", "()V", "Ljava/net/SocketAddress;", "address", "Ljava/nio/ByteBuffer;", "request", "response", "Lv7/b$b;", "a", "(Ljava/net/SocketAddress;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Lv7/b$b;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final C1329a f119248a = new C1329a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f119249b = (int) TimeUnit.SECONDS.toMillis(3);

        /* JADX INFO: renamed from: v7.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Udp.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv7/b$a$a;", "", "<init>", "()V", "", "TIMEOUT_MILLIS", "I", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C1329a {
            private C1329a() {
            }

            public C1329a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        @Override // v7.b
        @l
        public EnumC1330b a(@l SocketAddress address, @l ByteBuffer request, @l ByteBuffer response) {
            Intrinsics.p(address, "address");
            Intrinsics.p(request, "request");
            Intrinsics.p(response, "response");
            DatagramPacket datagramPacket = new DatagramPacket(request.array(), request.capacity(), address);
            DatagramPacket datagramPacket2 = new DatagramPacket(response.array(), response.capacity());
            try {
                DatagramSocket datagramSocket = new DatagramSocket();
                try {
                    datagramSocket.setSoTimeout(f119249b);
                    datagramSocket.send(datagramPacket);
                    datagramSocket.receive(datagramPacket2);
                    Unit unit = Unit.f107790a;
                    datagramSocket.close();
                    return EnumC1330b.Success;
                } finally {
                }
            } catch (Exception unused) {
                return EnumC1330b.Failure;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: v7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Udp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lv7/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Failure", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnumC1330b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC1330b[] $VALUES;
        public static final EnumC1330b Success = new EnumC1330b("Success", 0);
        public static final EnumC1330b Failure = new EnumC1330b("Failure", 1);

        static {
            EnumC1330b[] enumC1330bArrA = a();
            $VALUES = enumC1330bArrA;
            $ENTRIES = EnumEntriesKt.c(enumC1330bArrA);
        }

        private EnumC1330b(String str, int i10) {
        }

        private static final /* synthetic */ EnumC1330b[] a() {
            return new EnumC1330b[]{Success, Failure};
        }

        @l
        public static EnumEntries<EnumC1330b> b() {
            return $ENTRIES;
        }

        public static EnumC1330b valueOf(String str) {
            return (EnumC1330b) Enum.valueOf(EnumC1330b.class, str);
        }

        public static EnumC1330b[] values() {
            return (EnumC1330b[]) $VALUES.clone();
        }
    }

    @l
    EnumC1330b a(@l SocketAddress socketAddress, @l ByteBuffer byteBuffer, @l ByteBuffer byteBuffer2);
}