package com.google.common.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@r
@com.google.common.annotations.b(emulated = true)
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BaseEncoding f84145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BaseEncoding f84146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BaseEncoding f84147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BaseEncoding f84148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BaseEncoding f84149e;

    public static final class DecodingException extends IOException {
        DecodingException(String message) {
            super(message);
        }
    }

    class a extends com.google.common.io.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.io.j f84150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseEncoding f84151b;

        a(final BaseEncoding this$0, final com.google.common.io.j val$encodedSink) {
            this.f84150a = val$encodedSink;
            this.f84151b = this$0;
        }

        @Override // com.google.common.io.e
        public OutputStream c() throws IOException {
            return this.f84151b.p(this.f84150a.b());
        }
    }

    class b extends com.google.common.io.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f84152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseEncoding f84153b;

        b(final BaseEncoding this$0, final k val$encodedSource) {
            this.f84152a = val$encodedSource;
            this.f84153b = this$0;
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return this.f84153b.k(this.f84152a.m());
        }
    }

    class e extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Appendable f84160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Writer f84161b;

        e(final Appendable val$separatingAppendable, final Writer val$delegate) {
            this.f84160a = val$separatingAppendable;
            this.f84161b = val$delegate;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f84161b.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f84161b.flush();
        }

        @Override // java.io.Writer
        public void write(int c10) throws IOException {
            this.f84160a.append((char) c10);
        }

        @Override // java.io.Writer
        public void write(char[] chars, int off, int len) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f84163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f84165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f84166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f84167f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f84168g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean[] f84169h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f84170i;

        f(String name, char[] chars) {
            this(name, chars, c(chars), false);
        }

        private static byte[] c(char[] chars) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < chars.length; i10++) {
                char c10 = chars[i10];
                boolean z10 = true;
                com.google.common.base.j0.f(c10 < 128, "Non-ASCII character: %s", c10);
                if (bArr[c10] != -1) {
                    z10 = false;
                }
                com.google.common.base.j0.f(z10, "Duplicate character: %s", c10);
                bArr[c10] = (byte) i10;
            }
            return bArr;
        }

        private boolean f() {
            for (char c10 : this.f84163b) {
                if (com.google.common.base.c.c(c10)) {
                    return true;
                }
            }
            return false;
        }

        private boolean g() {
            for (char c10 : this.f84163b) {
                if (com.google.common.base.c.d(c10)) {
                    return true;
                }
            }
            return false;
        }

        boolean b(char ch) {
            return ch <= 127 && this.f84168g[ch] != -1;
        }

        int d(char ch) throws DecodingException {
            if (ch > 127) {
                throw new DecodingException(androidx.camera.core.processing.util.d.a(ch, new StringBuilder("Unrecognized character: 0x")));
            }
            byte b10 = this.f84168g[ch];
            if (b10 != -1) {
                return b10;
            }
            if (ch <= ' ' || ch == 127) {
                throw new DecodingException(androidx.camera.core.processing.util.d.a(ch, new StringBuilder("Unrecognized character: 0x")));
            }
            throw new DecodingException(androidx.compose.runtime.tooling.f0.a("Unrecognized character: ", ch));
        }

        char e(int bits) {
            return this.f84163b[bits];
        }

        public boolean equals(@tb.a Object other) {
            if (other instanceof f) {
                f fVar = (f) other;
                if (this.f84170i == fVar.f84170i && Arrays.equals(this.f84163b, fVar.f84163b)) {
                    return true;
                }
            }
            return false;
        }

        f h() {
            if (this.f84170i) {
                return this;
            }
            byte[] bArr = this.f84168g;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i10 = 65;
            while (true) {
                if (i10 > 90) {
                    return new f(android.support.v4.media.c.a(new StringBuilder(), this.f84162a, ".ignoreCase()"), this.f84163b, bArrCopyOf, true);
                }
                int i11 = i10 | 32;
                byte[] bArr2 = this.f84168g;
                byte b10 = bArr2[i10];
                byte b11 = bArr2[i11];
                if (b10 == -1) {
                    bArrCopyOf[i10] = b11;
                } else {
                    com.google.common.base.j0.j0(b11 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i10, (char) i11);
                    bArrCopyOf[i11] = b10;
                }
                i10++;
            }
        }

        public int hashCode() {
            return Arrays.hashCode(this.f84163b) + (this.f84170i ? 1231 : 1237);
        }

        boolean i(int index) {
            return this.f84169h[index % this.f84166e];
        }

        f j() {
            if (!g()) {
                return this;
            }
            com.google.common.base.j0.h0(!f(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f84163b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f84163b;
                if (i10 >= cArr2.length) {
                    break;
                }
                cArr[i10] = com.google.common.base.c.e(cArr2[i10]);
                i10++;
            }
            f fVar = new f(android.support.v4.media.c.a(new StringBuilder(), this.f84162a, ".lowerCase()"), cArr);
            return this.f84170i ? fVar.h() : fVar;
        }

        public boolean k(char c10) {
            byte[] bArr = this.f84168g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        f l() {
            if (!f()) {
                return this;
            }
            com.google.common.base.j0.h0(!g(), "Cannot call upperCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f84163b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f84163b;
                if (i10 >= cArr2.length) {
                    break;
                }
                cArr[i10] = com.google.common.base.c.h(cArr2[i10]);
                i10++;
            }
            f fVar = new f(android.support.v4.media.c.a(new StringBuilder(), this.f84162a, ".upperCase()"), cArr);
            return this.f84170i ? fVar.h() : fVar;
        }

        public String toString() {
            return this.f84162a;
        }

        private f(String name, char[] chars, byte[] decodabet, boolean ignoreCase) {
            name.getClass();
            this.f84162a = name;
            chars.getClass();
            this.f84163b = chars;
            try {
                int iP = com.google.common.math.f.p(chars.length, RoundingMode.UNNECESSARY);
                this.f84165d = iP;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iP);
                int i10 = 1 << (3 - iNumberOfTrailingZeros);
                this.f84166e = i10;
                this.f84167f = iP >> iNumberOfTrailingZeros;
                this.f84164c = chars.length - 1;
                this.f84168g = decodabet;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < this.f84167f; i11++) {
                    zArr[com.google.common.math.f.g(i11 * 8, this.f84165d, RoundingMode.CEILING)] = true;
                }
                this.f84169h = zArr;
                this.f84170i = ignoreCase;
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException("Illegal alphabet length " + chars.length, e10);
            }
        }
    }

    private static final class g extends j {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final char[] f84171k;

        g(String name, String alphabetChars) {
            this(new f(name, alphabetChars.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.j
        BaseEncoding E(f alphabet, @tb.a Character paddingChar) {
            return new g(alphabet);
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        int i(byte[] target, CharSequence chars) throws DecodingException {
            target.getClass();
            if (chars.length() % 2 == 1) {
                throw new DecodingException("Invalid input length " + chars.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < chars.length()) {
                target[i11] = (byte) ((this.f84175f.d(chars.charAt(i10)) << 4) | this.f84175f.d(chars.charAt(i10 + 1)));
                i10 += 2;
                i11++;
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        void n(Appendable target, byte[] bytes, int off, int len) throws IOException {
            target.getClass();
            com.google.common.base.j0.f0(off, off + len, bytes.length);
            for (int i10 = 0; i10 < len; i10++) {
                int i11 = bytes[off + i10] & 255;
                target.append(this.f84171k[i11]);
                target.append(this.f84171k[i11 | 256]);
            }
        }

        private g(f alphabet) {
            super(alphabet, null);
            this.f84171k = new char[512];
            com.google.common.base.j0.d(alphabet.f84163b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f84171k[i10] = alphabet.e(i10 >>> 4);
                this.f84171k[i10 | 256] = alphabet.e(i10 & 15);
            }
        }
    }

    private static final class h extends j {
        h(String name, String alphabetChars, @tb.a Character paddingChar) {
            this(new f(name, alphabetChars.toCharArray()), paddingChar);
        }

        @Override // com.google.common.io.BaseEncoding.j
        BaseEncoding E(f alphabet, @tb.a Character paddingChar) {
            return new h(alphabet, paddingChar);
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        int i(byte[] target, CharSequence chars) throws DecodingException {
            target.getClass();
            CharSequence charSequenceZ = z(chars);
            if (!this.f84175f.i(charSequenceZ.length())) {
                throw new DecodingException("Invalid input length " + charSequenceZ.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceZ.length()) {
                int i12 = i10 + 2;
                int iD = (this.f84175f.d(charSequenceZ.charAt(i10)) << 18) | (this.f84175f.d(charSequenceZ.charAt(i10 + 1)) << 12);
                int i13 = i11 + 1;
                target[i11] = (byte) (iD >>> 16);
                if (i12 < charSequenceZ.length()) {
                    int i14 = i10 + 3;
                    int iD2 = iD | (this.f84175f.d(charSequenceZ.charAt(i12)) << 6);
                    int i15 = i11 + 2;
                    target[i13] = (byte) ((iD2 >>> 8) & 255);
                    if (i14 < charSequenceZ.length()) {
                        i10 += 4;
                        i11 += 3;
                        target[i15] = (byte) ((iD2 | this.f84175f.d(charSequenceZ.charAt(i14))) & 255);
                    } else {
                        i11 = i15;
                        i10 = i14;
                    }
                } else {
                    i11 = i13;
                    i10 = i12;
                }
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        void n(Appendable target, byte[] bytes, int off, int len) throws IOException {
            target.getClass();
            int i10 = off + len;
            com.google.common.base.j0.f0(off, i10, bytes.length);
            while (len >= 3) {
                int i11 = off + 2;
                int i12 = ((bytes[off + 1] & 255) << 8) | ((bytes[off] & 255) << 16);
                off += 3;
                int i13 = i12 | (bytes[i11] & 255);
                target.append(this.f84175f.e(i13 >>> 18));
                target.append(this.f84175f.e((i13 >>> 12) & 63));
                target.append(this.f84175f.e((i13 >>> 6) & 63));
                target.append(this.f84175f.e(i13 & 63));
                len -= 3;
            }
            if (off < i10) {
                D(target, bytes, off, i10 - off);
            }
        }

        private h(f alphabet, @tb.a Character paddingChar) {
            super(alphabet, paddingChar);
            com.google.common.base.j0.d(alphabet.f84163b.length == 64);
        }
    }

    static final class i extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final BaseEncoding f84172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f84173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f84174h;

        i(BaseEncoding delegate, String separator, int afterEveryChars) {
            delegate.getClass();
            this.f84172f = delegate;
            separator.getClass();
            this.f84173g = separator;
            this.f84174h = afterEveryChars;
            com.google.common.base.j0.k(afterEveryChars > 0, "Cannot add a separator after every %s chars", afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding A() {
            return this.f84172f.A().C(this.f84173g, this.f84174h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding B(char padChar) {
            return this.f84172f.B(padChar).C(this.f84173g, this.f84174h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding C(String separator, int afterEveryChars) {
            throw new UnsupportedOperationException("Already have a separator");
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean f(CharSequence chars) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < chars.length(); i10++) {
                char cCharAt = chars.charAt(i10);
                if (this.f84173g.indexOf(cCharAt) < 0) {
                    sb2.append(cCharAt);
                }
            }
            return this.f84172f.f(sb2);
        }

        @Override // com.google.common.io.BaseEncoding
        int i(byte[] target, CharSequence chars) throws DecodingException {
            StringBuilder sb2 = new StringBuilder(chars.length());
            for (int i10 = 0; i10 < chars.length(); i10++) {
                char cCharAt = chars.charAt(i10);
                if (this.f84173g.indexOf(cCharAt) < 0) {
                    sb2.append(cCharAt);
                }
            }
            return this.f84172f.i(target, sb2);
        }

        @Override // com.google.common.io.BaseEncoding
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        public InputStream k(Reader reader) {
            return this.f84172f.k(BaseEncoding.s(reader, this.f84173g));
        }

        @Override // com.google.common.io.BaseEncoding
        void n(Appendable target, byte[] bytes, int off, int len) throws IOException {
            this.f84172f.n(BaseEncoding.x(target, this.f84173g, this.f84174h), bytes, off, len);
        }

        @Override // com.google.common.io.BaseEncoding
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        public OutputStream p(Writer output) {
            return this.f84172f.p(BaseEncoding.y(output, this.f84173g, this.f84174h));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding r() {
            return this.f84172f.r().C(this.f84173g, this.f84174h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding t() {
            return this.f84172f.t().C(this.f84173g, this.f84174h);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f84172f);
            sb2.append(".withSeparator(\"");
            sb2.append(this.f84173g);
            sb2.append("\", ");
            return android.support.v4.media.b.a(sb2, this.f84174h, ")");
        }

        @Override // com.google.common.io.BaseEncoding
        int u(int chars) {
            return this.f84172f.u(chars);
        }

        @Override // com.google.common.io.BaseEncoding
        int v(int bytes) {
            int iV = this.f84172f.v(bytes);
            return (com.google.common.math.f.g(Math.max(0, iV - 1), this.f84174h, RoundingMode.FLOOR) * this.f84173g.length()) + iV;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding w() {
            return this.f84172f.w().C(this.f84173g, this.f84174h);
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence z(CharSequence chars) {
            return this.f84172f.z(chars);
        }
    }

    private static class j extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final f f84175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        final Character f84176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @z5.b
        @tb.a
        private volatile BaseEncoding f84177h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @z5.b
        @tb.a
        private volatile BaseEncoding f84178i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @z5.b
        @tb.a
        private volatile BaseEncoding f84179j;

        class a extends OutputStream implements AutoCloseable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f84180a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f84181b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f84182c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Writer f84183d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ j f84184e;

            a(final j this$0, final Writer val$out) {
                this.f84183d = val$out;
                this.f84184e = this$0;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                int i10 = this.f84181b;
                if (i10 > 0) {
                    int i11 = this.f84180a;
                    f fVar = this.f84184e.f84175f;
                    this.f84183d.write(fVar.e((i11 << (fVar.f84165d - i10)) & fVar.f84164c));
                    this.f84182c++;
                    if (this.f84184e.f84176g != null) {
                        while (true) {
                            int i12 = this.f84182c;
                            j jVar = this.f84184e;
                            if (i12 % jVar.f84175f.f84166e == 0) {
                                break;
                            }
                            this.f84183d.write(jVar.f84176g.charValue());
                            this.f84182c++;
                        }
                    }
                }
                this.f84183d.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.f84183d.flush();
            }

            @Override // java.io.OutputStream
            public void write(int b10) throws IOException {
                this.f84180a = (b10 & 255) | (this.f84180a << 8);
                this.f84181b += 8;
                while (true) {
                    int i10 = this.f84181b;
                    f fVar = this.f84184e.f84175f;
                    int i11 = fVar.f84165d;
                    if (i10 < i11) {
                        return;
                    }
                    this.f84183d.write(fVar.e((this.f84180a >> (i10 - i11)) & fVar.f84164c));
                    this.f84182c++;
                    this.f84181b -= this.f84184e.f84175f.f84165d;
                }
            }
        }

        j(String name, String alphabetChars, @tb.a Character paddingChar) {
            this(new f(name, alphabetChars.toCharArray()), paddingChar);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding A() {
            BaseEncoding baseEncodingE = this.f84177h;
            if (baseEncodingE == null) {
                f fVarL = this.f84175f.l();
                baseEncodingE = fVarL == this.f84175f ? this : E(fVarL, this.f84176g);
                this.f84177h = baseEncodingE;
            }
            return baseEncodingE;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding B(char padChar) {
            Character ch;
            return (8 % this.f84175f.f84165d == 0 || ((ch = this.f84176g) != null && ch.charValue() == padChar)) ? this : E(this.f84175f, Character.valueOf(padChar));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding C(String separator, int afterEveryChars) {
            for (int i10 = 0; i10 < separator.length(); i10++) {
                com.google.common.base.j0.u(!this.f84175f.k(separator.charAt(i10)), "Separator (%s) cannot contain alphabet characters", separator);
            }
            Character ch = this.f84176g;
            if (ch != null) {
                com.google.common.base.j0.u(separator.indexOf(ch.charValue()) < 0, "Separator (%s) cannot contain padding character", separator);
            }
            return new i(this, separator, afterEveryChars);
        }

        void D(Appendable target, byte[] bytes, int off, int len) throws IOException {
            target.getClass();
            com.google.common.base.j0.f0(off, off + len, bytes.length);
            int i10 = 0;
            com.google.common.base.j0.d(len <= this.f84175f.f84167f);
            long j10 = 0;
            for (int i11 = 0; i11 < len; i11++) {
                j10 = (j10 | ((long) (bytes[off + i11] & 255))) << 8;
            }
            int i12 = ((len + 1) * 8) - this.f84175f.f84165d;
            while (i10 < len * 8) {
                f fVar = this.f84175f;
                target.append(fVar.e(((int) (j10 >>> (i12 - i10))) & fVar.f84164c));
                i10 += this.f84175f.f84165d;
            }
            if (this.f84176g != null) {
                while (i10 < this.f84175f.f84167f * 8) {
                    target.append(this.f84176g.charValue());
                    i10 += this.f84175f.f84165d;
                }
            }
        }

        BaseEncoding E(f alphabet, @tb.a Character paddingChar) {
            return new j(alphabet, paddingChar);
        }

        public boolean equals(@tb.a Object other) {
            if (other instanceof j) {
                j jVar = (j) other;
                if (this.f84175f.equals(jVar.f84175f) && Objects.equals(this.f84176g, jVar.f84176g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean f(CharSequence chars) {
            chars.getClass();
            CharSequence charSequenceZ = z(chars);
            if (this.f84175f.i(charSequenceZ.length())) {
                for (int i10 = 0; i10 < charSequenceZ.length(); i10++) {
                    if (this.f84175f.b(charSequenceZ.charAt(i10))) {
                    }
                }
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f84175f.hashCode() ^ Objects.hashCode(this.f84176g);
        }

        @Override // com.google.common.io.BaseEncoding
        int i(byte[] target, CharSequence chars) throws DecodingException {
            f fVar;
            target.getClass();
            CharSequence charSequenceZ = z(chars);
            if (!this.f84175f.i(charSequenceZ.length())) {
                throw new DecodingException("Invalid input length " + charSequenceZ.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceZ.length()) {
                long jD = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    fVar = this.f84175f;
                    if (i12 >= fVar.f84166e) {
                        break;
                    }
                    jD <<= fVar.f84165d;
                    if (i10 + i12 < charSequenceZ.length()) {
                        jD |= (long) this.f84175f.d(charSequenceZ.charAt(i13 + i10));
                        i13++;
                    }
                    i12++;
                }
                int i14 = fVar.f84167f;
                int i15 = (i14 * 8) - (i13 * fVar.f84165d);
                int i16 = (i14 - 1) * 8;
                while (i16 >= i15) {
                    target[i11] = (byte) ((jD >>> i16) & 255);
                    i16 -= 8;
                    i11++;
                }
                i10 += this.f84175f.f84166e;
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        public InputStream k(Reader reader) {
            reader.getClass();
            return new b(this, reader);
        }

        @Override // com.google.common.io.BaseEncoding
        void n(Appendable target, byte[] bytes, int off, int len) throws IOException {
            target.getClass();
            com.google.common.base.j0.f0(off, off + len, bytes.length);
            int i10 = 0;
            while (i10 < len) {
                D(target, bytes, off + i10, Math.min(this.f84175f.f84167f, len - i10));
                i10 += this.f84175f.f84167f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        public OutputStream p(Writer out) {
            out.getClass();
            return new a(this, out);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding r() {
            BaseEncoding baseEncodingE = this.f84179j;
            if (baseEncodingE == null) {
                f fVarH = this.f84175f.h();
                baseEncodingE = fVarH == this.f84175f ? this : E(fVarH, this.f84176g);
                this.f84179j = baseEncodingE;
            }
            return baseEncodingE;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding t() {
            BaseEncoding baseEncodingE = this.f84178i;
            if (baseEncodingE == null) {
                f fVarJ = this.f84175f.j();
                baseEncodingE = fVarJ == this.f84175f ? this : E(fVarJ, this.f84176g);
                this.f84178i = baseEncodingE;
            }
            return baseEncodingE;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f84175f);
            if (8 % this.f84175f.f84165d != 0) {
                if (this.f84176g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f84176g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        @Override // com.google.common.io.BaseEncoding
        int u(int chars) {
            return (int) (((((long) this.f84175f.f84165d) * ((long) chars)) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        int v(int bytes) {
            f fVar = this.f84175f;
            return com.google.common.math.f.g(bytes, fVar.f84167f, RoundingMode.CEILING) * fVar.f84166e;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding w() {
            return this.f84176g == null ? this : E(this.f84175f, null);
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence z(CharSequence chars) {
            chars.getClass();
            Character ch = this.f84176g;
            if (ch == null) {
                return chars;
            }
            char cCharValue = ch.charValue();
            int length = chars.length() - 1;
            while (length >= 0 && chars.charAt(length) == cCharValue) {
                length--;
            }
            return chars.subSequence(0, length + 1);
        }

        j(f alphabet, @tb.a Character paddingChar) {
            alphabet.getClass();
            this.f84175f = alphabet;
            com.google.common.base.j0.u(paddingChar == null || !alphabet.k(paddingChar.charValue()), "Padding character %s was already in alphabet", paddingChar);
            this.f84176g = paddingChar;
        }

        class b extends InputStream implements AutoCloseable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f84185a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f84186b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f84187c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f84188d = false;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Reader f84189e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ j f84190f;

            b(final j this$0, final Reader val$reader) {
                this.f84189e = val$reader;
                this.f84190f = this$0;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f84189e.close();
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
            
                throw new com.google.common.io.BaseEncoding.DecodingException("Padding cannot start at index " + r4.f84187c);
             */
            @Override // java.io.InputStream
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public int read() throws IOException {
                int i10;
                while (true) {
                    int i11 = this.f84189e.read();
                    if (i11 != -1) {
                        this.f84187c++;
                        char c10 = (char) i11;
                        Character ch = this.f84190f.f84176g;
                        if (ch != null && ch.charValue() == c10) {
                            if (!this.f84188d && ((i10 = this.f84187c) == 1 || !this.f84190f.f84175f.i(i10 - 1))) {
                                break;
                            }
                            this.f84188d = true;
                        } else {
                            if (this.f84188d) {
                                throw new DecodingException("Expected padding character but found '" + c10 + "' at index " + this.f84187c);
                            }
                            int i12 = this.f84185a;
                            f fVar = this.f84190f.f84175f;
                            int i13 = i12 << fVar.f84165d;
                            this.f84185a = i13;
                            int iD = fVar.d(c10) | i13;
                            this.f84185a = iD;
                            int i14 = this.f84186b + this.f84190f.f84175f.f84165d;
                            this.f84186b = i14;
                            if (i14 >= 8) {
                                int i15 = i14 - 8;
                                this.f84186b = i15;
                                return (iD >> i15) & 255;
                            }
                        }
                    } else {
                        if (this.f84188d || this.f84190f.f84175f.i(this.f84187c)) {
                            return -1;
                        }
                        throw new DecodingException("Invalid input length " + this.f84187c);
                    }
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] buf, int off, int len) throws IOException {
                int i10 = len + off;
                com.google.common.base.j0.f0(off, i10, buf.length);
                int i11 = off;
                while (i11 < i10) {
                    int i12 = read();
                    if (i12 == -1) {
                        int i13 = i11 - off;
                        if (i13 == 0) {
                            return -1;
                        }
                        return i13;
                    }
                    buf[i11] = (byte) i12;
                    i11++;
                }
                return i11 - off;
            }
        }
    }

    static {
        Character chValueOf = Character.valueOf(org.objectweb.asm.signature.b.f117579d);
        f84145a = new h("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", chValueOf);
        f84146b = new h("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", chValueOf);
        f84147c = new j("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", chValueOf);
        f84148d = new j("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", chValueOf);
        f84149e = new g("base16()", "0123456789ABCDEF");
    }

    BaseEncoding() {
    }

    public static BaseEncoding a() {
        return f84149e;
    }

    public static BaseEncoding b() {
        return f84147c;
    }

    public static BaseEncoding c() {
        return f84148d;
    }

    public static BaseEncoding d() {
        return f84145a;
    }

    public static BaseEncoding e() {
        return f84146b;
    }

    private static byte[] q(byte[] result, int length) {
        if (length == result.length) {
            return result;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(result, 0, bArr, 0, length);
        return bArr;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static Reader s(Reader delegate, String toIgnore) {
        delegate.getClass();
        toIgnore.getClass();
        return new c(delegate, toIgnore);
    }

    static Appendable x(Appendable delegate, String separator, int afterEveryChars) {
        delegate.getClass();
        separator.getClass();
        com.google.common.base.j0.d(afterEveryChars > 0);
        return new d(afterEveryChars, delegate, separator);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static Writer y(Writer delegate, String separator, int afterEveryChars) {
        return new e(x(delegate, separator, afterEveryChars), delegate);
    }

    public abstract BaseEncoding A();

    public abstract BaseEncoding B(char padChar);

    public abstract BaseEncoding C(String separator, int n10);

    public abstract boolean f(CharSequence chars);

    public final byte[] g(CharSequence chars) {
        try {
            return h(chars);
        } catch (DecodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    final byte[] h(CharSequence chars) throws DecodingException {
        CharSequence charSequenceZ = z(chars);
        byte[] bArr = new byte[u(charSequenceZ.length())];
        return q(bArr, i(bArr, charSequenceZ));
    }

    abstract int i(byte[] target, CharSequence chars) throws DecodingException;

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public final com.google.common.io.f j(k encodedSource) {
        encodedSource.getClass();
        return new b(this, encodedSource);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public abstract InputStream k(Reader reader);

    public String l(byte[] bytes) {
        return m(bytes, 0, bytes.length);
    }

    public final String m(byte[] bytes, int off, int len) {
        com.google.common.base.j0.f0(off, off + len, bytes.length);
        StringBuilder sb2 = new StringBuilder(v(len));
        try {
            n(sb2, bytes, off, len);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    abstract void n(Appendable target, byte[] bytes, int off, int len) throws IOException;

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public final com.google.common.io.e o(com.google.common.io.j encodedSink) {
        encodedSink.getClass();
        return new a(this, encodedSink);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public abstract OutputStream p(Writer writer);

    public abstract BaseEncoding r();

    public abstract BaseEncoding t();

    abstract int u(int chars);

    abstract int v(int bytes);

    public abstract BaseEncoding w();

    CharSequence z(CharSequence chars) {
        chars.getClass();
        return chars;
    }

    class c extends Reader implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Reader f84154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f84155b;

        c(final Reader val$delegate, final String val$toIgnore) {
            this.f84154a = val$delegate;
            this.f84155b = val$toIgnore;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f84154a.close();
        }

        @Override // java.io.Reader
        public int read() throws IOException {
            int i10;
            do {
                i10 = this.f84154a.read();
                if (i10 == -1) {
                    break;
                }
            } while (this.f84155b.indexOf((char) i10) >= 0);
            return i10;
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    class d implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f84157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Appendable f84158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f84159d;

        d(final int val$afterEveryChars, final Appendable val$delegate, final String val$separator) {
            this.f84157b = val$afterEveryChars;
            this.f84158c = val$delegate;
            this.f84159d = val$separator;
            this.f84156a = val$afterEveryChars;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            if (this.f84156a == 0) {
                this.f84158c.append(this.f84159d);
                this.f84156a = this.f84157b;
            }
            this.f84158c.append(c10);
            this.f84156a--;
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@tb.a CharSequence chars, int off, int len) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Appendable
        public Appendable append(@tb.a CharSequence chars) {
            throw new UnsupportedOperationException();
        }
    }
}