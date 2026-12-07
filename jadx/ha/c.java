package ha;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkids.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: KidChatFeatureExpiredAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, d2 = {"Lha/c;", "Lcom/sand/airdroidkid/common/im/c;", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "b", "(Landroid/app/Activity;)V", "Lcom/sand/airdroidkid/common/base/dialog/b;", "Lcom/sand/airdroidkid/common/base/dialog/b;", "expireHintDialog", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class c implements com.sand.airdroidkid.common.im.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f98383b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private com.sand.airdroidkid.common.base.dialog.b f98384a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c cVar, com.sand.airdroidkid.common.base.dialog.b bVar, DialogInterface dialogInterface, int i10) {
        cVar.f98384a = null;
        bVar.dismiss();
    }

    public void a(@l Context context) {
        Intrinsics.p(context, "context");
        if (this.f98384a == null) {
            final com.sand.airdroidkid.common.base.dialog.b bVar = new com.sand.airdroidkid.common.base.dialog.b(context);
            bVar.p0(e1.h.G5);
            bVar.setTitle(e1.r.D2);
            bVar.K(e1.r.H2);
            bVar.c0(e1.r.n0, new DialogInterface.OnClickListener() { // from class: ha.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    c.d(this.f98381a, bVar, dialogInterface, i10);
                }
            });
            bVar.setCancelable(false);
            this.f98384a = bVar;
        }
        com.sand.airdroidkid.common.base.dialog.b bVar2 = this.f98384a;
        if (bVar2 != null) {
            bVar2.show();
        }
    }

    public void b(@l Activity activity) {
        com.sand.airdroidkid.common.base.dialog.b bVar;
        Intrinsics.p(activity, "activity");
        if (!activity.isDestroyed() && (bVar = this.f98384a) != null) {
            bVar.dismiss();
        }
        this.f98384a = null;
    }
}