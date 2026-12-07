package ra;

import androidx.compose.runtime.internal.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkids.components.permission.n;
import com.sand.airdroidkids.e1;
import ga.a0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidPermissionSkipViewHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lra/e;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lga/a0;", "vb", "<init>", "(Lga/a0;)V", "", "titleRes", "iconRes", "", "c", "(II)V", "Lcom/sand/airdroidkids/components/permission/n;", "type", "a", "(Lcom/sand/airdroidkids/components/permission/n;)V", "Lga/a0;", "b", "()Lga/a0;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class e extends RecyclerView.e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118281b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final a0 f118282a;

    /* JADX INFO: compiled from: KidPermissionSkipViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f118283a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.USAGE_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.SCREEN_CAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n.INSTALLED_APPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n.AUDIO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n.USAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n.NOTIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[n.LOCATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[n.OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[n.PHONE_SAFETY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[n.IMAGE_DETECT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[n.SOCIAL_DETECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[n.BROWSER_DETECT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f118283a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@l a0 vb2) {
        super(vb2.b());
        Intrinsics.p(vb2, "vb");
        this.f118282a = vb2;
    }

    private final void c(int i10, int i11) {
        a0 a0Var = this.f118282a;
        a0Var.f97840c.setText(a0Var.b().getContext().getString(i10));
        this.f118282a.f97839b.setImageResource(i11);
    }

    public final void a(@l n type) {
        Intrinsics.p(type, "type");
        switch (a.f118283a[type.ordinal()]) {
            case 1:
                c(e1.r.hd, e1.h.Be);
                return;
            case 2:
                c(e1.r.tf, e1.h.Hg);
                return;
            case 3:
                c(e1.r.cf, e1.h.J2);
                return;
            case 4:
                c(e1.r.qg, e1.h.Eg);
                return;
            case 5:
                c(e1.r.jf, e1.h.Sg);
                return;
            case 6:
                c(e1.r.hg, e1.h.Eg);
                return;
            case 7:
                c(e1.r.bg, e1.h.ke);
                return;
            case 8:
                c(e1.r.Zf, e1.h.jg);
                return;
            case 9:
                c(e1.r.Xf, e1.h.D1);
                return;
            case 10:
                c(e1.r.v2, e1.h.n3);
                return;
            case 11:
                c(e1.r.L1, e1.h.ma);
                return;
            case 12:
                c(e1.r.G2, e1.h.pa);
                return;
            case 13:
                c(e1.r.C3, e1.h.m2);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @l
    public final a0 b() {
        return this.f118282a;
    }
}