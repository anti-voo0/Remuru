package com.google.crypto.tink;

import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.v2;
import java.io.IOException;

/* JADX INFO: compiled from: KeysetReader.java */
/* JADX INFO: loaded from: classes5.dex */
public interface h1 {
    v2 a() throws IOException;

    q5 read() throws IOException;
}