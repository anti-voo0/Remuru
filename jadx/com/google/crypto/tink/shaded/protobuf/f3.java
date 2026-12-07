package com.google.crypto.tink.shaded.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes5.dex */
public interface f3<MessageType> {
    MessageType a(byte[] data) throws InvalidProtocolBufferException;

    MessageType b(byte[] data) throws InvalidProtocolBufferException;

    MessageType c(InputStream input) throws InvalidProtocolBufferException;

    MessageType d(InputStream input) throws InvalidProtocolBufferException;

    MessageType e(byte[] data, int off, int len) throws InvalidProtocolBufferException;

    MessageType f(ByteBuffer data) throws InvalidProtocolBufferException;

    MessageType g(InputStream input) throws InvalidProtocolBufferException;

    MessageType h(InputStream input) throws InvalidProtocolBufferException;

    MessageType i(byte[] data, int off, int len) throws InvalidProtocolBufferException;

    MessageType j(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType k(InputStream input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType l(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType m(z input) throws InvalidProtocolBufferException;

    MessageType n(u data, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType o(u data) throws InvalidProtocolBufferException;

    MessageType p(u data) throws InvalidProtocolBufferException;

    MessageType q(InputStream input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType r(z input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType s(InputStream input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType t(byte[] data, int off, int len, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType u(z input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType v(InputStream input, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType w(u data, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType x(byte[] data, int off, int len, u0 extensionRegistry) throws InvalidProtocolBufferException;

    MessageType y(z input) throws InvalidProtocolBufferException;

    MessageType z(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException;
}