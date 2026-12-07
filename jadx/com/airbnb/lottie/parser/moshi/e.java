package com.airbnb.lottie.parser.moshi;

import androidx.annotation.q0;
import com.airbnb.lottie.parser.moshi.c;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import kotlin.text.Charsets;
import okio.l;
import okio.n;
import okio.o;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends c {
    private static final int A = 7;
    private static final int B = 8;
    private static final int C = 9;
    private static final int D = 10;
    private static final int E = 11;
    private static final int F = 12;
    private static final int G = 13;
    private static final int H = 14;
    private static final int I = 15;
    private static final int L = 16;
    private static final int M = 17;
    private static final int Q = 18;
    private static final int Q1 = 5;
    private static final int X = 0;
    private static final int Y = 1;
    private static final int Z = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f70677n = -922337203685477580L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final o f70678o = o.m("'\\");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o f70679p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f70680p0 = 3;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f70681p1 = 4;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f70682p2 = 6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final o f70683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final o f70684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final o f70685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f70686t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f70687u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f70688v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f70689w = 3;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final int f70690w2 = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f70691x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f70692y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f70693z = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n f70694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f70695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f70696j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f70697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f70698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private String f70699m;

    static {
        o.a aVar = o.f115904d;
        f70679p = aVar.l("\"\\");
        f70683q = aVar.l("{}[]:, \n\t\r\f/\\;#=");
        f70684r = aVar.l("\n\r");
        f70685s = aVar.l("*/");
    }

    e(n nVar) {
        if (nVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f70694h = nVar;
        this.f70695i = nVar.buffer();
        t(6);
    }

    private void A() throws IOException {
        if (this.f70665e) {
            return;
        }
        z("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    private int C() throws IOException {
        int[] iArr = this.f70662b;
        int i10 = this.f70661a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iK = K(true);
            this.f70695i.readByte();
            if (iK != 44) {
                if (iK != 59) {
                    if (iK == 93) {
                        this.f70696j = 4;
                        return 4;
                    }
                    z("Unterminated array");
                    throw null;
                }
                A();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iK2 = K(true);
                    this.f70695i.readByte();
                    if (iK2 != 44) {
                        if (iK2 != 59) {
                            if (iK2 == 125) {
                                this.f70696j = 2;
                                return 2;
                            }
                            z("Unterminated object");
                            throw null;
                        }
                        A();
                    }
                }
                int iK3 = K(true);
                if (iK3 == 34) {
                    this.f70695i.readByte();
                    this.f70696j = 13;
                    return 13;
                }
                if (iK3 == 39) {
                    this.f70695i.readByte();
                    A();
                    this.f70696j = 12;
                    return 12;
                }
                if (iK3 != 125) {
                    A();
                    if (H((char) iK3)) {
                        this.f70696j = 14;
                        return 14;
                    }
                    z("Expected name");
                    throw null;
                }
                if (i11 == 5) {
                    z("Expected name");
                    throw null;
                }
                this.f70695i.readByte();
                this.f70696j = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iK4 = K(true);
                this.f70695i.readByte();
                if (iK4 != 58) {
                    if (iK4 != 61) {
                        z("Expected ':'");
                        throw null;
                    }
                    A();
                    if (this.f70694h.request(1L) && this.f70695i.y(0L) == 62) {
                        this.f70695i.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (K(false) == -1) {
                    this.f70696j = 18;
                    return 18;
                }
                A();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iK5 = K(true);
        if (iK5 == 34) {
            this.f70695i.readByte();
            this.f70696j = 9;
            return 9;
        }
        if (iK5 == 39) {
            A();
            this.f70695i.readByte();
            this.f70696j = 8;
            return 8;
        }
        if (iK5 != 44 && iK5 != 59) {
            if (iK5 == 91) {
                this.f70695i.readByte();
                this.f70696j = 3;
                return 3;
            }
            if (iK5 != 93) {
                if (iK5 == 123) {
                    this.f70695i.readByte();
                    this.f70696j = 1;
                    return 1;
                }
                int iP = P();
                if (iP != 0) {
                    return iP;
                }
                int iQ = Q();
                if (iQ != 0) {
                    return iQ;
                }
                if (!H(this.f70695i.y(0L))) {
                    z("Expected value");
                    throw null;
                }
                A();
                this.f70696j = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f70695i.readByte();
                this.f70696j = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            z("Unexpected value");
            throw null;
        }
        A();
        this.f70696j = 7;
        return 7;
    }

    private int D(String str, c.a aVar) {
        int length = aVar.f70667a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f70667a[i10])) {
                this.f70696j = 0;
                this.f70663c[this.f70661a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private boolean H(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case w.D1 /* 91 */:
                        case w.F1 /* 93 */:
                            return false;
                        case w.E1 /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        A();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f70695i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f70694h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        A();
        r3 = r6.f70695i.y(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f70695i.readByte();
        r6.f70695i.readByte();
        W();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f70695i.readByte();
        r6.f70695i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (V() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        z("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        A();
        W();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int K(boolean z10) throws IOException {
        byte bY;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f70694h.request(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bY = this.f70695i.y(i10);
                if (bY != 10 && bY != 32 && bY != 13 && bY != 9) {
                    break;
                }
                i10 = i11;
            }
        }
        return bY;
    }

    private String L(o oVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jP0 = this.f70694h.P0(oVar);
            if (jP0 == -1) {
                z("Unterminated string");
                throw null;
            }
            if (this.f70695i.y(jP0) != 92) {
                if (sb2 == null) {
                    l lVar = this.f70695i;
                    lVar.getClass();
                    String strT2 = lVar.t2(jP0, Charsets.f108688b);
                    this.f70695i.readByte();
                    return strT2;
                }
                l lVar2 = this.f70695i;
                lVar2.getClass();
                sb2.append(lVar2.t2(jP0, Charsets.f108688b));
                this.f70695i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            l lVar3 = this.f70695i;
            lVar3.getClass();
            sb2.append(lVar3.t2(jP0, Charsets.f108688b));
            this.f70695i.readByte();
            sb2.append(R());
        }
    }

    private String N() throws IOException {
        long jP0 = this.f70694h.P0(f70683q);
        if (jP0 == -1) {
            return this.f70695i.r2();
        }
        l lVar = this.f70695i;
        lVar.getClass();
        return lVar.t2(jP0, Charsets.f108688b);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int P() throws IOException {
        String str;
        String str2;
        int i10;
        byte bY = this.f70695i.y(0L);
        if (bY == 116 || bY == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bY == 102 || bY == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bY != 110 && bY != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f70694h.request(i12)) {
                return 0;
            }
            byte bY2 = this.f70695i.y(i11);
            if (bY2 != str.charAt(i11) && bY2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f70694h.request(length + 1) && H(this.f70695i.y(length))) {
            return 0;
        }
        this.f70695i.skip(length);
        this.f70696j = i10;
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (H(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        r19.f70697k = r8;
        r19.f70695i.skip(r5);
        r19.f70696j = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        r19.f70698l = r5;
        r19.f70696j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int Q() throws IOException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f70694h.request(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bY = this.f70695i.y(i11);
            i10 = 0;
            if (bY != 43) {
                if (bY == 69 || bY == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bY != 45) {
                    if (bY != 46) {
                        if (bY < 48 || bY > 57) {
                            break;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bY - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bY - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
    }

    private char R() throws IOException {
        int i10;
        if (!this.f70694h.request(1L)) {
            z("Unterminated escape sequence");
            throw null;
        }
        byte b10 = this.f70695i.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return StringUtil.CARRIAGE_RETURN;
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f70665e) {
                return (char) b10;
            }
            z("Invalid escape sequence: \\" + ((char) b10));
            throw null;
        }
        if (!this.f70694h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bY = this.f70695i.y(i11);
            char c11 = (char) (c10 << 4);
            if (bY >= 48 && bY <= 57) {
                i10 = bY - 48;
            } else if (bY >= 97 && bY <= 102) {
                i10 = bY - 87;
            } else {
                if (bY < 65 || bY > 70) {
                    l lVar = this.f70695i;
                    lVar.getClass();
                    z("\\u".concat(lVar.t2(4L, Charsets.f108688b)));
                    throw null;
                }
                i10 = bY - 55;
            }
            c10 = (char) (i10 + c11);
        }
        this.f70695i.skip(4L);
        return c10;
    }

    private void T(o oVar) throws IOException {
        while (true) {
            long jP0 = this.f70694h.P0(oVar);
            if (jP0 == -1) {
                z("Unterminated string");
                throw null;
            }
            if (this.f70695i.y(jP0) != 92) {
                this.f70695i.skip(jP0 + 1);
                return;
            } else {
                this.f70695i.skip(jP0 + 1);
                R();
            }
        }
    }

    private boolean V() throws IOException {
        n nVar = this.f70694h;
        o oVar = f70685s;
        long jJ0 = nVar.J0(oVar);
        boolean z10 = jJ0 != -1;
        l lVar = this.f70695i;
        lVar.skip(z10 ? jJ0 + ((long) oVar.s()) : lVar.size());
        return z10;
    }

    private void W() throws IOException {
        long jP0 = this.f70694h.P0(f70684r);
        l lVar = this.f70695i;
        lVar.skip(jP0 != -1 ? jP0 + 1 : lVar.size());
    }

    private void Z() throws IOException {
        long jP0 = this.f70694h.P0(f70683q);
        l lVar = this.f70695i;
        if (jP0 == -1) {
            jP0 = lVar.size();
        }
        lVar.skip(jP0);
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void b() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 3) {
            t(1);
            this.f70664d[this.f70661a - 1] = 0;
            this.f70696j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + r() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void c() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 1) {
            t(3);
            this.f70696j = 0;
        } else {
            throw new a("Expected BEGIN_OBJECT but was " + r() + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f70696j = 0;
        this.f70662b[0] = 8;
        this.f70661a = 1;
        this.f70695i.c();
        this.f70694h.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void d() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC != 4) {
            throw new a("Expected END_ARRAY but was " + r() + " at path " + getPath());
        }
        int i10 = this.f70661a;
        this.f70661a = i10 - 1;
        int[] iArr = this.f70664d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f70696j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void e() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC != 2) {
            throw new a("Expected END_OBJECT but was " + r() + " at path " + getPath());
        }
        int i10 = this.f70661a;
        int i11 = i10 - 1;
        this.f70661a = i11;
        this.f70663c[i11] = null;
        int[] iArr = this.f70664d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f70696j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public boolean f() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        return (iC == 2 || iC == 4 || iC == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public boolean g() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 5) {
            this.f70696j = 0;
            int[] iArr = this.f70664d;
            int i10 = this.f70661a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iC == 6) {
            this.f70696j = 0;
            int[] iArr2 = this.f70664d;
            int i11 = this.f70661a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + r() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public double h() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 16) {
            this.f70696j = 0;
            int[] iArr = this.f70664d;
            int i10 = this.f70661a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f70697k;
        }
        if (iC == 17) {
            l lVar = this.f70695i;
            long j10 = this.f70698l;
            lVar.getClass();
            this.f70699m = lVar.t2(j10, Charsets.f108688b);
        } else if (iC == 9) {
            this.f70699m = L(f70679p);
        } else if (iC == 8) {
            this.f70699m = L(f70678o);
        } else if (iC == 10) {
            this.f70699m = N();
        } else if (iC != 11) {
            throw new a("Expected a double but was " + r() + " at path " + getPath());
        }
        this.f70696j = 11;
        try {
            double d10 = Double.parseDouble(this.f70699m);
            if (!this.f70665e && (Double.isNaN(d10) || Double.isInfinite(d10))) {
                throw new b("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
            }
            this.f70699m = null;
            this.f70696j = 0;
            int[] iArr2 = this.f70664d;
            int i11 = this.f70661a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return d10;
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f70699m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public int i() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 16) {
            long j10 = this.f70697k;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f70696j = 0;
                int[] iArr = this.f70664d;
                int i11 = this.f70661a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new a("Expected an int but was " + this.f70697k + " at path " + getPath());
        }
        if (iC == 17) {
            l lVar = this.f70695i;
            long j11 = this.f70698l;
            lVar.getClass();
            this.f70699m = lVar.t2(j11, Charsets.f108688b);
        } else if (iC == 9 || iC == 8) {
            String strL = iC == 9 ? L(f70679p) : L(f70678o);
            this.f70699m = strL;
            try {
                int i12 = Integer.parseInt(strL);
                this.f70696j = 0;
                int[] iArr2 = this.f70664d;
                int i13 = this.f70661a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iC != 11) {
            throw new a("Expected an int but was " + r() + " at path " + getPath());
        }
        this.f70696j = 11;
        try {
            double d10 = Double.parseDouble(this.f70699m);
            int i14 = (int) d10;
            if (i14 != d10) {
                throw new a("Expected an int but was " + this.f70699m + " at path " + getPath());
            }
            this.f70699m = null;
            this.f70696j = 0;
            int[] iArr3 = this.f70664d;
            int i15 = this.f70661a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f70699m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public String k() throws IOException {
        String strL;
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 14) {
            strL = N();
        } else if (iC == 13) {
            strL = L(f70679p);
        } else if (iC == 12) {
            strL = L(f70678o);
        } else {
            if (iC != 15) {
                throw new a("Expected a name but was " + r() + " at path " + getPath());
            }
            strL = this.f70699m;
        }
        this.f70696j = 0;
        this.f70663c[this.f70661a - 1] = strL;
        return strL;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public String o() throws IOException {
        String strT2;
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 10) {
            strT2 = N();
        } else if (iC == 9) {
            strT2 = L(f70679p);
        } else if (iC == 8) {
            strT2 = L(f70678o);
        } else if (iC == 11) {
            strT2 = this.f70699m;
            this.f70699m = null;
        } else if (iC == 16) {
            strT2 = Long.toString(this.f70697k);
        } else {
            if (iC != 17) {
                throw new a("Expected a string but was " + r() + " at path " + getPath());
            }
            l lVar = this.f70695i;
            long j10 = this.f70698l;
            lVar.getClass();
            strT2 = lVar.t2(j10, Charsets.f108688b);
        }
        this.f70696j = 0;
        int[] iArr = this.f70664d;
        int i10 = this.f70661a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strT2;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public c.b r() throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        switch (iC) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonReader(" + this.f70694h + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public int u(c.a aVar) throws IOException {
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC < 12 || iC > 15) {
            return -1;
        }
        if (iC == 15) {
            return D(this.f70699m, aVar);
        }
        int iN4 = this.f70694h.N4(aVar.f70668b);
        if (iN4 != -1) {
            this.f70696j = 0;
            this.f70663c[this.f70661a - 1] = aVar.f70667a[iN4];
            return iN4;
        }
        String str = this.f70663c[this.f70661a - 1];
        String strK = k();
        int iD = D(strK, aVar);
        if (iD == -1) {
            this.f70696j = 15;
            this.f70699m = strK;
            this.f70663c[this.f70661a - 1] = str;
        }
        return iD;
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void v() throws IOException {
        if (this.f70666f) {
            throw new a("Cannot skip unexpected " + r() + " at " + getPath());
        }
        int iC = this.f70696j;
        if (iC == 0) {
            iC = C();
        }
        if (iC == 14) {
            Z();
        } else if (iC == 13) {
            T(f70679p);
        } else if (iC == 12) {
            T(f70678o);
        } else if (iC != 15) {
            throw new a("Expected a name but was " + r() + " at path " + getPath());
        }
        this.f70696j = 0;
        this.f70663c[this.f70661a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.c
    public void x() throws IOException {
        if (this.f70666f) {
            throw new a("Cannot skip unexpected " + r() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iC = this.f70696j;
            if (iC == 0) {
                iC = C();
            }
            if (iC == 3) {
                t(1);
            } else if (iC == 1) {
                t(3);
            } else {
                if (iC == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + r() + " at path " + getPath());
                    }
                    this.f70661a--;
                } else if (iC == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + r() + " at path " + getPath());
                    }
                    this.f70661a--;
                } else if (iC == 14 || iC == 10) {
                    Z();
                } else if (iC == 9 || iC == 13) {
                    T(f70679p);
                } else if (iC == 8 || iC == 12) {
                    T(f70678o);
                } else if (iC == 17) {
                    this.f70695i.skip(this.f70698l);
                } else if (iC == 18) {
                    throw new a("Expected a value but was " + r() + " at path " + getPath());
                }
                this.f70696j = 0;
            }
            i10++;
            this.f70696j = 0;
        } while (i10 != 0);
        int[] iArr = this.f70664d;
        int i11 = this.f70661a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f70663c[i11 - 1] = "null";
    }
}