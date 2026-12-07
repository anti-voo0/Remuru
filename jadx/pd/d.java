package pd;

/* JADX INFO: compiled from: HandshakeImpl1Client.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends g implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f118156c = "*";

    @Override // pd.b
    public void c(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.f118156c = str;
    }

    @Override // pd.a
    public String d() {
        return this.f118156c;
    }
}