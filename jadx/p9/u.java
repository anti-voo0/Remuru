package p9;

/* JADX INFO: compiled from: SmsSendResultEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class u extends a {
    public static final int RESULT_FAIL = 0;
    public static final int RESULT_OK = 1;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public long f118135id;
    public String phone;
    public int result = 0;
    public long threadId;

    @Override // p9.a
    public String name() {
        return "sms_sendresult";
    }
}