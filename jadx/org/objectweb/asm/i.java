package org.objectweb.asm;

import com.sand.airdroidkids.ProtectedSandApp;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Constants.java */
/* JADX INFO: loaded from: classes7.dex */
final class i {
    static final int A0 = 49;
    static final int B0 = 20;
    static final int C0 = 202;
    static final int D0 = 203;
    static final int E = 262144;
    static final int E0 = 204;
    static final int F = 256;
    static final int F0 = 205;
    static final int G = 19;
    static final int G0 = 206;
    static final int H = 20;
    static final int H0 = 207;
    static final int I = 26;
    static final int I0 = 208;
    static final int J = 27;
    static final int J0 = 209;
    static final int K = 28;
    static final int K0 = 210;
    static final int L = 29;
    static final int L0 = 211;
    static final int M = 30;
    static final int M0 = 212;
    static final int N = 31;
    static final int N0 = 213;
    static final int O = 32;
    static final int O0 = 214;
    static final int P = 33;
    static final int P0 = 215;
    static final int Q = 34;
    static final int Q0 = 216;
    static final int R = 35;
    static final int R0 = 217;
    static final int S = 36;
    static final int S0 = 218;
    static final int T = 37;
    static final int T0 = 219;
    static final int U = 38;
    static final int U0 = 220;
    static final int V = 39;
    static final int W = 40;
    static final int X = 41;
    static final int Y = 42;
    static final int Z = 43;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static final int f117415a0 = 44;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    static final int f117417b0 = 45;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    static final int f117419c0 = 59;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    static final int f117421d0 = 60;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    static final int f117423e0 = 61;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final int f117425f0 = 62;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final int f117427g0 = 63;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    static final int f117429h0 = 64;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final int f117431i0 = 65;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final int f117433j0 = 66;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final int f117435k0 = 67;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final int f117437l0 = 68;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final int f117439m0 = 69;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final int f117441n0 = 70;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final int f117443o0 = 71;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final int f117445p0 = 72;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final int f117447q0 = 73;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final int f117449r0 = 74;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    static final int f117451s0 = 75;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    static final int f117453t0 = 76;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    static final int f117455u0 = 77;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    static final int f117457v0 = 78;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    static final int f117459w0 = 196;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    static final int f117461x0 = 200;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    static final int f117463y0 = 201;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    static final int f117465z0 = 33;
    static final String A = "NestHost";
    static final String B = "NestMembers";
    static final String C = "PermittedSubclasses";
    static final String D = "Record";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f117414a = "ConstantValue";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f117416b = "Code";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f117418c = "StackMapTable";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f117420d = "Exceptions";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f117422e = "InnerClasses";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f117424f = "EnclosingMethod";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f117426g = "Synthetic";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f117428h = "Signature";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f117430i = "SourceFile";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f117432j = "SourceDebugExtension";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f117434k = "LineNumberTable";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f117436l = "LocalVariableTable";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f117438m = "LocalVariableTypeTable";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final String f117440n = "Deprecated";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f117442o = "RuntimeVisibleAnnotations";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f117444p = "RuntimeInvisibleAnnotations";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f117446q = "RuntimeVisibleParameterAnnotations";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f117448r = "RuntimeInvisibleParameterAnnotations";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f117450s = "RuntimeVisibleTypeAnnotations";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f117452t = "RuntimeInvisibleTypeAnnotations";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f117454u = "AnnotationDefault";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f117456v = "BootstrapMethods";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final String f117458w = "MethodParameters";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final String f117460x = "Module";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final String f117462y = "ModulePackages";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f117464z = "ModuleMainClass";

    private i() {
    }

    static void a(Object obj) {
        Class<?> cls = obj.getClass();
        String strReplace = cls.getName().replace('.', '/');
        if (c(strReplace)) {
            return;
        }
        b(ProtectedSandApp.a(cls.getClassLoader(), strReplace.concat(".class")));
    }

    static void b(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Bytecode not available, can't check class version");
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            try {
                dataInputStream.readInt();
                int unsignedShort = dataInputStream.readUnsignedShort();
                dataInputStream.close();
                if (unsignedShort != 65535) {
                    throw new IllegalStateException("ASM9_EXPERIMENTAL can only be used by classes compiled with --enable-preview");
                }
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IOException e10) {
            throw new IllegalStateException("I/O error, can't check class version", e10);
        }
    }

    static boolean c(String str) {
        if (str.startsWith("org/objectweb/asm/")) {
            return str.contains("Test$") || Pattern.matches("org/objectweb/asm/util/Trace(Annotation|Class|Field|Method|Module|RecordComponent|Signature)Visitor(\\$.*)?", str) || Pattern.matches("org/objectweb/asm/util/Check(Annotation|Class|Field|Method|Module|RecordComponent|Signature)Adapter(\\$.*)?", str);
        }
        return false;
    }
}