package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Debug.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0081\b¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\t\"\u0014\u0010\f\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\t\"\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\t\"\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\t\"\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\t\"\u001a\u0010\u0016\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015\"\u001a\u0010\u0017\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015\" \u0010\u0019\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0011\u0010\u0015\"\u001a\u0010\u001e\u001a\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\r\u0010\u001d¨\u0006\u001f"}, d2 = {"", "g", "()V", "Lkotlin/Function0;", "", "value", "a", "(Lkotlin/jvm/functions/Function0;)V", "", "Ljava/lang/String;", "DEBUG_PROPERTY_NAME", "b", "STACKTRACE_RECOVERY_PROPERTY_NAME", "c", "DEBUG_PROPERTY_VALUE_AUTO", "d", "DEBUG_PROPERTY_VALUE_ON", "e", "DEBUG_PROPERTY_VALUE_OFF", "f", "Z", "()Z", "ASSERTIONS_ENABLED", "DEBUG", "h", "RECOVER_STACK_TRACES", "Ljava/util/concurrent/atomic/AtomicLong;", "i", "Ljava/util/concurrent/atomic/AtomicLong;", "()Ljava/util/concurrent/atomic/AtomicLong;", "COROUTINE_ID", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f110825a = "kotlinx.coroutines.debug";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f110826b = "kotlinx.coroutines.stacktrace.recovery";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f110827c = "auto";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f110828d = "on";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f110829e = "off";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f110830f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f110831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f110832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final AtomicLong f110833i;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r0.equals("on") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r0.equals("") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r0 = true;
     */
    static {
        boolean z10;
        String strD = kotlinx.coroutines.internal.a1.d("kotlinx.coroutines.debug");
        if (strD == null) {
            z10 = false;
        } else {
            int iHashCode = strD.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3551) {
                    if (iHashCode == 109935) {
                    }
                }
                throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + strD + '\'').toString());
            }
        }
        f110831g = z10;
        f110832h = z10 && kotlinx.coroutines.internal.a1.f("kotlinx.coroutines.stacktrace.recovery", true);
        f110833i = new AtomicLong(0L);
    }

    @InlineOnly
    private static final void a(Function0<Boolean> function0) {
    }

    public static final boolean b() {
        return f110830f;
    }

    @qd.l
    public static final AtomicLong c() {
        return f110833i;
    }

    public static final boolean d() {
        return f110831g;
    }

    public static final boolean e() {
        return f110832h;
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    public static final void g() {
        f110833i.set(0L);
    }
}