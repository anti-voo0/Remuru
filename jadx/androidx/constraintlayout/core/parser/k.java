package androidx.constraintlayout.core.parser;

/* JADX INFO: compiled from: CLToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f39566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f39567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    char[] f39568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    char[] f39569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    char[] f39570l;

    /* JADX INFO: compiled from: CLToken.java */
    enum a {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public k(char[] cArr) {
        super(cArr);
        this.f39566h = 0;
        this.f39567i = a.UNKNOWN;
        this.f39568j = "true".toCharArray();
        this.f39569k = "false".toCharArray();
        this.f39570l = "null".toCharArray();
    }

    public static e Q(char[] cArr) {
        return new k(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        sb2.append(e());
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String O() {
        if (!i.f39562d) {
            return e();
        }
        return "<" + e() + ">";
    }

    public boolean S() throws CLParsingException {
        a aVar = this.f39567i;
        if (aVar == a.TRUE) {
            return true;
        }
        if (aVar == a.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + e() + ">", this);
    }

    public a T() {
        return this.f39567i;
    }

    public boolean U() throws CLParsingException {
        if (this.f39567i == a.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + e() + ">", this);
    }

    public boolean X(char c10, long j10) {
        int iOrdinal = this.f39567i.ordinal();
        if (iOrdinal == 0) {
            char[] cArr = this.f39568j;
            int i10 = this.f39566h;
            if (cArr[i10] == c10) {
                this.f39567i = a.TRUE;
            } else if (this.f39569k[i10] == c10) {
                this.f39567i = a.FALSE;
            } else if (this.f39570l[i10] == c10) {
                this.f39567i = a.NULL;
            }
            z = true;
        } else if (iOrdinal == 1) {
            char[] cArr2 = this.f39568j;
            int i11 = this.f39566h;
            z = cArr2[i11] == c10;
            if (z && i11 + 1 == cArr2.length) {
                E(j10);
            }
        } else if (iOrdinal == 2) {
            char[] cArr3 = this.f39569k;
            int i12 = this.f39566h;
            z = cArr3[i12] == c10;
            if (z && i12 + 1 == cArr3.length) {
                E(j10);
            }
        } else if (iOrdinal == 3) {
            char[] cArr4 = this.f39570l;
            int i13 = this.f39566h;
            z = cArr4[i13] == c10;
            if (z && i13 + 1 == cArr4.length) {
                E(j10);
            }
        }
        this.f39566h++;
        return z;
    }
}