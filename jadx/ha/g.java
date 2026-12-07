package ha;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.im.e3;
import com.sand.airdroidkid.common.im.n3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidSendTdHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lha/g;", "Lcom/sand/airdroidkid/common/im/e3;", "Lcom/sand/airdroidkids/components/ga/category/a;", "gaEvent", "<init>", "(Lcom/sand/airdroidkids/components/ga/category/a;)V", "Lcom/sand/airdroidkid/common/im/n3;", "category", "", "label", "", "b", "(Lcom/sand/airdroidkid/common/im/n3;Ljava/lang/String;)V", "a", "Lcom/sand/airdroidkids/components/ga/category/a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class g implements e3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f98389b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final com.sand.airdroidkids.components.ga.category.a f98390a;

    /* JADX INFO: compiled from: KidSendTdHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f98391a;

        static {
            int[] iArr = new int[n3.values().length];
            try {
                iArr[n3.DOWNLOAD_POLICY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n3.SAVE_TO_GALLERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n3.FAMILY_CHAT_CLICK_SEARCH_CHAT_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n3.FAMILY_CHAT_CLICK_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_CLICK_DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_SELECT_DATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_CLICK_IMAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_SELECT_IMAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_CLICK_FILE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_SELECT_FILE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[n3.CHAT_RECORD_SEARCH_INPUT_TEXT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f98391a = iArr;
        }
    }

    public g(@l com.sand.airdroidkids.components.ga.category.a gaEvent) {
        Intrinsics.p(gaEvent, "gaEvent");
        this.f98390a = gaEvent;
    }

    public void b(@l n3 category, @l String label) {
        int i10;
        Intrinsics.p(category, "category");
        Intrinsics.p(label, "label");
        switch (a.f98391a[category.ordinal()]) {
            case 1:
                i10 = ca.a.C0;
                break;
            case 2:
                i10 = ca.a.D0;
                break;
            case 3:
                i10 = ca.a.E0;
                break;
            case 4:
                i10 = ca.a.F0;
                break;
            case 5:
                i10 = ca.a.G0;
                break;
            case 6:
                i10 = ca.a.H0;
                break;
            case 7:
                i10 = ca.a.I0;
                break;
            case 8:
                i10 = ca.a.J0;
                break;
            case 9:
                i10 = ca.a.K0;
                break;
            case 10:
                i10 = ca.a.L0;
                break;
            case 11:
                i10 = ca.a.M0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.f98390a.a(i10, label, false);
    }
}