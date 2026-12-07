package j9;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: CheckPushServiceEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010¨\u0006\u0014"}, d2 = {"Lj9/a;", "", "", "result", "", "source", "<init>", "(ILjava/lang/String;)V", "a", "I", "()I", "d", "(I)V", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "resultDescribe", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final C1150a f103996c = new C1150a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f103997d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f103998e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f103999f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f104000g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f104001h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f104002i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f104003j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f104004k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f104005l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f104006m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f104007n = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f104008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private String f104009b;

    /* JADX INFO: renamed from: j9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CheckPushServiceEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lj9/a$a;", "", "<init>", "()V", "", "RESULT_UNKNOWN", "I", "RESULT_NOT_CONNECTABLE", "RESULT_NETWORK_FAILED", "RESULT_HEARTBEAT_SUCCESS", "RESULT_HEARTBEAT_FAILED", "RESULT_DISCONNECTED_TO_RECONNCTING", "RESULT_CONNECTING", "RESULT_TOO_LONG_CONNECTING_RECONNET", "RESULT_DISCONNECTIONG", "RESULT_USER_CLOSED", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C1150a {
        private C1150a() {
        }

        public C1150a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(int i10, @l String source) {
        Intrinsics.p(source, "source");
        this.f104008a = i10;
        this.f104009b = source;
    }

    public final int a() {
        return this.f104008a;
    }

    @l
    public final String b() {
        switch (this.f104008a) {
            case 1:
                return "not connectable";
            case 2:
                return "network failed";
            case 3:
                return "ping ok";
            case 4:
                return "ping fail";
            case 5:
                return "reconnecting";
            case 6:
                return "connecting";
            case 7:
                return "connecting_toolong_try_reconnect";
            case 8:
                return "disconnectiong";
            case 9:
                return "user closed";
            default:
                return "unknow";
        }
    }

    @l
    public final String c() {
        return this.f104009b;
    }

    public final void d(int i10) {
        this.f104008a = i10;
    }

    public final void e(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f104009b = str;
    }
}