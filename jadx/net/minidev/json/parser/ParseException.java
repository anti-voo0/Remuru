package net.minidev.json.parser;

/* JADX INFO: loaded from: classes7.dex */
public class ParseException extends Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f112380d = 8879024178584091857L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f112381e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f112382f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f112383g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f112384h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f112385i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f112386j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f112387k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f112388l = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f112389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f112390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f112391c;

    public ParseException(int i10, int i11, Object obj) {
        super(d(i10, i11, obj));
        this.f112391c = i10;
        this.f112389a = i11;
        this.f112390b = obj;
    }

    private static String d(int i10, int i11, Object obj) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 0) {
            sb2.append("Unexpected character (");
            sb2.append(obj);
            sb2.append(") at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 1) {
            sb2.append("Unexpected token ");
            sb2.append(obj);
            sb2.append(" at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 2) {
            sb2.append("Unexpected exception ");
            sb2.append(obj);
            sb2.append(" occur at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 3) {
            sb2.append("Unexpected End Of File position ");
            sb2.append(i10);
            sb2.append(": ");
            sb2.append(obj);
        } else if (i11 == 4) {
            sb2.append("Unexpected unicode escape sequence ");
            sb2.append(obj);
            sb2.append(" at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 5) {
            sb2.append("Unexpected duplicate key:");
            sb2.append(obj);
            sb2.append(" at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 6) {
            sb2.append("Unexpected leading 0 in digit for token:");
            sb2.append(obj);
            sb2.append(" at position ");
            sb2.append(i10);
            sb2.append(".");
        } else if (i11 == 7) {
            sb2.append("Malicious payload, having non natural depths, parsing stoped on ");
            sb2.append(obj);
            sb2.append(" at position ");
            sb2.append(i10);
            sb2.append(".");
        } else {
            sb2.append("Unkown error at position ");
            sb2.append(i10);
            sb2.append(".");
        }
        return sb2.toString();
    }

    public int a() {
        return this.f112389a;
    }

    public int b() {
        return this.f112391c;
    }

    public Object c() {
        return this.f112390b;
    }

    public ParseException(int i10, Throwable th) {
        super(d(i10, 2, th), th);
        this.f112391c = i10;
        this.f112389a = 2;
        this.f112390b = th;
    }
}