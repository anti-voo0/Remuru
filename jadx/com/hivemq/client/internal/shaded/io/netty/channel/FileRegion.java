package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes5.dex */
public interface FileRegion extends ReferenceCounted {
    long count();

    long position();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FileRegion retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FileRegion retain(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FileRegion touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FileRegion touch(Object obj);

    long transferTo(WritableByteChannel writableByteChannel, long j10) throws IOException;

    @Deprecated
    long transfered();

    long transferred();
}