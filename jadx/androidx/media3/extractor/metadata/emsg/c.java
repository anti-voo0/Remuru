package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.util.h1;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: EventMessageEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f55594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f55595b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f55594a = byteArrayOutputStream;
        this.f55595b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f55594a.reset();
        try {
            b(this.f55595b, aVar.f55588a);
            String str = aVar.f55589b;
            if (str == null) {
                str = "";
            }
            b(this.f55595b, str);
            this.f55595b.writeLong(aVar.f55590c);
            this.f55595b.writeLong(aVar.f55591d);
            this.f55595b.write(aVar.f55592e);
            this.f55595b.flush();
            return this.f55594a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}