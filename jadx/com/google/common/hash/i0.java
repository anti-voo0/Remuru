package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: PrimitiveSink.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@com.google.common.annotations.a
public interface i0 {
    @y5.a
    i0 a(float f10);

    @y5.a
    i0 b(int i10);

    @y5.a
    i0 c(long l10);

    @y5.a
    i0 d(double d10);

    @y5.a
    i0 e(short s10);

    @y5.a
    i0 f(boolean b10);

    @y5.a
    i0 g(byte b10);

    @y5.a
    i0 h(byte[] bytes);

    @y5.a
    i0 i(char c10);

    @y5.a
    i0 j(CharSequence charSequence);

    @y5.a
    i0 k(byte[] bytes, int off, int len);

    @y5.a
    i0 l(ByteBuffer bytes);

    @y5.a
    i0 m(CharSequence charSequence, Charset charset);
}