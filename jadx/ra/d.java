package ra;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.compose.runtime.internal.y0;
import androidx.recyclerview.widget.RecyclerView;
import b9.w;
import com.sand.airdroidkid.common.ui.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: KeepAlivePermissionViewHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lra/d;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lb9/w;", "vb", "Lra/d$a;", "onClickPermissionListener", "<init>", "(Lb9/w;Lra/d$a;)V", "Lcom/sand/airdroidkids/components/permission/d;", "permissionData", "", "f", "(Lcom/sand/airdroidkids/components/permission/d;)V", "d", "a", "Lb9/w;", "e", "()Lb9/w;", "b", "Lra/d$a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nKeepAlivePermissionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,36:1\n257#2,2:37\n257#2,2:39\n257#2,2:41\n257#2,2:43\n*S KotlinDebug\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n*L\n16#1:37,2\n18#1:39,2\n19#1:41,2\n20#1:43,2\n*E\n"})
public final class d extends RecyclerView.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118278c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final w f118279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final a f118280b;

    /* JADX INFO: compiled from: KeepAlivePermissionViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lra/d$a;", "", "", "clickPermissionStringId", "", "a", "(I)V", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(int i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@l w vb2, @l a onClickPermissionListener) {
        super(vb2.b());
        Intrinsics.p(vb2, "vb");
        Intrinsics.p(onClickPermissionListener, "onClickPermissionListener");
        this.f118279a = vb2;
        this.f118280b = onClickPermissionListener;
    }

    public static Unit c() {
        return Unit.f107790a;
    }

    private final void f(final com.sand.airdroidkids.components.permission.d dVar) {
        this.f118279a.f66587n.setOnClickListener(new View.OnClickListener() { // from class: ra.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.g(this.f118274a, dVar, view);
            }
        });
        ToggleButton toggle = this.f118279a.f66586m;
        Intrinsics.o(toggle, "toggle");
        q.b(toggle, new Function0() { // from class: ra.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.h(this.f118276a, dVar);
            }
        }, new c(), 0, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d dVar, com.sand.airdroidkids.components.permission.d dVar2, View view) {
        dVar.f118280b.a(dVar2.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d dVar, com.sand.airdroidkids.components.permission.d dVar2) {
        dVar.f118280b.a(dVar2.f());
        return Unit.f107790a;
    }

    private static final Unit i() {
        return Unit.f107790a;
    }

    public final void d(@l com.sand.airdroidkids.components.permission.d permissionData) {
        Intrinsics.p(permissionData, "permissionData");
        w wVar = this.f118279a;
        wVar.f66585l.setText(wVar.b().getContext().getString(permissionData.f()));
        ToggleButton toggle = this.f118279a.f66586m;
        Intrinsics.o(toggle, "toggle");
        toggle.setVisibility(permissionData.h() && !permissionData.g() ? 0 : 8);
        ImageView ivPass = this.f118279a.f66579f;
        Intrinsics.o(ivPass, "ivPass");
        ivPass.setVisibility(permissionData.h() && permissionData.g() ? 0 : 8);
        TextView tvGoSetting = this.f118279a.f66587n;
        Intrinsics.o(tvGoSetting, "tvGoSetting");
        tvGoSetting.setVisibility(permissionData.h() ? 8 : 0);
        TextView summary = this.f118279a.f66584k;
        Intrinsics.o(summary, "summary");
        summary.setVisibility(8);
        f(permissionData);
    }

    @l
    public final w e() {
        return this.f118279a;
    }
}