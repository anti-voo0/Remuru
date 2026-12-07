package oa;

import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.runtime.internal.y0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;

/* JADX INFO: compiled from: CharacterAIAccessibilityEventFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Loa/f;", "Loa/a;", "Lcom/sand/airdroidkid/common/configs/log/e;", "log4jUtils", "<init>", "(Lcom/sand/airdroidkid/common/configs/log/e;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "", "a", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "Lcom/sand/airdroidkid/common/configs/log/e;", "c", "()Lcom/sand/airdroidkid/common/configs/log/e;", "Lorg/apache/log4j/Logger;", "b", "Lkotlin/Lazy;", "d", "()Lorg/apache/log4j/Logger;", "logger", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class f implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f114550c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final com.sand.airdroidkid.common.configs.log.e f114551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Lazy f114552b;

    @wb.a
    public f(@l com.sand.airdroidkid.common.configs.log.e log4jUtils) {
        Intrinsics.p(log4jUtils, "log4jUtils");
        this.f114551a = log4jUtils;
        this.f114552b = LazyKt.c(new Function0() { // from class: oa.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return f.e(this.f114549a);
            }
        });
    }

    private final Logger d() {
        return (Logger) this.f114552b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Logger e(f fVar) {
        return fVar.f114551a.c("CharacterAIAccessibilityEventFilter");
    }

    @Override // oa.a
    public boolean a(@l AccessibilityEvent event) {
        Intrinsics.p(event, "event");
        if (event.getEventType() == 2048) {
            CharSequence className = event.getClassName();
            if (Intrinsics.g(className != null ? className.toString() : null, "android.view.ViewGroup") && event.getContentChangeTypes() == 1) {
                try {
                    AccessibilityNodeInfo source = event.getSource();
                    return Intrinsics.g(source != null ? source.getViewIdResourceName() : null, "__CAROUSEL_ITEM_1__");
                } catch (Exception e10) {
                    com.sand.airdroid.d.a("shouldFilter error : ", Log.getStackTraceString(e10), d());
                }
            }
        }
        return false;
    }

    @l
    public final com.sand.airdroidkid.common.configs.log.e c() {
        return this.f114551a;
    }
}