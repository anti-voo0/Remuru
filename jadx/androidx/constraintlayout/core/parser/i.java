package androidx.constraintlayout.core.parser;

/* JADX INFO: compiled from: CLParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f39562d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f39563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39564b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39565c;

    /* JADX INFO: compiled from: CLParser.java */
    enum a {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public i(String str) {
        this.f39563a = str;
    }

    private e a(e eVar, int i10, a aVar, boolean z10, char[] cArr) {
        e hVar;
        if (f39562d) {
            System.out.println("CREATE " + aVar + " at " + cArr[i10]);
        }
        switch (aVar.ordinal()) {
            case 1:
                hVar = new h(cArr);
                i10++;
                break;
            case 2:
                hVar = new androidx.constraintlayout.core.parser.a(cArr);
                i10++;
                break;
            case 3:
                hVar = new g(cArr);
                break;
            case 4:
                hVar = new j(cArr);
                break;
            case 5:
                hVar = f.S(cArr);
                break;
            case 6:
                hVar = new k(cArr);
                break;
            default:
                hVar = null;
                break;
        }
        if (hVar == null) {
            return null;
        }
        hVar.G(this.f39565c);
        if (z10) {
            hVar.J(i10);
        }
        if (eVar instanceof c) {
            hVar.B((c) eVar);
        }
        return hVar;
    }

    private e b(int i10, char c10, e eVar, char[] cArr) throws CLParsingException {
        if (c10 != '\t' && c10 != '\n' && c10 != '\r' && c10 != ' ') {
            if (c10 == '\"' || c10 == '\'') {
                return eVar instanceof h ? a(eVar, i10, a.KEY, true, cArr) : a(eVar, i10, a.STRING, true, cArr);
            }
            if (c10 == '[') {
                return a(eVar, i10, a.ARRAY, true, cArr);
            }
            if (c10 != ']') {
                if (c10 == '{') {
                    return a(eVar, i10, a.OBJECT, true, cArr);
                }
                if (c10 != '}') {
                    switch (c10) {
                        case '+':
                        case '-':
                        case '.':
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            return a(eVar, i10, a.NUMBER, true, cArr);
                        case ',':
                        case ':':
                            break;
                        case '/':
                            int i11 = i10 + 1;
                            if (i11 >= cArr.length || cArr[i11] != '/') {
                                return eVar;
                            }
                            this.f39564b = true;
                            return eVar;
                        default:
                            if (!(eVar instanceof c) || (eVar instanceof h)) {
                                return a(eVar, i10, a.KEY, true, cArr);
                            }
                            e eVarA = a(eVar, i10, a.TOKEN, true, cArr);
                            k kVar = (k) eVarA;
                            if (kVar.X(c10, i10)) {
                                return eVarA;
                            }
                            throw new CLParsingException("incorrect token <" + c10 + "> at line " + this.f39565c, kVar);
                    }
                }
            }
            eVar.E(i10 - 1);
            e eVarF = eVar.f();
            eVarF.E(i10);
            return eVarF;
        }
        return eVar;
    }

    public static h d(String str) throws CLParsingException {
        return new i(str).c();
    }

    public h c() throws CLParsingException {
        int i10;
        char[] charArray = this.f39563a.toCharArray();
        int length = charArray.length;
        int i11 = 1;
        this.f39565c = 1;
        boolean z10 = false;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i12 = -1;
                break;
            }
            char c10 = charArray[i12];
            if (c10 == '{') {
                break;
            }
            if (c10 == '\n') {
                this.f39565c++;
            }
            i12++;
        }
        if (i12 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        h hVar = new h(charArray);
        hVar.G(this.f39565c);
        hVar.f39554b = i12;
        int i13 = i12 + 1;
        e eVarF = hVar;
        while (i13 < length) {
            char c11 = charArray[i13];
            if (c11 == '\n') {
                this.f39565c += i11;
            }
            if (this.f39564b) {
                if (c11 == '\n') {
                    this.f39564b = z10;
                } else {
                    i10 = i11;
                    i13++;
                    i11 = i10;
                    z10 = false;
                }
            }
            if (eVarF == null) {
                break;
            }
            if (eVarF.t()) {
                eVarF = b(i13, c11, eVarF, charArray);
            } else if (eVarF instanceof h) {
                if (c11 == '}') {
                    eVarF.E(i13 - 1);
                } else {
                    eVarF = b(i13, c11, eVarF, charArray);
                }
            } else if (!(eVarF instanceof androidx.constraintlayout.core.parser.a)) {
                boolean z11 = eVarF instanceof j;
                if (z11) {
                    long j10 = eVarF.f39554b;
                    if (charArray[(int) j10] == c11) {
                        eVarF.J(j10 + 1);
                        eVarF.E(i13 - 1);
                    }
                } else {
                    if (eVarF instanceof k) {
                        k kVar = (k) eVarF;
                        i10 = i11;
                        if (!kVar.X(c11, i13)) {
                            throw new CLParsingException("parsing incorrect token " + kVar.e() + " at line " + this.f39565c, kVar);
                        }
                    } else {
                        i10 = i11;
                    }
                    if ((eVarF instanceof f) || z11) {
                        long j11 = eVarF.f39554b;
                        char c12 = charArray[(int) j11];
                        if ((c12 == '\'' || c12 == '\"') && c12 == c11) {
                            eVarF.J(j11 + 1);
                            eVarF.E(i13 - 1);
                        }
                    }
                    if (!eVarF.t() && (c11 == '}' || c11 == ']' || c11 == ',' || c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\n' || c11 == ':')) {
                        long j12 = i13 - 1;
                        eVarF.E(j12);
                        if (c11 == '}' || c11 == ']') {
                            eVarF = eVarF.f();
                            eVarF.E(j12);
                            if (eVarF instanceof f) {
                                eVarF = eVarF.f();
                                eVarF.E(j12);
                            }
                        }
                    }
                    if (!eVarF.t() && (!(eVarF instanceof f) || ((f) eVarF).f39550h.size() > 0)) {
                        eVarF = eVarF.f();
                    }
                    i13++;
                    i11 = i10;
                    z10 = false;
                }
            } else if (c11 == ']') {
                eVarF.E(i13 - 1);
            } else {
                eVarF = b(i13, c11, eVarF, charArray);
            }
            i10 = i11;
            if (!eVarF.t()) {
            }
            i13++;
            i11 = i10;
            z10 = false;
        }
        while (eVarF != null && !eVarF.t()) {
            if (eVarF instanceof j) {
                eVarF.J(((int) eVarF.f39554b) + 1);
            }
            eVarF.E(length - 1);
            eVarF = eVarF.f();
        }
        if (f39562d) {
            System.out.println("Root: " + hVar.O());
        }
        return hVar;
    }
}