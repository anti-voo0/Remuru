package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: AbstractCompositeHashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
abstract class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f83989b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q[] f83990a;

    /* JADX INFO: compiled from: AbstractCompositeHashFunction.java */
    class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r[] f83991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f83992b;

        a(final b this$0, final r[] val$hashers) {
            this.f83991a = val$hashers;
            this.f83992b = this$0;
        }

        @Override // com.google.common.hash.r
        public p n() {
            return this.f83992b.m(this.f83991a);
        }

        @Override // com.google.common.hash.r
        public <T> r o(@h0 T instance, n<? super T> funnel) {
            for (r rVar : this.f83991a) {
                rVar.o(instance, funnel);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r a(float f10) {
            for (r rVar : this.f83991a) {
                rVar.a(f10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r b(int i10) {
            for (r rVar : this.f83991a) {
                rVar.b(i10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r c(long l10) {
            for (r rVar : this.f83991a) {
                rVar.c(l10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r d(double d10) {
            for (r rVar : this.f83991a) {
                rVar.d(d10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r e(short s10) {
            for (r rVar : this.f83991a) {
                rVar.e(s10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r f(boolean b10) {
            for (r rVar : this.f83991a) {
                rVar.f(b10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r g(byte b10) {
            for (r rVar : this.f83991a) {
                rVar.g(b10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r h(byte[] bytes) {
            for (r rVar : this.f83991a) {
                rVar.h(bytes);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r i(char c10) {
            for (r rVar : this.f83991a) {
                rVar.i(c10);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r j(CharSequence chars) {
            for (r rVar : this.f83991a) {
                rVar.j(chars);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r k(byte[] bytes, int off, int len) {
            for (r rVar : this.f83991a) {
                rVar.k(bytes, off, len);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r l(ByteBuffer bytes) {
            int iPosition = bytes.position();
            for (r rVar : this.f83991a) {
                bytes.position(iPosition);
                rVar.l(bytes);
            }
            return this;
        }

        @Override // com.google.common.hash.r, com.google.common.hash.i0
        public r m(CharSequence chars, Charset charset) {
            for (r rVar : this.f83991a) {
                rVar.m(chars, charset);
            }
            return this;
        }
    }

    b(q... functions) {
        for (q qVar : functions) {
            qVar.getClass();
        }
        this.f83990a = functions;
    }

    private r l(r[] hashers) {
        return new a(this, hashers);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.q
    public r a(int expectedInputSize) {
        com.google.common.base.j0.d(expectedInputSize >= 0);
        int length = this.f83990a.length;
        r[] rVarArr = new r[length];
        for (int i10 = 0; i10 < length; i10++) {
            rVarArr[i10] = this.f83990a[i10].a(expectedInputSize);
        }
        return new a(this, rVarArr);
    }

    @Override // com.google.common.hash.q
    public r i() {
        int length = this.f83990a.length;
        r[] rVarArr = new r[length];
        for (int i10 = 0; i10 < length; i10++) {
            rVarArr[i10] = this.f83990a[i10].i();
        }
        return new a(this, rVarArr);
    }

    abstract p m(r[] hashers);
}