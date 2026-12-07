package qa;

import a4.b;
import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.dialog.c;
import com.sand.airdroidkids.e1;
import ga.h0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import qd.l;

/* JADX INFO: compiled from: KidUninstallConfirmDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lqa/a;", "Lcom/sand/airdroidkid/common/base/dialog/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "g", "()V", "La4/b;", "f", "()La4/b;", "show", "J", "I", "Lga/h0;", "k", "Lga/h0;", "vb", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nKidUninstallConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,51:1\n257#2,2:52\n*S KotlinDebug\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n*L\n49#1:52,2\n*E\n"})
public final class a extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f118240l = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h0 f118241k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@l Context context) {
        super(context);
        Intrinsics.p(context, "context");
        g();
    }

    private final void g() {
        h0 h0Var = this.f118241k;
        if (h0Var == null) {
            Intrinsics.S("vb");
            throw null;
        }
        h0Var.f97929f.setMovementMethod(ScrollingMovementMethod.getInstance());
        y(e1.h.cb);
        a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I() {
        setTitle(getContext().getString(e1.r.Vo));
        h0 h0Var = this.f118241k;
        if (h0Var == null) {
            Intrinsics.S("vb");
            throw null;
        }
        TextView tvMessage = h0Var.f97929f;
        Intrinsics.o(tvMessage, "tvMessage");
        tvMessage.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        String string = getContext().getString(e1.r.Vg);
        Intrinsics.o(string, "getString(...)");
        setTitle(String.format(string, Arrays.copyOf(new Object[]{getContext().getString(e1.r.Cd)}, 1)));
        h0 h0Var = this.f118241k;
        if (h0Var != null) {
            h0Var.f97929f.setText(getContext().getString(e1.r.Ug));
        } else {
            Intrinsics.S("vb");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l
    public b f() {
        h0 h0VarD = h0.d(getLayoutInflater(), null, false);
        this.f118241k = h0VarD;
        return h0VarD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        setCanceledOnTouchOutside(false);
        b(false);
        super.show();
    }
}