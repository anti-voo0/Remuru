package n9;

import com.sand.airdroidkid.common.freetrial.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ParentGetFreeTrialRemainHttpData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/sand/airdroidkid/common/freetrial/c;", "featureModule", "", "b", "(Lcom/sand/airdroidkid/common/freetrial/c;)Ljava/lang/String;", "", "feature", "a", "(I)Lcom/sand/airdroidkid/common/freetrial/c;", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: ParentGetFreeTrialRemainHttpData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f112304a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.REMOTE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.SCREEN_MIRRORING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.ONE_WAY_LISTEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.LOCATION_REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f112304a = iArr;
        }
    }

    @l
    public static final c a(int i10) {
        return i10 != 25 ? i10 != 26 ? i10 != 40 ? c.Other : c.ONE_WAY_LISTEN : c.SCREEN_MIRRORING : c.REMOTE_CAMERA;
    }

    @l
    public static final String b(@l c featureModule) {
        Intrinsics.p(featureModule, "featureModule");
        int i10 = a.f112304a[featureModule.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "" : "location.refresh" : "one_way_listen.real_time_connection" : "screen_mirroring.real_time_connection" : "remote_camera.real_time_connection";
    }
}