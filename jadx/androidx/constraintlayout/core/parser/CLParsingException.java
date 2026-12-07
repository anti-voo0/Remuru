package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes2.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39549c;

    public CLParsingException(String str, e eVar) {
        super(str);
        this.f39547a = str;
        if (eVar != null) {
            this.f39549c = eVar.q();
            this.f39548b = eVar.n();
        } else {
            this.f39549c = "unknown";
            this.f39548b = 0;
        }
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f39547a);
        sb2.append(" (");
        sb2.append(this.f39549c);
        sb2.append(" at line ");
        return android.support.v4.media.b.a(sb2, this.f39548b, ")");
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}