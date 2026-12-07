package a9;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.p0;
import androidx.constraintlayout.core.dsl.p;
import androidx.media3.exoplayer.audio.t0;
import androidx.room.c1;
import androidx.room.w;
import com.sand.airdroidkid.common.im.l2;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: VoipMessage.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "voip_messages")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eBÇ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010\"J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010\"J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\"J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010\"J\u0010\u0010-\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b-\u0010)J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010\"J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001fJ\u0010\u00101\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b1\u0010\"JÐ\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b4\u0010\"J\u0010\u00105\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b5\u0010)J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010:\u001a\u0004\b;\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b<\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010=\u001a\u0004\b>\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b,\u0010=\u001a\u0004\b?\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010=\u001a\u0004\b@\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010=\u001a\u0004\bA\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u0010=\u001a\u0004\b:\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b0\u0010=\u001a\u0004\bB\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u0010C\u001a\u0004\bC\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010=\u001a\u0004\bD\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010=\u001a\u0004\bE\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010=\u001a\u0004\bF\u0010\"R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010C\u001a\u0004\bG\u0010)R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010=\u001a\u0004\bH\u0010\"R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010=\u001a\u0004\bI\u0010\"R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010:\u001a\u0004\bJ\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010=\u001a\u0004\bK\u0010\"¨\u0006L"}, d2 = {"La9/i;", "", "", "id", "messageId", "", "payloadId", "dataWss", "dataRoomId", "dataToken", "senderUserId", "senderDeviceId", "", "senderDeviceType", "senderDataRole", "receiverUserId", "receiverDeviceId", "receiverDeviceType", "receiverDataRole", "status", "duration", "prefersSignalingType", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "Lcom/sand/airdroidkid/common/im/l2;", "L", "()Lcom/sand/airdroidkid/common/im/l2;", "im", "t", "(Lcom/sand/airdroidkid/common/im/l2;)La9/i;", "a", "()J", "j", "k", "()Ljava/lang/String;", "l", "m", "n", "o", "p", "q", "()I", "b", "c", "d", "e", "f", "g", "h", "i", "r", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)La9/i;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "y", "z", "Ljava/lang/String;", "A", "w", "u", "v", "H", "I", "G", "F", "D", "E", "C", "K", "x", "B", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f121r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final String f125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private final String f126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private final String f127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private final String f128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private final String f129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private final String f131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private final String f132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m
    private final String f133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private final String f135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m
    private final String f136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private final String f138q;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: VoipMessage.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"La9/i$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Companion", "a", "WAITING", "NO_ANSWERED", "CANCELLED", "DECLINED", "ANSWERED", "ENDED", "ABNORMAL_ENDED", "PEER_ANSWERING", "NETWORK_ERROR", "NETWORK_ERROR_BY_PEER", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        @l
        public static final C0000a Companion;

        @l
        private final String value;
        public static final a WAITING = new a("WAITING", 0, "Waiting");
        public static final a NO_ANSWERED = new a("NO_ANSWERED", 1, "NoAnswered");
        public static final a CANCELLED = new a("CANCELLED", 2, "Cancelled");
        public static final a DECLINED = new a("DECLINED", 3, "Declined");
        public static final a ANSWERED = new a("ANSWERED", 4, "Answered");
        public static final a ENDED = new a("ENDED", 5, "Ended");
        public static final a ABNORMAL_ENDED = new a("ABNORMAL_ENDED", 6, "AbnormalEnded");
        public static final a PEER_ANSWERING = new a("PEER_ANSWERING", 7, "PeerAnswering");
        public static final a NETWORK_ERROR = new a("NETWORK_ERROR", 8, "NetworkError");
        public static final a NETWORK_ERROR_BY_PEER = new a("NETWORK_ERROR_BY_PEER", 9, "NetworkErrorByPeer");

        /* JADX INFO: renamed from: a9.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VoipMessage.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La9/i$a$a;", "", "<init>", "()V", "", "string", "La9/i$a;", "a", "(Ljava/lang/String;)La9/i$a;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nVoipMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoipMessage.kt\ncom/sand/airdroidkid/common/database/room/entity/message/VoipMessage$Status$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n295#2,2:106\n*S KotlinDebug\n*F\n+ 1 VoipMessage.kt\ncom/sand/airdroidkid/common/database/room/entity/message/VoipMessage$Status$Companion\n*L\n61#1:106,2\n*E\n"})
        public static final class C0000a {
            private C0000a() {
            }

            @l
            public final a a(@l String string) {
                a next;
                Intrinsics.p(string, "string");
                Iterator<a> it = a.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (StringsKt.c2(next.c(), string, true)) {
                        break;
                    }
                }
                a aVar = next;
                return aVar == null ? a.ENDED : aVar;
            }

            public C0000a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
            Companion = new C0000a();
        }

        private a(String str, int i10, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{WAITING, NO_ANSWERED, CANCELLED, DECLINED, ANSWERED, ENDED, ABNORMAL_ENDED, PEER_ANSWERING, NETWORK_ERROR, NETWORK_ERROR_BY_PEER};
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

        @l
        public final String c() {
            return this.value;
        }
    }

    public i() {
        this(0L, 0L, null, null, null, null, null, null, 0, null, null, null, 0, null, null, 0L, null, 131071, null);
    }

    public static /* synthetic */ i s(i iVar, long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, String str8, String str9, int i11, String str10, String str11, long j12, String str12, int i12, Object obj) {
        String str13;
        long j13;
        long j14 = (i12 & 1) != 0 ? iVar.f122a : j10;
        long j15 = (i12 & 2) != 0 ? iVar.f123b : j11;
        String str14 = (i12 & 4) != 0 ? iVar.f124c : str;
        String str15 = (i12 & 8) != 0 ? iVar.f125d : str2;
        String str16 = (i12 & 16) != 0 ? iVar.f126e : str3;
        String str17 = (i12 & 32) != 0 ? iVar.f127f : str4;
        String str18 = (i12 & 64) != 0 ? iVar.f128g : str5;
        String str19 = (i12 & 128) != 0 ? iVar.f129h : str6;
        int i13 = (i12 & 256) != 0 ? iVar.f130i : i10;
        String str20 = (i12 & 512) != 0 ? iVar.f131j : str7;
        String str21 = (i12 & 1024) != 0 ? iVar.f132k : str8;
        String str22 = (i12 & 2048) != 0 ? iVar.f133l : str9;
        long j16 = j14;
        int i14 = (i12 & 4096) != 0 ? iVar.f134m : i11;
        String str23 = (i12 & 8192) != 0 ? iVar.f135n : str10;
        int i15 = i14;
        String str24 = (i12 & 16384) != 0 ? iVar.f136o : str11;
        long j17 = (i12 & 32768) != 0 ? iVar.f137p : j12;
        if ((i12 & 65536) != 0) {
            j13 = j17;
            str13 = iVar.f138q;
        } else {
            str13 = str12;
            j13 = j17;
        }
        return iVar.r(j16, j15, str14, str15, str16, str17, str18, str19, i13, str20, str21, str22, i15, str23, str24, j13, str13);
    }

    @m
    public final String A() {
        return this.f124c;
    }

    @l
    public final String B() {
        return this.f138q;
    }

    @m
    public final String C() {
        return this.f135n;
    }

    @m
    public final String D() {
        return this.f133l;
    }

    public final int E() {
        return this.f134m;
    }

    @m
    public final String F() {
        return this.f132k;
    }

    @m
    public final String G() {
        return this.f131j;
    }

    @m
    public final String H() {
        return this.f129h;
    }

    public final int I() {
        return this.f130i;
    }

    @m
    public final String J() {
        return this.f128g;
    }

    @m
    public final String K() {
        return this.f136o;
    }

    @l
    public final l2 L() {
        String str;
        String str2;
        String str3 = this.f124c;
        String str4 = str3 == null ? "" : str3;
        String str5 = this.f125d;
        String str6 = str5 == null ? "" : str5;
        String str7 = this.f126e;
        String str8 = str7 == null ? "" : str7;
        String str9 = this.f127f;
        String str10 = str9 == null ? "" : str9;
        String str11 = this.f129h;
        String str12 = str11 == null ? "" : str11;
        int i10 = this.f130i;
        String str13 = this.f131j;
        String str14 = str13 == null ? "" : str13;
        String str15 = this.f133l;
        String str16 = str15 == null ? "" : str15;
        int i11 = this.f134m;
        String str17 = this.f135n;
        String str18 = str17 == null ? "" : str17;
        String str19 = this.f136o;
        if (str19 == null) {
            str2 = "";
            str = str2;
        } else {
            str = str19;
            str2 = "";
        }
        long j10 = this.f137p;
        String str20 = this.f138q;
        String str21 = this.f128g;
        if (str21 == null) {
            str21 = str2;
        }
        String str22 = this.f132k;
        return new l2(str4, str6, str8, str10, str21, str12, i10, str14, str22 == null ? str2 : str22, str16, i11, str18, str, j10, str20);
    }

    public final long a() {
        return this.f122a;
    }

    @m
    public final String b() {
        return this.f131j;
    }

    @m
    public final String c() {
        return this.f132k;
    }

    @m
    public final String d() {
        return this.f133l;
    }

    public final int e() {
        return this.f134m;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f122a == iVar.f122a && this.f123b == iVar.f123b && Intrinsics.g(this.f124c, iVar.f124c) && Intrinsics.g(this.f125d, iVar.f125d) && Intrinsics.g(this.f126e, iVar.f126e) && Intrinsics.g(this.f127f, iVar.f127f) && Intrinsics.g(this.f128g, iVar.f128g) && Intrinsics.g(this.f129h, iVar.f129h) && this.f130i == iVar.f130i && Intrinsics.g(this.f131j, iVar.f131j) && Intrinsics.g(this.f132k, iVar.f132k) && Intrinsics.g(this.f133l, iVar.f133l) && this.f134m == iVar.f134m && Intrinsics.g(this.f135n, iVar.f135n) && Intrinsics.g(this.f136o, iVar.f136o) && this.f137p == iVar.f137p && Intrinsics.g(this.f138q, iVar.f138q);
    }

    @m
    public final String f() {
        return this.f135n;
    }

    @m
    public final String g() {
        return this.f136o;
    }

    public final long h() {
        return this.f137p;
    }

    public int hashCode() {
        int iA = h4.a(this.f123b, Long.hashCode(this.f122a) * 31, 31);
        String str = this.f124c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f125d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f126e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f127f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f128g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f129h;
        int iA2 = r1.a(this.f130i, (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.f131j;
        int iHashCode6 = (iA2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f132k;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f133l;
        int iA3 = r1.a(this.f134m, (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31, 31);
        String str10 = this.f135n;
        int iHashCode8 = (iA3 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f136o;
        return this.f138q.hashCode() + h4.a(this.f137p, (iHashCode8 + (str11 != null ? str11.hashCode() : 0)) * 31, 31);
    }

    @l
    public final String i() {
        return this.f138q;
    }

    public final long j() {
        return this.f123b;
    }

    @m
    public final String k() {
        return this.f124c;
    }

    @m
    public final String l() {
        return this.f125d;
    }

    @m
    public final String m() {
        return this.f126e;
    }

    @m
    public final String n() {
        return this.f127f;
    }

    @m
    public final String o() {
        return this.f128g;
    }

    @m
    public final String p() {
        return this.f129h;
    }

    public final int q() {
        return this.f130i;
    }

    @l
    public final i r(long j10, long j11, @m String str, @m String str2, @m String str3, @m String str4, @m String str5, @m String str6, int i10, @m String str7, @m String str8, @m String str9, int i11, @m String str10, @m String str11, long j12, @l String prefersSignalingType) {
        Intrinsics.p(prefersSignalingType, "prefersSignalingType");
        return new i(j10, j11, str, str2, str3, str4, str5, str6, i10, str7, str8, str9, i11, str10, str11, j12, prefersSignalingType);
    }

    @l
    public final i t(@l l2 im) {
        Intrinsics.p(im, "im");
        return new i(0L, 0L, im.v(), im.t(), im.r(), im.s(), im.E(), im.C(), im.D(), im.B(), im.A(), im.y(), im.z(), im.x(), im.F(), im.u(), im.w(), 3, null);
    }

    @l
    public String toString() {
        long j10 = this.f122a;
        long j11 = this.f123b;
        String str = this.f124c;
        String str2 = this.f125d;
        String str3 = this.f126e;
        String str4 = this.f127f;
        String str5 = this.f128g;
        String str6 = this.f129h;
        int i10 = this.f130i;
        String str7 = this.f131j;
        String str8 = this.f132k;
        String str9 = this.f133l;
        int i11 = this.f134m;
        String str10 = this.f135n;
        String str11 = this.f136o;
        long j12 = this.f137p;
        String str12 = this.f138q;
        StringBuilder sbA = p0.a("VoipMessage(id=", j10, ", messageId=");
        androidx.constraintlayout.core.parser.d.a(sbA, j11, ", payloadId=", str);
        p.a(sbA, ", dataWss=", str2, ", dataRoomId=", str3);
        p.a(sbA, ", dataToken=", str4, ", senderUserId=", str5);
        sbA.append(", senderDeviceId=");
        sbA.append(str6);
        sbA.append(", senderDeviceType=");
        sbA.append(i10);
        p.a(sbA, ", senderDataRole=", str7, ", receiverUserId=", str8);
        sbA.append(", receiverDeviceId=");
        sbA.append(str9);
        sbA.append(", receiverDeviceType=");
        sbA.append(i11);
        p.a(sbA, ", receiverDataRole=", str10, ", status=", str11);
        t0.a(sbA, ", duration=", j12, ", prefersSignalingType=");
        return android.support.v4.media.c.a(sbA, str12, ")");
    }

    @m
    public final String u() {
        return this.f126e;
    }

    @m
    public final String v() {
        return this.f127f;
    }

    @m
    public final String w() {
        return this.f125d;
    }

    public final long x() {
        return this.f137p;
    }

    public final long y() {
        return this.f122a;
    }

    public final long z() {
        return this.f123b;
    }

    public i(long j10, long j11, @m String str, @m String str2, @m String str3, @m String str4, @m String str5, @m String str6, int i10, @m String str7, @m String str8, @m String str9, int i11, @m String str10, @m String str11, long j12, @l String prefersSignalingType) {
        Intrinsics.p(prefersSignalingType, "prefersSignalingType");
        this.f122a = j10;
        this.f123b = j11;
        this.f124c = str;
        this.f125d = str2;
        this.f126e = str3;
        this.f127f = str4;
        this.f128g = str5;
        this.f129h = str6;
        this.f130i = i10;
        this.f131j = str7;
        this.f132k = str8;
        this.f133l = str9;
        this.f134m = i11;
        this.f135n = str10;
        this.f136o = str11;
        this.f137p = j12;
        this.f138q = prefersSignalingType;
    }

    public /* synthetic */ i(long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, String str8, String str9, int i11, String str10, String str11, long j12, String str12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0L : j10, (i12 & 2) != 0 ? 0L : j11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : str5, (i12 & 128) != 0 ? null : str6, (i12 & 256) != 0 ? 0 : i10, (i12 & 512) != 0 ? null : str7, (i12 & 1024) != 0 ? null : str8, (i12 & 2048) != 0 ? null : str9, (i12 & 4096) != 0 ? 0 : i11, (i12 & 8192) != 0 ? null : str10, (i12 & 16384) != 0 ? null : str11, (i12 & 32768) != 0 ? 0L : j12, (i12 & 65536) != 0 ? "mqtt" : str12);
    }
}