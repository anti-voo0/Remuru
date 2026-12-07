package w8;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import qd.l;

/* JADX INFO: compiled from: VendorChannelInterface.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001!J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H&¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\u0019J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001aH&¢\u0006\u0004\b(\u0010\u001c¨\u0006)À\u0006\u0003"}, d2 = {"Lw8/b;", "", "Lw8/a;", "channelManager", "", "vendorName", "", "e", "(Lw8/a;Ljava/lang/String;)V", "Lw8/c;", "receiveHandler", "g", "(Lw8/c;)Lw8/b;", "Lw8/d;", "refreshCallback", "i", "(Lw8/d;)Lw8/b;", "appKey", "secretKey", "h", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "appKeyConstants", "d", "(Ljava/lang/Object;)Lw8/b;", "b", "()Ljava/lang/String;", "", "c", "()Z", "m", "l", "()V", "j", "a", "token", "k", "(Ljava/lang/String;)V", "Lw8/b$a;", "getState", "()Lw8/b$a;", "f", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: VendorChannelInterface.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lw8/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "NotInit", "Success", "Failure", "Cancel", "CompleteSuccess", "CompleteFailure", "Registering", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a NotInit = new a("NotInit", 0);
        public static final a Success = new a("Success", 1);
        public static final a Failure = new a("Failure", 2);
        public static final a Cancel = new a("Cancel", 3);
        public static final a CompleteSuccess = new a("CompleteSuccess", 4);
        public static final a CompleteFailure = new a("CompleteFailure", 5);
        public static final a Registering = new a("Registering", 6);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{NotInit, Success, Failure, Cancel, CompleteSuccess, CompleteFailure, Registering};
        }

        @l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    @l
    String a();

    @l
    String b();

    boolean c();

    @l
    b d(@l Object obj);

    void e(@l w8.a aVar, @l String str);

    boolean f();

    @l
    b g(@l c cVar);

    @l
    a getState();

    @l
    b h(@l String str, @l String str2);

    @l
    b i(@l d dVar);

    void j();

    void k(@l String str);

    void l();

    boolean m();
}