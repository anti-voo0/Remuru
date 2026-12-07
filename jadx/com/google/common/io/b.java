package com.google.common.io;

import java.io.DataInput;

/* JADX INFO: compiled from: ByteArrayDataInput.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public interface b extends DataInput {
    @Override // java.io.DataInput
    @y5.a
    boolean readBoolean();

    @Override // java.io.DataInput
    @y5.a
    byte readByte();

    @Override // java.io.DataInput
    @y5.a
    char readChar();

    @Override // java.io.DataInput
    @y5.a
    double readDouble();

    @Override // java.io.DataInput
    @y5.a
    float readFloat();

    @Override // java.io.DataInput
    void readFully(byte[] b10);

    @Override // java.io.DataInput
    void readFully(byte[] b10, int off, int len);

    @Override // java.io.DataInput
    @y5.a
    int readInt();

    @Override // java.io.DataInput
    @tb.a
    @y5.a
    String readLine();

    @Override // java.io.DataInput
    @y5.a
    long readLong();

    @Override // java.io.DataInput
    @y5.a
    short readShort();

    @Override // java.io.DataInput
    @y5.a
    String readUTF();

    @Override // java.io.DataInput
    @y5.a
    int readUnsignedByte();

    @Override // java.io.DataInput
    @y5.a
    int readUnsignedShort();

    @Override // java.io.DataInput
    int skipBytes(int n10);
}