package com.google.firebase.encoders;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.IOException;

/* JADX INFO: compiled from: ObjectEncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
public interface e {
    @o0
    e a(@o0 c cVar) throws IOException;

    @o0
    @Deprecated
    e d(@o0 String str, @q0 Object obj) throws IOException;

    @o0
    e h(@o0 c cVar, boolean z10) throws IOException;

    @o0
    e i(@o0 c cVar, long j10) throws IOException;

    @o0
    e j(@o0 c cVar, int i10) throws IOException;

    @o0
    e k(@o0 c cVar, float f10) throws IOException;

    @o0
    e l(@o0 c cVar, double d10) throws IOException;

    @o0
    @Deprecated
    e m(@o0 String str, boolean z10) throws IOException;

    @o0
    @Deprecated
    e n(@o0 String str, double d10) throws IOException;

    @o0
    @Deprecated
    e o(@o0 String str, long j10) throws IOException;

    @o0
    @Deprecated
    e p(@o0 String str, int i10) throws IOException;

    @o0
    e q(@o0 c cVar, @q0 Object obj) throws IOException;

    @o0
    e r(@q0 Object obj) throws IOException;

    @o0
    e s(@o0 String str) throws IOException;
}