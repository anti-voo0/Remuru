package p9;

import androidx.compose.runtime.internal.y0;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WakePushMsg.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0017\u0018\u00002\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\u000bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\u000bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\u000bR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\b\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\u000b¨\u0006#"}, d2 = {"Lp9/x;", "Lcom/sand/common/Jsonable;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "ptype", "Ljava/lang/String;", "getPtype", "setPtype", "(Ljava/lang/String;)V", "Lp9/x$a;", "body", "Lp9/x$a;", "getBody", "()Lp9/x$a;", "setBody", "(Lp9/x$a;)V", "from", "getFrom", "setFrom", "deviceid", "getDeviceid", "setDeviceid", "ver", "getVer", "setVer", "bid", "getBid", "setBid", "etype", "getEtype", "setEtype", "a", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public class x extends Jsonable {
    public static final int $stable = 8;

    @qd.m
    private String bid;

    @qd.l
    private a body = new a();

    @qd.m
    private String deviceid;

    @qd.m
    private String etype;

    @qd.m
    private String from;

    @qd.m
    private String ptype;

    @qd.m
    private String ver;

    /* JADX INFO: compiled from: WakePushMsg.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lp9/x$a;", "Lcom/sand/common/Jsonable;", "<init>", "()V", "", "enablepush", "I", "getEnablepush", "()I", "setEnablepush", "(I)V", "", "uid", "Ljava/lang/String;", "getUid", "()Ljava/lang/String;", "setUid", "(Ljava/lang/String;)V", "deviceid", "getDeviceid", "setDeviceid", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a extends Jsonable {
        public static final int $stable = 8;

        @qd.m
        private String deviceid;
        private int enablepush;

        @qd.m
        private String uid;

        @qd.m
        public final String getDeviceid() {
            return this.deviceid;
        }

        public final int getEnablepush() {
            return this.enablepush;
        }

        @qd.m
        public final String getUid() {
            return this.uid;
        }

        public final void setDeviceid(@qd.m String str) {
            this.deviceid = str;
        }

        public final void setEnablepush(int i10) {
            this.enablepush = i10;
        }

        public final void setUid(@qd.m String str) {
            this.uid = str;
        }
    }

    @qd.m
    public final String getBid() {
        return this.bid;
    }

    @qd.l
    public final a getBody() {
        return this.body;
    }

    @qd.m
    public final String getDeviceid() {
        return this.deviceid;
    }

    @qd.m
    public final String getEtype() {
        return this.etype;
    }

    @qd.m
    public final String getFrom() {
        return this.from;
    }

    @qd.m
    public final String getPtype() {
        return this.ptype;
    }

    @qd.m
    public final String getVer() {
        return this.ver;
    }

    public final void setBid(@qd.m String str) {
        this.bid = str;
    }

    public final void setBody(@qd.l a aVar) {
        Intrinsics.p(aVar, "<set-?>");
        this.body = aVar;
    }

    public final void setDeviceid(@qd.m String str) {
        this.deviceid = str;
    }

    public final void setEtype(@qd.m String str) {
        this.etype = str;
    }

    public final void setFrom(@qd.m String str) {
        this.from = str;
    }

    public final void setPtype(@qd.m String str) {
        this.ptype = str;
    }

    public final void setVer(@qd.m String str) {
        this.ver = str;
    }

    @qd.l
    public String toString() {
        String json = Jsoner.getInstance().toJson(this);
        Intrinsics.o(json, "toJson(...)");
        return json;
    }
}