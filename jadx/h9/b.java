package h9;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.components.o;
import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PushStatMmkvManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0014\u0010!\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u000eR$\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010$\"\u0004\b \u0010%R$\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010$\"\u0004\b\u001e\u0010%R$\u0010*\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010$\"\u0004\b\u001c\u0010%R$\u0010,\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010$\"\u0004\b\u001a\u0010%R$\u0010.\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010$\"\u0004\b-\u0010%R$\u00100\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010$\"\u0004\b/\u0010%R$\u00102\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010$\"\u0004\b1\u0010%R$\u00104\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010$\"\u0004\b3\u0010%R$\u00106\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010$\"\u0004\b5\u0010%R$\u00108\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010$\"\u0004\b7\u0010%¨\u00069"}, d2 = {"Lh9/b;", "Lcom/sand/airdroidkid/common/components/o;", "<init>", "()V", "", "c", "Lcom/tencent/mmkv/MMKV;", "n", "Lcom/tencent/mmkv/MMKV;", "d", "()Lcom/tencent/mmkv/MMKV;", "mmkv", "", "o", "Ljava/lang/String;", "KEY_MSG_SEND_TOTAL", "p", "KEY_MSG_SEND_FAILED", "q", "KEY_MSG_RECV_TOTAL", "r", "KEY_MSG_DECODE_FAILED", "s", "KEY_TEXT_MSG_SEND_TOTAL", "t", "KEY_TEXT_MSG_SEND_FAILED", "u", "KEY_TEXT_MSG_RECV_TOTAL", "v", "KEY_TEXT_MSG_DECODE_FAILED", "w", "KEY_NOTIFY_MSG_SEND_TOTAL", "x", "KEY_NOTIFY_MSG_SEND_FAILED", "", "value", "()J", "(J)V", "msgSendTotal", "m", "msgSendFailed", "l", "msgRecvTotal", "k", "msgDecodeFailed", "D", "textMsgSendTotal", "C", "textMsgSendFailed", "B", "textMsgRecvTotal", "A", "textMsgDecodeFailed", "z", "notifyMsgSendTotal", "y", "notifyMsgSendFailed", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class b extends o {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private static final String f98370p = "msg_send_failed";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private static final String f98371q = "msg_recv_total";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @l
    private static final String f98372r = "msg_decode_failed";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @l
    private static final String f98373s = "text_msg_send_total";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    private static final String f98374t = "text_msg_send_failed";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    private static final String f98375u = "text_msg_recv_total";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @l
    private static final String f98376v = "text_msg_decode_failed";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @l
    private static final String f98377w = "notify_msg_send_total";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @l
    private static final String f98378x = "notify_msg_send_failed";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    private static final String f98369o = "msg_send_total";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    public static final b f98367m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    private static final MMKV f98368n = MMKV.A0("pushstat", 2);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f98379y = 8;

    private b() {
    }

    public final void A(long j10) {
        j("text_msg_decode_failed", Long.valueOf(j10));
    }

    public final void B(long j10) {
        j("text_msg_recv_total", Long.valueOf(j10));
    }

    public final void C(long j10) {
        j("text_msg_send_failed", Long.valueOf(j10));
    }

    public final void D(long j10) {
        j("text_msg_send_total", Long.valueOf(j10));
    }

    public void c() {
        super.c();
        x(0L);
        w(0L);
        v(0L);
        u(0L);
        D(0L);
        C(0L);
        B(0L);
        A(0L);
        z(0L);
        y(0L);
    }

    @l
    public MMKV d() {
        return f98368n;
    }

    public final long k() {
        return f98368n.v("msg_decode_failed", 0L);
    }

    public final long l() {
        return f98368n.v("msg_recv_total", 0L);
    }

    public final long m() {
        return f98368n.v("msg_send_failed", 0L);
    }

    public final long n() {
        return f98368n.v("msg_send_total", 0L);
    }

    public final long o() {
        return f98368n.v("notify_msg_send_failed", 0L);
    }

    public final long p() {
        return f98368n.v("notify_msg_send_total", 0L);
    }

    public final long q() {
        return f98368n.v("text_msg_decode_failed", 0L);
    }

    public final long r() {
        return f98368n.v("text_msg_recv_total", 0L);
    }

    public final long s() {
        return f98368n.v("text_msg_send_failed", 0L);
    }

    public final long t() {
        return f98368n.v("text_msg_send_total", 0L);
    }

    public final void u(long j10) {
        j("msg_decode_failed", Long.valueOf(j10));
    }

    public final void v(long j10) {
        j("msg_recv_total", Long.valueOf(j10));
    }

    public final void w(long j10) {
        j("msg_send_failed", Long.valueOf(j10));
    }

    public final void x(long j10) {
        j("msg_send_total", Long.valueOf(j10));
    }

    public final void y(long j10) {
        j("notify_msg_send_failed", Long.valueOf(j10));
    }

    public final void z(long j10) {
        j("notify_msg_send_total", Long.valueOf(j10));
    }
}