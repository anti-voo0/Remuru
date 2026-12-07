package org.tensorflow.lite;

/* JADX INFO: loaded from: classes7.dex */
final class NativeSignatureRunnerWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f117967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f117968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f117969c = false;

    NativeSignatureRunnerWrapper(long interpreterHandle, long errorHandle, String signatureKey) {
        this.f117968b = errorHandle;
        long jNativeGetSignatureRunner = nativeGetSignatureRunner(interpreterHandle, signatureKey);
        this.f117967a = jNativeGetSignatureRunner;
        if (jNativeGetSignatureRunner == -1) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Input error: Signature ", signatureKey, " not found."));
        }
    }

    private static native void nativeAllocateTensors(long signatureRunnerHandle, long errorHandle);

    private static native int nativeGetInputIndex(long signatureRunnerHandle, String inputName);

    private static native int nativeGetOutputIndex(long signatureRunnerHandle, String outputName);

    private static native long nativeGetSignatureRunner(long interpreterHandle, String signatureKey);

    private static native int nativeGetSubgraphIndex(long signatureRunnerHandle);

    private static native String[] nativeInputNames(long signatureRunnerHandle);

    private static native void nativeInvoke(long signatureRunnerHandle, long errorHandle);

    private static native String[] nativeOutputNames(long signatureRunnerHandle);

    private static native boolean nativeResizeInput(long signatureRunnerHandle, long errorHandle, String inputName, int[] dims);

    public void a() {
        if (this.f117969c) {
            return;
        }
        nativeAllocateTensors(this.f117967a, this.f117968b);
        this.f117969c = true;
    }

    public int b(String inputName) {
        int iNativeGetInputIndex = nativeGetInputIndex(this.f117967a, inputName);
        if (iNativeGetInputIndex != -1) {
            return iNativeGetInputIndex;
        }
        throw new IllegalArgumentException(android.support.v4.media.d.a("Input error: input ", inputName, " not found."));
    }

    public TensorImpl c(String inputName) {
        return TensorImpl.s(this.f117967a, inputName);
    }

    public int d(String outputName) {
        int iNativeGetOutputIndex = nativeGetOutputIndex(this.f117967a, outputName);
        if (iNativeGetOutputIndex != -1) {
            return iNativeGetOutputIndex;
        }
        throw new IllegalArgumentException(android.support.v4.media.d.a("Input error: output ", outputName, " not found."));
    }

    public TensorImpl e(String outputName) {
        return TensorImpl.t(this.f117967a, outputName);
    }

    public int f() {
        return nativeGetSubgraphIndex(this.f117967a);
    }

    public String[] g() {
        return nativeInputNames(this.f117967a);
    }

    public void h() {
        nativeInvoke(this.f117967a, this.f117968b);
    }

    public String[] i() {
        return nativeOutputNames(this.f117967a);
    }

    public boolean j(String inputName, int[] dims) {
        this.f117969c = false;
        return nativeResizeInput(this.f117967a, this.f117968b, inputName, dims);
    }
}