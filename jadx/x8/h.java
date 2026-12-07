package x8;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.sand.airdroid.j0;
import com.sand.airdroidkid.common.base.q4;
import com.sand.airdroidkid.common.base.w0;
import com.sand.airdroidkid.common.components.g2;
import com.sand.airdroidkid.common.configs.log.k;
import com.sand.airdroidkid.common.firebase.FirebaseStartup;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;
import w8.b;

/* JADX INFO: compiled from: FCMChannelManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001*B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010#J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b.\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00105R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00109R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00107¨\u0006<"}, d2 = {"Lx8/h;", "Lw8/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "x", "()V", "Lw8/b$a;", "getState", "()Lw8/b$a;", "Lw8/a;", "channelManager", "", "vendorName", "e", "(Lw8/a;Ljava/lang/String;)V", "Lw8/c;", "receiveHandler", "g", "(Lw8/c;)Lw8/b;", "Lw8/d;", "refreshCallback", "i", "(Lw8/d;)Lw8/b;", "appKey", "secretKey", "h", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "", "appKeyConstants", "d", "(Ljava/lang/Object;)Lw8/b;", "b", "()Ljava/lang/String;", "", "c", "()Z", "m", "l", "j", "a", "token", "k", "(Ljava/lang/String;)V", "f", "Landroid/content/Context;", "u", "()Landroid/content/Context;", "Lorg/apache/log4j/Logger;", "Lorg/apache/log4j/Logger;", "logger", "Lw8/b$a;", "state", "Ljava/lang/String;", "mVendorName", "Lw8/a;", "mChannelManager", "mVendorToken", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class h implements w8.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f119685h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f119688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Logger f119689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private volatile b.a f119690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private String f119691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private w8.a f119692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private String f119693f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public static final String f119686i = "977824335919";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    public static final String f119687j = "94870192826";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    public static final a f119684g = new a();

    /* JADX INFO: compiled from: FCMChannelManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lx8/h$a;", "", "<init>", "()V", "", "FCM_SENDER_ID_KID", "Ljava/lang/String;", "FCM_SENDER_ID_PARENT", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: FCMChannelManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f119694a;

        static {
            int[] iArr = new int[b.a.values().length];
            try {
                iArr[b.a.Success.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.a.CompleteSuccess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.a.CompleteFailure.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f119694a = iArr;
        }
    }

    @wb.a
    public h(@l Context context) {
        Intrinsics.p(context, "context");
        this.f119688a = context;
        this.f119689b = com.sand.airdroidkid.common.configs.log.e.c.f("FCMChannelManager");
        this.f119690c = b.a.NotInit;
        this.f119691d = "";
        this.f119693f = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(h hVar, Exception it) {
        Intrinsics.p(it, "it");
        hVar.f119689b.error("getTokenAsync(): OnFailure type:".concat(it.getClass().getSimpleName()));
        hVar.f119690c = b.a.Failure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(h hVar, String str) {
        q4.a("getTokenAsync(): OnSuccess ", k.a.a(str), hVar.f119689b);
        hVar.f119690c = b.a.Success;
        return Unit.f107790a;
    }

    private static final void C(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static Unit n(h hVar) {
        hVar.x();
        return Unit.f107790a;
    }

    public static void t(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(h hVar) {
        hVar.f119690c = b.a.CompleteFailure;
        return Unit.f107790a;
    }

    private static final Unit w(h hVar) {
        hVar.x();
        return Unit.f107790a;
    }

    private final void x() {
        Task taskAddOnFailureListener = FirebaseMessaging.y().B().addOnCompleteListener(new OnCompleteListener() { // from class: x8.c
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                h.y(this.f119679a, task);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: x8.d
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                h.z(this.f119680a);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: x8.e
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                h.A(this.f119681a, exc);
            }
        });
        final Function1 function1 = new Function1() { // from class: x8.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h.B(this.f119682a, (String) obj);
            }
        };
        taskAddOnFailureListener.addOnSuccessListener(new OnSuccessListener() { // from class: x8.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(h hVar, Task task) {
        Intrinsics.p(task, "task");
        if (!task.isSuccessful()) {
            hVar.f119690c = b.a.CompleteFailure;
            Logger logger = hVar.f119689b;
            Exception exception = task.getException();
            j0.a("Fetching FCM registration token failed, type:", exception != null ? exception.getClass().getSimpleName() : null, logger);
            return;
        }
        hVar.f119690c = b.a.CompleteSuccess;
        String str = (String) task.getResult();
        if (str != null) {
            hVar.f119689b.info("Fetching FCM registration token " + k.a.a(str));
            hVar.k(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(h hVar) {
        hVar.f119689b.error("getTokenAsync(): OnCanceled");
        hVar.f119690c = b.a.Cancel;
    }

    @Override // w8.b
    @l
    public String a() {
        return this.f119693f;
    }

    @Override // w8.b
    @l
    public String b() {
        return this.f119691d;
    }

    @Override // w8.b
    public boolean c() {
        return g2.m.M(this.f119688a) && w0.a.a(this.f119688a);
    }

    @Override // w8.b
    @l
    public w8.b d(@l Object appKeyConstants) {
        Intrinsics.p(appKeyConstants, "appKeyConstants");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // w8.b
    public void e(@l w8.a channelManager, @l String vendorName) {
        Intrinsics.p(channelManager, "channelManager");
        Intrinsics.p(vendorName, "vendorName");
        this.f119691d = vendorName;
        this.f119692e = channelManager;
    }

    @Override // w8.b
    public boolean f() {
        int i10 = b.f119694a[this.f119690c.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    @Override // w8.b
    @l
    public w8.b g(@l w8.c receiveHandler) {
        Intrinsics.p(receiveHandler, "receiveHandler");
        this.f119689b.warn("FCM receiver handler is register in Firebase libraries");
        return this;
    }

    @Override // w8.b
    @l
    public b.a getState() {
        return this.f119690c;
    }

    @Override // w8.b
    @l
    public w8.b h(@l String appKey, @l String secretKey) {
        Intrinsics.p(appKey, "appKey");
        Intrinsics.p(secretKey, "secretKey");
        this.f119689b.warn("FCM keys is auto import in Firebase libraries");
        return this;
    }

    @Override // w8.b
    @l
    public w8.b i(@l w8.d refreshCallback) {
        Intrinsics.p(refreshCallback, "refreshCallback");
        this.f119689b.warn("FCM refresh is register in Firebase libraries");
        return this;
    }

    @Override // w8.b
    public void j() {
        this.f119689b.warn("FCM token refresh is build in Firebase libraries");
    }

    @Override // w8.b
    public void k(@l String token) {
        Intrinsics.p(token, "token");
        this.f119693f = token;
        w8.a aVar = this.f119692e;
        if (aVar != null) {
            aVar.a(this.f119691d, this);
        }
    }

    @Override // w8.b
    public void l() {
        this.f119689b.info("getTokenAsync " + this.f119690c);
        this.f119690c = b.a.Registering;
        FirebaseStartup.q(FirebaseStartup.a, new Function0() { // from class: x8.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.v(this.f119677a);
            }
        }, 0L, new Function0() { // from class: x8.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.n(this.f119678a);
            }
        }, 2, (Object) null);
    }

    @Override // w8.b
    public boolean m() {
        return false;
    }

    @l
    public final Context u() {
        return this.f119688a;
    }
}