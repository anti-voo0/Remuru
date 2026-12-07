package androidx.camera.lifecycle;

import android.content.Context;
import android.os.Trace;
import androidx.annotation.b0;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.s0;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.e0;
import androidx.camera.core.f0;
import androidx.camera.core.i0;
import androidx.camera.core.i2;
import androidx.camera.core.impl.a0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.utils.futures.n;
import androidx.camera.core.impl.x;
import androidx.camera.core.impl.x2;
import androidx.camera.core.impl.z;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.n0;
import androidx.camera.core.p;
import androidx.camera.core.r;
import androidx.camera.core.t3;
import androidx.camera.core.u;
import androidx.camera.core.u2;
import androidx.camera.core.u3;
import androidx.camera.core.v;
import androidx.camera.core.v3;
import androidx.camera.lifecycle.j;
import androidx.concurrent.futures.d;
import androidx.core.util.t;
import androidx.lifecycle.o0;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import qd.m;

/* JADX INFO: compiled from: ProcessCameraProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 r2\u00020\u0001:\u0001@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\fH\u0007¢\u0006\u0004\b\"\u0010#J7\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u001f\u00103\u001a\u0002022\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/H\u0007¢\u0006\u0004\b3\u00104Jk\u0010>\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u00105\u001a\u00020\u00152\b\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\b\u0010;\u001a\u0004\u0018\u00010:2\u000e\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0/2\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\bJ'\u0010A\u001a\u00020\u00122\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0012H\u0017¢\u0006\u0004\bC\u0010\u0003J\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00170/H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010NR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010PR$\u0010S\u001a\u0010\u0012\f\u0012\n R*\u0004\u0018\u00010!0!0\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u0010PR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\\8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b_\u0010`R$\u0010c\u001a\u00020b2\u0006\u0010c\u001a\u00020b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR0\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00170/2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00170/8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bi\u0010G\"\u0004\bj\u0010kR\u001d\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170/0/8G¢\u0006\u0006\u001a\u0004\bm\u0010GR\u0011\u0010q\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006s"}, d2 = {"Landroidx/camera/lifecycle/j;", "Landroidx/camera/lifecycle/d;", "<init>", "()V", "Landroidx/camera/core/t3;", "useCase", "", "S", "(Landroidx/camera/core/t3;)Z", "R", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/t1;", "Landroidx/camera/core/e0;", "N", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;", "Landroidx/camera/core/f0;", "cameraXConfig", "", "H", "(Landroidx/camera/core/f0;)V", "Landroidx/camera/core/x;", "cameraSelector", "Landroidx/camera/core/v;", "cameraInfo", "Landroidx/camera/core/impl/x;", "K", "(Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;", "cameraX", "V", "(Landroidx/camera/core/e0;)V", "W", "(Landroid/content/Context;)V", "Ljava/lang/Void;", "X", "()Lcom/google/common/util/concurrent/t1;", "Landroidx/lifecycle/o0;", "lifecycleOwner", "", "useCases", "Landroidx/camera/core/p;", "D", "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;", "Landroidx/camera/core/u3;", "useCaseGroup", "C", "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/u3;)Landroidx/camera/core/p;", "", "Landroidx/camera/core/i0$a;", "singleCameraConfigs", "Landroidx/camera/core/i0;", "E", "(Ljava/util/List;)Landroidx/camera/core/i0;", "primaryCameraSelector", "secondaryCameraSelector", "Landroidx/camera/core/i2;", "primaryLayoutSettings", "secondaryLayoutSettings", "Landroidx/camera/core/v3;", "viewPort", "Landroidx/camera/core/r;", "effects", "F", "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;", "a", "b", "([Landroidx/camera/core/t3;)V", "c", "d", "(Landroidx/camera/core/x;)Z", "f", "()Ljava/util/List;", "e", "(Landroidx/camera/core/x;)Landroidx/camera/core/v;", "", "Ljava/lang/Object;", "mLock", "Landroidx/camera/core/f0$b;", "Landroidx/camera/core/f0$b;", "mCameraXConfigProvider", "Lcom/google/common/util/concurrent/t1;", "mCameraXInitializeFuture", "kotlin.jvm.PlatformType", "mCameraXShutdownFuture", "Landroidx/camera/lifecycle/e;", "Landroidx/camera/lifecycle/e;", "mLifecycleCameraRepository", "Landroidx/camera/core/e0;", "mCameraX", "g", "Landroid/content/Context;", "mContext", "", "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;", "Landroidx/camera/core/impl/x2;", "h", "Ljava/util/Map;", "mCameraInfoMap", "", "cameraOperatingMode", "L", "()I", "U", "(I)V", "cameraInfos", "I", "T", "(Ljava/util/List;)V", "activeConcurrentCameraInfos", "J", "availableConcurrentCameraInfos", "Q", "()Z", "isConcurrentCameraModeOn", "i", "camera-lifecycle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,995:1\n27#2,5:996\n27#2,3:1001\n31#2:1006\n27#2,3:1007\n31#2:1016\n27#2,3:1017\n31#2:1022\n27#2,5:1023\n27#2,5:1028\n27#2,5:1033\n27#2,5:1038\n27#2,5:1043\n27#2,5:1048\n27#2,5:1053\n37#3,2:1004\n37#3,2:1010\n37#3,2:1012\n37#3,2:1014\n1855#4,2:1020\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n*L\n204#1:996,5\n244#1:1001,3\n244#1:1006\n327#1:1007,3\n327#1:1016\n557#1:1017,3\n557#1:1022\n665#1:1023,5\n679#1:1028,5\n687#1:1033,5\n711#1:1038,5\n736#1:1043,5\n761#1:1048,5\n830#1:1053,5\n261#1:1004,2\n388#1:1010,2\n453#1:1012,2\n467#1:1014,2\n589#1:1020,2\n*E\n"})
public final class j implements androidx.camera.lifecycle.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f5826i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final j f5827j = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f5828a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    @b0("mLock")
    private f0.b f5829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    @b0("mLock")
    private t1<e0> f5830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @b0("mLock")
    private t1<Void> f5831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e f5832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private e0 f5833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private Context f5834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @b0("mLock")
    private final Map<CameraUseCaseAdapter.a, x2> f5835h;

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/camera/lifecycle/j$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/t1;", "Landroidx/camera/lifecycle/j;", "c", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;", "Landroidx/camera/core/f0;", "cameraXConfig", "", "b", "(Landroidx/camera/core/f0;)V", "sAppInstance", "Landroidx/camera/lifecycle/j;", "camera-lifecycle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider$Companion\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n*L\n1#1,995:1\n27#2,5:996\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider$Companion\n*L\n992#1:996,5\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: androidx.camera.lifecycle.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProcessCameraProvider.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/camera/core/e0;", "kotlin.jvm.PlatformType", "cameraX", "Landroidx/camera/lifecycle/j;", "d", "(Landroidx/camera/core/e0;)Landroidx/camera/lifecycle/j;"}, k = 3, mv = {1, 8, 0})
        static final class C0024a extends Lambda implements Function1<e0, j> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f5836b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0024a(Context context) {
                super(1);
                this.f5836b = context;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final j invoke(e0 cameraX) {
                j jVar = j.f5827j;
                Intrinsics.o(cameraX, "cameraX");
                j.z(jVar, cameraX);
                j jVar2 = j.f5827j;
                Context contextA = androidx.camera.core.impl.utils.h.a(this.f5836b);
                Intrinsics.o(contextA, "getApplicationContext(context)");
                j.A(jVar2, contextA);
                return j.f5827j;
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j d(Function1 tmp0, Object obj) {
            Intrinsics.p(tmp0, "$tmp0");
            return (j) tmp0.invoke(obj);
        }

        @androidx.camera.lifecycle.b
        @JvmStatic
        public final void b(@qd.l f0 cameraXConfig) {
            Intrinsics.p(cameraXConfig, "cameraXConfig");
            androidx.tracing.b.c("CX:configureInstance");
            try {
                j.f5827j.H(cameraXConfig);
                Unit unit = Unit.f107790a;
            } finally {
                Trace.endSection();
            }
        }

        @JvmStatic
        @qd.l
        public final t1<j> c(@qd.l Context context) {
            Intrinsics.p(context, "context");
            t1 t1VarN = j.f5827j.N(context);
            final C0024a c0024a = new C0024a(context);
            return n.x(t1VarN, new i.a() { // from class: androidx.camera.lifecycle.i
                @Override // i.a
                public final Object apply(Object obj) {
                    return j.a.d(c0024a, obj);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/core/f0;", "getCameraXConfig", "()Landroidx/camera/core/f0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    static final class b implements f0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f5837a;

        b(f0 f0Var) {
            this.f5837a = f0Var;
        }

        @Override // androidx.camera.core.f0.b
        @qd.l
        public final f0 getCameraXConfig() {
            return this.f5837a;
        }
    }

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/camera/lifecycle/j$c", "Landroidx/camera/core/impl/utils/futures/c;", "Ljava/lang/Void;", "result", "", "a", "(Ljava/lang/Void;)V", "", "t", "onFailure", "(Ljava/lang/Throwable;)V", "camera-lifecycle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a<e0> f5838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f5839b;

        c(d.a<e0> aVar, e0 e0Var) {
            this.f5838a = aVar;
            this.f5839b = e0Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@m Void r22) {
            this.f5838a.c(this.f5839b);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@qd.l Throwable t10) {
            Intrinsics.p(t10, "t");
            this.f5838a.f(t10);
        }
    }

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00000\u00000\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/Void;", "it", "Lcom/google/common/util/concurrent/t1;", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<Void, t1<Void>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f5840b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e0 e0Var) {
            super(1);
            this.f5840b = e0Var;
        }

        @qd.l
        public final t1<Void> d(@m Void r12) {
            return this.f5840b.l();
        }

        @Override // kotlin.jvm.functions.Function1
        public t1<Void> invoke(Void r12) {
            return this.f5840b.l();
        }
    }

    private j() {
        t1<Void> t1VarP = n.p(null);
        Intrinsics.o(t1VarP, "immediateFuture<Void>(null)");
        this.f5831d = t1VarP;
        this.f5832e = new e();
        this.f5835h = new HashMap();
    }

    public static final void A(j jVar, Context context) {
        jVar.f5834g = context;
    }

    @androidx.camera.lifecycle.b
    @JvmStatic
    public static final void G(@qd.l f0 f0Var) {
        f5826i.b(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(f0 f0Var) {
        androidx.tracing.b.c("CX:configureInstanceInternal");
        try {
            synchronized (this.f5828a) {
                f0Var.getClass();
                t.o(this.f5829b == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                this.f5829b = new b(f0Var);
                Unit unit = Unit.f107790a;
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<v> I() {
        e0 e0Var = this.f5833f;
        if (e0Var == null) {
            return new ArrayList();
        }
        List<v> listG = e0Var.h().d().g();
        Intrinsics.o(listG, "mCameraX!!.cameraFactory…tiveConcurrentCameraInfos");
        return listG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x K(androidx.camera.core.x xVar, v vVar) {
        for (Object obj : xVar.c()) {
            Intrinsics.o(obj, "cameraSelector.cameraFilterSet");
            u uVar = (u) obj;
            if (!Intrinsics.g(uVar.a(), u.f5647a)) {
                z zVarC = l1.c(uVar.a());
                Intrinsics.m(this.f5834g);
                zVarC.getClass();
            }
        }
        return a0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int L() {
        e0 e0Var = this.f5833f;
        if (e0Var == null) {
            return 0;
        }
        return e0Var.h().d().e();
    }

    @JvmStatic
    @qd.l
    public static final t1<j> M(@qd.l Context context) {
        return f5826i.c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t1<e0> N(Context context) {
        synchronized (this.f5828a) {
            t1<e0> t1Var = this.f5830c;
            if (t1Var != null) {
                Intrinsics.n(t1Var, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
                return t1Var;
            }
            final e0 e0Var = new e0(context, this.f5829b);
            t1<e0> t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.lifecycle.f
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    j.i(this.f5821a, e0Var, aVar);
                    return "ProcessCameraProvider-initializeCameraX";
                }
            });
            this.f5830c = t1VarA;
            return t1VarA;
        }
    }

    private static final Object O(j this$0, e0 cameraX, d.a completer) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(cameraX, "$cameraX");
        Intrinsics.p(completer, "completer");
        synchronized (this$0.f5828a) {
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(this$0.f5831d);
            final d dVar = new d(cameraX);
            androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.lifecycle.h
                @Override // androidx.camera.core.impl.utils.futures.a
                public final t1 apply(Object obj) {
                    return j.P(dVar, obj);
                }
            };
            Executor executorB = androidx.camera.core.impl.utils.executor.c.b();
            dVarB.getClass();
            n.j((androidx.camera.core.impl.utils.futures.d) n.y(dVarB, aVar, executorB), new c(completer, cameraX), androidx.camera.core.impl.utils.executor.c.b());
            Unit unit = Unit.f107790a;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t1 P(Function1 tmp0, Object obj) {
        Intrinsics.p(tmp0, "$tmp0");
        return (t1) tmp0.invoke(obj);
    }

    private final boolean R(t3 t3Var) {
        return t3Var instanceof u2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean S(t3 t3Var) {
        return t3Var.j().g(s3.F) && t3Var.j().l0() == t3.b.VIDEO_CAPTURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(List<? extends v> list) {
        e0 e0Var = this.f5833f;
        if (e0Var == null) {
            return;
        }
        e0Var.h().d().b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(int i10) {
        e0 e0Var = this.f5833f;
        if (e0Var == null) {
            return;
        }
        e0Var.h().d().h(i10);
    }

    private final void V(e0 e0Var) {
        this.f5833f = e0Var;
    }

    private final void W(Context context) {
        this.f5834g = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(j this$0) {
        Intrinsics.p(this$0, "this$0");
        this$0.c();
        this$0.f5832e.b();
    }

    public static /* synthetic */ Object i(j jVar, e0 e0Var, d.a aVar) {
        O(jVar, e0Var, aVar);
        return "ProcessCameraProvider-initializeCameraX";
    }

    public static final boolean v(j jVar, androidx.camera.core.t3 t3Var) {
        jVar.getClass();
        return t3Var instanceof u2;
    }

    public static final void z(j jVar, e0 e0Var) {
        jVar.f5833f = e0Var;
    }

    @qd.l
    @l0
    public final p C(@qd.l o0 lifecycleOwner, @qd.l androidx.camera.core.x cameraSelector, @qd.l u3 useCaseGroup) {
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(cameraSelector, "cameraSelector");
        Intrinsics.p(useCaseGroup, "useCaseGroup");
        androidx.tracing.b.c("CX:bindToLifecycle-UseCaseGroup");
        try {
            if (L() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
            }
            U(1);
            i2 DEFAULT = i2.f4235f;
            Intrinsics.o(DEFAULT, "DEFAULT");
            Intrinsics.o(DEFAULT, "DEFAULT");
            v3 v3VarC = useCaseGroup.c();
            List listA = useCaseGroup.a();
            Intrinsics.o(listA, "useCaseGroup.effects");
            List listB = useCaseGroup.b();
            Intrinsics.o(listB, "useCaseGroup.useCases");
            androidx.camera.core.t3[] t3VarArr = (androidx.camera.core.t3[]) listB.toArray(new androidx.camera.core.t3[0]);
            p pVarF = F(lifecycleOwner, cameraSelector, null, DEFAULT, DEFAULT, v3VarC, listA, (androidx.camera.core.t3[]) Arrays.copyOf(t3VarArr, t3VarArr.length));
            Trace.endSection();
            return pVarF;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @qd.l
    @l0
    public final p D(@qd.l o0 lifecycleOwner, @qd.l androidx.camera.core.x cameraSelector, @qd.l androidx.camera.core.t3... useCases) {
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(cameraSelector, "cameraSelector");
        Intrinsics.p(useCases, "useCases");
        androidx.tracing.b.c("CX:bindToLifecycle");
        try {
            if (L() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            U(1);
            i2 DEFAULT = i2.f4235f;
            Intrinsics.o(DEFAULT, "DEFAULT");
            Intrinsics.o(DEFAULT, "DEFAULT");
            p pVarF = F(lifecycleOwner, cameraSelector, null, DEFAULT, DEFAULT, null, EmptyList.f107855a, (androidx.camera.core.t3[]) Arrays.copyOf(useCases, useCases.length));
            Trace.endSection();
            return pVarF;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01f3 A[Catch: all -> 0x0264, TRY_ENTER, TryCatch #0 {all -> 0x0264, blocks: (B:50:0x01b4, B:52:0x01c2, B:61:0x0200, B:57:0x01f3, B:59:0x01f7, B:65:0x0269, B:66:0x026d, B:68:0x0273), top: B:87:0x01b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0269 A[Catch: all -> 0x0264, TryCatch #0 {all -> 0x0264, blocks: (B:50:0x01b4, B:52:0x01c2, B:61:0x0200, B:57:0x01f3, B:59:0x01f7, B:65:0x0269, B:66:0x026d, B:68:0x0273), top: B:87:0x01b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0273 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #0 {all -> 0x0264, blocks: (B:50:0x01b4, B:52:0x01c2, B:61:0x0200, B:57:0x01f3, B:59:0x01f7, B:65:0x0269, B:66:0x026d, B:68:0x0273), top: B:87:0x01b4 }] */
    @qd.l
    @s0(markerClass = {n0.class})
    @l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i0 E(@qd.l List<i0.a> singleCameraConfigs) throws Throwable {
        Intrinsics.p(singleCameraConfigs, "singleCameraConfigs");
        androidx.tracing.b.c("CX:bindToLifecycle-Concurrent");
        try {
            if (singleCameraConfigs.size() < 2) {
                throw new IllegalArgumentException("Concurrent camera needs two camera configs.");
            }
            if (singleCameraConfigs.size() > 2) {
                throw new IllegalArgumentException("Concurrent camera is only supporting two cameras at maximum.");
            }
            i0.a aVar = singleCameraConfigs.get(0);
            Intrinsics.m(aVar);
            i0.a aVar2 = aVar;
            i0.a aVar3 = singleCameraConfigs.get(1);
            Intrinsics.m(aVar3);
            i0.a aVar4 = aVar3;
            ArrayList arrayList = new ArrayList();
            if (!Intrinsics.g(aVar2.a().d(), aVar4.a().d())) {
                Context context = this.f5834g;
                Intrinsics.m(context);
                if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                    throw new UnsupportedOperationException("Concurrent camera is not supported on the device.");
                }
                if (L() == 1) {
                    throw new UnsupportedOperationException("Camera is already running, call unbindAll() before binding more cameras.");
                }
                ArrayList arrayList2 = new ArrayList();
                try {
                    androidx.camera.core.x xVarA = aVar2.a();
                    Intrinsics.o(xVarA, "firstCameraConfig.cameraSelector");
                    v vVarE = e(xVarA);
                    androidx.camera.core.x xVarA2 = aVar4.a();
                    Intrinsics.o(xVarA2, "secondCameraConfig.cameraSelector");
                    v vVarE2 = e(xVarA2);
                    arrayList2.add(vVarE);
                    arrayList2.add(vVarE2);
                    if (!I().isEmpty() && !arrayList2.equals(I())) {
                        throw new UnsupportedOperationException("Cameras are already running, call unbindAll() before binding more cameras.");
                    }
                    U(2);
                    if (Objects.equals(aVar2.d().b(), aVar4.d().b())) {
                        try {
                            if (aVar2.d().b().size() == 2) {
                                androidx.camera.core.t3 useCase0 = (androidx.camera.core.t3) aVar2.d().b().get(0);
                                androidx.camera.core.t3 useCase1 = (androidx.camera.core.t3) aVar2.d().b().get(1);
                                Intrinsics.o(useCase0, "useCase0");
                                if (S(useCase0)) {
                                    Intrinsics.o(useCase1, "useCase1");
                                    if (!(useCase1 instanceof u2)) {
                                        if (useCase0 instanceof u2) {
                                            Intrinsics.o(useCase1, "useCase1");
                                            if (S(useCase1)) {
                                            }
                                            T(arrayList2);
                                        }
                                        for (i0.a aVar5 : singleCameraConfigs) {
                                            Intrinsics.m(aVar5);
                                            o0 o0VarC = aVar5.c();
                                            Intrinsics.o(o0VarC, "config!!.lifecycleOwner");
                                            androidx.camera.core.x xVarA3 = aVar5.a();
                                            Intrinsics.o(xVarA3, "config.cameraSelector");
                                            i2 DEFAULT = i2.f4235f;
                                            Intrinsics.o(DEFAULT, "DEFAULT");
                                            v3 v3VarC = aVar5.d().c();
                                            List<? extends r> listA = aVar5.d().a();
                                            Intrinsics.o(listA, "config.useCaseGroup.effects");
                                            List listB = aVar5.d().b();
                                            Intrinsics.o(listB, "config.useCaseGroup.useCases");
                                            androidx.camera.core.t3[] t3VarArr = (androidx.camera.core.t3[]) listB.toArray(new androidx.camera.core.t3[0]);
                                            arrayList.add(F(o0VarC, xVarA3, null, DEFAULT, DEFAULT, v3VarC, listA, (androidx.camera.core.t3[]) Arrays.copyOf(t3VarArr, t3VarArr.length)));
                                        }
                                        T(arrayList2);
                                    }
                                    o0 o0VarC2 = aVar2.c();
                                    Intrinsics.o(o0VarC2, "firstCameraConfig.lifecycleOwner");
                                    androidx.camera.core.x xVarA4 = aVar2.a();
                                    Intrinsics.o(xVarA4, "firstCameraConfig.cameraSelector");
                                    androidx.camera.core.x xVarA5 = aVar4.a();
                                    i2 i2VarB = aVar2.b();
                                    Intrinsics.o(i2VarB, "firstCameraConfig.layoutSettings");
                                    i2 i2VarB2 = aVar4.b();
                                    Intrinsics.o(i2VarB2, "secondCameraConfig.layoutSettings");
                                    v3 v3VarC2 = aVar2.d().c();
                                    List<? extends r> listA2 = aVar2.d().a();
                                    Intrinsics.o(listA2, "firstCameraConfig.useCaseGroup.effects");
                                    List listB2 = aVar2.d().b();
                                    Intrinsics.o(listB2, "firstCameraConfig.useCaseGroup.useCases");
                                    androidx.camera.core.t3[] t3VarArr2 = (androidx.camera.core.t3[]) listB2.toArray(new androidx.camera.core.t3[0]);
                                    arrayList.add(F(o0VarC2, xVarA4, xVarA5, i2VarB, i2VarB2, v3VarC2, listA2, (androidx.camera.core.t3[]) Arrays.copyOf(t3VarArr2, t3VarArr2.length)));
                                    T(arrayList2);
                                }
                            } else {
                                while (r0.hasNext()) {
                                }
                                T(arrayList2);
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("Invalid camera selectors in camera configs.");
                }
            } else {
                if (L() == 2) {
                    throw new UnsupportedOperationException("Camera is already running, call unbindAll() before binding more cameras.");
                }
                if (!Intrinsics.g(aVar2.c(), aVar4.c()) || !Intrinsics.g(aVar2.d().c(), aVar4.d().c()) || !Intrinsics.g(aVar2.d().a(), aVar4.d().a())) {
                    throw new IllegalArgumentException("Two camera configs need to have the same lifecycle owner, view port and effects.");
                }
                o0 o0VarC3 = aVar2.c();
                Intrinsics.o(o0VarC3, "firstCameraConfig.lifecycleOwner");
                androidx.camera.core.x xVarA6 = aVar2.a();
                Intrinsics.o(xVarA6, "firstCameraConfig.cameraSelector");
                v3 v3VarC3 = aVar2.d().c();
                List<? extends r> listA3 = aVar2.d().a();
                Intrinsics.o(listA3, "firstCameraConfig.useCaseGroup.effects");
                ArrayList arrayList3 = new ArrayList();
                for (i0.a aVar6 : singleCameraConfigs) {
                    Intrinsics.m(aVar6);
                    for (Object obj : aVar6.d().b()) {
                        Intrinsics.o(obj, "config!!.useCaseGroup.useCases");
                        androidx.camera.core.t3 t3Var = (androidx.camera.core.t3) obj;
                        String strE = aVar6.a().e();
                        if (strE != null) {
                            t3Var.W(strE);
                        }
                    }
                    List listB3 = aVar6.d().b();
                    Intrinsics.o(listB3, "config.useCaseGroup.useCases");
                    arrayList3.addAll(listB3);
                }
                U(1);
                i2 DEFAULT2 = i2.f4235f;
                Intrinsics.o(DEFAULT2, "DEFAULT");
                androidx.camera.core.t3[] t3VarArr3 = (androidx.camera.core.t3[]) arrayList3.toArray(new androidx.camera.core.t3[0]);
                arrayList.add(F(o0VarC3, xVarA6, null, DEFAULT2, DEFAULT2, v3VarC3, listA3, (androidx.camera.core.t3[]) Arrays.copyOf(t3VarArr3, t3VarArr3.length)));
            }
            i0 i0Var = new i0(arrayList);
            Trace.endSection();
            return i0Var;
        } catch (Throwable th2) {
            th = th2;
        }
        Trace.endSection();
        throw th;
    }

    @qd.l
    @s0(markerClass = {n0.class})
    public final p F(@qd.l o0 lifecycleOwner, @qd.l androidx.camera.core.x primaryCameraSelector, @m androidx.camera.core.x xVar, @qd.l i2 primaryLayoutSettings, @qd.l i2 secondaryLayoutSettings, @m v3 v3Var, @qd.l List<? extends r> effects, @qd.l androidx.camera.core.t3... useCases) {
        androidx.camera.core.impl.i0 i0Var;
        x2 x2Var;
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(primaryCameraSelector, "primaryCameraSelector");
        Intrinsics.p(primaryLayoutSettings, "primaryLayoutSettings");
        Intrinsics.p(secondaryLayoutSettings, "secondaryLayoutSettings");
        Intrinsics.p(effects, "effects");
        Intrinsics.p(useCases, "useCases");
        androidx.tracing.b.c("CX:bindToLifecycle-internal");
        try {
            androidx.camera.core.impl.utils.x.c();
            e0 e0Var = this.f5833f;
            Intrinsics.m(e0Var);
            androidx.camera.core.impl.i0 i0VarF = primaryCameraSelector.f(e0Var.i().f());
            Intrinsics.o(i0VarF, "primaryCameraSelector.se…cameraRepository.cameras)");
            i0VarF.j(true);
            x2 x2Var2 = (x2) e(primaryCameraSelector);
            if (xVar != null) {
                e0 e0Var2 = this.f5833f;
                Intrinsics.m(e0Var2);
                androidx.camera.core.impl.i0 i0VarF2 = xVar.f(e0Var2.i().f());
                i0VarF2.j(false);
                i0Var = i0VarF2;
                x2Var = (x2) e(xVar);
            } else {
                i0Var = null;
                x2Var = null;
            }
            androidx.camera.lifecycle.c cVarD = this.f5832e.d(lifecycleOwner, CameraUseCaseAdapter.E(x2Var2, x2Var));
            Collection collectionF = this.f5832e.f();
            for (androidx.camera.core.t3 t3Var : ArraysKt.lb(useCases)) {
                for (Object lifecycleCameras : collectionF) {
                    Collection collection = collectionF;
                    Intrinsics.o(lifecycleCameras, "lifecycleCameras");
                    androidx.camera.lifecycle.c cVar = (androidx.camera.lifecycle.c) lifecycleCameras;
                    if (cVar.x(t3Var) && !cVar.equals(cVarD)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{t3Var}, 1)));
                    }
                    collectionF = collection;
                }
            }
            if (cVarD == null) {
                e eVar = this.f5832e;
                e0 e0Var3 = this.f5833f;
                Intrinsics.m(e0Var3);
                o.a aVarD = e0Var3.h().d();
                e0 e0Var4 = this.f5833f;
                Intrinsics.m(e0Var4);
                androidx.camera.core.impl.b0 b0VarG = e0Var4.g();
                e0 e0Var5 = this.f5833f;
                Intrinsics.m(e0Var5);
                cVarD = eVar.c(lifecycleOwner, new CameraUseCaseAdapter(i0VarF, i0Var, x2Var2, x2Var, primaryLayoutSettings, secondaryLayoutSettings, aVarD, b0VarG, e0Var5.k()));
            }
            androidx.camera.lifecycle.c cVar2 = cVarD;
            if (useCases.length != 0) {
                e eVar2 = this.f5832e;
                List listQ = CollectionsKt.Q(Arrays.copyOf(useCases, useCases.length));
                e0 e0Var6 = this.f5833f;
                Intrinsics.m(e0Var6);
                eVar2.a(cVar2, v3Var, effects, listQ, e0Var6.h().d());
            }
            return cVar2;
        } finally {
            Trace.endSection();
        }
    }

    @qd.l
    @s0(markerClass = {n0.class})
    public final List<List<v>> J() {
        androidx.tracing.b.c("CX:getAvailableConcurrentCameraInfos");
        try {
            Objects.requireNonNull(this.f5833f);
            e0 e0Var = this.f5833f;
            Intrinsics.m(e0Var);
            Objects.requireNonNull(e0Var.h().d());
            e0 e0Var2 = this.f5833f;
            Intrinsics.m(e0Var2);
            List<List<androidx.camera.core.x>> listA = e0Var2.h().d().a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listA;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                ArrayList arrayList3 = new ArrayList();
                for (androidx.camera.core.x cameraSelector : (List) obj) {
                    try {
                        Intrinsics.o(cameraSelector, "cameraSelector");
                        arrayList3.add(e(cameraSelector));
                    } catch (IllegalArgumentException unused) {
                    }
                }
                arrayList.add(arrayList3);
            }
            Trace.endSection();
            return arrayList;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @l0
    public final boolean Q() {
        return L() == 2;
    }

    @qd.l
    @m1
    public final t1<Void> X() {
        androidx.camera.core.impl.utils.x.h(new Runnable() { // from class: androidx.camera.lifecycle.g
            @Override // java.lang.Runnable
            public final void run() {
                j.Y(this.f5823a);
            }
        });
        e0 e0Var = this.f5833f;
        if (e0Var != null) {
            e0Var.h().d().shutdown();
        }
        e0 e0Var2 = this.f5833f;
        t1<Void> t1VarR = e0Var2 != null ? e0Var2.r() : n.p(null);
        Intrinsics.o(t1VarR, "if (mCameraX != null) mC…mediateFuture<Void>(null)");
        synchronized (this.f5828a) {
            this.f5829b = null;
            this.f5830c = null;
            this.f5831d = t1VarR;
            this.f5835h.clear();
            Unit unit = Unit.f107790a;
        }
        this.f5833f = null;
        this.f5834g = null;
        return t1VarR;
    }

    @Override // androidx.camera.lifecycle.d
    public boolean a(@qd.l androidx.camera.core.t3 useCase) {
        Intrinsics.p(useCase, "useCase");
        for (Object obj : this.f5832e.f()) {
            Intrinsics.o(obj, "mLifecycleCameraRepository.lifecycleCameras");
            if (((androidx.camera.lifecycle.c) obj).x(useCase)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.lifecycle.d
    @l0
    public void b(@qd.l androidx.camera.core.t3... useCases) {
        Intrinsics.p(useCases, "useCases");
        androidx.tracing.b.c("CX:unbind");
        try {
            androidx.camera.core.impl.utils.x.c();
            if (L() == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.f5832e.l(CollectionsKt.Q(Arrays.copyOf(useCases, useCases.length)));
            Unit unit = Unit.f107790a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.lifecycle.d
    @l0
    public void c() {
        androidx.tracing.b.c("CX:unbindAll");
        try {
            androidx.camera.core.impl.utils.x.c();
            U(0);
            this.f5832e.m();
            Unit unit = Unit.f107790a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.core.w
    public boolean d(@qd.l androidx.camera.core.x cameraSelector) throws CameraInfoUnavailableException {
        boolean z10;
        Intrinsics.p(cameraSelector, "cameraSelector");
        androidx.tracing.b.c("CX:hasCamera");
        try {
            e0 e0Var = this.f5833f;
            Intrinsics.m(e0Var);
            cameraSelector.f(e0Var.i().f());
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
        Trace.endSection();
        return z10;
    }

    @Override // androidx.camera.core.w
    @n0
    @qd.l
    public v e(@qd.l androidx.camera.core.x cameraSelector) {
        x2 x2Var;
        Intrinsics.p(cameraSelector, "cameraSelector");
        androidx.tracing.b.c("CX:getCameraInfo");
        try {
            e0 e0Var = this.f5833f;
            Intrinsics.m(e0Var);
            h0 h0VarF = cameraSelector.f(e0Var.i().f()).f();
            Intrinsics.o(h0VarF, "cameraSelector.select(mC…meras).cameraInfoInternal");
            x xVarK = K(cameraSelector, h0VarF);
            CameraUseCaseAdapter.a aVarA = CameraUseCaseAdapter.a.a(h0VarF.h(), xVarK.L());
            synchronized (this.f5828a) {
                try {
                    x2Var = this.f5835h.get(aVarA);
                    if (x2Var == null) {
                        x2Var = new x2(h0VarF, xVarK);
                        this.f5835h.put(aVarA, x2Var);
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return x2Var;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.core.w
    @qd.l
    public List<v> f() {
        androidx.tracing.b.c("CX:getAvailableCameraInfos");
        try {
            ArrayList arrayList = new ArrayList();
            e0 e0Var = this.f5833f;
            Intrinsics.m(e0Var);
            Iterator it = e0Var.i().f().iterator();
            while (it.hasNext()) {
                v vVarB = ((androidx.camera.core.impl.i0) it.next()).b();
                Intrinsics.o(vVarB, "camera.cameraInfo");
                arrayList.add(vVarB);
            }
            return arrayList;
        } finally {
            Trace.endSection();
        }
    }
}