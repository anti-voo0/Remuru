package v9;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ExtendedTheme.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lv9/c;", "", "<init>", "()V", "Lv9/a;", "a", "(Landroidx/compose/runtime/h0;I)Lv9/a;", "colors", "Lv9/b;", "b", "(Landroidx/compose/runtime/h0;I)Lv9/b;", "feedbackResources", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nExtendedTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,45:1\n75#2:46\n75#2:47\n*S KotlinDebug\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n*L\n40#1:46\n44#1:47\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final c f119268a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119269b = 0;

    private c() {
    }

    @k0(endOffset = 1098, key = 1278762173, startOffset = 1043)
    @l
    @JvmName(name = "getColors")
    @q
    public final a a(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1278762173, i10, -1, "com.sand.airdroidkid.common.ui.chatui.ui.theme.ExtendedTheme.<get-colors> (ExtendedTheme.kt:39)");
        }
        a aVar = (a) h0Var.f0(f.e());
        if (j0.G()) {
            j0.P();
        }
        return aVar;
    }

    @k0(endOffset = 1227, key = -728742865, startOffset = 1161)
    @l
    @JvmName(name = "getFeedbackResources")
    @q
    public final b b(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-728742865, i10, -1, "com.sand.airdroidkid.common.ui.chatui.ui.theme.ExtendedTheme.<get-feedbackResources> (ExtendedTheme.kt:43)");
        }
        b bVar = (b) h0Var.f0(f.f());
        if (j0.G()) {
            j0.P();
        }
        return bVar;
    }
}