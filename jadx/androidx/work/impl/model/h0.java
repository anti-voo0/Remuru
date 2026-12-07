package androidx.work.impl.model;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import androidx.camera.camera2.internal.y4;
import androidx.room.e3;
import androidx.work.e;
import androidx.work.o0;
import androidx.work.z0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkTypeConverters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u000e%+\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020!H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020!2\u0006\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/work/impl/model/h0;", "", "<init>", "()V", "Landroidx/work/z0$c;", "state", "", "k", "(Landroidx/work/z0$c;)I", "value", "g", "(I)Landroidx/work/z0$c;", "Landroidx/work/a;", "backoffPolicy", "a", "(Landroidx/work/a;)I", "d", "(I)Landroidx/work/a;", "Landroidx/work/f0;", "networkType", "h", "(Landroidx/work/f0;)I", "e", "(I)Landroidx/work/f0;", "Landroidx/work/o0;", "policy", "i", "(Landroidx/work/o0;)I", "f", "(I)Landroidx/work/o0;", "", "Landroidx/work/e$c;", "triggers", "", "j", "(Ljava/util/Set;)[B", "bytes", "b", "([B)Ljava/util/Set;", "Landroidx/work/impl/utils/d0;", "l", "([B)Landroidx/work/impl/utils/d0;", "requestCompat", "c", "(Landroidx/work/impl/utils/d0;)[B", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorkTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkTypeConverters.kt\nandroidx/work/impl/model/WorkTypeConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,315:1\n1#2:316\n13600#3,2:317\n13600#3,2:319\n*S KotlinDebug\n*F\n+ 1 WorkTypeConverters.kt\nandroidx/work/impl/model/WorkTypeConverters\n*L\n307#1:317,2\n309#1:319,2\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h0 f65556a = new h0();

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/work/impl/model/h0$a;", "", "<init>", "()V", "", "b", "I", "EXPONENTIAL", "c", "LINEAR", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f65557a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f65558b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f65559c = 1;

        private a() {
        }
    }

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/work/impl/model/h0$b;", "", "<init>", "()V", "", "b", "I", "NOT_REQUIRED", "c", "CONNECTED", "d", "UNMETERED", "e", "NOT_ROAMING", "f", "METERED", "g", "TEMPORARILY_UNMETERED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f65560a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f65561b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f65562c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f65563d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f65564e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f65565f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f65566g = 5;

        private b() {
        }
    }

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/work/impl/model/h0$c;", "", "<init>", "()V", "", "b", "I", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "c", "DROP_WORK_REQUEST", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final c f65567a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f65568b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f65569c = 1;

        private c() {
        }
    }

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/work/impl/model/h0$d;", "", "<init>", "()V", "", "b", "I", "ENQUEUED", "c", "RUNNING", "d", "SUCCEEDED", "e", "FAILED", "f", "BLOCKED", "g", "CANCELLED", "", "h", "Ljava/lang/String;", "COMPLETED_STATES", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f65571b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f65572c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f65573d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f65574e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f65575f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f65576g = 5;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        public static final String f65577h = "(2, 3, 5)";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final d f65570a = new d();

        private d() {
        }
    }

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f65579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f65580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f65581d;

        static {
            int[] iArr = new int[z0.c.values().length];
            try {
                iArr[z0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z0.c.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[z0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[z0.c.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[z0.c.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f65578a = iArr;
            int[] iArr2 = new int[androidx.work.a.values().length];
            try {
                iArr2[androidx.work.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[androidx.work.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f65579b = iArr2;
            int[] iArr3 = new int[androidx.work.f0.values().length];
            try {
                iArr3[androidx.work.f0.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[androidx.work.f0.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[androidx.work.f0.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[androidx.work.f0.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[androidx.work.f0.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f65580c = iArr3;
            int[] iArr4 = new int[o0.values().length];
            try {
                iArr4[o0.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[o0.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f65581d = iArr4;
        }
    }

    private h0() {
    }

    @JvmStatic
    @e3
    public static final int a(@qd.l androidx.work.a backoffPolicy) {
        Intrinsics.p(backoffPolicy, "backoffPolicy");
        int i10 = e.f65579b[backoffPolicy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    @qd.l
    @e3
    public static final Set<e.c> b(@qd.l byte[] bytes) throws IOException {
        Intrinsics.p(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    for (int i11 = 0; i11 < i10; i11++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z10 = objectInputStream.readBoolean();
                        Intrinsics.o(uri, "uri");
                        linkedHashSet.add(new e.c(uri, z10));
                    }
                    Unit unit = Unit.f107790a;
                    objectInputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        Unit unit2 = Unit.f107790a;
        byteArrayInputStream.close();
        return linkedHashSet;
    }

    @JvmStatic
    @qd.l
    @e3
    public static final byte[] c(@qd.l androidx.work.impl.utils.d0 requestCompat) throws IOException {
        Intrinsics.p(requestCompat, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequestE = requestCompat.e();
        if (networkRequestE == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrC = androidx.work.impl.utils.e0.c(networkRequestE);
                int[] iArrB = androidx.work.impl.utils.e0.b(networkRequestE);
                objectOutputStream.writeInt(iArrC.length);
                for (int i10 : iArrC) {
                    objectOutputStream.writeInt(i10);
                }
                objectOutputStream.writeInt(iArrB.length);
                for (int i11 : iArrB) {
                    objectOutputStream.writeInt(i11);
                }
                Unit unit = Unit.f107790a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.o(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    @JvmStatic
    @qd.l
    @e3
    public static final androidx.work.a d(int i10) {
        if (i10 == 0) {
            return androidx.work.a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return androidx.work.a.LINEAR;
        }
        throw new IllegalArgumentException(y4.a("Could not convert ", i10, " to BackoffPolicy"));
    }

    @JvmStatic
    @qd.l
    @e3
    public static final androidx.work.f0 e(int i10) {
        if (i10 == 0) {
            return androidx.work.f0.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return androidx.work.f0.CONNECTED;
        }
        if (i10 == 2) {
            return androidx.work.f0.UNMETERED;
        }
        if (i10 == 3) {
            return androidx.work.f0.NOT_ROAMING;
        }
        if (i10 == 4) {
            return androidx.work.f0.METERED;
        }
        if (Build.VERSION.SDK_INT < 30 || i10 != 5) {
            throw new IllegalArgumentException(y4.a("Could not convert ", i10, " to NetworkType"));
        }
        return androidx.work.f0.TEMPORARILY_UNMETERED;
    }

    @JvmStatic
    @qd.l
    @e3
    public static final o0 f(int i10) {
        if (i10 == 0) {
            return o0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return o0.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException(y4.a("Could not convert ", i10, " to OutOfQuotaPolicy"));
    }

    @JvmStatic
    @qd.l
    @e3
    public static final z0.c g(int i10) {
        if (i10 == 0) {
            return z0.c.ENQUEUED;
        }
        if (i10 == 1) {
            return z0.c.RUNNING;
        }
        if (i10 == 2) {
            return z0.c.SUCCEEDED;
        }
        if (i10 == 3) {
            return z0.c.FAILED;
        }
        if (i10 == 4) {
            return z0.c.BLOCKED;
        }
        if (i10 == 5) {
            return z0.c.CANCELLED;
        }
        throw new IllegalArgumentException(y4.a("Could not convert ", i10, " to State"));
    }

    @JvmStatic
    @e3
    public static final int h(@qd.l androidx.work.f0 networkType) {
        Intrinsics.p(networkType, "networkType");
        int i10 = e.f65580c[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == androidx.work.f0.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    @JvmStatic
    @e3
    public static final int i(@qd.l o0 policy) {
        Intrinsics.p(policy, "policy");
        int i10 = e.f65581d[policy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    @qd.l
    @e3
    public static final byte[] j(@qd.l Set<e.c> triggers) throws IOException {
        Intrinsics.p(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (e.c cVar : triggers) {
                    objectOutputStream.writeUTF(cVar.a().toString());
                    objectOutputStream.writeBoolean(cVar.b());
                }
                Unit unit = Unit.f107790a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.o(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    @JvmStatic
    @e3
    public static final int k(@qd.l z0.c state) {
        Intrinsics.p(state, "state");
        switch (e.f65578a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @JvmStatic
    @qd.l
    @e3
    public static final androidx.work.impl.utils.d0 l(@qd.l byte[] bytes) throws IOException {
        Intrinsics.p(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new androidx.work.impl.utils.d0(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i10 = objectInputStream.readInt();
                int[] iArr = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr[i11] = objectInputStream.readInt();
                }
                int i12 = objectInputStream.readInt();
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = objectInputStream.readInt();
                }
                androidx.work.impl.utils.d0 d0VarB = androidx.work.impl.utils.x.f65850a.b(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return d0VarB;
            } finally {
            }
        } finally {
        }
    }
}