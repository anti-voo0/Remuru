package org.webrtc;

/* JADX INFO: loaded from: classes8.dex */
public final class Environment implements AutoCloseable {
    private final long webrtcEnv;

    public static class Builder {

        @androidx.annotation.q0
        private String fieldTrials;

        public Environment build() {
            return new Environment(this.fieldTrials);
        }

        public Builder setFieldTrials(String str) {
            this.fieldTrials = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private static native long nativeCreate(@androidx.annotation.q0 String str);

    private static native void nativeFree(long j10);

    @Override // java.lang.AutoCloseable
    public void close() {
        nativeFree(this.webrtcEnv);
    }

    public long ref() {
        return this.webrtcEnv;
    }

    private Environment(@androidx.annotation.q0 String str) {
        this.webrtcEnv = nativeCreate(str);
    }
}