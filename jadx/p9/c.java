package p9;

/* JADX INFO: compiled from: CallStateEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends a {
    public static final int TYPE_CALL_ANSWER = 1;
    public static final int TYPE_CALL_CANCEL = 2;
    public static final int TYPE_CALL_MISS = 3;
    public static final int TYPE_CALL_RINGING = 0;
    public String content;
    public int missedCount;
    public String name;
    public String number;
    public int type;

    @Override // p9.a
    public String name() {
        return "call_state";
    }
}