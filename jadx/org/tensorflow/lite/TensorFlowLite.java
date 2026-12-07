package org.tensorflow.lite;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.tensorflow.lite.f;

/* JADX INFO: loaded from: classes7.dex */
public final class TensorFlowLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[][] f117971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Throwable f117972c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean[] f117974e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f117970a = Logger.getLogger(TensorFlowLite.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f117973d = false;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f117975a;

        static {
            int[] iArr = new int[f.a.EnumC1293a.values().length];
            f117975a = iArr;
            try {
                iArr[f.a.EnumC1293a.FROM_APPLICATION_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f117975a[f.a.EnumC1293a.FROM_SYSTEM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f117976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Exception f117977b;

        b(String namespace, String category) {
            h hVar;
            Exception e10 = null;
            try {
                Constructor<?> declaredConstructor = Class.forName(namespace + ".InterpreterFactoryImpl").getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                hVar = (h) declaredConstructor.newInstance(null);
                try {
                    if (hVar != null) {
                        TensorFlowLite.f117970a.info(String.format("Found %s TF Lite runtime client in %s", category, namespace));
                    } else {
                        TensorFlowLite.f117970a.warning(String.format("Failed to construct TF Lite runtime client from %s", namespace));
                    }
                } catch (ClassNotFoundException e11) {
                    e10 = e11;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (IllegalAccessException e12) {
                    e10 = e12;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (IllegalArgumentException e13) {
                    e10 = e13;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (InstantiationException e14) {
                    e10 = e14;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (NoSuchMethodException e15) {
                    e10 = e15;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (SecurityException e16) {
                    e10 = e16;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                } catch (InvocationTargetException e17) {
                    e10 = e17;
                    TensorFlowLite.f117970a.info(String.format("Didn't find %s TF Lite runtime client in %s", category, namespace));
                }
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e18) {
                hVar = null;
                e10 = e18;
            }
            this.f117977b = e10;
            this.f117976a = hVar;
        }

        public Exception a() {
            return this.f117977b;
        }

        public h b() {
            return this.f117976a;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f117978a = new b("org.tensorflow.lite", "application");

        private c() {
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f117979a = new b("com.google.android.gms.tflite", "system");

        private d() {
        }
    }

    static {
        String[][] strArr = {new String[]{"tensorflowlite_jni", "tensorflowlite_jni_stable"}, new String[]{"tensorflowlite_jni_gms_client"}};
        f117971b = strArr;
        UnsatisfiedLinkError unsatisfiedLinkError = null;
        for (String[] strArr2 : strArr) {
            for (String str : strArr2) {
                try {
                    System.loadLibrary(str);
                    f117970a.info("Loaded native library: " + str);
                    break;
                } catch (UnsatisfiedLinkError e10) {
                    f117970a.info("Didn't load native library: " + str);
                    if (unsatisfiedLinkError == null) {
                        unsatisfiedLinkError = e10;
                    } else {
                        unsatisfiedLinkError.addSuppressed(e10);
                    }
                }
            }
        }
        f117972c = unsatisfiedLinkError;
        f117974e = new AtomicBoolean[f.a.EnumC1293a.values().length];
        for (int i10 = 0; i10 < f.a.EnumC1293a.values().length; i10++) {
            f117974e[i10] = new AtomicBoolean();
        }
    }

    private TensorFlowLite() {
    }

    static h b(f.a.EnumC1293a runtime) {
        return c(runtime, "org.tensorflow.lite.InterpreterApi.Options", "setRuntime");
    }

    private static h c(f.a.EnumC1293a runtime, String className, String methodName) {
        Exception excA;
        if (runtime == null) {
            runtime = f.a.EnumC1293a.FROM_APPLICATION_ONLY;
        }
        f.a.EnumC1293a enumC1293a = f.a.EnumC1293a.PREFER_SYSTEM_OVER_APPLICATION;
        if (runtime == enumC1293a || runtime == f.a.EnumC1293a.FROM_SYSTEM_ONLY) {
            b bVar = d.f117979a;
            if (bVar.b() != null) {
                if (!f117974e[runtime.ordinal()].getAndSet(true)) {
                    f117970a.info(String.format("TfLiteRuntime.%s: Using system TF Lite runtime client from com.google.android.gms", runtime.name()));
                }
                return bVar.b();
            }
            excA = bVar.a();
        } else {
            excA = null;
        }
        if (runtime == enumC1293a || runtime == f.a.EnumC1293a.FROM_APPLICATION_ONLY) {
            b bVar2 = c.f117978a;
            if (bVar2.b() != null) {
                if (!f117974e[runtime.ordinal()].getAndSet(true)) {
                    f117970a.info(String.format("TfLiteRuntime.%s: Using application TF Lite runtime client from org.tensorflow.lite", runtime.name()));
                }
                return bVar2.b();
            }
            if (excA == null) {
                excA = bVar2.a();
            } else if (excA.getSuppressed().length == 0) {
                excA.addSuppressed(bVar2.a());
            }
        }
        int i10 = a.f117975a[runtime.ordinal()];
        throw new IllegalStateException("Couldn't find TensorFlow Lite runtime's InterpreterFactoryImpl class -- make sure your app links in the right TensorFlow Lite runtime. ".concat(i10 != 1 ? i10 != 2 ? "You should declare a build dependency on org.tensorflow.lite:tensorflow-lite or com.google.android.gms:play-services-tflite-java" : String.format("You should declare a build dependency on com.google.android.gms:play-services-tflite-java, or call .%s with a value other than TfLiteRuntime.FROM_SYSTEM_ONLY  (see docs for %s#%s).", methodName, className, methodName) : String.format("You should declare a build dependency on org.tensorflow.lite:tensorflow-lite, or call .%s with a value other than TfLiteRuntime.FROM_APPLICATION_ONLY (see docs for %s#%s(TfLiteRuntime)).", methodName, className, methodName)), excA);
    }

    public static void d() {
        if (f117973d) {
            return;
        }
        try {
            nativeDoNothing();
            f117973d = true;
        } catch (UnsatisfiedLinkError e10) {
            Throwable th = f117972c;
            if (th == null) {
                th = e10;
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  " + th);
            unsatisfiedLinkError.initCause(e10);
            throw unsatisfiedLinkError;
        }
    }

    public static String e() {
        return f(null);
    }

    public static String f(f.a.EnumC1293a runtime) {
        return c(runtime, "org.tensorflow.lite.TensorFlowLite", "runtimeVersion").b();
    }

    public static String g() {
        return h(null);
    }

    public static String h(f.a.EnumC1293a runtime) {
        return c(runtime, "org.tensorflow.lite.TensorFlowLite", "schemaVersion").a();
    }

    @Deprecated
    public static String i() {
        return h(null);
    }

    private static native void nativeDoNothing();
}