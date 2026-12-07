package org.tensorflow.lite;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.f;
import org.tensorflow.lite.i;

/* JADX INFO: loaded from: classes7.dex */
class NativeInterpreterWrapper implements AutoCloseable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final k f117951o = k.APPLICATION;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f117952p = 512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f117953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f117954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f117955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f117956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f117957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Integer> f117958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, Integer> f117959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, NativeSignatureRunnerWrapper> f117960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TensorImpl[] f117961i;

    @UsedByReflection("nativeinterpreterwrapper_jni.cc")
    private long inferenceDurationNanoseconds;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TensorImpl[] f117962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f117963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f117964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<c> f117965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<c> f117966n;

    NativeInterpreterWrapper(String modelPath) {
        this(modelPath, (i.a) null);
    }

    private void a(i.a options) {
        c cVarP;
        if (this.f117964l && (cVarP = p(options.e())) != null) {
            this.f117966n.add(cVarP);
            this.f117965m.add(cVarP);
        }
        b(options);
        Iterator<d> it = options.d().iterator();
        while (it.hasNext()) {
            c cVarA = it.next().a(f117951o);
            this.f117966n.add(cVarA);
            this.f117965m.add(cVarA);
        }
        if (options.h()) {
            org.tensorflow.lite.nnapi.a aVar = new org.tensorflow.lite.nnapi.a();
            this.f117966n.add(aVar);
            this.f117965m.add(aVar);
        }
    }

    private static native long allocateTensors(long interpreterHandle, long errorHandle);

    private static native void allowBufferHandleOutput(long interpreterHandle, boolean allow);

    private static native void allowFp16PrecisionForFp32(long interpreterHandle, boolean allow);

    private void b(i.a options) {
        for (c cVar : options.e()) {
            if (options.g() != f.a.EnumC1293a.FROM_APPLICATION_ONLY && !(cVar instanceof org.tensorflow.lite.nnapi.a)) {
                throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
            }
            this.f117965m.add(cVar);
        }
    }

    private boolean c() {
        if (this.f117963k) {
            return false;
        }
        this.f117963k = true;
        allocateTensors(this.f117954b, this.f117953a);
        for (TensorImpl tensorImpl : this.f117962j) {
            if (tensorImpl != null) {
                tensorImpl.x();
            }
        }
        return true;
    }

    private static native long createCancellationFlag(long interpreterHandle);

    private static native long createErrorReporter(int size);

    private static native long createInterpreter(long modelHandle, long errorHandle, int numThreads, boolean useXnnpack, List<Long> delegateHandles);

    private static native long createModel(String modelPathOrBuffer, long errorHandle);

    private static native long createModelWithBuffer(ByteBuffer modelBuffer, long errorHandle);

    private static native void delete(long errorHandle, long modelHandle, long interpreterHandle);

    private static native long deleteCancellationFlag(long cancellationFlagHandle);

    private static native int getExecutionPlanLength(long interpreterHandle);

    private static native int getInputCount(long interpreterHandle);

    private static native String[] getInputNames(long interpreterHandle);

    private static native int getInputTensorIndex(long interpreterHandle, int inputIdx);

    private static native int getOutputCount(long interpreterHandle);

    private static native String[] getOutputNames(long interpreterHandle);

    private static native int getOutputTensorIndex(long interpreterHandle, int outputIdx);

    private static native String[] getSignatureKeys(long interpreterHandle);

    private static native boolean hasUnresolvedFlexOp(long interpreterHandle);

    private NativeSignatureRunnerWrapper i(String signatureKey) {
        String str;
        if (this.f117960h == null) {
            this.f117960h = new HashMap();
        }
        if (this.f117960h.containsKey(signatureKey)) {
            str = signatureKey;
        } else {
            str = signatureKey;
            this.f117960h.put(str, new NativeSignatureRunnerWrapper(this.f117954b, this.f117953a, str));
        }
        return this.f117960h.get(str);
    }

    private void k(long errorHandle, long modelHandle, i.a options) {
        long j10;
        i.a aVar = options == null ? new i.a() : options;
        if (aVar.c() != null) {
            aVar.c().a(aVar);
        }
        this.f117953a = errorHandle;
        this.f117955c = modelHandle;
        ArrayList arrayList = new ArrayList();
        long jCreateInterpreter = createInterpreter(modelHandle, errorHandle, aVar.f(), aVar.i(), arrayList);
        this.f117954b = jCreateInterpreter;
        this.f117964l = hasUnresolvedFlexOp(jCreateInterpreter);
        a(aVar);
        o();
        arrayList.ensureCapacity(this.f117965m.size());
        Iterator<c> it = this.f117965m.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().M1()));
        }
        if (arrayList.isEmpty()) {
            j10 = errorHandle;
        } else {
            delete(0L, 0L, this.f117954b);
            j10 = errorHandle;
            this.f117954b = createInterpreter(modelHandle, j10, aVar.f(), aVar.i(), arrayList);
        }
        Boolean bool = aVar.f117997i;
        if (bool != null) {
            allowFp16PrecisionForFp32(this.f117954b, bool.booleanValue());
        }
        Boolean bool2 = aVar.f117998j;
        if (bool2 != null) {
            allowBufferHandleOutput(this.f117954b, bool2.booleanValue());
        }
        if (aVar.j()) {
            this.f117956d = createCancellationFlag(this.f117954b);
        }
        this.f117961i = new TensorImpl[getInputCount(this.f117954b)];
        this.f117962j = new TensorImpl[getOutputCount(this.f117954b)];
        Boolean bool3 = aVar.f117997i;
        if (bool3 != null) {
            allowFp16PrecisionForFp32(this.f117954b, bool3.booleanValue());
        }
        Boolean bool4 = aVar.f117998j;
        if (bool4 != null) {
            allowBufferHandleOutput(this.f117954b, bool4.booleanValue());
        }
        allocateTensors(this.f117954b, j10);
        this.f117963k = true;
    }

    private void o() {
        InterpreterFactoryImpl interpreterFactoryImpl = new InterpreterFactoryImpl();
        for (c cVar : this.f117965m) {
            if (cVar instanceof org.tensorflow.lite.nnapi.a) {
                ((org.tensorflow.lite.nnapi.a) cVar).c(interpreterFactoryImpl);
            }
        }
    }

    private static c p(List<c> delegates) {
        try {
            Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
            Iterator<c> it = delegates.iterator();
            while (it.hasNext()) {
                if (cls.isInstance(it.next())) {
                    return null;
                }
            }
            return (c) cls.getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private static native boolean resizeInput(long interpreterHandle, long errorHandle, int inputIdx, int[] dims, boolean strict);

    private static native void run(long interpreterHandle, long errorHandle);

    private static native void setCancelled(long interpreterHandle, long cancellationFlagHandle, boolean value);

    int C0(String name) {
        if (this.f117958f == null) {
            String[] inputNames = getInputNames(this.f117954b);
            this.f117958f = new HashMap();
            if (inputNames != null) {
                for (int i10 = 0; i10 < inputNames.length; i10++) {
                    this.f117958f.put(inputNames[i10], Integer.valueOf(i10));
                }
            }
        }
        if (this.f117958f.containsKey(name)) {
            return this.f117958f.get(name).intValue();
        }
        throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any input. Names of inputs and their indexes are %s", name, this.f117958f));
    }

    public String[] D1() {
        return getSignatureKeys(this.f117954b);
    }

    public void X3(Map<String, Object> inputs, Map<String, Object> outputs, String signatureKey) {
        this.inferenceDurationNanoseconds = -1L;
        if (inputs == null || inputs.isEmpty()) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (outputs == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperI = i(signatureKey);
        if (nativeSignatureRunnerWrapperI.f() == 0) {
            Object[] objArr = new Object[inputs.size()];
            for (Map.Entry<String, Object> entry : inputs.entrySet()) {
                objArr[nativeSignatureRunnerWrapperI.b(entry.getKey())] = entry.getValue();
            }
            TreeMap treeMap = new TreeMap();
            for (Map.Entry<String, Object> entry2 : outputs.entrySet()) {
                treeMap.put(Integer.valueOf(nativeSignatureRunnerWrapperI.d(entry2.getKey())), entry2.getValue());
            }
            r(objArr, treeMap);
            return;
        }
        for (Map.Entry<String, Object> entry3 : inputs.entrySet()) {
            int[] iArrU = f(entry3.getKey(), signatureKey).u(entry3.getValue());
            if (iArrU != null) {
                try {
                    nativeSignatureRunnerWrapperI.j(entry3.getKey(), iArrU);
                } catch (IllegalArgumentException e10) {
                    throw ((IllegalArgumentException) new IllegalArgumentException(String.format("Tensor passed for input '%s' of signature '%s' has different shape than expected", entry3.getKey(), signatureKey)).initCause(e10));
                }
            }
        }
        nativeSignatureRunnerWrapperI.a();
        for (Map.Entry<String, Object> entry4 : inputs.entrySet()) {
            nativeSignatureRunnerWrapperI.c(entry4.getKey()).y(entry4.getValue());
        }
        long jNanoTime = System.nanoTime();
        nativeSignatureRunnerWrapperI.h();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        for (Map.Entry<String, Object> entry5 : outputs.entrySet()) {
            if (entry5.getValue() != null) {
                nativeSignatureRunnerWrapperI.e(entry5.getKey()).n(entry5.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }

    int a4(String name) {
        if (this.f117959g == null) {
            String[] outputNames = getOutputNames(this.f117954b);
            this.f117959g = new HashMap();
            if (outputNames != null) {
                for (int i10 = 0; i10 < outputNames.length; i10++) {
                    this.f117959g.put(outputNames[i10], Integer.valueOf(i10));
                }
            }
        }
        if (this.f117959g.containsKey(name)) {
            return this.f117959g.get(name).intValue();
        }
        throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any output. Names of outputs and their indexes are %s", name, this.f117959g));
    }

    int b2() {
        return this.f117962j.length;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        int i10 = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.f117961i;
            if (i10 >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i10];
            if (tensorImpl != null) {
                tensorImpl.j();
                this.f117961i[i10] = null;
            }
            i10++;
        }
        int i11 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.f117962j;
            if (i11 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i11];
            if (tensorImpl2 != null) {
                tensorImpl2.j();
                this.f117962j[i11] = null;
            }
            i11++;
        }
        this.f117965m.clear();
        Iterator<c> it = this.f117966n.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.f117966n.clear();
        delete(this.f117953a, this.f117955c, this.f117954b);
        deleteCancellationFlag(this.f117956d);
        this.f117953a = 0L;
        this.f117955c = 0L;
        this.f117954b = 0L;
        this.f117956d = 0L;
        this.f117957e = null;
        this.f117958f = null;
        this.f117959g = null;
        this.f117963k = false;
    }

    int d() {
        return getExecutionPlanLength(this.f117954b);
    }

    void d4(int idx, int[] dims, boolean strict) {
        if (resizeInput(this.f117954b, this.f117953a, idx, dims, strict)) {
            this.f117963k = false;
            TensorImpl tensorImpl = this.f117961i[idx];
            if (tensorImpl != null) {
                tensorImpl.x();
            }
        }
    }

    TensorImpl e(int index) {
        if (index >= 0) {
            TensorImpl[] tensorImplArr = this.f117961i;
            if (index < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[index];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j10 = this.f117954b;
                TensorImpl tensorImplR = TensorImpl.r(j10, getInputTensorIndex(j10, index));
                tensorImplArr[index] = tensorImplR;
                return tensorImplR;
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid input Tensor index: ", index));
    }

    TensorImpl f(String inputName, String signatureKey) {
        if (inputName == null) {
            throw new IllegalArgumentException("Invalid input tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperI = i(signatureKey);
        return nativeSignatureRunnerWrapperI.f() == 0 ? e(nativeSignatureRunnerWrapperI.b(inputName)) : nativeSignatureRunnerWrapperI.c(inputName);
    }

    TensorImpl g(int index) {
        if (index >= 0) {
            TensorImpl[] tensorImplArr = this.f117962j;
            if (index < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[index];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j10 = this.f117954b;
                TensorImpl tensorImplR = TensorImpl.r(j10, getOutputTensorIndex(j10, index));
                tensorImplArr[index] = tensorImplR;
                return tensorImplR;
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid output Tensor index: ", index));
    }

    TensorImpl h(String outputName, String signatureKey) {
        if (outputName == null) {
            throw new IllegalArgumentException("Invalid output tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperI = i(signatureKey);
        return nativeSignatureRunnerWrapperI.f() == 0 ? g(nativeSignatureRunnerWrapperI.d(outputName)) : nativeSignatureRunnerWrapperI.e(outputName);
    }

    void h2() {
        c();
    }

    String[] i4(String signatureKey) {
        return i(signatureKey).g();
    }

    int k4() {
        return this.f117961i.length;
    }

    String[] q2(String signatureKey) {
        return i(signatureKey).i();
    }

    void r(Object[] inputs, Map<Integer, Object> outputs) {
        this.inferenceDurationNanoseconds = -1L;
        if (inputs == null || inputs.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (outputs == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        for (int i10 = 0; i10 < inputs.length; i10++) {
            int[] iArrU = e(i10).u(inputs[i10]);
            if (iArrU != null) {
                v4(i10, iArrU);
            }
        }
        boolean zC = c();
        for (int i11 = 0; i11 < inputs.length; i11++) {
            e(i11).y(inputs[i11]);
        }
        long jNanoTime = System.nanoTime();
        run(this.f117954b, this.f117953a);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (zC) {
            for (TensorImpl tensorImpl : this.f117962j) {
                if (tensorImpl != null) {
                    tensorImpl.x();
                }
            }
        }
        for (Map.Entry<Integer, Object> entry : outputs.entrySet()) {
            if (entry.getValue() != null) {
                g(entry.getKey().intValue()).n(entry.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }

    void t(boolean value) {
        long j10 = this.f117956d;
        if (j10 == 0) {
            throw new IllegalStateException("Cannot cancel the inference. Have you called InterpreterApi.Options.setCancellable?");
        }
        setCancelled(this.f117954b, j10, value);
    }

    Long u3() {
        long j10 = this.inferenceDurationNanoseconds;
        if (j10 < 0) {
            return null;
        }
        return Long.valueOf(j10);
    }

    void v4(int idx, int[] dims) {
        d4(idx, dims, false);
    }

    NativeInterpreterWrapper(ByteBuffer byteBuffer) {
        this(byteBuffer, (i.a) null);
    }

    NativeInterpreterWrapper(String modelPath, i.a options) {
        this.f117956d = 0L;
        this.inferenceDurationNanoseconds = -1L;
        this.f117963k = false;
        this.f117964l = false;
        this.f117965m = new ArrayList();
        this.f117966n = new ArrayList();
        TensorFlowLite.d();
        long jCreateErrorReporter = createErrorReporter(512);
        k(jCreateErrorReporter, createModel(modelPath, jCreateErrorReporter), options);
    }

    NativeInterpreterWrapper(ByteBuffer buffer, i.a options) {
        this.f117956d = 0L;
        this.inferenceDurationNanoseconds = -1L;
        this.f117963k = false;
        this.f117964l = false;
        this.f117965m = new ArrayList();
        this.f117966n = new ArrayList();
        TensorFlowLite.d();
        if (buffer != null && ((buffer instanceof MappedByteBuffer) || (buffer.isDirect() && buffer.order() == ByteOrder.nativeOrder()))) {
            this.f117957e = buffer;
            long jCreateErrorReporter = createErrorReporter(512);
            k(jCreateErrorReporter, createModelWithBuffer(this.f117957e, jCreateErrorReporter), options);
            return;
        }
        throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
    }
}