package e4;

import androidx.window.area.reflectionguard.ExtensionWindowAreaStatusRequirements;
import androidx.window.area.reflectionguard.WindowAreaComponentApi3Requirements;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import i4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: WindowAreaComponentValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\nJ#\u0010\u000e\u001a\u00020\b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Le4/a;", "", "<init>", "()V", "Ljava/lang/Class;", "windowAreaComponent", "", "apiLevel", "", "c", "(Ljava/lang/Class;I)Z", "extensionWindowAreaStatus", "b", "extensionWindowAreaPresentation", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f96542a = new a();

    private a() {
    }

    public final boolean a(@l Class<?> extensionWindowAreaPresentation, int i10) {
        Intrinsics.p(extensionWindowAreaPresentation, "extensionWindowAreaPresentation");
        if (i10 <= 2) {
            return false;
        }
        return b.f98540a.i(extensionWindowAreaPresentation, ExtensionWindowAreaPresentation.class);
    }

    public final boolean b(@l Class<?> extensionWindowAreaStatus, int i10) {
        Intrinsics.p(extensionWindowAreaStatus, "extensionWindowAreaStatus");
        if (i10 <= 2) {
            return false;
        }
        return b.f98540a.i(extensionWindowAreaStatus, ExtensionWindowAreaStatusRequirements.class);
    }

    public final boolean c(@l Class<?> windowAreaComponent, int i10) {
        Intrinsics.p(windowAreaComponent, "windowAreaComponent");
        if (i10 <= 2) {
            return false;
        }
        return b.f98540a.i(windowAreaComponent, WindowAreaComponentApi3Requirements.class);
    }
}