package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.b1;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.os.f;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: FingerprintManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43044a;

    /* JADX INFO: renamed from: androidx.core.hardware.fingerprint.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    class C0341a extends FingerprintManager.AuthenticationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f43045a;

        C0341a(c cVar) {
            this.f43045a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f43045a.getClass();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f43045a.getClass();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f43045a.getClass();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            c cVar = this.f43045a;
            b.f(authenticationResult.getCryptoObject());
            cVar.getClass();
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    @x0(23)
    static class b {
        private b() {
        }

        @b1("android.permission.USE_FINGERPRINT")
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        @b1("android.permission.USE_FINGERPRINT")
        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        @b1("android.permission.USE_FINGERPRINT")
        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() != null) {
                return new FingerprintManager.CryptoObject(eVar.b());
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static abstract class c {
        public void a(int i10, CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(int i10, CharSequence charSequence) {
        }

        public void d(d dVar) {
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f43046a;

        public d(e eVar) {
            this.f43046a = eVar;
        }

        public e a() {
            return this.f43046a;
        }
    }

    private a(Context context) {
        this.f43044a = context;
    }

    public static a c(Context context) {
        return new a(context);
    }

    @x0(23)
    private static FingerprintManager d(Context context) {
        return b.c(context);
    }

    @x0(23)
    static e g(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    @x0(23)
    private static FingerprintManager.AuthenticationCallback h(c cVar) {
        return new C0341a(cVar);
    }

    @x0(23)
    private static FingerprintManager.CryptoObject i(e eVar) {
        return b.g(eVar);
    }

    @b1("android.permission.USE_FINGERPRINT")
    public void a(e eVar, int i10, CancellationSignal cancellationSignal, c cVar, Handler handler) {
        FingerprintManager fingerprintManagerC = b.c(this.f43044a);
        if (fingerprintManagerC != null) {
            fingerprintManagerC.authenticate(b.g(eVar), cancellationSignal, i10, new C0341a(cVar), handler);
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @b1("android.permission.USE_FINGERPRINT")
    @Deprecated
    public void b(e eVar, int i10, f fVar, c cVar, Handler handler) {
        a(eVar, i10, fVar != null ? (CancellationSignal) fVar.b() : null, cVar, handler);
    }

    @b1("android.permission.USE_FINGERPRINT")
    public boolean e() {
        FingerprintManager fingerprintManagerC = b.c(this.f43044a);
        return fingerprintManagerC != null && fingerprintManagerC.hasEnrolledFingerprints();
    }

    @b1("android.permission.USE_FINGERPRINT")
    public boolean f() {
        FingerprintManager fingerprintManagerC = b.c(this.f43044a);
        return fingerprintManagerC != null && fingerprintManagerC.isHardwareDetected();
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f43047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f43048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f43049c;

        public e(Signature signature) {
            this.f43047a = signature;
            this.f43048b = null;
            this.f43049c = null;
        }

        public Cipher a() {
            return this.f43048b;
        }

        public Mac b() {
            return this.f43049c;
        }

        public Signature c() {
            return this.f43047a;
        }

        public e(Cipher cipher) {
            this.f43048b = cipher;
            this.f43047a = null;
            this.f43049c = null;
        }

        public e(Mac mac) {
            this.f43049c = mac;
            this.f43048b = null;
            this.f43047a = null;
        }
    }
}