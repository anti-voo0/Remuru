package androidx.media3.exoplayer;

import android.media.MediaFormat;
import android.os.Bundle;
import androidx.annotation.c1;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CodecParameters.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f51271b = new b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f51272a;

    /* JADX INFO: compiled from: CodecParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Object> f51273a;

        public c a() {
            return new c(this.f51273a);
        }

        @y5.a
        public b b(String str) {
            this.f51273a.remove(str);
            return this;
        }

        @y5.a
        public b c(String str, @androidx.annotation.q0 ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                this.f51273a.put(str, null);
                return this;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            byteBufferAllocate.put(byteBuffer.duplicate());
            byteBufferAllocate.flip();
            this.f51273a.put(str, byteBufferAllocate);
            return this;
        }

        @y5.a
        public b d(String str, float f10) {
            this.f51273a.put(str, Float.valueOf(f10));
            return this;
        }

        @y5.a
        public b e(String str, int i10) {
            this.f51273a.put(str, Integer.valueOf(i10));
            return this;
        }

        @y5.a
        public b f(String str, long j10) {
            this.f51273a.put(str, Long.valueOf(j10));
            return this;
        }

        @y5.a
        public b g(String str, @androidx.annotation.q0 String str2) {
            this.f51273a.put(str, str2);
            return this;
        }

        public b() {
            this.f51273a = new HashMap();
        }

        private b(c cVar) {
            this.f51273a = new HashMap(cVar.f51272a);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.x0(29)
    public static b d(MediaFormat mediaFormat, Set<String> set) {
        b bVar = new b();
        for (String str : set) {
            if (mediaFormat.containsKey(str)) {
                int iA = androidx.media3.common.util.f0.a(mediaFormat, str);
                if (iA == 1) {
                    bVar.e(str, mediaFormat.getInteger(str));
                } else if (iA == 2) {
                    bVar.f(str, mediaFormat.getLong(str));
                } else if (iA == 3) {
                    bVar.d(str, mediaFormat.getFloat(str));
                } else if (iA == 4) {
                    bVar.g(str, mediaFormat.getString(str));
                } else if (iA == 5) {
                    bVar.c(str, mediaFormat.getByteBuffer(str));
                }
            }
        }
        return bVar;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void b(MediaFormat mediaFormat) {
        for (Map.Entry<String, Object> entry : this.f51272a.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(key, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(key, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(key, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(key, (ByteBuffer) value);
            }
        }
    }

    public b c() {
        return new b();
    }

    @androidx.annotation.q0
    public Object e(String str) {
        return this.f51272a.get(str);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f51272a.equals(((c) obj).f51272a);
        }
        return false;
    }

    public Set<String> f() {
        return this.f51272a.keySet();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Bundle g() {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, Object> entry : this.f51272a.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof Integer) {
                    bundle.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    bundle.putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    bundle.putString(key, (String) value);
                } else if (value instanceof ByteBuffer) {
                    ByteBuffer byteBuffer = (ByteBuffer) value;
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.duplicate().get(bArr);
                    bundle.putByteArray(key, bArr);
                }
            }
        }
        return bundle;
    }

    public int hashCode() {
        return this.f51272a.hashCode();
    }

    private c(Map<String, Object> map) {
        this.f51272a = Collections.unmodifiableMap(map);
    }
}